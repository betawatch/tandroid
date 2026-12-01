// default package

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up8 implements s96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy0 b;

    public /* synthetic */ up8(zy0 zy0Var, byte b) {
        this.a = b;
        this.b = zy0Var;
    }

    @Override // s96
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        zy0 zy0Var = this.b;
        switch (b) {
            case 0:
                aq8 aq8Var = (aq8) zy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(aq8Var.t2);
                cv0 cv0Var = new cv0(aq8Var, (byte) 10);
                e eVar = aq8Var.k2;
                if (eVar != null) {
                    cv0Var.setParentFragment(eVar);
                }
                new xp8(aq8Var, cv0Var, aq8Var.getContext(), aq8Var.H0, arrayList).show();
                break;
            default:
                e9c e9cVar = (e9c) zy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(e9cVar.b);
                    break;
                }
                break;
        }
    }
}
