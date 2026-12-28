// default package

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt8 implements jd6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ tt8(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // jd6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                xt8 xt8Var = (xt8) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(xt8Var.w2);
                hw0 hw0Var = new hw0(xt8Var, (byte) 10);
                e eVar = xt8Var.n2;
                if (eVar != null) {
                    hw0Var.setParentFragment(eVar);
                }
                new wq1(xt8Var, hw0Var, xt8Var.getContext(), xt8Var.K0, arrayList, (byte) 2).show();
                break;
            case 1:
                nfe nfeVar = (nfe) callback;
                if (!(clickableSpan instanceof URLSpan)) {
                    clickableSpan.onClick(nfeVar.a);
                    break;
                } else {
                    e21.o(nfeVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    break;
                }
            default:
                ize izeVar = (ize) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(izeVar.b);
                    break;
                }
                break;
        }
    }
}
