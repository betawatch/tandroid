// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o04 extends cgc {
    public final /* synthetic */ p04 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o04(p04 p04Var, String str) {
        super(str, (jub) null);
        this.e = p04Var;
    }

    @Override // cgc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        p04 p04Var = this.e;
        t04 t04Var = p04Var.y;
        Pattern pattern = t04.L1;
        qh7 s1 = qh7.s1(t04Var.a);
        String url = getURL();
        t04 t04Var2 = p04Var.y;
        s1.I3(url, t04Var2.i1, 1, null);
        t04Var2.B0();
        t04Var2.dismiss();
    }
}
