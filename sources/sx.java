// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sx extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx(tx txVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = txVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        tx txVar = this.b;
        switch (b) {
            case 0:
                l lVar = txVar.c;
                String url = getURL();
                ld6 ld6Var = lVar.b;
                kx kxVar = lVar.d;
                HashSet hashSet = l.g1;
                lVar.O(url, null, ld6Var == null ? null : new ev(lVar, kxVar, ld6Var));
                break;
            default:
                txVar.c.O(getURL(), null, null);
                break;
        }
    }
}
