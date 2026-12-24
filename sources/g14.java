// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class g14 extends clc {
    public final /* synthetic */ h14 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(h14 h14Var, String str) {
        super(str, (gzb) null);
        this.e = h14Var;
    }

    @Override // clc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        h14 h14Var = this.e;
        l14 l14Var = h14Var.y;
        Pattern pattern = l14.L1;
        pk7 u1 = pk7.u1(l14Var.a);
        String url = getURL();
        l14 l14Var2 = h14Var.y;
        u1.K3(url, l14Var2.i1, 1, null);
        l14Var2.C0();
        l14Var2.dismiss();
    }
}
