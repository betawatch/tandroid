// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gx extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gx(hx hxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = hxVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        hx hxVar = this.b;
        switch (b) {
            case 0:
                o oVar = hxVar.c;
                String url = getURL();
                ic6 ic6Var = oVar.b;
                xw xwVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, ic6Var == null ? null : new ru(oVar, xwVar, ic6Var));
                break;
            default:
                hxVar.c.O(getURL(), null, null);
                break;
        }
    }
}
