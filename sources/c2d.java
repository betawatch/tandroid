// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f2d f2dVar = (f2d) obj;
                if (!f2dVar.y && f2dVar.r && !f2dVar.h.b()) {
                    f2dVar.h.setProgress(0.0f);
                    f2dVar.h.d();
                    break;
                }
                break;
            case 1:
                ((s3d) obj).b(!r2.E);
                break;
            case 2:
                e4d e4dVar = ((i4d) obj).c;
                e4dVar.requestFocus();
                bm.H3(e4dVar);
                break;
            case 3:
                ((gzc) obj).run();
                break;
            default:
                v7d v7dVar = (v7d) obj;
                v7dVar.a.c(!r3.b(), true);
                v7dVar.c.setEnabled(v7dVar.a.b());
                v7dVar.c.animate().alpha(v7dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
