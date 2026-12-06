// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cx extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cx(dx dxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = dxVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        dx dxVar = this.b;
        switch (b) {
            case 0:
                o oVar = dxVar.c;
                String url = getURL();
                eb6 eb6Var = oVar.b;
                tw twVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, eb6Var == null ? null : new nu(oVar, twVar, eb6Var));
                break;
            default:
                dxVar.c.O(getURL(), null, null);
                break;
        }
    }
}
