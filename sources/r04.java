// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r04 extends kgc {
    public final /* synthetic */ s04 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(s04 s04Var, String str) {
        super(str, (bvb) null);
        this.e = s04Var;
    }

    @Override // kgc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        s04 s04Var = this.e;
        w04 w04Var = s04Var.y;
        Pattern pattern = w04.L1;
        li7 s1 = li7.s1(w04Var.a);
        String url = getURL();
        w04 w04Var2 = s04Var.y;
        s1.I3(url, w04Var2.i1, 1, null);
        w04Var2.B0();
        w04Var2.dismiss();
    }
}
