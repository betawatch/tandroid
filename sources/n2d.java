// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                q2d q2dVar = (q2d) obj;
                if (!q2dVar.y && q2dVar.r && !q2dVar.h.b()) {
                    q2dVar.h.setProgress(0.0f);
                    q2dVar.h.d();
                    break;
                }
                break;
            case 1:
                ((e4d) obj).b(!r2.E);
                break;
            case 2:
                q4d q4dVar = ((u4d) obj).c;
                q4dVar.requestFocus();
                bm.H3(q4dVar);
                break;
            case 3:
                ((rzc) obj).run();
                break;
            default:
                h8d h8dVar = (h8d) obj;
                h8dVar.a.c(!r3.b(), true);
                h8dVar.c.setEnabled(h8dVar.a.b());
                h8dVar.c.animate().alpha(h8dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
