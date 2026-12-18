// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qj extends drc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj(Object obj, byte b) {
        super("@stickers", (a5c) null);
        this.e = b;
        this.f = obj;
    }

    @Override // drc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                ro5 ro5Var = ((po5) this.f).d;
                i = ((e) ro5Var).currentAccount;
                ep7.s1(i).I3("stickers", ro5Var, 1, null);
                break;
            case 2:
                ((vf8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                ep7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                lmb lmbVar = (lmb) this.f;
                ep7.s1(lmbVar.a).I3(getURL(), lmbVar.E1, 1, null);
                lmbVar.dismiss();
                break;
            default:
                cm.g(getURL());
                d51.b0((n61) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj(byte b, Object obj, String str) {
        super(str, (a5c) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj(String str, a5c a5cVar) {
        super(str, a5cVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(String str, e eVar) {
        super(str, (a5c) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
