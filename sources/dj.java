// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dj extends vfc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(Object obj, byte b) {
        super("@stickers", (cub) null);
        this.e = b;
        this.f = obj;
    }

    @Override // vfc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                qh5 qh5Var = ((nh5) this.f).d;
                i = ((e) qh5Var).currentAccount;
                kh7.s1(i).I3("stickers", qh5Var, 1, null);
                break;
            case 2:
                ((v68) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                kh7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                zbb zbbVar = (zbb) this.f;
                kh7.s1(zbbVar.a).I3(getURL(), zbbVar.B1, 1, null);
                zbbVar.dismiss();
                break;
            default:
                pl.g(getURL());
                c41.b0((m51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(Object obj, String str, byte b) {
        super(str, (cub) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(String str, cub cubVar) {
        super(str, cubVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(String str, e eVar) {
        super(str, (cub) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
