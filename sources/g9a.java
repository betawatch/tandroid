// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g9a implements of4, lle, nda, za5, h3b, rwa, myb, uga, ff7, jn8, cr9, OnSuccessListener, u9, fkg, dhf {
    public final /* synthetic */ byte a;
    public Object b;

    public g9a(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new ceh((byte) 18);
                break;
            case 27:
                this.b = new ArrayDeque(16);
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    @Override // of4
    public final z5e E0(int i, int i2) {
        z5e E0 = ((of4) this.b).E0(i, i2);
        return i2 != 1 ? E0 : new f9a(E0);
    }

    @Override // nda
    public final fv6 F() {
        return null;
    }

    @Override // of4
    public final void F0(aha ahaVar) {
        ((of4) this.b).F0(ahaVar);
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // za5
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        zu7 zu7Var = (zu7) this.b;
        if (!(zu7Var.t != null)) {
            zu7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = zu7Var.getIntrinsicWidth();
        float intrinsicHeight = zu7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((zu7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // nda
    public final boolean J(int i) {
        return i == ((ywa) this.b).r;
    }

    @Override // of4
    public final void S() {
        ((of4) this.b).S();
    }

    @Override // jn8
    public final Object a(qv9 qv9Var) {
        laa laaVar = (laa) this.b;
        laaVar.a = qv9Var;
        return laaVar;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 20:
                sff sffVar = new sff((TaskCompletionSource) obj2);
                pgf pgfVar = (pgf) ((vff) obj).k();
                ak0 ak0Var = (ak0) this.b;
                Parcel e = pgfVar.e();
                int i = agf.a;
                e.writeStrongBinder(sffVar);
                agf.c(e, ak0Var);
                pgfVar.f(e, 1);
                break;
            default:
                hc4 hc4Var = (hc4) this.b;
                myg mygVar = new myg((TaskCompletionSource) obj2, (byte) 0);
                lag lagVar = (lag) ((sbh) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = wsf.a;
                obtain.writeStrongBinder(mygVar);
                obtain.writeInt(1);
                hc4Var.writeToParcel(obtain, 0);
                lagVar.a(obtain, 2);
                break;
        }
    }

    public final void b(tq9 tq9Var) {
        for (int i = 0; i < tq9Var.d; i++) {
            ((HashSet) this.b).add(new vra(((Integer) tq9Var.get(i)).intValue()));
        }
    }

    @Override // h3b
    public final float b0() {
        int h;
        switch (this.a) {
            case 8:
                h = wi0.h(((wib) this.b).f0);
                break;
            default:
                h = wi0.h(((ild) this.b).f0);
                break;
        }
        return w50.d(9.66f, h, 0);
    }

    public final void c(sh8 sh8Var) {
        iv2 iv2Var = (iv2) this.b;
        iv2Var.a = sh8Var;
        Iterator it = ((LinkedList) iv2Var.b).iterator();
        while (it.hasNext()) {
            ((def) it.next()).b();
        }
        ((LinkedList) iv2Var.b).clear();
    }

    @Override // lle
    public final boolean d() {
        return ((iga) this.b).a0.i != null;
    }

    public final void e() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + i());
    }

    public final void f(long j) {
        long i = i();
        if (i != j) {
            if (i != -1) {
                if (i != -2) {
                    return;
                } else {
                    i = -2;
                }
            }
            StringBuilder o = g19.o(j, "expected non-string scope or scope ", " but found ");
            o.append(i);
            throw new IOException(o.toString());
        }
    }

    @Override // h3b
    public final int f0() {
        switch (this.a) {
            case 8:
                return ((wib) this.b).g0;
            default:
                return ((ild) this.b).g0;
        }
    }

    @Override // za5
    public final long g() {
        return ((zu7) this.b).i0;
    }

    @Override // uga
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // dhf
    public final void h(Bitmap bitmap) {
        ((dsh) this.b).e(3, bitmap);
    }

    @Override // uga
    public final int h0() {
        return 0;
    }

    public final long i() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    @Override // u9
    public final void j(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = vsf.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.R;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            vsf.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // nda
    public final void k(int i) {
        ywa ywaVar = (ywa) this.b;
        bxa bxaVar = ywaVar.O;
        ywaVar.s = i;
        if (ywaVar.w != i) {
            ywaVar.d.clear();
        }
        int i2 = ywaVar.N;
        if (ywaVar.b() != 0 || ywaVar.e.e() || ywaVar.M) {
            bxaVar.r2.b(i2);
        } else {
            bxaVar.K1.e(false, true);
        }
        ywaVar.f();
        int i3 = bxa.S2;
        bxaVar.z0(true);
    }

    public final void l(int i, Object obj, vmg vmgVar) {
        y7g y7gVar = (y7g) this.b;
        y7gVar.m(i, 3);
        vmgVar.b((o3g) obj, y7gVar.a);
        y7gVar.m(i, 4);
    }

    @Override // lle
    public final void m(boolean z, float[] fArr) {
        ((iga) this.b).a0.d(z, fArr);
    }

    public final void n(int i, Object obj, vmg vmgVar) {
        o3g o3gVar = (o3g) obj;
        y7g y7gVar = (y7g) this.b;
        y7gVar.o((i << 3) | 2);
        y7gVar.o(o3gVar.b(vmgVar));
        vmgVar.b(o3gVar, y7gVar.a);
    }

    @Override // uga
    public final void o(boolean z, float f) {
        jud judVar = (jud) this.b;
        judVar.q1 = f;
        judVar.x1();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        wpf wpfVar = (wpf) this.b;
        wpfVar.h = (vsa) obj;
        rc1 rc1Var = wpfVar.g;
        if (rc1Var != null) {
            rc1Var.a();
        }
    }

    @Override // h3b
    public final void r(boolean z) {
        switch (this.a) {
            case 8:
                wib wibVar = (wib) this.b;
                bp0 bp0Var = wibVar.c0;
                if (bp0Var != null) {
                    bp0Var.a(z, true);
                }
                ad5 ad5Var = wibVar.s;
                if (ad5Var != null) {
                    ad5Var.invalidate();
                    break;
                }
                break;
            default:
                ild ildVar = (ild) this.b;
                bp0 bp0Var2 = ildVar.c0;
                if (bp0Var2 != null) {
                    bp0Var2.a(z, true);
                }
                ad5 ad5Var2 = ildVar.s;
                if (ad5Var2 != null) {
                    ad5Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // ff7
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        return false;
    }

    @Override // rwa
    public final boolean s0() {
        ((StickersActivity) this.b).m0();
        return true;
    }

    @Override // ff7
    public final void u0(hf7 hf7Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.N;
        if (e9Var == null || !e9Var.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
            while (it.hasNext()) {
                ((uy4) it.next()).a.t();
            }
        }
    }

    @Override // rwa
    public final void z() {
        ((StickersActivity) this.b).m0();
    }

    @Override // fkg
    public final pmg zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            fkg fkgVar = ((fkg[]) this.b)[i];
            if (fkgVar.zzc(cls)) {
                return fkgVar.zzb(cls);
            }
        }
        y5f.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // fkg
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((fkg[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // uga
    public final void x() {
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
    }

    public /* synthetic */ g9a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ g9a(uff uffVar, ak0 ak0Var) {
        this.a = (byte) 20;
        this.b = ak0Var;
    }

    public g9a(y7g y7gVar) {
        this.a = (byte) 24;
        Charset charset = dfg.a;
        this.b = y7gVar;
        y7gVar.a = this;
    }

    public g9a(View view) {
        this.a = (byte) 7;
        if (Build.VERSION.SDK_INT >= 30) {
            f7b f7bVar = new f7b(view, (byte) 17);
            f7bVar.c = view;
            this.b = f7bVar;
            return;
        }
        this.b = new c89(view, (byte) 17);
    }

    public /* synthetic */ g9a(byte b, boolean z) {
        this.a = b;
    }
}
