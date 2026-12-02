// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
