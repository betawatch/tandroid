// default package

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp6 b;

    public /* synthetic */ rp6(sp6 sp6Var, byte b) {
        this.a = b;
        this.b = sp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        File file;
        File file2;
        File file3;
        byte b2 = this.a;
        sp6 sp6Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                bf bfVar = sp6Var.b;
                l5 l5Var = sp6Var.a;
                try {
                    if (bfVar.isShowing()) {
                        bfVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        sp6Var.h = true;
                    }
                    if (sp6Var.s != null) {
                        pm.h3(new rp6(sp6Var, b));
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                int i = l5Var.a;
                jq7.f(i).n(sp6Var, jq7.a2);
                jq7.f(i).n(sp6Var, jq7.Z1);
                jq7.f(i).n(sp6Var, jq7.b2);
                break;
            case 1:
                sp6Var.s.a(sp6Var.n);
                break;
            case 2:
                if (!sp6Var.h) {
                    sp6Var.b.show();
                    break;
                }
                break;
            case 3:
                AtomicBoolean atomicBoolean = sp6Var.x;
                boolean z2 = sp6Var.w;
                l5 l5Var2 = sp6Var.a;
                ArrayList arrayList = sp6Var.c;
                try {
                    byte b4 = 21;
                    byte b5 = 0;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                n57 n57Var = (n57) arrayList.get(i2);
                                if (!sp6Var.b(n57Var)) {
                                    String str = n57Var.k.attachPath;
                                    dsb I0 = n57Var.I0();
                                    dsb dsbVar = n57Var.o3;
                                    if (dsbVar != null) {
                                        str = null;
                                        I0 = dsbVar;
                                    }
                                    String D = sc4.D(I0);
                                    if (str != null && str.length() > 0 && !new File(str).exists()) {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        sc4.I(l5Var2.a);
                                        fec r1 = n57.r1(n57Var);
                                        dsb dsbVar2 = n57Var.o3;
                                        if (dsbVar2 != null) {
                                            file3 = sc4.M(dsbVar2, null, false, true);
                                        } else {
                                            File P = sc4.P(n57Var.k, false, true);
                                            if (r1 instanceof kec) {
                                                kec kecVar = (kec) r1;
                                                if (!kecVar.alt_documents.isEmpty()) {
                                                    file3 = sc4.M(kecVar.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file3 = P;
                                        }
                                        str = file3.toString();
                                    }
                                    File file4 = new File(str);
                                    if (!file4.exists()) {
                                        sp6Var.r = new CountDownLatch(1);
                                        pm.h3(new hh6(sp6Var, n57Var, b4));
                                        sp6Var.r.await();
                                    }
                                    if (!sp6Var.f) {
                                        if (!file4.exists()) {
                                            sc4.I(l5Var2.a);
                                            file4 = sc4.M(n57Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str);
                                            sb.append(" to ");
                                            sb.append(file4 == null ? null : file4.getAbsolutePath());
                                            xc4.b(sb.toString());
                                        }
                                        if (file4 != null && file4.exists()) {
                                            File a = (!n57Var.u4() || n57Var.p2() == null) ? null : p8i.a(n57Var, file4, atomicBoolean, new zp4(sp6Var, sp6Var.e, b3));
                                            if (!sp6Var.f) {
                                                int i3 = z2 ? 3 : 2;
                                                File file5 = a != null ? a : file4;
                                                if (D == null) {
                                                    D = file4.getName();
                                                }
                                                MediaController.c0(i3, file5, D);
                                                if (a != null) {
                                                    a.delete();
                                                }
                                                sp6Var.n++;
                                            }
                                        }
                                    }
                                }
                                i2++;
                                b4 = 21;
                            }
                        } else {
                            File externalStoragePublicDirectory = z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    n57 n57Var2 = (n57) arrayList.get(i4);
                                    if (!sp6Var.b(n57Var2)) {
                                        dsb I02 = n57Var2.I0();
                                        dsb dsbVar3 = n57Var2.o3;
                                        if (dsbVar3 != null) {
                                            I02 = dsbVar3;
                                        }
                                        String D2 = sc4.D(I02);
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
                                        String str2 = n57Var2.k.attachPath;
                                        if (n57Var2.o3 != null) {
                                            str2 = null;
                                        }
                                        if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                            str2 = null;
                                        }
                                        if (n57Var2.o3 != null) {
                                            sc4.I(l5Var2.a);
                                            file = null;
                                            file2 = sc4.M(n57Var2.o3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str2 == null || str2.length() == 0) {
                                                sc4.I(l5Var2.a);
                                                str2 = sc4.P(n57Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str2);
                                        }
                                        if (!file2.exists()) {
                                            sp6Var.r = new CountDownLatch(1);
                                            pm.h3(new hh6((Object) sp6Var, (Object) n57Var2, (byte) 21));
                                            sp6Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            File a2 = (!n57Var2.u4() || n57Var2.p2() == null) ? file : p8i.a(n57Var2, file2, atomicBoolean, new zp4(sp6Var, sp6Var.e, (byte) 1));
                                            if (sp6Var.f) {
                                                file6.delete();
                                            } else {
                                                if (a2 != null) {
                                                    file2 = a2;
                                                }
                                                sp6Var.a(file2, file6, n57Var2.y1());
                                                if (a2 != null) {
                                                    a2.delete();
                                                }
                                                sp6Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (sp6Var.d.isEmpty()) {
                            pm.h3(new rp6(sp6Var, b5));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        xc4.g(e, z);
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    sp6Var.b.dismiss();
                    break;
                } catch (Exception e4) {
                    xc4.g(e4, true);
                    return;
                }
        }
    }
}
