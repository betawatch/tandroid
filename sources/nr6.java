// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or6 b;

    public /* synthetic */ nr6(or6 or6Var, byte b) {
        this.a = b;
        this.b = or6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        or6 or6Var = this.b;
        switch (b) {
            case 0:
                or6Var.s.a(or6Var.n);
                break;
            case 1:
                if (!or6Var.h) {
                    or6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = or6Var.w;
                k5 k5Var = or6Var.a;
                ArrayList arrayList = or6Var.c;
                try {
                    byte b3 = 4;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                a87 a87Var = (a87) arrayList.get(i);
                                if (!or6Var.b(a87Var)) {
                                    String str = a87Var.k.attachPath;
                                    TLRPC.Document F0 = a87Var.F0();
                                    TLRPC.Document document = a87Var.f3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = vd4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        vd4.H(k5Var.a);
                                        TLRPC.MessageMedia m1 = a87.m1(a87Var);
                                        TLRPC.Document document2 = a87Var.f3;
                                        if (document2 != null) {
                                            file2 = vd4.L(document2, null, false, true);
                                        } else {
                                            File O = vd4.O(a87Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = vd4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        or6Var.r = new CountDownLatch(1);
                                        gl.d3(new tq6(or6Var, a87Var, b3));
                                        or6Var.r.await();
                                    }
                                    if (!or6Var.f) {
                                        if (!file3.exists()) {
                                            vd4.H(k5Var.a);
                                            file3 = vd4.L(a87Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            ae4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.h0(z2 ? 3 : 2, file3, C);
                                            or6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                a87 a87Var2 = (a87) arrayList.get(i2);
                                if (!or6Var.b(a87Var2)) {
                                    TLRPC.Document F02 = a87Var2.F0();
                                    TLRPC.Document document3 = a87Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = vd4.C(F02);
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
                                    String str2 = a87Var2.k.attachPath;
                                    if (a87Var2.f3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (a87Var2.f3 != null) {
                                        vd4.H(k5Var.a);
                                        file = vd4.L(a87Var2.f3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            vd4.H(k5Var.a);
                                            str2 = vd4.O(a87Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        or6Var.r = new CountDownLatch(1);
                                        gl.d3(new tq6((Object) or6Var, (Object) a87Var2, (byte) 4));
                                        or6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        or6Var.a(file, file4, a87Var2.t1());
                                        or6Var.n++;
                                    }
                                }
                            }
                        }
                        if (or6Var.d.isEmpty()) {
                            gl.d3(new nr6(or6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        ae4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    or6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
            default:
                hd hdVar = or6Var.b;
                k5 k5Var2 = or6Var.a;
                try {
                    if (hdVar.isShowing()) {
                        hdVar.dismiss();
                    } else {
                        or6Var.h = true;
                    }
                    if (or6Var.s != null) {
                        gl.d3(new nr6(or6Var, b2));
                    }
                } catch (Exception e4) {
                    ae4.g(e4, true);
                }
                int i4 = k5Var2.a;
                nr7.f(i4).n(or6Var, nr7.Y1);
                nr7.f(i4).n(or6Var, nr7.X1);
                nr7.f(i4).n(or6Var, nr7.Z1);
                break;
        }
    }
}
