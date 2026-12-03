// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                m81 m81Var = (m81) obj;
                switch (m81Var.f) {
                    case 0:
                        ((n81) m81Var.h).r.G.h(null, (b81) m81Var.getTag(), true);
                        break;
                    default:
                        ((s81) m81Var.h).n.G.h(null, (b81) m81Var.getTag(), true);
                        break;
                }
        }
    }
}
