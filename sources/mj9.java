// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj9 b;

    public /* synthetic */ mj9(oj9 oj9Var, byte b) {
        this.a = b;
        this.b = oj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
    
        if (r1.length() >= r2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0103, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0176, code lost:
    
        r0.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013f, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016a, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0174, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        String str = null;
        oj9 oj9Var = this.b;
        switch (b) {
            case 0:
                String str2 = oj9Var.b;
                dsb dsbVar = oj9Var.r;
                if (dsbVar != null && !TextUtils.isEmpty(str2)) {
                    try {
                        String str3 = dsbVar.mime_type;
                        String lowerCase = str3 == null ? "" : str3.toLowerCase();
                        bitmap = lowerCase.startsWith("image/") ? uo5.H(str2, null, 320.0f, 320.0f, true) : lowerCase.equals("video/mp4") ? u6a.q(1, str2) : null;
                        if (bitmap != null) {
                            try {
                                ArrayList<esb> arrayList = dsbVar.attributes;
                                int size = arrayList.size();
                                int i = 0;
                                while (true) {
                                    if (i < size) {
                                        esb esbVar = arrayList.get(i);
                                        i++;
                                        if (esbVar instanceof lsb) {
                                        }
                                    } else {
                                        lsb lsbVar = new lsb();
                                        lsbVar.w = bitmap.getWidth();
                                        lsbVar.h = bitmap.getHeight();
                                        dsbVar.attributes.add(lsbVar);
                                    }
                                }
                                qnc W = uo5.W(bitmap, 320.0f, 320.0f, 80, false);
                                if (W != null) {
                                    dsbVar.thumbs.clear();
                                    dsbVar.thumbs.add(W);
                                    dsbVar.flags |= 1;
                                    sc4.I(oj9Var.a);
                                    File M = sc4.M(W, null, true, true);
                                    if (M != null && M.exists()) {
                                        str = M.getAbsolutePath();
                                    }
                                    break;
                                } else {
                                    break;
                                }
                            } catch (Throwable unused) {
                                if (bitmap != null) {
                                    break;
                                }
                                oj9Var.J = str;
                                pm.h3(new mj9(oj9Var, (byte) 2));
                                return;
                            }
                        } else if (bitmap != null) {
                            break;
                        }
                    } catch (Throwable unused2) {
                        bitmap = null;
                    }
                }
                oj9Var.J = str;
                pm.h3(new mj9(oj9Var, (byte) 2));
                return;
            case 1:
                String str4 = oj9Var.b;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str4, options);
                    String str5 = options.outMimeType;
                    boolean z = str5 != null && (str5.equalsIgnoreCase("image/jpeg") || str5.equalsIgnoreCase("image/jpg"));
                    float b1 = pm.b1(false);
                    Bitmap H = uo5.H(str4, null, b1, b1, true);
                    if (H == null) {
                        H = uo5.H(str4, null, 800.0f, 800.0f, true);
                    }
                    if (H != null) {
                        File file = new File(sc4.B(4), "rich_jpeg_" + Math.abs(str4.hashCode()) + ".jpg");
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                boolean compress = H.compress(Bitmap.CompressFormat.JPEG, 89, fileOutputStream);
                                fileOutputStream.close();
                                if (compress && file.length() > 0) {
                                    if (z) {
                                        long length = new File(str4).length();
                                        if (length > 0) {
                                            break;
                                        }
                                    }
                                    str4 = file.getAbsolutePath();
                                }
                            } finally {
                            }
                        } finally {
                            H.recycle();
                        }
                    }
                } catch (Throwable unused3) {
                }
                pm.h3(new hf9(oj9Var, str4, (byte) 6));
                return;
            default:
                if (oj9Var.x || oj9Var.y) {
                    return;
                }
                oj9Var.a(oj9Var.b);
                return;
        }
    }
}
