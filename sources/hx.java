// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                vd6 vd6Var = oVar.b;
                yw ywVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, vd6Var == null ? null : new su(oVar, ywVar, vd6Var));
                break;
            default:
                ixVar.c.O(getURL(), null, null);
                break;
        }
    }
}
