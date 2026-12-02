// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j04 extends gec {
    public final /* synthetic */ k04 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j04(k04 k04Var, String str) {
        super(str, (psb) null);
        this.e = k04Var;
    }

    @Override // gec, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        k04 k04Var = this.e;
        o04 o04Var = k04Var.y;
        Pattern pattern = o04.L1;
        zg7 s1 = zg7.s1(o04Var.a);
        String url = getURL();
        o04 o04Var2 = k04Var.y;
        s1.G3(url, o04Var2.i1, 1, null);
        o04Var2.B0();
        o04Var2.dismiss();
    }
}
