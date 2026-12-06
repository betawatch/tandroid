// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jj extends cgc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(Object obj, byte b) {
        super("@stickers", (jub) null);
        this.e = b;
        this.f = obj;
    }

    @Override // cgc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                wh5 wh5Var = ((th5) this.f).d;
                i = ((e) wh5Var).currentAccount;
                qh7.s1(i).I3("stickers", wh5Var, 1, null);
                break;
            case 2:
                ((c78) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                qh7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                icb icbVar = (icb) this.f;
                qh7.s1(icbVar.a).I3(getURL(), icbVar.B1, 1, null);
                icbVar.dismiss();
                break;
            default:
                ul.g(getURL());
                h41.b0((r51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(Object obj, String str, byte b) {
        super(str, (jub) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(String str, jub jubVar) {
        super(str, jubVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(String str, e eVar) {
        super(str, (jub) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
