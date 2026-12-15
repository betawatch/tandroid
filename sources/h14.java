// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h14 extends mic {
    public final /* synthetic */ i14 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(i14 i14Var, String str) {
        super(str, (xwb) null);
        this.e = i14Var;
    }

    @Override // mic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        i14 i14Var = this.e;
        m14 m14Var = i14Var.y;
        Pattern pattern = m14.L1;
        mj7 s1 = mj7.s1(m14Var.a);
        String url = getURL();
        m14 m14Var2 = i14Var.y;
        s1.I3(url, m14Var2.i1, 1, null);
        m14Var2.B0();
        m14Var2.dismiss();
    }
}
