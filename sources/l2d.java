// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o2d o2dVar = (o2d) obj;
                if (!o2dVar.y && o2dVar.r && !o2dVar.h.b()) {
                    o2dVar.h.setProgress(0.0f);
                    o2dVar.h.d();
                    break;
                }
                break;
            case 1:
                ((c4d) obj).b(!r2.E);
                break;
            case 2:
                o4d o4dVar = ((s4d) obj).c;
                o4dVar.requestFocus();
                bm.H3(o4dVar);
                break;
            case 3:
                ((pzc) obj).run();
                break;
            default:
                f8d f8dVar = (f8d) obj;
                f8dVar.a.c(!r3.b(), true);
                f8dVar.c.setEnabled(f8dVar.a.b());
                f8dVar.c.animate().alpha(f8dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
