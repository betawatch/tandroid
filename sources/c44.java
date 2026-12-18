// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c44 extends drc {
    public final /* synthetic */ d44 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c44(d44 d44Var, String str) {
        super(str, (a5c) null);
        this.e = d44Var;
    }

    @Override // drc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        d44 d44Var = this.e;
        h44 h44Var = d44Var.y;
        Pattern pattern = h44.O1;
        ep7 s1 = ep7.s1(h44Var.a);
        String url = getURL();
        h44 h44Var2 = d44Var.y;
        s1.I3(url, h44Var2.l1, 1, null);
        h44Var2.B0();
        h44Var2.dismiss();
    }
}
