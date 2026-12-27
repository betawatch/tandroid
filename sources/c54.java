// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c54 extends dbe {
    public final /* synthetic */ d54 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c54(d54 d54Var, String str) {
        super(str, (xod) null);
        this.e = d54Var;
    }

    @Override // dbe, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        d54 d54Var = this.e;
        h54 h54Var = d54Var.y;
        Pattern pattern = h54.O1;
        wp7 w1 = wp7.w1(h54Var.a);
        String url = getURL();
        h54 h54Var2 = d54Var.y;
        w1.O3(url, h54Var2.l1, 1, null);
        h54Var2.C0();
        h54Var2.dismiss();
    }
}
