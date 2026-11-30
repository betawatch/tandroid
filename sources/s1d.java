// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s1d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s1d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t1d t1dVar = (t1d) obj;
                t1dVar.a.c(!r3.b(), true);
                t1dVar.c.setEnabled(t1dVar.a.b());
                t1dVar.c.animate().alpha(t1dVar.a.b() ? 1.0f : 0.5f).start();
                break;
            default:
                o71 o71Var = (o71) obj;
                switch (o71Var.f) {
                    case 0:
                        ((p71) o71Var.h).r.G.g(null, (d71) o71Var.getTag(), true);
                        break;
                    default:
                        ((u71) o71Var.h).n.G.g(null, (d71) o71Var.getTag(), true);
                        break;
                }
        }
    }
}
