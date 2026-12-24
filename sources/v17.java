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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class v17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w17 b;

    public /* synthetic */ v17(w17 w17Var, byte b) {
        this.a = b;
        this.b = w17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        w17 w17Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ef efVar = w17Var.b;
                k5 k5Var = w17Var.a;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        w17Var.h = true;
                    }
                    if (w17Var.s != null) {
                        cn.g3(new v17(w17Var, b));
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                int i = k5Var.a;
                j38.f(i).n(w17Var, j38.a2);
                j38.f(i).n(w17Var, j38.Z1);
                j38.f(i).n(w17Var, j38.b2);
                break;
            case 1:
                w17Var.s.a(w17Var.n);
                break;
            case 2:
                if (!w17Var.h) {
                    w17Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = w17Var.x;
                boolean z2 = w17Var.w;
                k5 k5Var2 = w17Var.a;
                ArrayList arrayList = w17Var.c;
                try {
                    byte b4 = 19;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                fi7 fi7Var = (fi7) arrayList.get(i2);
                                if (!w17Var.b(fi7Var)) {
                                    String str = fi7Var.k.attachPath;
                                    TLRPC.Document I0 = fi7Var.I0();
                                    TLRPC.Document document = fi7Var.n3;
                                    if (document != null) {
                                        str = null;
                                        I0 = document;
                                    }
                                    String D = ok4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        ok4.I(k5Var2.a);
                                        TLRPC.MessageMedia q1 = fi7.q1(fi7Var);
                                        TLRPC.Document document2 = fi7Var.n3;
                                        if (document2 != null) {
                                            file3 = ok4.M(document2, null, false, true);
                                        } else {
                                            File P = ok4.P(fi7Var.k, false, true);
                                            if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file3 = ok4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        w17Var.r = new CountDownLatch(1);
                                        cn.g3(new kt6(w17Var, fi7Var, b4));
                                        w17Var.r.await();
                                    }
                                    if (!w17Var.f) {
                                        if (!file4.exists()) {
                                            ok4.I(k5Var2.a);
                                            file4 = ok4.M(fi7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            tk4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!fi7Var.s4() || fi7Var.n2() == null) ? null : o5a.a(fi7Var, file4, atomicBoolean, new ly4(w17Var, w17Var.e, b3));
                                            if (!w17Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                w17Var.n++;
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
                                    fi7 fi7Var2 = (fi7) arrayList.get(i4);
                                    if (!w17Var.b(fi7Var2)) {
                                        TLRPC.Document I02 = fi7Var2.I0();
                                        TLRPC.Document document3 = fi7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = ok4.D(I02);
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
                                        String str2 = fi7Var2.k.attachPath;
                                        if (fi7Var2.n3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (fi7Var2.n3 != null) {
                                            ok4.I(k5Var2.a);
                                            file = null;
                                            file2 = ok4.M(fi7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                ok4.I(k5Var2.a);
                                                str2 = ok4.P(fi7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            w17Var.r = new CountDownLatch(1);
                                            cn.g3(new kt6((Object) w17Var, (Object) fi7Var2, (byte) 19));
                                            w17Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!fi7Var2.s4() || fi7Var2.n2() == null) ? file : o5a.a(fi7Var2, file2, atomicBoolean, new ly4(w17Var, w17Var.e, (byte) 1));
                                            if (w17Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                w17Var.a(file2, file6, fi7Var2.x1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                w17Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (w17Var.d.isEmpty()) {
                            cn.g3(new v17(w17Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        tk4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    w17Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
        }
    }
}
