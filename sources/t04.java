// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t04 extends wgc {
    public final /* synthetic */ u04 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t04(u04 u04Var, String str) {
        super(str, (fvb) null);
        this.e = u04Var;
    }

    @Override // wgc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        u04 u04Var = this.e;
        y04 y04Var = u04Var.y;
        Pattern pattern = y04.L1;
        xi7 s1 = xi7.s1(y04Var.a);
        String url = getURL();
        y04 y04Var2 = u04Var.y;
        s1.I3(url, y04Var2.i1, 1, null);
        y04Var2.B0();
        y04Var2.dismiss();
    }
}
