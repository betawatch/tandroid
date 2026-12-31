// default package

import android.view.View;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lj extends eff {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(Object obj, byte b) {
        super("@stickers", (qte) null);
        this.e = b;
        this.f = obj;
    }

    @Override // eff, android.text.style.URLSpan, android.text.style.ClickableSpan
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
                h04 h04Var = (h04) this.f;
                l04 l04Var = h04Var.y;
                Pattern pattern = l04.O1;
                gg7 w1 = gg7.w1(l04Var.a);
                String url = getURL();
                l04 l04Var2 = h04Var.y;
                w1.M3(url, l04Var2.l1, 1, null);
                l04Var2.B0();
                l04Var2.dismiss();
                break;
            case 3:
                ch5 ch5Var = (ch5) ((st) this.f).e;
                i = ((e) ch5Var).currentAccount;
                gg7.w1(i).M3("stickers", ch5Var, 1, null);
                break;
            case 4:
                ((x68) ((uv5) this.f).b).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 5:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                gg7.w1(i2).M3("stickers", stickersActivity, 3, null);
                break;
            case 6:
                l7b l7bVar = (l7b) this.f;
                gg7.w1(l7bVar.a).M3(getURL(), l7bVar.E1, 1, null);
                l7bVar.dismiss();
                break;
            default:
                pm.g(getURL());
                j41.b0((t51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(Object obj, String str, byte b) {
        super(str, (qte) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(String str, qte qteVar) {
        super(str, qteVar);
        this.e = (byte) 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(String str, Object obj, byte b) {
        super(str, (qte) null);
        this.e = b;
        this.f = obj;
    }
}
