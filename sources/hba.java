// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hba extends h18 {
    public final /* synthetic */ dkb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ kba e;

    public hba(kba kbaVar, dkb dkbVar, Context context) {
        this.e = kbaVar;
        this.c = dkbVar;
        this.d = context;
    }

    @Override // h18
    public final void a(cqc cqcVar, Object obj) {
        cqcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // h18
    public final int b() {
        return this.e.G.size();
    }

    @Override // h18
    public final Object e(cqc cqcVar, int i) {
        kba kbaVar = this.e;
        gba gbaVar = new gba(this, this.c, this.d, kbaVar.I, new ax9(this, (byte) 4));
        gbaVar.setTag(Integer.valueOf(i));
        gbaVar.setShadowDrawable(kbaVar.s);
        gbaVar.setPadding(0, ul.M(16.0f), 0, 0);
        gbaVar.f(kbaVar.E, (jba) kbaVar.G.get(i));
        gbaVar.setListBottomPadding(kbaVar.d);
        cqcVar.addView(gbaVar);
        kbaVar.H.add(gbaVar);
        return gbaVar;
    }

    @Override // h18
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
