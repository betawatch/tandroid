// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class bda extends g38 {
    public final /* synthetic */ nmb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ eda e;

    public bda(eda edaVar, nmb nmbVar, Context context) {
        this.e = edaVar;
        this.c = nmbVar;
        this.d = context;
    }

    @Override // g38
    public final void a(nsc nscVar, Object obj) {
        nscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // g38
    public final int b() {
        return this.e.G.size();
    }

    @Override // g38
    public final Object e(nsc nscVar, int i) {
        eda edaVar = this.e;
        ada adaVar = new ada(this, this.c, this.d, edaVar.I, new hp9(this, (byte) 6));
        adaVar.setTag(Integer.valueOf(i));
        adaVar.setShadowDrawable(edaVar.s);
        adaVar.setPadding(0, bm.M(16.0f), 0, 0);
        adaVar.f(edaVar.E, (dda) edaVar.G.get(i));
        adaVar.setListBottomPadding(edaVar.d);
        nscVar.addView(adaVar);
        edaVar.H.add(adaVar);
        return adaVar;
    }

    @Override // g38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
