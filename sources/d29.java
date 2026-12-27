// default package

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d29 implements oj6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ d29(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // oj6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                j29 j29Var = (j29) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(j29Var.w2);
                hx0 hx0Var = new hx0(j29Var, (byte) 10);
                e eVar = j29Var.n2;
                if (eVar != null) {
                    hx0Var.setParentFragment(eVar);
                }
                new g29(j29Var, hx0Var, j29Var.getContext(), j29Var.K0, arrayList).show();
                break;
            case 1:
                bod bodVar = (bod) callback;
                if (!(clickableSpan instanceof URLSpan)) {
                    clickableSpan.onClick(bodVar.a);
                    break;
                } else {
                    g31.o(bodVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    break;
                }
            default:
                l8e l8eVar = (l8e) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(l8eVar.b);
                    break;
                }
                break;
        }
    }
}
