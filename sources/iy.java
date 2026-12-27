// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iy extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iy(jy jyVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = jyVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        jy jyVar = this.b;
        switch (b) {
            case 0:
                o oVar = jyVar.c;
                String url = getURL();
                qj6 qj6Var = oVar.b;
                yx yxVar = oVar.d;
                HashSet hashSet = o.g1;
                oVar.O(url, null, qj6Var == null ? null : new sv(oVar, yxVar, qj6Var));
                break;
            default:
                jyVar.c.O(getURL(), null, null);
                break;
        }
    }
}
