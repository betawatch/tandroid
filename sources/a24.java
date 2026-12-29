// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a24 extends z6f {
    public final /* synthetic */ b24 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a24(b24 b24Var, String str) {
        super(str, (oke) null);
        this.e = b24Var;
    }

    @Override // z6f, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        b24 b24Var = this.e;
        f24 f24Var = b24Var.y;
        Pattern pattern = f24.O1;
        mk7 w1 = mk7.w1(f24Var.a);
        String url = getURL();
        f24 f24Var2 = b24Var.y;
        w1.M3(url, f24Var2.l1, 1, null);
        f24Var2.C0();
        f24Var2.dismiss();
    }
}
