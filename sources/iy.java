// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                oj6 oj6Var = oVar.b;
                yx yxVar = oVar.d;
                HashSet hashSet = o.g1;
                oVar.O(url, null, oj6Var == null ? null : new sv(oVar, yxVar, oj6Var));
                break;
            default:
                jyVar.c.O(getURL(), null, null);
                break;
        }
    }
}
