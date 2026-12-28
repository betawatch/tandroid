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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        ru6 ru6Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ze zeVar = ru6Var.b;
                j5 j5Var = ru6Var.a;
                try {
                    if (zeVar.isShowing()) {
                        zeVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        ru6Var.h = true;
                    }
                    if (ru6Var.s != null) {
                        nm.h3(new qu6(ru6Var, b));
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                int i = j5Var.a;
                yv7.f(i).n(ru6Var, yv7.a2);
                yv7.f(i).n(ru6Var, yv7.Z1);
                yv7.f(i).n(ru6Var, yv7.b2);
                break;
            case 1:
                ru6Var.s.a(ru6Var.n);
                break;
            case 2:
                if (!ru6Var.h) {
                    ru6Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = ru6Var.x;
                boolean z2 = ru6Var.w;
                j5 j5Var2 = ru6Var.a;
                ArrayList arrayList = ru6Var.c;
                try {
                    byte b4 = 18;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                xa7 xa7Var = (xa7) arrayList.get(i2);
                                if (!ru6Var.b(xa7Var)) {
                                    String str = xa7Var.k.attachPath;
                                    TLRPC.Document I0 = xa7Var.I0();
                                    TLRPC.Document document = xa7Var.n3;
                                    if (document != null) {
                                        str = null;
                                        I0 = document;
                                    }
                                    String D = og4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        og4.I(j5Var2.a);
                                        TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
                                        TLRPC.Document document2 = xa7Var.n3;
                                        if (document2 != null) {
                                            file3 = og4.M(document2, null, false, true);
                                        } else {
                                            File P = og4.P(xa7Var.k, false, true);
                                            if (r1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) r1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file3 = og4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        ru6Var.r = new CountDownLatch(1);
                                        nm.h3(new vm6(ru6Var, xa7Var, b4));
                                        ru6Var.r.await();
                                    }
                                    if (!ru6Var.f) {
                                        if (!file4.exists()) {
                                            og4.I(j5Var2.a);
                                            file4 = og4.M(xa7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            tg4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!xa7Var.t4() || xa7Var.o2() == null) ? null : yv9.a(xa7Var, file4, atomicBoolean, new gu4(ru6Var, ru6Var.e, b3));
                                            if (!ru6Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                ru6Var.n++;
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
                                    xa7 xa7Var2 = (xa7) arrayList.get(i4);
                                    if (!ru6Var.b(xa7Var2)) {
                                        TLRPC.Document I02 = xa7Var2.I0();
                                        TLRPC.Document document3 = xa7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = og4.D(I02);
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
                                        String str2 = xa7Var2.k.attachPath;
                                        if (xa7Var2.n3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (xa7Var2.n3 != null) {
                                            og4.I(j5Var2.a);
                                            file = null;
                                            file2 = og4.M(xa7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                og4.I(j5Var2.a);
                                                str2 = og4.P(xa7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            ru6Var.r = new CountDownLatch(1);
                                            nm.h3(new vm6((Object) ru6Var, (Object) xa7Var2, (byte) 18));
                                            ru6Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!xa7Var2.t4() || xa7Var2.o2() == null) ? file : yv9.a(xa7Var2, file2, atomicBoolean, new gu4(ru6Var, ru6Var.e, (byte) 1));
                                            if (ru6Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                ru6Var.a(file2, file6, xa7Var2.y1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                ru6Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (ru6Var.d.isEmpty()) {
                            nm.h3(new qu6(ru6Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        tg4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    ru6Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    return;
                }
        }
    }
}
