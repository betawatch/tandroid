// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t2d t2dVar = (t2d) obj;
                if (!t2dVar.y && t2dVar.r && !t2dVar.h.b()) {
                    t2dVar.h.setProgress(0.0f);
                    t2dVar.h.d();
                    break;
                }
                break;
            case 1:
                ((g4d) obj).b(!r2.E);
                break;
            case 2:
                s4d s4dVar = ((w4d) obj).c;
                s4dVar.requestFocus();
                bm.H3(s4dVar);
                break;
            case 3:
                ((tzc) obj).run();
                break;
            default:
                j8d j8dVar = (j8d) obj;
                j8dVar.a.c(!r3.b(), true);
                j8dVar.c.setEnabled(j8dVar.a.b());
                j8dVar.c.animate().alpha(j8dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
