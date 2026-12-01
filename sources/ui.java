// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ui extends jdc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(Object obj, byte b) {
        super("@stickers", (urb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // jdc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                ng5 ng5Var = ((lg5) this.f).d;
                i = ((e) ng5Var).currentAccount;
                fg7.s1(i).H3("stickers", ng5Var, 1, null);
                break;
            case 2:
                ((u48) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                fg7.s1(i2).H3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                t9b t9bVar = (t9b) this.f;
                fg7.s1(t9bVar.a).H3(getURL(), t9bVar.B1, 1, null);
                t9bVar.dismiss();
                break;
            default:
                gl.g(getURL());
                p31.b0((z41) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(Object obj, String str, byte b) {
        super(str, (urb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(String str, urb urbVar) {
        super(str, urbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(String str, e eVar) {
        super(str, (urb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
