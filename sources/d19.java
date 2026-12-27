// default package

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d19 implements mj6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ d19(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // mj6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                j19 j19Var = (j19) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(j19Var.w2);
                hx0 hx0Var = new hx0(j19Var, (byte) 10);
                e eVar = j19Var.n2;
                if (eVar != null) {
                    hx0Var.setParentFragment(eVar);
                }
                new g19(j19Var, hx0Var, j19Var.getContext(), j19Var.K0, arrayList).show();
                break;
            case 1:
                smd smdVar = (smd) callback;
                if (!(clickableSpan instanceof URLSpan)) {
                    clickableSpan.onClick(smdVar.a);
                    break;
                } else {
                    f31.o(smdVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    break;
                }
            default:
                z6e z6eVar = (z6e) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(z6eVar.b);
                    break;
                }
                break;
        }
    }
}
