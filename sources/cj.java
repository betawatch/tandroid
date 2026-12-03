// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cj extends fec {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, byte b) {
        super("@stickers", (osb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // fec, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                gh5 gh5Var = ((eh5) this.f).d;
                i = ((e) gh5Var).currentAccount;
                yg7.s1(i).G3("stickers", gh5Var, 1, null);
                break;
            case 2:
                ((k58) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                yg7.s1(i2).G3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                mab mabVar = (mab) this.f;
                yg7.s1(mabVar.a).G3(getURL(), mabVar.B1, 1, null);
                mabVar.dismiss();
                break;
            default:
                ol.g(getURL());
                b41.b0((l51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, String str, byte b) {
        super(str, (osb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(String str, osb osbVar) {
        super(str, osbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(String str, e eVar) {
        super(str, (osb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
