// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class aea extends i58 {
    public final /* synthetic */ lmb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ dea e;

    public aea(dea deaVar, lmb lmbVar, Context context) {
        this.e = deaVar;
        this.c = lmbVar;
        this.d = context;
    }

    @Override // i58
    public final void a(ajf ajfVar, Object obj) {
        ajfVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // i58
    public final int b() {
        return this.e.J.size();
    }

    @Override // i58
    public final Object e(ajf ajfVar, int i) {
        dea deaVar = this.e;
        zda zdaVar = new zda(this, this.c, this.d, deaVar.L, new fq9(this, (byte) 6));
        zdaVar.setTag(Integer.valueOf(i));
        zdaVar.setShadowDrawable(deaVar.s);
        zdaVar.setPadding(0, nm.M(16.0f), 0, 0);
        zdaVar.f(deaVar.H, (cea) deaVar.J.get(i));
        zdaVar.setListBottomPadding(deaVar.d);
        ajfVar.addView(zdaVar);
        deaVar.K.add(zdaVar);
        return zdaVar;
    }

    @Override // i58
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
