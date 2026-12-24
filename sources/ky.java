// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ky extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ky(ly lyVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = lyVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        ly lyVar = this.b;
        switch (b) {
            case 0:
                o oVar = lyVar.c;
                String url = getURL();
                wj6 wj6Var = oVar.b;
                ay ayVar = oVar.d;
                HashSet hashSet = o.g1;
                oVar.O(url, null, wj6Var == null ? null : new uv(oVar, ayVar, wj6Var));
                break;
            default:
                lyVar.c.O(getURL(), null, null);
                break;
        }
    }
}
