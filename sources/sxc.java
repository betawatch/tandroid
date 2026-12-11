// default package

import android.app.Activity;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sxc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sxc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v11.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 1:
                ((eyc) obj).dismiss();
                break;
            case 2:
                m0d m0dVar = (m0d) obj;
                if (!m0dVar.y && m0dVar.r && !m0dVar.h.b()) {
                    m0dVar.h.setProgress(0.0f);
                    m0dVar.h.d();
                    break;
                }
                break;
            case 3:
                ((y1d) obj).b(!r2.E);
                break;
            case 4:
                k2d k2dVar = ((o2d) obj).c;
                k2dVar.requestFocus();
                am.H3(k2dVar);
                break;
            case 5:
                ((nxc) obj).run();
                break;
            default:
                b6d b6dVar = (b6d) obj;
                b6dVar.a.c(!r3.b(), true);
                b6dVar.c.setEnabled(b6dVar.a.b());
                b6dVar.c.animate().alpha(b6dVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
