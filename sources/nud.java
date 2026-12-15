// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nud extends gmd {
    public final /* synthetic */ uud c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nud(uud uudVar) {
        super((byte) 1);
        this.c = uudVar;
    }

    @Override // gmd
    public final void T(vs vsVar, String str, String str2, boolean z) {
        uud uudVar = this.c;
        uudVar.u = vsVar;
        uudVar.v = str;
        apf apfVar = new apf(new Status(0, null, null, null), vsVar, str, str2, z);
        synchronized (uudVar.s) {
            TaskCompletionSource taskCompletionSource = uudVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(apfVar);
            }
            uudVar.p = null;
        }
    }

    @Override // gmd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // gmd
    public final void W(int i) {
        uud uudVar = this.c;
        uud.g(uudVar, i);
        if (uudVar.E != null) {
            uud.k(uudVar).post(new xtd(this, i, (byte) 2));
        }
    }

    @Override // gmd
    public final void X(int i) {
        uud.g(this.c, i);
    }

    @Override // gmd
    public final void Y(vkd vkdVar) {
        uud.k(this.c).post(new ww4((Object) this, (Object) vkdVar, (byte) 20));
    }

    @Override // gmd
    public final void Z(int i) {
        uud.g(this.c, i);
    }

    @Override // gmd
    public final void b0(int i) {
        uud.k(this.c).post(new xtd(this, i, (byte) 1));
    }

    @Override // gmd
    public final void c0(hld hldVar) {
        uud.k(this.c).post(new n1e(this, hldVar, (byte) 17));
    }

    @Override // gmd
    public final void d0(int i) {
        uud.k(this.c).post(new xtd(this, i, (byte) 0));
    }

    @Override // gmd
    public final void e0(long j) {
        uud.f(this.c, j, 0);
    }

    @Override // gmd
    public final void f0(int i, long j) {
        uud.f(this.c, j, i);
    }

    @Override // gmd
    public final void h0(int i) {
        uud.k(this.c).post(new xtd(this, i, (byte) 3));
    }

    @Override // gmd
    public final void i0(String str, String str2) {
        uud.H.b("Receive (type=text, ns=%s) %s", str, str2);
        uud.k(this.c).post(new b02(this, str, str2, false, (byte) 5));
    }
}
