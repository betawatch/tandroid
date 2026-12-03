// default package

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq8 implements na6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz0 b;

    public /* synthetic */ kq8(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override // na6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                qq8 qq8Var = (qq8) mz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(qq8Var.t2);
                pv0 pv0Var = new pv0(qq8Var, (byte) 10);
                e eVar = qq8Var.k2;
                if (eVar != null) {
                    pv0Var.setParentFragment(eVar);
                }
                new nq8(qq8Var, pv0Var, qq8Var.getContext(), qq8Var.H0, arrayList).show();
                break;
            default:
                z9c z9cVar = (z9c) mz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(z9cVar.b);
                    break;
                }
                break;
        }
    }
}
