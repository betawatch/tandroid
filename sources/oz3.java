// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
