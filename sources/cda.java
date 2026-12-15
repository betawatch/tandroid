// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class cda extends h38 {
    public final /* synthetic */ qmb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ fda e;

    public cda(fda fdaVar, qmb qmbVar, Context context) {
        this.e = fdaVar;
        this.c = qmbVar;
        this.d = context;
    }

    @Override // h38
    public final void a(psc pscVar, Object obj) {
        pscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // h38
    public final int b() {
        return this.e.G.size();
    }

    @Override // h38
    public final Object e(psc pscVar, int i) {
        fda fdaVar = this.e;
        bda bdaVar = new bda(this, this.c, this.d, fdaVar.I, new ip9(this, (byte) 6));
        bdaVar.setTag(Integer.valueOf(i));
        bdaVar.setShadowDrawable(fdaVar.s);
        bdaVar.setPadding(0, bm.M(16.0f), 0, 0);
        bdaVar.f(fdaVar.E, (eda) fdaVar.G.get(i));
        bdaVar.setListBottomPadding(fdaVar.d);
        pscVar.addView(bdaVar);
        fdaVar.H.add(bdaVar);
        return bdaVar;
    }

    @Override // h38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
