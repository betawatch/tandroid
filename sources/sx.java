// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                pd6 pd6Var = lVar.b;
                kx kxVar = lVar.d;
                HashSet hashSet = l.g1;
                lVar.O(url, null, pd6Var == null ? null : new ev(lVar, kxVar, pd6Var));
                break;
            default:
                txVar.c.O(getURL(), null, null);
                break;
        }
    }
}
