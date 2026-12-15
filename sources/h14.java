// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h14 extends oic {
    public final /* synthetic */ i14 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(i14 i14Var, String str) {
        super(str, (zwb) null);
        this.e = i14Var;
    }

    @Override // oic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        i14 i14Var = this.e;
        m14 m14Var = i14Var.y;
        Pattern pattern = m14.L1;
        oj7 s1 = oj7.s1(m14Var.a);
        String url = getURL();
        m14 m14Var2 = i14Var.y;
        s1.I3(url, m14Var2.i1, 1, null);
        m14Var2.B0();
        m14Var2.dismiss();
    }
}
