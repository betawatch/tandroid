// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pk extends pce {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(Object obj, byte b) {
        super("@stickers", (gqd) null);
        this.e = b;
        this.f = obj;
    }

    @Override // pce, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                pp5 pp5Var = ((np5) this.f).d;
                i = ((e) pp5Var).currentAccount;
                kq7.w1(i).O3("stickers", pp5Var, 1, null);
                break;
            case 2:
                ((ch8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                kq7.w1(i2).O3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                bob bobVar = (bob) this.f;
                kq7.w1(bobVar.a).O3(getURL(), bobVar.E1, 1, null);
                bobVar.dismiss();
                break;
            default:
                an.g(getURL());
                x51.b0((h71) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(byte b, Object obj, String str) {
        super(str, (gqd) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(String str, gqd gqdVar) {
        super(str, gqdVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(String str, e eVar) {
        super(str, (gqd) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
