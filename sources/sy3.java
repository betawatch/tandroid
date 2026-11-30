// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sy3 extends ecc {
    public final /* synthetic */ ty3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy3(ty3 ty3Var, String str) {
        super(str, (pqb) null);
        this.e = ty3Var;
    }

    @Override // ecc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        ty3 ty3Var = this.e;
        xy3 xy3Var = ty3Var.y;
        Pattern pattern = xy3.P1;
        ef7 s1 = ef7.s1(xy3Var.a);
        String url = getURL();
        xy3 xy3Var2 = ty3Var.y;
        s1.H3(url, xy3Var2.m1, 1, null);
        xy3Var2.H0();
        xy3Var2.dismiss();
    }
}
