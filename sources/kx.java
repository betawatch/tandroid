// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kx extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kx(lx lxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = lxVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        lx lxVar = this.b;
        switch (b) {
            case 0:
                o oVar = lxVar.c;
                String url = getURL();
                o86 o86Var = oVar.b;
                bx bxVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, o86Var == null ? null : new vu(oVar, bxVar, o86Var));
                break;
            default:
                lxVar.c.O(getURL(), null, null);
                break;
        }
    }
}
