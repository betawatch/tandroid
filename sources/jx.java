// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jx extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jx(kx kxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = kxVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        kx kxVar = this.b;
        switch (b) {
            case 0:
                o oVar = kxVar.c;
                String url = getURL();
                ni6 ni6Var = oVar.b;
                ax axVar = oVar.d;
                HashSet hashSet = o.g1;
                oVar.O(url, null, ni6Var == null ? null : new uu(oVar, axVar, ni6Var));
                break;
            default:
                kxVar.c.O(getURL(), null, null);
                break;
        }
    }
}
