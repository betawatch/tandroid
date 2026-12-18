// default package

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t09 implements li6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ t09(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // li6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                z09 z09Var = (z09) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(z09Var.w2);
                nw0 nw0Var = new nw0(z09Var, (byte) 10);
                e eVar = z09Var.n2;
                if (eVar != null) {
                    nw0Var.setParentFragment(eVar);
                }
                new w09(z09Var, nw0Var, z09Var.getContext(), z09Var.K0, arrayList).show();
                break;
            case 1:
                v2c v2cVar = (v2c) callback;
                if (!(clickableSpan instanceof URLSpan)) {
                    clickableSpan.onClick(v2cVar.a);
                    break;
                } else {
                    l21.o(v2cVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    break;
                }
            default:
                bnc bncVar = (bnc) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(bncVar.b);
                    break;
                }
                break;
        }
    }
}
