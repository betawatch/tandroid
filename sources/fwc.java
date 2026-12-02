// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class fwc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ wj5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ ewc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ jic e;
    public final /* synthetic */ mp7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public fwc(wj5 wj5Var, TL_wallet.walletTransaction[] wallettransactionArr, ewc ewcVar, int i, jic jicVar, mp7[] mp7VarArr, String[] strArr, boolean[] zArr) {
        this.a = wj5Var;
        this.b = wallettransactionArr;
        this.c = ewcVar;
        this.d = i;
        this.e = jicVar;
        this.f = mp7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        ewc ewcVar = this.c;
        if (ewcVar != null) {
            int i = this.d;
            es7.f(i).b(ewcVar, es7.c4);
            es7.f(i).b(ewcVar, es7.d4);
        }
        jic jicVar = this.e;
        if (jicVar != null) {
            this.f[0].n(new uyb((Object) jicVar, (Object) this.h, (Object) this.n, (byte) 27));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ewc ewcVar = this.c;
        if (ewcVar != null) {
            int i = this.d;
            es7.f(i).n(ewcVar, es7.c4);
            es7.f(i).n(ewcVar, es7.d4);
        }
    }
}
