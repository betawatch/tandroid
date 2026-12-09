// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class bca extends m28 {
    public final /* synthetic */ zkb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ eca e;

    public bca(eca ecaVar, zkb zkbVar, Context context) {
        this.e = ecaVar;
        this.c = zkbVar;
        this.d = context;
    }

    @Override // m28
    public final void a(wqc wqcVar, Object obj) {
        wqcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // m28
    public final int b() {
        return this.e.G.size();
    }

    @Override // m28
    public final Object e(wqc wqcVar, int i) {
        eca ecaVar = this.e;
        aca acaVar = new aca(this, this.c, this.d, ecaVar.I, new xx9(this, (byte) 4));
        acaVar.setTag(Integer.valueOf(i));
        acaVar.setShadowDrawable(ecaVar.s);
        acaVar.setPadding(0, bm.M(16.0f), 0, 0);
        acaVar.f(ecaVar.E, (dca) ecaVar.G.get(i));
        acaVar.setListBottomPadding(ecaVar.d);
        wqcVar.addView(acaVar);
        ecaVar.H.add(acaVar);
        return acaVar;
    }

    @Override // m28
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
