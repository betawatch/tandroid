// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                jc6 jc6Var = oVar.b;
                yw ywVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, jc6Var == null ? null : new su(oVar, ywVar, jc6Var));
                break;
            default:
                ixVar.c.O(getURL(), null, null);
                break;
        }
    }
}
