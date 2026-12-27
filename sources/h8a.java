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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h8a implements nf4, wje, oca, ya5, i2b, rva, gxb, vfa, re7, jm8, dq9, OnSuccessListener, u9, qig, off {
    public final /* synthetic */ byte a;
    public Object b;

    public h8a(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new nch((byte) 18);
                break;
            case 27:
                this.b = new ArrayDeque(16);
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    @Override // nf4
    public final m4e D0(int i, int i2) {
        m4e D0 = ((nf4) this.b).D0(i, i2);
        return i2 != 1 ? D0 : new g8a(D0);
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
        ((nf4) this.b).E0(bgaVar);
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // ya5
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        lu7 lu7Var = (lu7) this.b;
        if (!(lu7Var.t != null)) {
            lu7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = lu7Var.getIntrinsicWidth();
        float intrinsicHeight = lu7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((lu7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // oca
    public final boolean J(int i) {
        return i == ((yva) this.b).r;
    }

    @Override // nf4
    public final void S() {
        ((nf4) this.b).S();
    }

    public final void a(up9 up9Var) {
        for (int i = 0; i < up9Var.d; i++) {
            ((HashSet) this.b).add(new wqa(((Integer) up9Var.get(i)).intValue()));
        }
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 20:
                def defVar = new def((TaskCompletionSource) obj2);
                aff affVar = (aff) ((gef) obj).k();
                ak0 ak0Var = (ak0) this.b;
                Parcel e = affVar.e();
                int i = lef.a;
                e.writeStrongBinder(defVar);
                lef.c(e, ak0Var);
                affVar.f(e, 1);
                break;
            default:
                gc4 gc4Var = (gc4) this.b;
                xwg xwgVar = new xwg((TaskCompletionSource) obj2, (byte) 0);
                x8g x8gVar = (x8g) ((dah) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = hrf.a;
                obtain.writeStrongBinder(xwgVar);
                obtain.writeInt(1);
                gc4Var.writeToParcel(obtain, 0);
                x8gVar.a(obtain, 2);
                break;
        }
    }

    public final void b(sg8 sg8Var) {
        hv2 hv2Var = (hv2) this.b;
        hv2Var.a = sg8Var;
        Iterator it = ((LinkedList) hv2Var.b).iterator();
        while (it.hasNext()) {
            ((ocf) it.next()).b();
        }
        ((LinkedList) hv2Var.b).clear();
    }

    @Override // i2b
    public final float b0() {
        int h;
        switch (this.a) {
            case 8:
                h = wi0.h(((xhb) this.b).f0);
                break;
            default:
                h = wi0.h(((zjd) this.b).f0);
                break;
        }
        return w50.d(9.66f, h, 0);
    }

    public final void c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + i());
    }

    @Override // wje
    public final boolean d() {
        return ((jfa) this.b).a0.i != null;
    }

    @Override // jm8
    public final Object e(ru9 ru9Var) {
        m9a m9aVar = (m9a) this.b;
        m9aVar.a = ru9Var;
        return m9aVar;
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
            StringBuilder o = g09.o(j, "expected non-string scope or scope ", " but found ");
            o.append(i);
            throw new IOException(o.toString());
        }
    }

    @Override // i2b
    public final int f0() {
        switch (this.a) {
            case 8:
                return ((xhb) this.b).g0;
            default:
                return ((zjd) this.b).g0;
        }
    }

    @Override // ya5
    public final long g() {
        return ((lu7) this.b).i0;
    }

    @Override // vfa
    public final int g0() {
        return 0;
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // off
    public final void h(Bitmap bitmap) {
        ((oqh) this.b).e(3, bitmap);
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
        int i = grf.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.R;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            grf.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // oca
    public final void k(int i) {
        yva yvaVar = (yva) this.b;
        bwa bwaVar = yvaVar.O;
        yvaVar.s = i;
        if (yvaVar.w != i) {
            yvaVar.d.clear();
        }
        int i2 = yvaVar.N;
        if (yvaVar.b() != 0 || yvaVar.e.e() || yvaVar.M) {
            bwaVar.r2.b(i2);
        } else {
            bwaVar.K1.e(false, true);
        }
        yvaVar.f();
        int i3 = bwa.S2;
        bwaVar.z0(true);
    }

    public final void l(int i, Object obj, glg glgVar) {
        k6g k6gVar = (k6g) this.b;
        k6gVar.m(i, 3);
        glgVar.b((z1g) obj, k6gVar.a);
        k6gVar.m(i, 4);
    }

    @Override // wje
    public final void m(boolean z, float[] fArr) {
        ((jfa) this.b).a0.d(z, fArr);
    }

    public final void n(int i, Object obj, glg glgVar) {
        z1g z1gVar = (z1g) obj;
        k6g k6gVar = (k6g) this.b;
        k6gVar.o((i << 3) | 2);
        k6gVar.o(z1gVar.b(glgVar));
        glgVar.b(z1gVar, k6gVar.a);
    }

    @Override // vfa
    public final void o(boolean z, float f) {
        atd atdVar = (atd) this.b;
        atdVar.q1 = f;
        atdVar.x1();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        hof hofVar = (hof) this.b;
        hofVar.h = (wra) obj;
        qc1 qc1Var = hofVar.g;
        if (qc1Var != null) {
            qc1Var.a();
        }
    }

    @Override // i2b
    public final void r(boolean z) {
        switch (this.a) {
            case 8:
                xhb xhbVar = (xhb) this.b;
                bp0 bp0Var = xhbVar.c0;
                if (bp0Var != null) {
                    bp0Var.a(z, true);
                }
                zc5 zc5Var = xhbVar.s;
                if (zc5Var != null) {
                    zc5Var.invalidate();
                    break;
                }
                break;
            default:
                zjd zjdVar = (zjd) this.b;
                bp0 bp0Var2 = zjdVar.c0;
                if (bp0Var2 != null) {
                    bp0Var2.a(z, true);
                }
                zc5 zc5Var2 = zjdVar.s;
                if (zc5Var2 != null) {
                    zc5Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // rva
    public final boolean r0() {
        ((StickersActivity) this.b).m0();
        return true;
    }

    @Override // re7
    public final boolean s(te7 te7Var, MenuItem menuItem) {
        return false;
    }

    @Override // re7
    public final void u0(te7 te7Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.N;
        if (e9Var == null || !e9Var.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
            while (it.hasNext()) {
                ((ty4) it.next()).a.t();
            }
        }
    }

    @Override // rva
    public final void z() {
        ((StickersActivity) this.b).m0();
    }

    @Override // qig
    public final alg zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            qig qigVar = ((qig[]) this.b)[i];
            if (qigVar.zzc(cls)) {
                return qigVar.zzb(cls);
            }
        }
        j4f.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // qig
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((qig[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // vfa
    public final void x() {
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }

    public /* synthetic */ h8a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ h8a(fef fefVar, ak0 ak0Var) {
        this.a = (byte) 20;
        this.b = ak0Var;
    }

    public h8a(k6g k6gVar) {
        this.a = (byte) 24;
        Charset charset = odg.a;
        this.b = k6gVar;
        k6gVar.a = this;
    }

    public h8a(View view) {
        this.a = (byte) 7;
        if (Build.VERSION.SDK_INT >= 30) {
            g6b g6bVar = new g6b(view, (byte) 17);
            g6bVar.c = view;
            this.b = g6bVar;
            return;
        }
        this.b = new d79(view, (byte) 17);
    }

    public /* synthetic */ h8a(byte b, boolean z) {
        this.a = b;
    }
}
