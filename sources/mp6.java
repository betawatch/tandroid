// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class mp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np6 b;

    public /* synthetic */ mp6(np6 np6Var, byte b) {
        this.a = b;
        this.b = np6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        File file;
        File file2;
        byte b = this.a;
        byte b2 = 0;
        np6 np6Var = this.b;
        switch (b) {
            case 0:
                np6Var.s.a(np6Var.n);
                break;
            case 1:
                if (!np6Var.h) {
                    np6Var.b.show();
                    break;
                }
                break;
            case 2:
                boolean z2 = np6Var.w;
                k5 k5Var = np6Var.a;
                ArrayList arrayList = np6Var.c;
                try {
                    byte b3 = 4;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                y57 y57Var = (y57) arrayList.get(i);
                                if (!np6Var.b(y57Var)) {
                                    String str = y57Var.k.attachPath;
                                    TLRPC.Document F0 = y57Var.F0();
                                    TLRPC.Document document = y57Var.f3;
                                    if (document != null) {
                                        str = null;
                                        F0 = document;
                                    }
                                    String C = tc4.C(F0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        tc4.H(k5Var.a);
                                        TLRPC.MessageMedia m1 = y57.m1(y57Var);
                                        TLRPC.Document document2 = y57Var.f3;
                                        if (document2 != null) {
                                            file2 = tc4.K(document2, null, false, true);
                                        } else {
                                            File N = tc4.N(y57Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = tc4.K(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = N;
                                        }
                                        str = file2.toString();
                                    }
                                    File file3 = new File(str);
                                    if (!file3.exists()) {
                                        np6Var.r = new CountDownLatch(1);
                                        gl.d3(new ro6(np6Var, y57Var, b3));
                                        np6Var.r.await();
                                    }
                                    if (!np6Var.f) {
                                        if (!file3.exists()) {
                                            tc4.H(k5Var.a);
                                            file3 = tc4.K(y57Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file3 == null ? null : file3.getAbsolutePath());
                                            yc4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            MediaController.i0(z2 ? 3 : 2, file3, C);
                                            np6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                y57 y57Var2 = (y57) arrayList.get(i2);
                                if (!np6Var.b(y57Var2)) {
                                    TLRPC.Document F02 = y57Var2.F0();
                                    TLRPC.Document document3 = y57Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = tc4.C(F02);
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
                                    String str2 = y57Var2.k.attachPath;
                                    if (y57Var2.f3 != null) {
                                        str2 = null;
                                    }
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (y57Var2.f3 != null) {
                                        tc4.H(k5Var.a);
                                        file = tc4.K(y57Var2.f3, null, false, true);
                                    } else {
                                        if (str2 == null || str2.length() == 0) {
                                            tc4.H(k5Var.a);
                                            str2 = tc4.N(y57Var2.k, false, true).toString();
                                        }
                                        file = new File(str2);
                                    }
                                    if (!file.exists()) {
                                        np6Var.r = new CountDownLatch(1);
                                        gl.d3(new ro6((Object) np6Var, (Object) y57Var2, (byte) 4));
                                        np6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        np6Var.a(file, file4, y57Var2.t1());
                                        np6Var.n++;
                                    }
                                }
                            }
                        }
                        if (np6Var.d.isEmpty()) {
                            gl.d3(new mp6(np6Var, (byte) 4));
                            break;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        yc4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    np6Var.b.dismiss();
                    break;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
            default:
                hd hdVar = np6Var.b;
                k5 k5Var2 = np6Var.a;
                try {
                    if (hdVar.isShowing()) {
                        hdVar.dismiss();
                    } else {
                        np6Var.h = true;
                    }
                    if (np6Var.s != null) {
                        gl.d3(new mp6(np6Var, b2));
                    }
                } catch (Exception e4) {
                    yc4.g(e4, true);
                }
                int i4 = k5Var2.a;
                ep7.f(i4).n(np6Var, ep7.Y1);
                ep7.f(i4).n(np6Var, ep7.X1);
                ep7.f(i4).n(np6Var, ep7.Z1);
                break;
        }
    }
}
