// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pk extends dbe {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(Object obj, byte b) {
        super("@stickers", (xod) null);
        this.e = b;
        this.f = obj;
    }

    @Override // dbe, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                np5 np5Var = ((lp5) this.f).d;
                i = ((e) np5Var).currentAccount;
                wp7.w1(i).O3("stickers", np5Var, 1, null);
                break;
            case 2:
                ((cg8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                wp7.w1(i2).O3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                cnb cnbVar = (cnb) this.f;
                wp7.w1(cnbVar.a).O3(getURL(), cnbVar.E1, 1, null);
                cnbVar.dismiss();
                break;
            default:
                an.g(getURL());
                w51.b0((g71) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(byte b, Object obj, String str) {
        super(str, (xod) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(String str, xod xodVar) {
        super(str, xodVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(String str, e eVar) {
        super(str, (xod) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
