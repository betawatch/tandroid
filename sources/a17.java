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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class a17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b17 b;

    public /* synthetic */ a17(b17 b17Var, byte b) {
        this.a = b;
        this.b = b17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        b17 b17Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                df dfVar = b17Var.b;
                k5 k5Var = b17Var.a;
                try {
                    if (dfVar.isShowing()) {
                        dfVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        b17Var.h = true;
                    }
                    if (b17Var.s != null) {
                        an.h3(new a17(b17Var, b));
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                int i = k5Var.a;
                q28.f(i).n(b17Var, q28.a2);
                q28.f(i).n(b17Var, q28.Z1);
                q28.f(i).n(b17Var, q28.b2);
                break;
            case 1:
                b17Var.s.a(b17Var.n);
                break;
            case 2:
                if (!b17Var.h) {
                    b17Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = b17Var.x;
                boolean z2 = b17Var.w;
                k5 k5Var2 = b17Var.a;
                ArrayList arrayList = b17Var.c;
                try {
                    byte b4 = 18;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                hh7 hh7Var = (hh7) arrayList.get(i2);
                                if (!b17Var.b(hh7Var)) {
                                    String str = hh7Var.k.attachPath;
                                    TLRPC.Document I0 = hh7Var.I0();
                                    TLRPC.Document document = hh7Var.n3;
                                    if (document != null) {
                                        str = null;
                                        I0 = document;
                                    }
                                    String D = gk4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        gk4.I(k5Var2.a);
                                        TLRPC.MessageMedia q1 = hh7.q1(hh7Var);
                                        TLRPC.Document document2 = hh7Var.n3;
                                        if (document2 != null) {
                                            file3 = gk4.M(document2, null, false, true);
                                        } else {
                                            File P = gk4.P(hh7Var.k, false, true);
                                            if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file3 = gk4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        b17Var.r = new CountDownLatch(1);
                                        an.h3(new bt6(b17Var, hh7Var, b4));
                                        b17Var.r.await();
                                    }
                                    if (!b17Var.f) {
                                        if (!file4.exists()) {
                                            gk4.I(k5Var2.a);
                                            file4 = gk4.M(hh7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            lk4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!hh7Var.s4() || hh7Var.n2() == null) ? null : h4a.a(hh7Var, file4, atomicBoolean, new ey4(b17Var, b17Var.e, b3));
                                            if (!b17Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                b17Var.n++;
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
                                    hh7 hh7Var2 = (hh7) arrayList.get(i4);
                                    if (!b17Var.b(hh7Var2)) {
                                        TLRPC.Document I02 = hh7Var2.I0();
                                        TLRPC.Document document3 = hh7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = gk4.D(I02);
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
                                        String str2 = hh7Var2.k.attachPath;
                                        if (hh7Var2.n3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (hh7Var2.n3 != null) {
                                            gk4.I(k5Var2.a);
                                            file = null;
                                            file2 = gk4.M(hh7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                gk4.I(k5Var2.a);
                                                str2 = gk4.P(hh7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            b17Var.r = new CountDownLatch(1);
                                            an.h3(new bt6((Object) b17Var, (Object) hh7Var2, (byte) 18));
                                            b17Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!hh7Var2.s4() || hh7Var2.n2() == null) ? file : h4a.a(hh7Var2, file2, atomicBoolean, new ey4(b17Var, b17Var.e, (byte) 1));
                                            if (b17Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                b17Var.a(file2, file6, hh7Var2.x1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                b17Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (b17Var.d.isEmpty()) {
                            an.h3(new a17(b17Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        lk4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    b17Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    lk4.g(e4, true);
                    return;
                }
        }
    }
}
