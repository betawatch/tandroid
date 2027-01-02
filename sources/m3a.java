// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m3a extends iy7 {
    public final /* synthetic */ v9b c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ p3a e;

    public m3a(p3a p3aVar, v9b v9bVar, Context context) {
        this.e = p3aVar;
        this.c = v9bVar;
        this.d = context;
    }

    @Override // iy7
    public final void a(drf drfVar, Object obj) {
        drfVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // iy7
    public final int b() {
        return this.e.J.size();
    }

    @Override // iy7
    public final Object e(drf drfVar, int i) {
        p3a p3aVar = this.e;
        l3a l3aVar = new l3a(this, this.c, this.d, p3aVar.L, new tg9(this, (byte) 6));
        l3aVar.setTag(Integer.valueOf(i));
        l3aVar.setShadowDrawable(p3aVar.s);
        l3aVar.setPadding(0, pm.M(16.0f), 0, 0);
        l3aVar.f(p3aVar.H, (o3a) p3aVar.J.get(i));
        l3aVar.setListBottomPadding(p3aVar.d);
        drfVar.addView(l3aVar);
        p3aVar.K.add(l3aVar);
        return l3aVar;
    }

    @Override // iy7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
