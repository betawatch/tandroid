// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ox extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox(px pxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = pxVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        px pxVar = this.b;
        switch (b) {
            case 0:
                l lVar = pxVar.c;
                String url = getURL();
                ba6 ba6Var = lVar.b;
                gx gxVar = lVar.d;
                HashSet hashSet = l.g1;
                lVar.O(url, null, ba6Var == null ? null : new fv(lVar, gxVar, ba6Var));
                break;
            default:
                pxVar.c.O(getURL(), null, null);
                break;
        }
    }
}
