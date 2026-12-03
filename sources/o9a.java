// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class o9a extends tz7 {
    public final /* synthetic */ hib c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ r9a e;

    public o9a(r9a r9aVar, hib hibVar, Context context) {
        this.e = r9aVar;
        this.c = hibVar;
        this.d = context;
    }

    @Override // tz7
    public final void a(goc gocVar, Object obj) {
        gocVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // tz7
    public final int b() {
        return this.e.G.size();
    }

    @Override // tz7
    public final Object e(goc gocVar, int i) {
        r9a r9aVar = this.e;
        n9a n9aVar = new n9a(this, this.c, this.d, r9aVar.I, new bn9(this, (byte) 5));
        n9aVar.setTag(Integer.valueOf(i));
        n9aVar.setShadowDrawable(r9aVar.s);
        n9aVar.setPadding(0, pl.M(16.0f), 0, 0);
        n9aVar.f(r9aVar.E, (q9a) r9aVar.G.get(i));
        n9aVar.setListBottomPadding(r9aVar.d);
        gocVar.addView(n9aVar);
        r9aVar.H.add(n9aVar);
        return n9aVar;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
