// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class kvc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ bj5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ jvc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ohc e;
    public final /* synthetic */ wo7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public kvc(bj5 bj5Var, TL_wallet.walletTransaction[] wallettransactionArr, jvc jvcVar, int i, ohc ohcVar, wo7[] wo7VarArr, String[] strArr, boolean[] zArr) {
        this.a = bj5Var;
        this.b = wallettransactionArr;
        this.c = jvcVar;
        this.d = i;
        this.e = ohcVar;
        this.f = wo7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        jvc jvcVar = this.c;
        if (jvcVar != null) {
            int i = this.d;
            or7.f(i).b(jvcVar, or7.c4);
            or7.f(i).b(jvcVar, or7.d4);
        }
        ohc ohcVar = this.e;
        if (ohcVar != null) {
            this.f[0].n(new byb((Object) ohcVar, (Object) this.h, (Object) this.n, (byte) 27));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        jvc jvcVar = this.c;
        if (jvcVar != null) {
            int i = this.d;
            or7.f(i).n(jvcVar, or7.c4);
            or7.f(i).n(jvcVar, or7.d4);
        }
    }
}
