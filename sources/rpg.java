// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rpg implements OnCompleteListener, fe9, swg {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public rpg(Context context, uyh uyhVar) {
        this.a = (byte) 2;
        t41 t41Var = new t41((byte) 17);
        try {
            ocf.b(context);
            t41Var.c = ocf.a().c(y61.e).a("PLAY_BILLING_LIBRARY", new y44("proto"), new ntf());
        } catch (Throwable unused) {
            t41Var.b = true;
        }
        this.c = t41Var;
        this.b = uyhVar;
    }

    public static String a(rpg rpgVar) {
        List<String> list = (List) rpgVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) rpgVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                qf6.j("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                qf6.j("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                se1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!se1.a.matcher(str2).matches()) {
                    StringBuilder sb2 = new StringBuilder(str2.length());
                    for (int i = 0; i < str2.length(); i++) {
                        char charAt = str2.charAt(i);
                        if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == '_' || charAt == '-' || charAt == '.' || charAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                z = false;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 1:
                psg psgVar = (psg) this.b;
                String str = (String) this.c;
                qui quiVar = (qui) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                z6i.j("Not connected to device", psgVar.G == 2);
                pkg pkgVar = (pkg) quiVar.k();
                Parcel R = pkgVar.R();
                R.writeString(str);
                pkgVar.W(R, 5);
                synchronized (psgVar.t) {
                    if (psgVar.q != null) {
                        taskCompletionSource.setException(j0h.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        psgVar.q = taskCompletionSource;
                        return;
                    }
                }
            default:
                fd4 fd4Var = (fd4) this.b;
                n0h n0hVar = (n0h) obj;
                hch hchVar = new hch(fd4Var, (TaskCompletionSource) obj2);
                Context context = fd4Var.a;
                try {
                    i = kcg.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                kd9 kd9Var = (kd9) this.c;
                kd9Var.f = i;
                p6h p6hVar = (p6h) n0hVar.k();
                wp wpVar = new wp(new jq2(-1, -1, 0, true), true);
                wpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = aug.a;
                obtain.writeStrongBinder(hchVar);
                obtain.writeInt(1);
                kd9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                wpVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    p6hVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    public final void b(ouh ouhVar) {
        try {
            i(ouhVar, (uyh) this.b);
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void c(ouh ouhVar, int i, long j) {
        try {
            jyh jyhVar = (jyh) ((uyh) this.b).g();
            jyhVar.b();
            uyh.p((uyh) jyhVar.b, i);
            uyh uyhVar = (uyh) jyhVar.a();
            this.b = uyhVar;
            if (j != 0) {
                jyh jyhVar2 = (jyh) uyhVar.g();
                jyhVar2.b();
                uyh.r((uyh) jyhVar2.b, j);
                uyhVar = (uyh) jyhVar2.a();
            }
            i(ouhVar, uyhVar);
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void d(ouh ouhVar, long j, boolean z) {
        try {
            cuh cuhVar = (cuh) ouhVar.g();
            o0i o0iVar = (o0i) ouhVar.o().g();
            o0iVar.b();
            o1i.n((o1i) o0iVar.b, z);
            cuhVar.b();
            ouh.r((ouh) cuhVar.b, (o1i) o0iVar.a());
            ouh ouhVar2 = (ouh) cuhVar.a();
            uyh uyhVar = (uyh) this.b;
            if (j != 0) {
                jyh jyhVar = (jyh) uyhVar.g();
                jyhVar.b();
                uyh.r((uyh) jyhVar.b, j);
                uyhVar = (uyh) jyhVar.a();
            }
            i(ouhVar2, uyhVar);
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void e(ouh ouhVar, int i, long j, boolean z) {
        try {
            jyh jyhVar = (jyh) ((uyh) this.b).g();
            jyhVar.b();
            uyh.p((uyh) jyhVar.b, i);
            this.b = (uyh) jyhVar.a();
            cuh cuhVar = (cuh) ouhVar.g();
            o0i o0iVar = (o0i) ouhVar.o().g();
            o0iVar.b();
            o1i.n((o1i) o0iVar.b, z);
            cuhVar.b();
            ouh.r((ouh) cuhVar.b, (o1i) o0iVar.a());
            ouh ouhVar2 = (ouh) cuhVar.a();
            uyh uyhVar = (uyh) this.b;
            if (j != 0) {
                jyh jyhVar2 = (jyh) uyhVar.g();
                jyhVar2.b();
                uyh.r((uyh) jyhVar2.b, j);
                uyhVar = (uyh) jyhVar2.a();
            }
            i(ouhVar2, uyhVar);
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void f(exh exhVar) {
        try {
            u1i t = d2i.t();
            t.c((uyh) this.b);
            t.b();
            d2i.p((d2i) t.b, exhVar);
            ((t41) this.c).t((d2i) t.a());
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void g(j3i j3iVar) {
        try {
            t41 t41Var = (t41) this.c;
            u1i t = d2i.t();
            t.c((uyh) this.b);
            t.b();
            d2i.r((d2i) t.b, j3iVar);
            t41Var.t((d2i) t.a());
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void h(x3i x3iVar) {
        if (x3iVar == null) {
            return;
        }
        try {
            u1i t = d2i.t();
            t.c((uyh) this.b);
            t.b();
            d2i.s((d2i) t.b, x3iVar);
            ((t41) this.c).t((d2i) t.a());
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void i(ouh ouhVar, uyh uyhVar) {
        if (ouhVar == null) {
            return;
        }
        try {
            u1i t = d2i.t();
            t.c(uyhVar);
            t.b();
            d2i.n((d2i) t.b, ouhVar);
            ((t41) this.c).t((d2i) t.a());
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void j(ovh ovhVar, uyh uyhVar) {
        try {
            u1i t = d2i.t();
            t.c(uyhVar);
            t.b();
            d2i.o((d2i) t.b, ovhVar);
            ((t41) this.c).t((d2i) t.a());
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ne1 ne1Var;
        eqg eqgVar = (eqg) this.b;
        ne1 ne1Var2 = (ne1) this.c;
        zz6 zz6Var = eqgVar.b;
        ii6 ii6Var = eqg.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            ii6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ii6Var.a, ii6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ne1Var2.y)));
                boolean z3 = !z && ne1Var2.y;
                if (zz6Var != null || (ne1Var = eqgVar.c) == null) {
                }
                boolean z4 = ne1Var.w;
                boolean z5 = ne1Var.s;
                a07 a07Var = new a07();
                if (Build.VERSION.SDK_INT >= 30) {
                    a07Var.b = z3;
                    a07Var.d = z4;
                    a07Var.c = z5;
                }
                zz6.i(new b07(a07Var));
                Log.i(ii6Var.a, ii6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(eqgVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    nrg nrgVar = eqgVar.e;
                    z6i.h(nrgVar);
                    mpg mpgVar = new mpg(nrgVar);
                    zz6.b();
                    zz6.c().f = mpgVar;
                    qii.a(sei.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(ii6Var.a, ii6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ne1Var2.y)));
        if (z) {
        }
        if (zz6Var != null) {
        }
    }

    public rpg(zj0 zj0Var, ArrayList arrayList) {
        this.a = (byte) 3;
        this.b = arrayList;
        this.c = zj0Var;
    }

    public /* synthetic */ rpg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ rpg(String str, List list) {
        this.a = (byte) 9;
        this.b = str;
        this.c = list;
    }

    public rpg(p6g p6gVar) {
        this.a = (byte) 7;
        this.b = p6gVar == null ? null : p6gVar.b;
    }

    public /* synthetic */ rpg(byte b) {
        this.a = b;
    }
}
