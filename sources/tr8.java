// default package

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr8 implements xa6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz0 b;

    public /* synthetic */ tr8(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override // xa6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                zr8 zr8Var = (zr8) mz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(zr8Var.t2);
                pv0 pv0Var = new pv0(zr8Var, (byte) 10);
                e eVar = zr8Var.k2;
                if (eVar != null) {
                    pv0Var.setParentFragment(eVar);
                }
                new wr8(zr8Var, pv0Var, zr8Var.getContext(), zr8Var.H0, arrayList).show();
                break;
            default:
                nbc nbcVar = (nbc) mz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(nbcVar.b);
                    break;
                }
                break;
        }
    }
}
