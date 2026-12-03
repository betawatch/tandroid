// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs6 b;

    public /* synthetic */ fs6(gs6 gs6Var, byte b) {
        this.a = b;
        this.b = gs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        gs6 gs6Var = this.b;
        switch (b) {
            case 0:
                gs6Var.s.a(gs6Var.n);
                break;
            case 1:
                if (!gs6Var.h) {
                    gs6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = gs6Var.w;
                k5 k5Var = gs6Var.a;
                ArrayList arrayList = gs6Var.c;
                try {
                    byte b3 = 4;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                s87 s87Var = (s87) arrayList.get(i);
                                if (!gs6Var.b(s87Var)) {
                                    String str = s87Var.k.attachPath;
                                    TLRPC.Document F0 = s87Var.F0();
                                    TLRPC.Document document = s87Var.f3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = pe4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        pe4.H(k5Var.a);
                                        TLRPC.MessageMedia m1 = s87.m1(s87Var);
                                        TLRPC.Document document2 = s87Var.f3;
                                        if (document2 != null) {
                                            file2 = pe4.L(document2, null, false, true);
                                        } else {
                                            File O = pe4.O(s87Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = pe4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        gs6Var.r = new CountDownLatch(1);
                                        ol.d3(new lr6(gs6Var, s87Var, b3));
                                        gs6Var.r.await();
                                    }
                                    if (!gs6Var.f) {
                                        if (!file3.exists()) {
                                            pe4.H(k5Var.a);
                                            file3 = pe4.L(s87Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            ue4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.g0(z2 ? 3 : 2, file3, C);
                                            gs6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                s87 s87Var2 = (s87) arrayList.get(i2);
                                if (!gs6Var.b(s87Var2)) {
                                    TLRPC.Document F02 = s87Var2.F0();
                                    TLRPC.Document document3 = s87Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = pe4.C(F02);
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
                                    String str2 = s87Var2.k.attachPath;
                                    if (s87Var2.f3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (s87Var2.f3 != null) {
                                        pe4.H(k5Var.a);
                                        file = pe4.L(s87Var2.f3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            pe4.H(k5Var.a);
                                            str2 = pe4.O(s87Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        gs6Var.r = new CountDownLatch(1);
                                        ol.d3(new lr6((Object) gs6Var, (Object) s87Var2, (byte) 4));
                                        gs6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        gs6Var.a(file, file4, s87Var2.t1());
                                        gs6Var.n++;
                                    }
                                }
                            }
                        }
                        if (gs6Var.d.isEmpty()) {
                            ol.d3(new fs6(gs6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        ue4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    gs6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
            default:
                pd pdVar = gs6Var.b;
                k5 k5Var2 = gs6Var.a;
                try {
                    if (pdVar.isShowing()) {
                        pdVar.dismiss();
                    } else {
                        gs6Var.h = true;
                    }
                    if (gs6Var.s != null) {
                        ol.d3(new fs6(gs6Var, b2));
                    }
                } catch (Exception e4) {
                    ue4.g(e4, true);
                }
                int i4 = k5Var2.a;
                ds7.f(i4).n(gs6Var, ds7.Y1);
                ds7.f(i4).n(gs6Var, ds7.X1);
                ds7.f(i4).n(gs6Var, ds7.Z1);
                break;
        }
    }
}
