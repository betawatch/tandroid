// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w2d w2dVar = (w2d) obj;
                w2dVar.a.c(!r3.b(), true);
                w2dVar.c.setEnabled(w2dVar.a.b());
                w2dVar.c.animate().alpha(w2dVar.a.b() ? 1.0f : 0.5f).start();
                break;
            default:
                z71 z71Var = (z71) obj;
                switch (z71Var.f) {
                    case 0:
                        ((a81) z71Var.h).r.G.m(null, (o71) z71Var.getTag(), true);
                        break;
                    default:
                        ((f81) z71Var.h).n.G.m(null, (o71) z71Var.getTag(), true);
                        break;
                }
        }
    }
}
