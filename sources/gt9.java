// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it9 b;

    public /* synthetic */ gt9(it9 it9Var, byte b) {
        this.a = b;
        this.b = it9Var;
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
        it9 it9Var = this.b;
        switch (b) {
            case 0:
                String str2 = it9Var.b;
                TLRPC.Document document = it9Var.r;
                if (document != null && !TextUtils.isEmpty(str2)) {
                    try {
                        String str3 = document.mime_type;
                        String lowerCase = str3 == null ? "" : str3.toLowerCase();
                        bitmap = lowerCase.startsWith("image/") ? zt5.H(str2, null, 320.0f, 320.0f, true) : lowerCase.equals("video/mp4") ? oha.q(1, str2) : null;
                        if (bitmap != null) {
                            try {
                                ArrayList<u0c> arrayList = document.attributes;
                                int size = arrayList.size();
                                int i = 0;
                                while (true) {
                                    if (i < size) {
                                        u0c u0cVar = arrayList.get(i);
                                        i++;
                                        if (u0cVar instanceof z0c) {
                                        }
                                    } else {
                                        z0c z0cVar = new z0c();
                                        z0cVar.w = bitmap.getWidth();
                                        z0cVar.h = bitmap.getHeight();
                                        document.attributes.add(z0cVar);
                                    }
                                }
                                TLRPC.PhotoSize V = zt5.V(bitmap, 320.0f, 320.0f, 80, false);
                                if (V != null) {
                                    document.thumbs.clear();
                                    document.thumbs.add(V);
                                    document.flags |= 1;
                                    pg4.I(it9Var.a);
                                    File M = pg4.M(V, null, true, true);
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
                                it9Var.J = str;
                                nm.h3(new gt9(it9Var, (byte) 2));
                                return;
                            }
                        } else if (bitmap != null) {
                            break;
                        }
                    } catch (Throwable unused2) {
                        bitmap = null;
                    }
                }
                it9Var.J = str;
                nm.h3(new gt9(it9Var, (byte) 2));
                return;
            case 1:
                String str4 = it9Var.b;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str4, options);
                    String str5 = options.outMimeType;
                    boolean z = str5 != null && (str5.equalsIgnoreCase("image/jpeg") || str5.equalsIgnoreCase("image/jpg"));
                    float b1 = nm.b1(false);
                    Bitmap H = zt5.H(str4, null, b1, b1, true);
                    if (H == null) {
                        H = zt5.H(str4, null, 800.0f, 800.0f, true);
                    }
                    if (H != null) {
                        File file = new File(pg4.B(4), "rich_jpeg_" + Math.abs(str4.hashCode()) + ".jpg");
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
                nm.h3(new po9(it9Var, str4, (byte) 6));
                return;
            default:
                if (it9Var.x || it9Var.y) {
                    return;
                }
                it9Var.a(it9Var.b);
                return;
        }
    }
}
