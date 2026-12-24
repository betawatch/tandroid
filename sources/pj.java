// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pj extends clc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, byte b) {
        super("@stickers", (gzb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // clc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                kk5 kk5Var = ((ik5) this.f).d;
                i = ((e) kk5Var).currentAccount;
                pk7.u1(i).K3("stickers", kk5Var, 1, null);
                break;
            case 2:
                ((ua8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                pk7.u1(i2).K3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                ngb ngbVar = (ngb) this.f;
                pk7.u1(ngbVar.a).K3(getURL(), ngbVar.B1, 1, null);
                ngbVar.dismiss();
                break;
            default:
                bm.g(getURL());
                j41.b0((t51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, String str, byte b) {
        super(str, (gzb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(String str, gzb gzbVar) {
        super(str, gzbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(String str, e eVar) {
        super(str, (gzb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
