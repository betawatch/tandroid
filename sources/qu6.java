// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru6 b;

    public /* synthetic */ qu6(ru6 ru6Var, byte b) {
        this.a = b;
        this.b = ru6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        ru6 ru6Var = this.b;
        switch (b) {
            case 0:
                ru6Var.s.a(ru6Var.n);
                break;
            case 1:
                if (!ru6Var.h) {
                    ru6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = ru6Var.w;
                k5 k5Var = ru6Var.a;
                ArrayList arrayList = ru6Var.c;
                try {
                    byte b3 = 8;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                db7 db7Var = (db7) arrayList.get(i);
                                if (!ru6Var.b(db7Var)) {
                                    String str = db7Var.k.attachPath;
                                    TLRPC.Document F0 = db7Var.F0();
                                    TLRPC.Document document = db7Var.g3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = xf4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        xf4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = db7.n1(db7Var);
                                        TLRPC.Document document2 = db7Var.g3;
                                        if (document2 != null) {
                                            file2 = xf4.L(document2, null, false, true);
                                        } else {
                                            File O = xf4.O(db7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = xf4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        ru6Var.r = new CountDownLatch(1);
                                        bm.f3(new qo6(ru6Var, db7Var, b3));
                                        ru6Var.r.await();
                                    }
                                    if (!ru6Var.f) {
                                        if (!file3.exists()) {
                                            xf4.H(k5Var.a);
                                            file3 = xf4.L(db7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            cg4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.c0(z2 ? 3 : 2, file3, C);
                                            ru6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                db7 db7Var2 = (db7) arrayList.get(i2);
                                if (!ru6Var.b(db7Var2)) {
                                    TLRPC.Document F02 = db7Var2.F0();
                                    TLRPC.Document document3 = db7Var2.g3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = xf4.C(F02);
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
                                    String str2 = db7Var2.k.attachPath;
                                    if (db7Var2.g3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (db7Var2.g3 != null) {
                                        xf4.H(k5Var.a);
                                        file = xf4.L(db7Var2.g3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            xf4.H(k5Var.a);
                                            str2 = xf4.O(db7Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        ru6Var.r = new CountDownLatch(1);
                                        bm.f3(new qo6((Object) ru6Var, (Object) db7Var2, (byte) 8));
                                        ru6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        ru6Var.a(file, file4, db7Var2.u1());
                                        ru6Var.n++;
                                    }
                                }
                            }
                        }
                        if (ru6Var.d.isEmpty()) {
                            bm.f3(new qu6(ru6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        cg4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    ru6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            default:
                de deVar = ru6Var.b;
                k5 k5Var2 = ru6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        ru6Var.h = true;
                    }
                    if (ru6Var.s != null) {
                        bm.f3(new qu6(ru6Var, b2));
                    }
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                int i4 = k5Var2.a;
                uv7.f(i4).n(ru6Var, uv7.a2);
                uv7.f(i4).n(ru6Var, uv7.Z1);
                uv7.f(i4).n(ru6Var, uv7.b2);
                break;
        }
    }
}
