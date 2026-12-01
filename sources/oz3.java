// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class oz3 extends ldc {
    public final /* synthetic */ pz3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz3(pz3 pz3Var, String str) {
        super(str, (wrb) null);
        this.e = pz3Var;
    }

    @Override // ldc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        pz3 pz3Var = this.e;
        tz3 tz3Var = pz3Var.y;
        Pattern pattern = tz3.L1;
        fg7 s1 = fg7.s1(tz3Var.a);
        String url = getURL();
        tz3 tz3Var2 = pz3Var.y;
        s1.H3(url, tz3Var2.i1, 1, null);
        tz3Var2.B0();
        tz3Var2.dismiss();
    }
}
