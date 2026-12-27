// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ima extends ib8 {
    public final /* synthetic */ ewb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ lma e;

    public ima(lma lmaVar, ewb ewbVar, Context context) {
        this.e = lmaVar;
        this.c = ewbVar;
        this.d = context;
    }

    @Override // ib8
    public final void a(poe poeVar, Object obj) {
        poeVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // ib8
    public final int b() {
        return this.e.J.size();
    }

    @Override // ib8
    public final Object e(poe poeVar, int i) {
        lma lmaVar = this.e;
        hma hmaVar = new hma(this, this.c, this.d, lmaVar.L, new rx9(this, (byte) 6));
        hmaVar.setTag(Integer.valueOf(i));
        hmaVar.setShadowDrawable(lmaVar.s);
        hmaVar.setPadding(0, an.M(16.0f), 0, 0);
        hmaVar.f(lmaVar.H, (kma) lmaVar.J.get(i));
        hmaVar.setListBottomPadding(lmaVar.d);
        poeVar.addView(hmaVar);
        lmaVar.K.add(hmaVar);
        return hmaVar;
    }

    @Override // ib8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
