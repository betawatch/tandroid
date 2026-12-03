// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dj extends gec {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(Object obj, byte b) {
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
                ih5 ih5Var = ((gh5) this.f).d;
                i = ((e) ih5Var).currentAccount;
                ah7.s1(i).I3("stickers", ih5Var, 1, null);
                break;
            case 2:
                ((l58) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                ah7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                nab nabVar = (nab) this.f;
                ah7.s1(nabVar.a).I3(getURL(), nabVar.B1, 1, null);
                nabVar.dismiss();
                break;
            default:
                pl.g(getURL());
                c41.b0((m51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(Object obj, String str, byte b) {
        super(str, (psb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(String str, psb psbVar) {
        super(str, psbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(String str, e eVar) {
        super(str, (psb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
