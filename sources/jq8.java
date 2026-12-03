// default package

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq8 implements la6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz0 b;

    public /* synthetic */ jq8(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override // la6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                pq8 pq8Var = (pq8) lz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(pq8Var.t2);
                ov0 ov0Var = new ov0(pq8Var, (byte) 10);
                e eVar = pq8Var.k2;
                if (eVar != null) {
                    ov0Var.setParentFragment(eVar);
                }
                new mq8(pq8Var, ov0Var, pq8Var.getContext(), pq8Var.H0, arrayList).show();
                break;
            default:
                y9c y9cVar = (y9c) lz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(y9cVar.b);
                    break;
                }
                break;
        }
    }
}
