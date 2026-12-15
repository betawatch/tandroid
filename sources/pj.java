// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pj extends dic {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, byte b) {
        super("@stickers", (owb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // dic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                uj5 uj5Var = ((sj5) this.f).d;
                i = ((e) uj5Var).currentAccount;
                ij7.s1(i).I3("stickers", uj5Var, 1, null);
                break;
            case 2:
                ((z88) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                ij7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                meb mebVar = (meb) this.f;
                ij7.s1(mebVar.a).I3(getURL(), mebVar.B1, 1, null);
                mebVar.dismiss();
                break;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, String str, byte b) {
        super(str, (owb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(String str, owb owbVar) {
        super(str, owbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(String str, e eVar) {
        super(str, (owb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
