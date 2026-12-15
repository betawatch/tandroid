// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pj extends oic {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, byte b) {
        super("@stickers", (zwb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // oic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                zj5 zj5Var = ((xj5) this.f).d;
                i = ((e) zj5Var).currentAccount;
                oj7.s1(i).I3("stickers", zj5Var, 1, null);
                break;
            case 2:
                ((f98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                oj7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                seb sebVar = (seb) this.f;
                oj7.s1(sebVar.a).I3(getURL(), sebVar.B1, 1, null);
                sebVar.dismiss();
                break;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, String str, byte b) {
        super(str, (zwb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(String str, zwb zwbVar) {
        super(str, zwbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(String str, e eVar) {
        super(str, (zwb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
