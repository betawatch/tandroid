// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class crf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ rm5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ brf c;
    public final /* synthetic */ int d;
    public final /* synthetic */ nbf e;
    public final /* synthetic */ kt7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public crf(rm5 rm5Var, TL_wallet.walletTransaction[] wallettransactionArr, brf brfVar, int i, nbf nbfVar, kt7[] kt7VarArr, String[] strArr, boolean[] zArr) {
        this.a = rm5Var;
        this.b = wallettransactionArr;
        this.c = brfVar;
        this.d = i;
        this.e = nbfVar;
        this.f = kt7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        brf brfVar = this.c;
        if (brfVar != null) {
            int i = this.d;
            ex7.f(i).b(brfVar, ex7.i4);
            ex7.f(i).b(brfVar, ex7.j4);
        }
        nbf nbfVar = this.e;
        if (nbfVar != null) {
            this.f[0].m(new def(nbfVar, this.h, this.n, (byte) 14));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        brf brfVar = this.c;
        if (brfVar != null) {
            int i = this.d;
            ex7.f(i).n(brfVar, ex7.i4);
            ex7.f(i).n(brfVar, ex7.j4);
        }
    }
}
