// default package

import android.app.Activity;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class avc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ avc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pd4) obj).dismiss();
                break;
            case 1:
                l21.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 2:
                ((tad) obj).dismiss();
                break;
            case 3:
                add addVar = (add) obj;
                if (!addVar.y && addVar.r && !addVar.h.b()) {
                    addVar.h.setProgress(0.0f);
                    addVar.h.d();
                    break;
                }
                break;
            case 4:
                ((ped) obj).b(!r2.H);
                break;
            case 5:
                afd afdVar = ((efd) obj).c;
                afdVar.requestFocus();
                cm.H3(afdVar);
                break;
            case 6:
                ((dad) obj).run();
                break;
            default:
                qid qidVar = (qid) obj;
                qidVar.a.c(!r3.b(), true);
                qidVar.c.setEnabled(qidVar.a.b());
                qidVar.c.animate().alpha(qidVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
