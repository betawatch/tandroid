// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kw extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kw(lw lwVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = lwVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        lw lwVar = this.b;
        switch (b) {
            case 0:
                o oVar = lwVar.c;
                String url = getURL();
                w86 w86Var = oVar.b;
                bw bwVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, w86Var == null ? null : new vt(oVar, bwVar, w86Var));
                break;
            default:
                lwVar.c.O(getURL(), null, null);
                break;
        }
    }
}
