// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class uba extends b28 {
    public final /* synthetic */ ukb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ xba e;

    public uba(xba xbaVar, ukb ukbVar, Context context) {
        this.e = xbaVar;
        this.c = ukbVar;
        this.d = context;
    }

    @Override // b28
    public final void a(mqc mqcVar, Object obj) {
        mqcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // b28
    public final int b() {
        return this.e.G.size();
    }

    @Override // b28
    public final Object e(mqc mqcVar, int i) {
        xba xbaVar = this.e;
        tba tbaVar = new tba(this, this.c, this.d, xbaVar.I, new ox9(this, (byte) 4));
        tbaVar.setTag(Integer.valueOf(i));
        tbaVar.setShadowDrawable(xbaVar.s);
        tbaVar.setPadding(0, am.M(16.0f), 0, 0);
        tbaVar.f(xbaVar.E, (wba) xbaVar.G.get(i));
        tbaVar.setListBottomPadding(xbaVar.d);
        mqcVar.addView(tbaVar);
        xbaVar.H.add(tbaVar);
        return tbaVar;
    }

    @Override // b28
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
