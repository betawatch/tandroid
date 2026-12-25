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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class g17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h17 b;

    public /* synthetic */ g17(h17 h17Var, byte b) {
        this.a = b;
        this.b = h17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        h17 h17Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ef efVar = h17Var.b;
                k5 k5Var = h17Var.a;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        h17Var.h = true;
                    }
                    if (h17Var.s != null) {
                        cn.g3(new g17(h17Var, b));
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                int i = k5Var.a;
                v28.f(i).n(h17Var, v28.a2);
                v28.f(i).n(h17Var, v28.Z1);
                v28.f(i).n(h17Var, v28.b2);
                break;
            case 1:
                h17Var.s.a(h17Var.n);
                break;
            case 2:
                if (!h17Var.h) {
                    h17Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = h17Var.x;
                boolean z2 = h17Var.w;
                k5 k5Var2 = h17Var.a;
                ArrayList arrayList = h17Var.c;
                try {
                    byte b4 = 18;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                qh7 qh7Var = (qh7) arrayList.get(i2);
                                if (!h17Var.b(qh7Var)) {
                                    String str = qh7Var.k.attachPath;
                                    TLRPC.Document I0 = qh7Var.I0();
                                    TLRPC.Document document = qh7Var.n3;
                                    if (document != null) {
                                        str = null;
                                        I0 = document;
                                    }
                                    String D = mk4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        mk4.I(k5Var2.a);
                                        TLRPC.MessageMedia q1 = qh7.q1(qh7Var);
                                        TLRPC.Document document2 = qh7Var.n3;
                                        if (document2 != null) {
                                            file3 = mk4.M(document2, null, false, true);
                                        } else {
                                            File P = mk4.P(qh7Var.k, false, true);
                                            if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file3 = mk4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        h17Var.r = new CountDownLatch(1);
                                        cn.g3(new ht6(h17Var, qh7Var, b4));
                                        h17Var.r.await();
                                    }
                                    if (!h17Var.f) {
                                        if (!file4.exists()) {
                                            mk4.I(k5Var2.a);
                                            file4 = mk4.M(qh7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            rk4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!qh7Var.s4() || qh7Var.n2() == null) ? null : n4a.a(qh7Var, file4, atomicBoolean, new jy4(h17Var, h17Var.e, b3));
                                            if (!h17Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                h17Var.n++;
                                            }
                                        }
                                    }
                                }
                                i2++;
                                b4 = 18;
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    qh7 qh7Var2 = (qh7) arrayList.get(i4);
                                    if (!h17Var.b(qh7Var2)) {
                                        TLRPC.Document I02 = qh7Var2.I0();
                                        TLRPC.Document document3 = qh7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = mk4.D(I02);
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
                                        String str2 = qh7Var2.k.attachPath;
                                        if (qh7Var2.n3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (qh7Var2.n3 != null) {
                                            mk4.I(k5Var2.a);
                                            file = null;
                                            file2 = mk4.M(qh7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                mk4.I(k5Var2.a);
                                                str2 = mk4.P(qh7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            h17Var.r = new CountDownLatch(1);
                                            cn.g3(new ht6((Object) h17Var, (Object) qh7Var2, (byte) 18));
                                            h17Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!qh7Var2.s4() || qh7Var2.n2() == null) ? file : n4a.a(qh7Var2, file2, atomicBoolean, new jy4(h17Var, h17Var.e, (byte) 1));
                                            if (h17Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                h17Var.a(file2, file6, qh7Var2.x1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                h17Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (h17Var.d.isEmpty()) {
                            cn.g3(new g17(h17Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        rk4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    h17Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    return;
                }
        }
    }
}
