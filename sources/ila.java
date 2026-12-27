// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ila extends ia8 {
    public final /* synthetic */ gvb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ lla e;

    public ila(lla llaVar, gvb gvbVar, Context context) {
        this.e = llaVar;
        this.c = gvbVar;
        this.d = context;
    }

    @Override // ia8
    public final void a(ane aneVar, Object obj) {
        aneVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // ia8
    public final int b() {
        return this.e.J.size();
    }

    @Override // ia8
    public final Object e(ane aneVar, int i) {
        lla llaVar = this.e;
        hla hlaVar = new hla(this, this.c, this.d, llaVar.L, new sw9(this, (byte) 6));
        hlaVar.setTag(Integer.valueOf(i));
        hlaVar.setShadowDrawable(llaVar.s);
        hlaVar.setPadding(0, an.M(16.0f), 0, 0);
        hlaVar.f(llaVar.H, (kla) llaVar.J.get(i));
        hlaVar.setListBottomPadding(llaVar.d);
        aneVar.addView(hlaVar);
        llaVar.K.add(hlaVar);
        return hlaVar;
    }

    @Override // ia8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
