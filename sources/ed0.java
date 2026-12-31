// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ed0 extends q5a {
    public boolean i2;
    public final /* synthetic */ ld0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed0(ld0 ld0Var, ld0 ld0Var2, Activity activity, int i) {
        super(ld0Var2, activity, false, null, 4, true, null, 16, i);
        this.j2 = ld0Var;
        this.i2 = true;
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        int i;
        pwb pwbVar;
        boolean z;
        int i2;
        boolean z2 = this.V;
        ld0 ld0Var = this.j2;
        if (z2) {
            i2 = ((e) ld0Var).currentAccount;
            pwbVar = cw6.e0(i2).P1;
        } else {
            i = ((e) ld0Var).currentAccount;
            pwbVar = cw6.e0(i).Q1;
        }
        if (pwbVar != null) {
            z = pwbVar.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        ld0Var.v0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // q5a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
