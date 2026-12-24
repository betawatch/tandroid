// default package

import android.app.Activity;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class umc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ umc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wmc) obj).dismiss();
                break;
            case 1:
                s11.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 2:
                ((q3d) obj).dismiss();
                break;
            case 3:
                y5d y5dVar = (y5d) obj;
                if (!y5dVar.y && y5dVar.r && !y5dVar.h.b()) {
                    y5dVar.h.setProgress(0.0f);
                    y5dVar.h.d();
                    break;
                }
                break;
            case 4:
                ((m7d) obj).b(!r2.E);
                break;
            case 5:
                z7d z7dVar = ((d8d) obj).c;
                z7dVar.requestFocus();
                bm.I3(z7dVar);
                break;
            case 6:
                ((a3d) obj).run();
                break;
            default:
                qbd qbdVar = (qbd) obj;
                qbdVar.a.c(!r3.b(), true);
                qbdVar.c.setEnabled(qbdVar.a.b());
                qbdVar.c.animate().alpha(qbdVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
