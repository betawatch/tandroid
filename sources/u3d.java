// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u3d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v3d v3dVar = (v3d) obj;
                v3dVar.a.c(!r3.b(), true);
                v3dVar.c.setEnabled(v3dVar.a.b());
                v3dVar.c.animate().alpha(v3dVar.a.b() ? 1.0f : 0.5f).start();
                break;
            default:
                l81 l81Var = (l81) obj;
                switch (l81Var.f) {
                    case 0:
                        ((m81) l81Var.h).r.G.h(null, (a81) l81Var.getTag(), true);
                        break;
                    default:
                        ((r81) l81Var.h).n.G.h(null, (a81) l81Var.getTag(), true);
                        break;
                }
        }
    }
}
