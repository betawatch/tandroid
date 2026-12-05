// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ep extends uqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ep(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // uqc, tqc
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dp) obj).b.E.setVisibility(0);
                break;
            case 1:
                op opVar = (op) obj;
                opVar.E.setVisibility(0);
                if (opVar.E.getParent() instanceof View) {
                    View view = (View) opVar.E.getParent();
                    WeakHashMap weakHashMap = zoc.a;
                    poc.c(view);
                    break;
                }
                break;
        }
    }

    @Override // tqc
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                op opVar = ((dp) obj).b;
                opVar.E.setAlpha(1.0f);
                opVar.H.d(null);
                opVar.H = null;
                break;
            case 1:
                op opVar2 = (op) obj;
                opVar2.E.setAlpha(1.0f);
                opVar2.H.d(null);
                opVar2.H = null;
                break;
            default:
                op opVar3 = (op) ((aj2) obj).c;
                opVar3.E.setVisibility(8);
                PopupWindow popupWindow = opVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (opVar3.E.getParent() instanceof View) {
                    View view = (View) opVar3.E.getParent();
                    WeakHashMap weakHashMap = zoc.a;
                    poc.c(view);
                }
                opVar3.E.e();
                opVar3.H.d(null);
                opVar3.H = null;
                ViewGroup viewGroup = opVar3.K;
                WeakHashMap weakHashMap2 = zoc.a;
                poc.c(viewGroup);
                break;
        }
    }
}
