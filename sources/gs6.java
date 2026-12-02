// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs6 b;

    public /* synthetic */ gs6(hs6 hs6Var, byte b) {
        this.a = b;
        this.b = hs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        hs6 hs6Var = this.b;
        switch (b) {
            case 0:
                hs6Var.s.a(hs6Var.n);
                break;
            case 1:
                if (!hs6Var.h) {
                    hs6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = hs6Var.w;
                k5 k5Var = hs6Var.a;
                ArrayList arrayList = hs6Var.c;
                try {
                    byte b3 = 4;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                t87 t87Var = (t87) arrayList.get(i);
                                if (!hs6Var.b(t87Var)) {
                                    String str = t87Var.k.attachPath;
                                    TLRPC.Document F0 = t87Var.F0();
                                    TLRPC.Document document = t87Var.f3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = qe4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        qe4.H(k5Var.a);
                                        TLRPC.MessageMedia m1 = t87.m1(t87Var);
                                        TLRPC.Document document2 = t87Var.f3;
                                        if (document2 != null) {
                                            file2 = qe4.L(document2, null, false, true);
                                        } else {
                                            File O = qe4.O(t87Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = qe4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        hs6Var.r = new CountDownLatch(1);
                                        ol.d3(new mr6(hs6Var, t87Var, b3));
                                        hs6Var.r.await();
                                    }
                                    if (!hs6Var.f) {
                                        if (!file3.exists()) {
                                            qe4.H(k5Var.a);
                                            file3 = qe4.L(t87Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            ve4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.g0(z2 ? 3 : 2, file3, C);
                                            hs6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                t87 t87Var2 = (t87) arrayList.get(i2);
                                if (!hs6Var.b(t87Var2)) {
                                    TLRPC.Document F02 = t87Var2.F0();
                                    TLRPC.Document document3 = t87Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = qe4.C(F02);
                                    File file4 = new File(externalStoragePublicDirectory, C2);
                                    if (file4.exists()) {
                                        int lastIndexOf = C2.lastIndexOf(46);
                                        for (int i3 = 0; i3 < 10; i3++) {
                                            file4 = new File(externalStoragePublicDirectory, lastIndexOf != -1 ? C2.substring(0, lastIndexOf) + "(" + (i3 + 1) + ")" + C2.substring(lastIndexOf) : C2 + "(" + (i3 + 1) + ")");
                                            if (file4.exists()) {
                                            }
                                        }
                                    }
                                    if (!file4.exists()) {
                                        file4.createNewFile();
                                    }
                                    String str2 = t87Var2.k.attachPath;
                                    if (t87Var2.f3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (t87Var2.f3 != null) {
                                        qe4.H(k5Var.a);
                                        file = qe4.L(t87Var2.f3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            qe4.H(k5Var.a);
                                            str2 = qe4.O(t87Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        hs6Var.r = new CountDownLatch(1);
                                        ol.d3(new mr6((Object) hs6Var, (Object) t87Var2, (byte) 4));
                                        hs6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        hs6Var.a(file, file4, t87Var2.t1());
                                        hs6Var.n++;
                                    }
                                }
                            }
                        }
                        if (hs6Var.d.isEmpty()) {
                            ol.d3(new gs6(hs6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        ve4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    hs6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            default:
                pd pdVar = hs6Var.b;
                k5 k5Var2 = hs6Var.a;
                try {
                    if (pdVar.isShowing()) {
                        pdVar.dismiss();
                    } else {
                        hs6Var.h = true;
                    }
                    if (hs6Var.s != null) {
                        ol.d3(new gs6(hs6Var, b2));
                    }
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
                int i4 = k5Var2.a;
                es7.f(i4).n(hs6Var, es7.Y1);
                es7.f(i4).n(hs6Var, es7.X1);
                es7.f(i4).n(hs6Var, es7.Z1);
                break;
        }
    }
}
