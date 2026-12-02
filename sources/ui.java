// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ui extends ldc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(Object obj, byte b) {
        super("@stickers", (wrb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // ldc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                mg5 mg5Var = ((kg5) this.f).d;
                i = ((e) mg5Var).currentAccount;
                fg7.s1(i).H3("stickers", mg5Var, 1, null);
                break;
            case 2:
                ((v48) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                fg7.s1(i2).H3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                u9b u9bVar = (u9b) this.f;
                fg7.s1(u9bVar.a).H3(getURL(), u9bVar.B1, 1, null);
                u9bVar.dismiss();
                break;
            default:
                gl.g(getURL());
                p31.b0((z41) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(Object obj, String str, byte b) {
        super(str, (wrb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(String str, wrb wrbVar) {
        super(str, wrbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(String str, e eVar) {
        super(str, (wrb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
