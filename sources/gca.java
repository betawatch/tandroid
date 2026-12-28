// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class gca extends p38 {
    public final /* synthetic */ qkb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ jca e;

    public gca(jca jcaVar, qkb qkbVar, Context context) {
        this.e = jcaVar;
        this.c = qkbVar;
        this.d = context;
    }

    @Override // p38
    public final void a(dff dffVar, Object obj) {
        dffVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // p38
    public final int b() {
        return this.e.J.size();
    }

    @Override // p38
    public final Object e(dff dffVar, int i) {
        jca jcaVar = this.e;
        fca fcaVar = new fca(this, this.c, this.d, jcaVar.L, new mo9(this, (byte) 6));
        fcaVar.setTag(Integer.valueOf(i));
        fcaVar.setShadowDrawable(jcaVar.s);
        fcaVar.setPadding(0, nm.M(16.0f), 0, 0);
        fcaVar.f(jcaVar.H, (ica) jcaVar.J.get(i));
        fcaVar.setListBottomPadding(jcaVar.d);
        dffVar.addView(fcaVar);
        jcaVar.K.add(fcaVar);
        return fcaVar;
    }

    @Override // p38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
