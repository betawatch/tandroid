// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class gq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq6 b;

    public /* synthetic */ gq6(hq6 hq6Var, byte b) {
        this.a = b;
        this.b = hq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        hq6 hq6Var = this.b;
        switch (b) {
            case 0:
                hq6Var.s.a(hq6Var.n);
                break;
            case 1:
                if (!hq6Var.h) {
                    hq6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = hq6Var.w;
                k5 k5Var = hq6Var.a;
                ArrayList arrayList = hq6Var.c;
                try {
                    byte b3 = 5;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                s67 s67Var = (s67) arrayList.get(i);
                                if (!hq6Var.b(s67Var)) {
                                    String str = s67Var.k.attachPath;
                                    TLRPC.Document F0 = s67Var.F0();
                                    TLRPC.Document document = s67Var.f3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String B = ad4.B(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        ad4.G(k5Var.a);
                                        TLRPC.MessageMedia m1 = s67.m1(s67Var);
                                        TLRPC.Document document2 = s67Var.f3;
                                        if (document2 != null) {
                                            file2 = ad4.J(document2, null, false, true);
                                        } else {
                                            File M = ad4.M(s67Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = ad4.J(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = M;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        hq6Var.r = new CountDownLatch(1);
                                        hm.c3(new mp6(hq6Var, s67Var, b3));
                                        hq6Var.r.await();
                                    }
                                    if (!hq6Var.f) {
                                        if (!file3.exists()) {
                                            ad4.G(k5Var.a);
                                            file3 = ad4.J(s67Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            fd4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.h0(z2 ? 3 : 2, file3, B);
                                            hq6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                s67 s67Var2 = (s67) arrayList.get(i2);
                                if (!hq6Var.b(s67Var2)) {
                                    TLRPC.Document F02 = s67Var2.F0();
                                    TLRPC.Document document3 = s67Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String B2 = ad4.B(F02);
                                    File file4 = new File(externalStoragePublicDirectory, B2);
                                    if (file4.exists()) {
                                        int lastIndexOf = B2.lastIndexOf(46);
                                        for (int i3 = 0; i3 < 10; i3++) {
                                            file4 = new File(externalStoragePublicDirectory, lastIndexOf != -1 ? B2.substring(0, lastIndexOf) + "(" + (i3 + 1) + ")" + B2.substring(lastIndexOf) : B2 + "(" + (i3 + 1) + ")");
                                            if (file4.exists()) {
                                            }
                                        }
                                    }
                                    if (!file4.exists()) {
                                        file4.createNewFile();
                                    }
                                    String str2 = s67Var2.k.attachPath;
                                    if (s67Var2.f3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (s67Var2.f3 != null) {
                                        ad4.G(k5Var.a);
                                        file = ad4.J(s67Var2.f3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            ad4.G(k5Var.a);
                                            str2 = ad4.M(s67Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        hq6Var.r = new CountDownLatch(1);
                                        hm.c3(new mp6((Object) hq6Var, (Object) s67Var2, (byte) 5));
                                        hq6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        hq6Var.a(file, file4, s67Var2.t1());
                                        hq6Var.n++;
                                    }
                                }
                            }
                        }
                        if (hq6Var.d.isEmpty()) {
                            hm.c3(new gq6(hq6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        fd4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    hq6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            default:
                ie ieVar = hq6Var.b;
                k5 k5Var2 = hq6Var.a;
                try {
                    if (ieVar.isShowing()) {
                        ieVar.dismiss();
                    } else {
                        hq6Var.h = true;
                    }
                    if (hq6Var.s != null) {
                        hm.c3(new gq6(hq6Var, b2));
                    }
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
                int i4 = k5Var2.a;
                op7.f(i4).n(hq6Var, op7.Y1);
                op7.f(i4).n(hq6Var, op7.X1);
                op7.f(i4).n(hq6Var, op7.Z1);
                break;
        }
    }
}
