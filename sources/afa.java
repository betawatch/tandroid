// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class afa extends y48 {
    public final /* synthetic */ qob c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ dfa e;

    public afa(dfa dfaVar, qob qobVar, Context context) {
        this.e = dfaVar;
        this.c = qobVar;
        this.d = context;
    }

    @Override // y48
    public final void a(yvc yvcVar, Object obj) {
        yvcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // y48
    public final int b() {
        return this.e.G.size();
    }

    @Override // y48
    public final Object e(yvc yvcVar, int i) {
        dfa dfaVar = this.e;
        zea zeaVar = new zea(this, this.c, this.d, dfaVar.I, new gr9(this, (byte) 6));
        zeaVar.setTag(Integer.valueOf(i));
        zeaVar.setShadowDrawable(dfaVar.s);
        zeaVar.setPadding(0, bm.M(16.0f), 0, 0);
        zeaVar.f(dfaVar.E, (cfa) dfaVar.G.get(i));
        zeaVar.setListBottomPadding(dfaVar.d);
        yvcVar.addView(zeaVar);
        dfaVar.H.add(zeaVar);
        return zeaVar;
    }

    @Override // y48
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
