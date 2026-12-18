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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l07 b;

    public /* synthetic */ k07(l07 l07Var, byte b) {
        this.a = b;
        this.b = l07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        l07 l07Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ee eeVar = l07Var.b;
                k5 k5Var = l07Var.a;
                try {
                    if (eeVar.isShowing()) {
                        eeVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        l07Var.h = true;
                    }
                    if (l07Var.s != null) {
                        cm.f3(new k07(l07Var, b));
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                int i = k5Var.a;
                v18.f(i).n(l07Var, v18.a2);
                v18.f(i).n(l07Var, v18.Z1);
                v18.f(i).n(l07Var, v18.b2);
                break;
            case 1:
                l07Var.s.a(l07Var.n);
                break;
            case 2:
                if (!l07Var.h) {
                    l07Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = l07Var.x;
                boolean z2 = l07Var.w;
                k5 k5Var2 = l07Var.a;
                ArrayList arrayList = l07Var.c;
                try {
                    byte b4 = 17;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                ug7 ug7Var = (ug7) arrayList.get(i2);
                                if (!l07Var.b(ug7Var)) {
                                    String str = ug7Var.k.attachPath;
                                    TLRPC.Document F0 = ug7Var.F0();
                                    TLRPC.Document document = ug7Var.j3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = kj4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        kj4.H(k5Var2.a);
                                        TLRPC.MessageMedia n1 = ug7.n1(ug7Var);
                                        TLRPC.Document document2 = ug7Var.j3;
                                        if (document2 != null) {
                                            file3 = kj4.L(document2, null, false, true);
                                        } else {
                                            File O = kj4.O(ug7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file3 = kj4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = O;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        l07Var.r = new CountDownLatch(1);
                                        cm.f3(new ps6(l07Var, ug7Var, b4));
                                        l07Var.r.await();
                                    }
                                    if (!l07Var.f) {
                                        if (!file4.exists()) {
                                            kj4.H(k5Var2.a);
                                            file4 = kj4.L(ug7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            pj4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!ug7Var.l4() || ug7Var.j2() == null) ? null : z3a.a(ug7Var, file4, atomicBoolean, new hx4(l07Var, l07Var.e, b3));
                                            if (!l07Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (C == null) {
                                                    C = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, C);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                l07Var.n++;
                                            }
                                        }
                                    }
                                }
                                i2++;
                                b4 = 17;
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    ug7 ug7Var2 = (ug7) arrayList.get(i4);
                                    if (!l07Var.b(ug7Var2)) {
                                        TLRPC.Document F02 = ug7Var2.F0();
                                        TLRPC.Document document3 = ug7Var2.j3;
                                        if (document3 != null) {
                                            F02 = document3;
                                        }
                                        String C2 = kj4.C(F02);
                                        File file6 = new File(externalStoragePublicDirectory, C2);
                                        if (file6.exists()) {
                                            int lastIndexOf = C2.lastIndexOf(46);
                                            for (int i5 = 0; i5 < 10; i5++) {
                                                file6 = new File(externalStoragePublicDirectory, lastIndexOf != -1 ? C2.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + C2.substring(lastIndexOf) : C2 + "(" + (i5 + 1) + ")");
                                                if (file6.exists()) {
                                                }
                                            }
                                        }
                                        if (!file6.exists()) {
                                            file6.createNewFile();
                                        }
                                        String str2 = ug7Var2.k.attachPath;
                                        if (ug7Var2.j3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (ug7Var2.j3 != null) {
                                            kj4.H(k5Var2.a);
                                            file = null;
                                            file2 = kj4.L(ug7Var2.j3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                kj4.H(k5Var2.a);
                                                str2 = kj4.O(ug7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            l07Var.r = new CountDownLatch(1);
                                            cm.f3(new ps6((Object) l07Var, (Object) ug7Var2, (byte) 17));
                                            l07Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!ug7Var2.l4() || ug7Var2.j2() == null) ? file : z3a.a(ug7Var2, file2, atomicBoolean, new hx4(l07Var, l07Var.e, (byte) 1));
                                            if (l07Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                l07Var.a(file2, file6, ug7Var2.u1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                l07Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (l07Var.d.isEmpty()) {
                            cm.f3(new k07(l07Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        pj4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    l07Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return;
                }
        }
    }
}
