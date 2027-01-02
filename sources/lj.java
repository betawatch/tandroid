// default package

import android.view.View;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lj extends dff {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(Object obj, byte b) {
        super("@stickers", (ute) null);
        this.e = b;
        this.f = obj;
    }

    @Override // dff, android.text.style.URLSpan, android.text.style.ClickableSpan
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
                sy3 sy3Var = (sy3) this.f;
                wy3 wy3Var = sy3Var.y;
                Pattern pattern = wy3.O1;
                rd7 w1 = rd7.w1(wy3Var.a);
                String url = getURL();
                wy3 wy3Var2 = sy3Var.y;
                w1.M3(url, wy3Var2.l1, 1, null);
                wy3Var2.C0();
                wy3Var2.dismiss();
                break;
            case 3:
                gf5 gf5Var = (gf5) ((st) this.f).e;
                i = ((e) gf5Var).currentAccount;
                rd7.w1(i).M3("stickers", gf5Var, 1, null);
                break;
            case 4:
                ((i48) ((kn5) this.f).b).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 5:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                rd7.w1(i2).M3("stickers", stickersActivity, 3, null);
                break;
            case 6:
                i2b i2bVar = (i2b) this.f;
                rd7.w1(i2bVar.a).M3(getURL(), i2bVar.E1, 1, null);
                i2bVar.dismiss();
                break;
            default:
                pm.g(getURL());
                d41.b0((n51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(Object obj, String str, byte b) {
        super(str, (ute) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(String str, ute uteVar) {
        super(str, uteVar);
        this.e = (byte) 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj(String str, Object obj, byte b) {
        super(str, (ute) null);
        this.e = b;
        this.f = obj;
    }
}
