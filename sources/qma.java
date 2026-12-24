// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qma extends mb8 {
    public final /* synthetic */ lwb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ tma e;

    public qma(tma tmaVar, lwb lwbVar, Context context) {
        this.e = tmaVar;
        this.c = lwbVar;
        this.d = context;
    }

    @Override // mb8
    public final void a(j5d j5dVar, Object obj) {
        j5dVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // mb8
    public final int b() {
        return this.e.J.size();
    }

    @Override // mb8
    public final Object e(j5d j5dVar, int i) {
        tma tmaVar = this.e;
        pma pmaVar = new pma(this, this.c, this.d, tmaVar.L, new fz9(this, (byte) 5));
        pmaVar.setTag(Integer.valueOf(i));
        pmaVar.setShadowDrawable(tmaVar.s);
        pmaVar.setPadding(0, cn.M(16.0f), 0, 0);
        pmaVar.f(tmaVar.H, (sma) tmaVar.J.get(i));
        pmaVar.setListBottomPadding(tmaVar.d);
        j5dVar.addView(pmaVar);
        tmaVar.K.add(pmaVar);
        return pmaVar;
    }

    @Override // mb8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
