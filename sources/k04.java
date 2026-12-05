// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k04 extends vfc {
    public final /* synthetic */ l04 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k04(l04 l04Var, String str) {
        super(str, (cub) null);
        this.e = l04Var;
    }

    @Override // vfc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        l04 l04Var = this.e;
        p04 p04Var = l04Var.y;
        Pattern pattern = p04.L1;
        kh7 s1 = kh7.s1(p04Var.a);
        String url = getURL();
        p04 p04Var2 = l04Var.y;
        s1.I3(url, p04Var2.i1, 1, null);
        p04Var2.B0();
        p04Var2.dismiss();
    }
}
