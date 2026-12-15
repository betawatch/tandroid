// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hx extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hx(ix ixVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = ixVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        ix ixVar = this.b;
        switch (b) {
            case 0:
                o oVar = ixVar.c;
                String url = getURL();
                jd6 jd6Var = oVar.b;
                yw ywVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, jd6Var == null ? null : new su(oVar, ywVar, jd6Var));
                break;
            default:
                ixVar.c.O(getURL(), null, null);
                break;
        }
    }
}
