// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pj extends kic {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, byte b) {
        super("@stickers", (vwb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // kic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                wj5 wj5Var = ((uj5) this.f).d;
                i = ((e) wj5Var).currentAccount;
                lj7.s1(i).I3("stickers", wj5Var, 1, null);
                break;
            case 2:
                ((c98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                lj7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                peb pebVar = (peb) this.f;
                lj7.s1(pebVar.a).I3(getURL(), pebVar.B1, 1, null);
                pebVar.dismiss();
                break;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, String str, byte b) {
        super(str, (vwb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(String str, vwb vwbVar) {
        super(str, vwbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(String str, e eVar) {
        super(str, (vwb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
