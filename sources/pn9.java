// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn9 b;

    public /* synthetic */ pn9(rn9 rn9Var, byte b) {
        this.a = b;
        this.b = rn9Var;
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
        rn9 rn9Var = this.b;
        switch (b) {
            case 0:
                String str2 = rn9Var.b;
                TLRPC.Document document = rn9Var.r;
                if (document != null && !TextUtils.isEmpty(str2)) {
                    try {
                        String str3 = document.mime_type;
                        String lowerCase = str3 == null ? "" : str3.toLowerCase();
                        bitmap = lowerCase.startsWith("image/") ? sq5.H(str2, null, 320.0f, 320.0f, true) : lowerCase.equals("video/mp4") ? hba.q(1, str2) : null;
                        if (bitmap != null) {
                            try {
                                ArrayList<jvb> arrayList = document.attributes;
                                int size = arrayList.size();
                                int i = 0;
                                while (true) {
                                    if (i < size) {
                                        jvb jvbVar = arrayList.get(i);
                                        i++;
                                        if (jvbVar instanceof ovb) {
                                        }
                                    } else {
                                        ovb ovbVar = new ovb();
                                        ovbVar.w = bitmap.getWidth();
                                        ovbVar.h = bitmap.getHeight();
                                        document.attributes.add(ovbVar);
                                    }
                                }
                                TLRPC.PhotoSize V = sq5.V(bitmap, 320.0f, 320.0f, 80, false);
                                if (V != null) {
                                    document.thumbs.clear();
                                    document.thumbs.add(V);
                                    document.flags |= 1;
                                    le4.I(rn9Var.a);
                                    File M = le4.M(V, null, true, true);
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
                                rn9Var.J = str;
                                pm.h3(new pn9(rn9Var, (byte) 2));
                                return;
                            }
                        } else if (bitmap != null) {
                            break;
                        }
                    } catch (Throwable unused2) {
                        bitmap = null;
                    }
                }
                rn9Var.J = str;
                pm.h3(new pn9(rn9Var, (byte) 2));
                return;
            case 1:
                String str4 = rn9Var.b;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str4, options);
                    String str5 = options.outMimeType;
                    boolean z = str5 != null && (str5.equalsIgnoreCase("image/jpeg") || str5.equalsIgnoreCase("image/jpg"));
                    float b1 = pm.b1(false);
                    Bitmap H = sq5.H(str4, null, b1, b1, true);
                    if (H == null) {
                        H = sq5.H(str4, null, 800.0f, 800.0f, true);
                    }
                    if (H != null) {
                        File file = new File(le4.B(4), "rich_jpeg_" + Math.abs(str4.hashCode()) + ".jpg");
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
                pm.h3(new cj9(rn9Var, str4, (byte) 6));
                return;
            default:
                if (rn9Var.x || rn9Var.y) {
                    return;
                }
                rn9Var.a(rn9Var.b);
                return;
        }
    }
}
