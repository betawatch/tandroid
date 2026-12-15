// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e14 extends dic {
    public final /* synthetic */ f14 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e14(f14 f14Var, String str) {
        super(str, (owb) null);
        this.e = f14Var;
    }

    @Override // dic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        f14 f14Var = this.e;
        j14 j14Var = f14Var.y;
        Pattern pattern = j14.L1;
        ij7 s1 = ij7.s1(j14Var.a);
        String url = getURL();
        j14 j14Var2 = f14Var.y;
        s1.I3(url, j14Var2.i1, 1, null);
        j14Var2.B0();
        j14Var2.dismiss();
    }
}
