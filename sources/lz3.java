// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lz3 extends ibc {
    public final /* synthetic */ mz3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz3(mz3 mz3Var, String str) {
        super(str, (spb) null);
        this.e = mz3Var;
    }

    @Override // ibc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        mz3 mz3Var = this.e;
        qz3 qz3Var = mz3Var.y;
        Pattern pattern = qz3.P1;
        ye7 t1 = ye7.t1(qz3Var.a);
        String url = getURL();
        qz3 qz3Var2 = mz3Var.y;
        t1.I3(url, qz3Var2.m1, 1, null);
        qz3Var2.H0();
        qz3Var2.dismiss();
    }
}
