// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jw extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jw(kw kwVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = kwVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        kw kwVar = this.b;
        switch (b) {
            case 0:
                o oVar = kwVar.c;
                String url = getURL();
                u96 u96Var = oVar.b;
                aw awVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, u96Var == null ? null : new ut(oVar, awVar, u96Var));
                break;
            default:
                kwVar.c.O(getURL(), null, null);
                break;
        }
    }
}
