// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class rv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv6 b;

    public /* synthetic */ rv6(sv6 sv6Var, byte b) {
        this.a = b;
        this.b = sv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b;
        File file;
        byte b2;
        File file2;
        byte b3 = this.a;
        byte b4 = 0;
        sv6 sv6Var = this.b;
        switch (b3) {
            case 0:
                sv6Var.s.a(sv6Var.n);
                break;
            case 1:
                if (!sv6Var.h) {
                    sv6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = sv6Var.w;
                k5 k5Var = sv6Var.a;
                ArrayList arrayList = sv6Var.c;
                try {
                    b = 10;
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        int size = arrayList.size();
                        for (int i = 0; i < size; i++) {
                            fc7 fc7Var = (fc7) arrayList.get(i);
                            if (!sv6Var.b(fc7Var)) {
                                String str = fc7Var.k.attachPath;
                                TLRPC.Document I0 = fc7Var.I0();
                                TLRPC.Document document = fc7Var.m3;
                                if (document != null) {
                                    str = null;
                                    I0 = document;
                                }
                                String D = uf4.D(I0);
                                if (str != null && str.length() > 0 && !new File(str).exists()) {
                                    str = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    uf4.I(k5Var.a);
                                    TLRPC.MessageMedia q1 = fc7.q1(fc7Var);
                                    TLRPC.Document document2 = fc7Var.m3;
                                    if (document2 != null) {
                                        file2 = uf4.M(document2, null, false, true);
                                    } else {
                                        File P = uf4.P(fc7Var.k, false, true);
                                        if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                            if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                file2 = uf4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                            }
                                        }
                                        file2 = P;
                                    }
                                    str = file2.toString();
                                }
                                File file3 = new File(str);
                                if (!file3.exists()) {
                                    sv6Var.r = new CountDownLatch(1);
                                    bm.g3(new xo6(sv6Var, fc7Var, b));
                                    sv6Var.r.await();
                                }
                                if (!sv6Var.f) {
                                    if (!file3.exists()) {
                                        uf4.I(k5Var.a);
                                        file3 = uf4.M(fc7Var.k, null, true, true);
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("saving file: correcting path from ");
                                        sb.append(str);
                                        sb.append(" to ");
                                        sb.append(file3 == null ? null : file3.getAbsolutePath());
                                        zf4.b(sb.toString());
                                    }
                                    if (file3 != null && file3.exists()) {
                                        MediaController.c0(z2 ? 3 : 2, file3, D);
                                        sv6Var.n++;
                                    }
                                }
                            }
                        }
                    } else {
                        File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                        externalStoragePublicDirectory.mkdir();
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            fc7 fc7Var2 = (fc7) arrayList.get(i2);
                            if (sv6Var.b(fc7Var2)) {
                                b2 = b;
                            } else {
                                TLRPC.Document I02 = fc7Var2.I0();
                                TLRPC.Document document3 = fc7Var2.m3;
                                if (document3 != null) {
                                    I02 = document3;
                                }
                                String D2 = uf4.D(I02);
                                File file4 = new File(externalStoragePublicDirectory, D2);
                                if (file4.exists()) {
                                    int lastIndexOf = D2.lastIndexOf(46);
                                    int i3 = 0;
                                    while (i3 < b) {
                                        file4 = new File(externalStoragePublicDirectory, lastIndexOf != -1 ? D2.substring(0, lastIndexOf) + "(" + (i3 + 1) + ")" + D2.substring(lastIndexOf) : D2 + "(" + (i3 + 1) + ")");
                                        if (file4.exists()) {
                                            i3++;
                                            b = 10;
                                        }
                                    }
                                }
                                if (!file4.exists()) {
                                    file4.createNewFile();
                                }
                                String str2 = fc7Var2.k.attachPath;
                                if (fc7Var2.m3 != null) {
                                    str2 = null;
                                }
                                if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                    str2 = null;
                                }
                                if (fc7Var2.m3 != null) {
                                    uf4.I(k5Var.a);
                                    file = uf4.M(fc7Var2.m3, null, false, true);
                                } else {
                                    if (str2 == null || str2.length() == 0) {
                                        uf4.I(k5Var.a);
                                        str2 = uf4.P(fc7Var2.k, false, true).toString();
                                    }
                                    file = new File(str2);
                                }
                                if (file.exists()) {
                                    b2 = 10;
                                } else {
                                    sv6Var.r = new CountDownLatch(1);
                                    b2 = 10;
                                    bm.g3(new xo6(sv6Var, fc7Var2, b2));
                                    sv6Var.r.await();
                                }
                                if (file.exists()) {
                                    sv6Var.a(file, file4, fc7Var2.x1());
                                    sv6Var.n++;
                                }
                            }
                            i2++;
                            b = b2;
                        }
                    }
                    if (sv6Var.d.isEmpty()) {
                        bm.g3(new rv6(sv6Var, (byte) 4));
                        break;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    zf4.g(e, z);
                    return;
                }
                break;
            case 3:
                try {
                    sv6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            default:
                de deVar = sv6Var.b;
                k5 k5Var2 = sv6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        sv6Var.h = true;
                    }
                    if (sv6Var.s != null) {
                        bm.g3(new rv6(sv6Var, b4));
                    }
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                int i4 = k5Var2.a;
                xw7.f(i4).n(sv6Var, xw7.a2);
                xw7.f(i4).n(sv6Var, xw7.Z1);
                xw7.f(i4).n(sv6Var, xw7.b2);
                break;
        }
    }
}
