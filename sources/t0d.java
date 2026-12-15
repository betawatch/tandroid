// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class t0d implements View.OnAttachStateChangeListener {
    public final /* synthetic */ om5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ s0d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ vmc e;
    public final /* synthetic */ as7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public t0d(om5 om5Var, TL_wallet.walletTransaction[] wallettransactionArr, s0d s0dVar, int i, vmc vmcVar, as7[] as7VarArr, String[] strArr, boolean[] zArr) {
        this.a = om5Var;
        this.b = wallettransactionArr;
        this.c = s0dVar;
        this.d = i;
        this.e = vmcVar;
        this.f = as7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        s0d s0dVar = this.c;
        if (s0dVar != null) {
            int i = this.d;
            uv7.f(i).b(s0dVar, uv7.e4);
            uv7.f(i).b(s0dVar, uv7.f4);
        }
        vmc vmcVar = this.e;
        if (vmcVar != null) {
            this.f[0].n(new f0d(vmcVar, this.h, this.n, (byte) 2));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        s0d s0dVar = this.c;
        if (s0dVar != null) {
            int i = this.d;
            uv7.f(i).n(s0dVar, uv7.e4);
            uv7.f(i).n(s0dVar, uv7.f4);
        }
    }
}
