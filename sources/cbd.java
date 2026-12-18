// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cbd implements View.OnAttachStateChangeListener {
    public final /* synthetic */ gr5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ bbd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ rvc e;
    public final /* synthetic */ dy7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public cbd(gr5 gr5Var, TL_wallet.walletTransaction[] wallettransactionArr, bbd bbdVar, int i, rvc rvcVar, dy7[] dy7VarArr, String[] strArr, boolean[] zArr) {
        this.a = gr5Var;
        this.b = wallettransactionArr;
        this.c = bbdVar;
        this.d = i;
        this.e = rvcVar;
        this.f = dy7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        bbd bbdVar = this.c;
        if (bbdVar != null) {
            int i = this.d;
            v18.f(i).b(bbdVar, v18.e4);
            v18.f(i).b(bbdVar, v18.f4);
        }
        rvc rvcVar = this.e;
        if (rvcVar != null) {
            this.f[0].m(new i4d(rvcVar, this.h, this.n, (byte) 7));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        bbd bbdVar = this.c;
        if (bbdVar != null) {
            int i = this.d;
            v18.f(i).n(bbdVar, v18.e4);
            v18.f(i).n(bbdVar, v18.f4);
        }
    }
}
