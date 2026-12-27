// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d54 extends pce {
    public final /* synthetic */ e54 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d54(e54 e54Var, String str) {
        super(str, (gqd) null);
        this.e = e54Var;
    }

    @Override // pce, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        e54 e54Var = this.e;
        i54 i54Var = e54Var.y;
        Pattern pattern = i54.O1;
        kq7 w1 = kq7.w1(i54Var.a);
        String url = getURL();
        i54 i54Var2 = e54Var.y;
        w1.O3(url, i54Var2.l1, 1, null);
        i54Var2.C0();
        i54Var2.dismiss();
    }
}
