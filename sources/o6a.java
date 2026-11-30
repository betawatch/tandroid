// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class o6a extends rw7 {
    public final /* synthetic */ cfb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ r6a e;

    public o6a(r6a r6aVar, cfb cfbVar, Context context) {
        this.e = r6aVar;
        this.c = cfbVar;
        this.d = context;
    }

    @Override // rw7
    public final void a(wkc wkcVar, Object obj) {
        wkcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // rw7
    public final int b() {
        return this.e.G.size();
    }

    @Override // rw7
    public final Object e(wkc wkcVar, int i) {
        r6a r6aVar = this.e;
        n6a n6aVar = new n6a(this, this.c, this.d, r6aVar.I, new ak9(this, (byte) 5));
        n6aVar.setTag(Integer.valueOf(i));
        n6aVar.setShadowDrawable(r6aVar.s);
        n6aVar.setPadding(0, gl.M(16.0f), 0, 0);
        n6aVar.f(r6aVar.E, (q6a) r6aVar.G.get(i));
        n6aVar.setListBottomPadding(r6aVar.d);
        wkcVar.addView(n6aVar);
        r6aVar.H.add(n6aVar);
        return n6aVar;
    }

    @Override // rw7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
