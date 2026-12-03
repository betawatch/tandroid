// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v3d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w3d w3dVar = (w3d) obj;
                w3dVar.a.c(!r3.b(), true);
                w3dVar.c.setEnabled(w3dVar.a.b());
                w3dVar.c.animate().alpha(w3dVar.a.b() ? 1.0f : 0.5f).start();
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
