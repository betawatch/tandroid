// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou6 b;

    public /* synthetic */ nu6(ou6 ou6Var, byte b) {
        this.a = b;
        this.b = ou6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        ou6 ou6Var = this.b;
        switch (b) {
            case 0:
                ou6Var.s.a(ou6Var.n);
                break;
            case 1:
                if (!ou6Var.h) {
                    ou6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = ou6Var.w;
                k5 k5Var = ou6Var.a;
                ArrayList arrayList = ou6Var.c;
                try {
                    byte b3 = 8;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ab7 ab7Var = (ab7) arrayList.get(i);
                                if (!ou6Var.b(ab7Var)) {
                                    String str = ab7Var.k.attachPath;
                                    TLRPC.Document F0 = ab7Var.F0();
                                    TLRPC.Document document = ab7Var.g3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = wf4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        wf4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = ab7.n1(ab7Var);
                                        TLRPC.Document document2 = ab7Var.g3;
                                        if (document2 != null) {
                                            file2 = wf4.L(document2, null, false, true);
                                        } else {
                                            File O = wf4.O(ab7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = wf4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        ou6Var.r = new CountDownLatch(1);
                                        bm.f3(new no6(ou6Var, ab7Var, b3));
                                        ou6Var.r.await();
                                    }
                                    if (!ou6Var.f) {
                                        if (!file3.exists()) {
                                            wf4.H(k5Var.a);
                                            file3 = wf4.L(ab7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            bg4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.c0(z2 ? 3 : 2, file3, C);
                                            ou6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ab7 ab7Var2 = (ab7) arrayList.get(i2);
                                if (!ou6Var.b(ab7Var2)) {
                                    TLRPC.Document F02 = ab7Var2.F0();
                                    TLRPC.Document document3 = ab7Var2.g3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = wf4.C(F02);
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
                                    String str2 = ab7Var2.k.attachPath;
                                    if (ab7Var2.g3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (ab7Var2.g3 != null) {
                                        wf4.H(k5Var.a);
                                        file = wf4.L(ab7Var2.g3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            wf4.H(k5Var.a);
                                            str2 = wf4.O(ab7Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        ou6Var.r = new CountDownLatch(1);
                                        bm.f3(new no6((Object) ou6Var, (Object) ab7Var2, (byte) 8));
                                        ou6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        ou6Var.a(file, file4, ab7Var2.u1());
                                        ou6Var.n++;
                                    }
                                }
                            }
                        }
                        if (ou6Var.d.isEmpty()) {
                            bm.f3(new nu6(ou6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        bg4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    ou6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            default:
                de deVar = ou6Var.b;
                k5 k5Var2 = ou6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        ou6Var.h = true;
                    }
                    if (ou6Var.s != null) {
                        bm.f3(new nu6(ou6Var, b2));
                    }
                } catch (Exception e4) {
                    bg4.g(e4, true);
                }
                int i4 = k5Var2.a;
                rv7.f(i4).n(ou6Var, rv7.a2);
                rv7.f(i4).n(ou6Var, rv7.Z1);
                rv7.f(i4).n(ou6Var, rv7.b2);
                break;
        }
    }
}
