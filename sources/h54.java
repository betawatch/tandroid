// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h54 extends csc {
    public final /* synthetic */ i54 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h54(i54 i54Var, String str) {
        super(str, (v5c) null);
        this.e = i54Var;
    }

    @Override // csc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        i54 i54Var = this.e;
        m54 m54Var = i54Var.y;
        Pattern pattern = m54.O1;
        cq7 w1 = cq7.w1(m54Var.a);
        String url = getURL();
        m54 m54Var2 = i54Var.y;
        w1.N3(url, m54Var2.l1, 1, null);
        m54Var2.C0();
        m54Var2.dismiss();
    }
}
