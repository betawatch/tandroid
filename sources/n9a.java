// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class n9a extends sz7 {
    public final /* synthetic */ gib c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ q9a e;

    public n9a(q9a q9aVar, gib gibVar, Context context) {
        this.e = q9aVar;
        this.c = gibVar;
        this.d = context;
    }

    @Override // sz7
    public final void a(foc focVar, Object obj) {
        focVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // sz7
    public final int b() {
        return this.e.G.size();
    }

    @Override // sz7
    public final Object e(foc focVar, int i) {
        q9a q9aVar = this.e;
        m9a m9aVar = new m9a(this, this.c, this.d, q9aVar.I, new an9(this, (byte) 5));
        m9aVar.setTag(Integer.valueOf(i));
        m9aVar.setShadowDrawable(q9aVar.s);
        m9aVar.setPadding(0, ol.M(16.0f), 0, 0);
        m9aVar.f(q9aVar.E, (p9a) q9aVar.G.get(i));
        m9aVar.setListBottomPadding(q9aVar.d);
        focVar.addView(m9aVar);
        q9aVar.H.add(m9aVar);
        return m9aVar;
    }

    @Override // sz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
