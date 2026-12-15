// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g14 extends kic {
    public final /* synthetic */ h14 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(h14 h14Var, String str) {
        super(str, (vwb) null);
        this.e = h14Var;
    }

    @Override // kic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        h14 h14Var = this.e;
        l14 l14Var = h14Var.y;
        Pattern pattern = l14.L1;
        lj7 s1 = lj7.s1(l14Var.a);
        String url = getURL();
        l14 l14Var2 = h14Var.y;
        s1.I3(url, l14Var2.i1, 1, null);
        l14Var2.B0();
        l14Var2.dismiss();
    }
}
