// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s0d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s0d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v0d v0dVar = (v0d) obj;
                if (!v0dVar.y && v0dVar.r && !v0dVar.h.b()) {
                    v0dVar.h.setProgress(0.0f);
                    v0dVar.h.d();
                    break;
                }
                break;
            case 1:
                ((i2d) obj).b(!r2.E);
                break;
            case 2:
                v2d v2dVar = ((z2d) obj).c;
                v2dVar.requestFocus();
                bm.H3(v2dVar);
                break;
            case 3:
                ((wxc) obj).run();
                break;
            default:
                l6d l6dVar = (l6d) obj;
                l6dVar.a.c(!r3.b(), true);
                l6dVar.c.setEnabled(l6dVar.a.b());
                l6dVar.c.animate().alpha(l6dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
