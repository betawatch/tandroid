// default package

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo8 implements u86 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy0 b;

    public /* synthetic */ qo8(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override // u86
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                wo8 wo8Var = (wo8) oy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(wo8Var.x2);
                qu0 qu0Var = new qu0(wo8Var, (byte) 10);
                e eVar = wo8Var.o2;
                if (eVar != null) {
                    qu0Var.setParentFragment(eVar);
                }
                new to8(wo8Var, qu0Var, wo8Var.getContext(), wo8Var.J0, arrayList).show();
                break;
            default:
                z7c z7cVar = (z7c) oy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(z7cVar.b);
                    break;
                }
                break;
        }
    }
}
