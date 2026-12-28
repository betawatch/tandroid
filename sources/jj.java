// default package

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jj extends h3f {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(Object obj, byte b) {
        super("@stickers", (she) null);
        this.e = b;
        this.f = obj;
    }

    @Override // h3f, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((AlertDialog$Builder) this.f).a.M0.run();
                super.onClick(view);
                break;
            case 1:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 2:
                ck5 ck5Var = ((ak5) this.f).d;
                i = ((e) ck5Var).currentAccount;
                gj7.w1(i).O3("stickers", ck5Var, 1, null);
                break;
            case 3:
                ((g98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 4:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                gj7.w1(i2).O3("stickers", stickersActivity, 3, null);
                break;
            case 5:
                tcb tcbVar = (tcb) this.f;
                gj7.w1(tcbVar.a).O3(getURL(), tcbVar.E1, 1, null);
                tcbVar.dismiss();
                break;
            default:
                nm.g(getURL());
                u41.b0((e61) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(Object obj, String str, byte b) {
        super(str, (she) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(String str, she sheVar) {
        super(str, sheVar);
        this.e = (byte) 6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(String str, Object obj, byte b) {
        super(str, (she) null);
        this.e = b;
        this.f = obj;
    }
}
