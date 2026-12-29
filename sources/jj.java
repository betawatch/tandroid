// default package

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jj extends z6f {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(Object obj, byte b) {
        super("@stickers", (oke) null);
        this.e = b;
        this.f = obj;
    }

    @Override // z6f, android.text.style.URLSpan, android.text.style.ClickableSpan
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
                ek5 ek5Var = ((ck5) this.f).d;
                i = ((e) ek5Var).currentAccount;
                mk7.w1(i).M3("stickers", ek5Var, 1, null);
                break;
            case 3:
                ((ya8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 4:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                mk7.w1(i2).M3("stickers", stickersActivity, 3, null);
                break;
            case 5:
                meb mebVar = (meb) this.f;
                mk7.w1(mebVar.a).M3(getURL(), mebVar.E1, 1, null);
                mebVar.dismiss();
                break;
            default:
                nm.g(getURL());
                v41.b0((f61) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(Object obj, String str, byte b) {
        super(str, (oke) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(String str, oke okeVar) {
        super(str, okeVar);
        this.e = (byte) 6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(String str, Object obj, byte b) {
        super(str, (oke) null);
        this.e = b;
        this.f = obj;
    }
}
