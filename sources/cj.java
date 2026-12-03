// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cj extends gec {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, byte b) {
        super("@stickers", (psb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // gec, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                hh5 hh5Var = ((fh5) this.f).d;
                i = ((e) hh5Var).currentAccount;
                zg7.s1(i).G3("stickers", hh5Var, 1, null);
                break;
            case 2:
                ((l58) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                zg7.s1(i2).G3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                nab nabVar = (nab) this.f;
                zg7.s1(nabVar.a).G3(getURL(), nabVar.B1, 1, null);
                nabVar.dismiss();
                break;
            default:
                ol.g(getURL());
                b41.b0((l51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, String str, byte b) {
        super(str, (psb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(String str, psb psbVar) {
        super(str, psbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(String str, e eVar) {
        super(str, (psb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
