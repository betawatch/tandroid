// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class o17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p17 b;

    public /* synthetic */ o17(p17 p17Var, byte b) {
        this.a = b;
        this.b = p17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        p17 p17Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                df dfVar = p17Var.b;
                k5 k5Var = p17Var.a;
                try {
                    if (dfVar.isShowing()) {
                        dfVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        p17Var.h = true;
                    }
                    if (p17Var.s != null) {
                        an.h3(new o17(p17Var, b));
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                int i = k5Var.a;
                e38.f(i).n(p17Var, e38.a2);
                e38.f(i).n(p17Var, e38.Z1);
                e38.f(i).n(p17Var, e38.b2);
                break;
            case 1:
                p17Var.s.a(p17Var.n);
                break;
            case 2:
                if (!p17Var.h) {
                    p17Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = p17Var.x;
                boolean z2 = p17Var.w;
                k5 k5Var2 = p17Var.a;
                ArrayList arrayList = p17Var.c;
                try {
                    byte b4 = 19;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                vh7 vh7Var = (vh7) arrayList.get(i2);
                                if (!p17Var.b(vh7Var)) {
                                    String str = vh7Var.k.attachPath;
                                    TLRPC.Document I0 = vh7Var.I0();
                                    TLRPC.Document document = vh7Var.n3;
                                    if (document != null) {
                                        str = null;
                                        I0 = document;
                                    }
                                    String D = hk4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        hk4.I(k5Var2.a);
                                        TLRPC.MessageMedia q1 = vh7.q1(vh7Var);
                                        TLRPC.Document document2 = vh7Var.n3;
                                        if (document2 != null) {
                                            file3 = hk4.M(document2, null, false, true);
                                        } else {
                                            File P = hk4.P(vh7Var.k, false, true);
                                            if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file3 = hk4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        p17Var.r = new CountDownLatch(1);
                                        an.h3(new dt6(p17Var, vh7Var, b4));
                                        p17Var.r.await();
                                    }
                                    if (!p17Var.f) {
                                        if (!file4.exists()) {
                                            hk4.I(k5Var2.a);
                                            file4 = hk4.M(vh7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            mk4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!vh7Var.s4() || vh7Var.n2() == null) ? null : g5a.a(vh7Var, file4, atomicBoolean, new fy4(p17Var, p17Var.e, b3));
                                            if (!p17Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                p17Var.n++;
                                            }
                                        }
                                    }
                                }
                                i2++;
                                b4 = 19;
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    vh7 vh7Var2 = (vh7) arrayList.get(i4);
                                    if (!p17Var.b(vh7Var2)) {
                                        TLRPC.Document I02 = vh7Var2.I0();
                                        TLRPC.Document document3 = vh7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = hk4.D(I02);
                                        File file6 = new File(externalStoragePublicDirectory, D2);
                                        if (file6.exists()) {
                                            int lastIndexOf = D2.lastIndexOf(46);
                                            for (int i5 = 0; i5 < 10; i5++) {
                                                file6 = new File(externalStoragePublicDirectory, lastIndexOf != -1 ? D2.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + D2.substring(lastIndexOf) : D2 + "(" + (i5 + 1) + ")");
                                                if (file6.exists()) {
                                                }
                                            }
                                        }
                                        if (!file6.exists()) {
                                            file6.createNewFile();
                                        }
                                        String str2 = vh7Var2.k.attachPath;
                                        if (vh7Var2.n3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (vh7Var2.n3 != null) {
                                            hk4.I(k5Var2.a);
                                            file = null;
                                            file2 = hk4.M(vh7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                hk4.I(k5Var2.a);
                                                str2 = hk4.P(vh7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            p17Var.r = new CountDownLatch(1);
                                            an.h3(new dt6((Object) p17Var, (Object) vh7Var2, (byte) 19));
                                            p17Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!vh7Var2.s4() || vh7Var2.n2() == null) ? file : g5a.a(vh7Var2, file2, atomicBoolean, new fy4(p17Var, p17Var.e, (byte) 1));
                                            if (p17Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                p17Var.a(file2, file6, vh7Var2.x1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                p17Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (p17Var.d.isEmpty()) {
                            an.h3(new o17(p17Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        mk4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    p17Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
        }
    }
}
