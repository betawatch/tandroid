// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss6 b;

    public /* synthetic */ rs6(ss6 ss6Var, byte b) {
        this.a = b;
        this.b = ss6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        ss6 ss6Var = this.b;
        switch (b) {
            case 0:
                ss6Var.s.a(ss6Var.n);
                break;
            case 1:
                if (!ss6Var.h) {
                    ss6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = ss6Var.w;
                k5 k5Var = ss6Var.a;
                ArrayList arrayList = ss6Var.c;
                try {
                    byte b3 = 6;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                e97 e97Var = (e97) arrayList.get(i);
                                if (!ss6Var.b(e97Var)) {
                                    String str = e97Var.k.attachPath;
                                    TLRPC.Document F0 = e97Var.F0();
                                    TLRPC.Document document = e97Var.f3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = ze4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        ze4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = e97.n1(e97Var);
                                        TLRPC.Document document2 = e97Var.f3;
                                        if (document2 != null) {
                                            file2 = ze4.L(document2, null, false, true);
                                        } else {
                                            File O = ze4.O(e97Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = ze4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        ss6Var.r = new CountDownLatch(1);
                                        pl.e3(new kq6(ss6Var, e97Var, b3));
                                        ss6Var.r.await();
                                    }
                                    if (!ss6Var.f) {
                                        if (!file3.exists()) {
                                            ze4.H(k5Var.a);
                                            file3 = ze4.L(e97Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            ef4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.h0(z2 ? 3 : 2, file3, C);
                                            ss6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                e97 e97Var2 = (e97) arrayList.get(i2);
                                if (!ss6Var.b(e97Var2)) {
                                    TLRPC.Document F02 = e97Var2.F0();
                                    TLRPC.Document document3 = e97Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = ze4.C(F02);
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
                                    String str2 = e97Var2.k.attachPath;
                                    if (e97Var2.f3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (e97Var2.f3 != null) {
                                        ze4.H(k5Var.a);
                                        file = ze4.L(e97Var2.f3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            ze4.H(k5Var.a);
                                            str2 = ze4.O(e97Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        ss6Var.r = new CountDownLatch(1);
                                        pl.e3(new kq6((Object) ss6Var, (Object) e97Var2, (byte) 6));
                                        ss6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        ss6Var.a(file, file4, e97Var2.u1());
                                        ss6Var.n++;
                                    }
                                }
                            }
                        }
                        if (ss6Var.d.isEmpty()) {
                            pl.e3(new rs6(ss6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        ef4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    ss6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            default:
                qd qdVar = ss6Var.b;
                k5 k5Var2 = ss6Var.a;
                try {
                    if (qdVar.isShowing()) {
                        qdVar.dismiss();
                    } else {
                        ss6Var.h = true;
                    }
                    if (ss6Var.s != null) {
                        pl.e3(new rs6(ss6Var, b2));
                    }
                } catch (Exception e4) {
                    ef4.g(e4, true);
                }
                int i4 = k5Var2.a;
                rt7.f(i4).n(ss6Var, rt7.a2);
                rt7.f(i4).n(ss6Var, rt7.Z1);
                rt7.f(i4).n(ss6Var, rt7.b2);
                break;
        }
    }
}
