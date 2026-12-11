// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oj extends kgc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj(Object obj, byte b) {
        super("@stickers", (bvb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // kgc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                zi5 zi5Var = ((xi5) this.f).d;
                i = ((e) zi5Var).currentAccount;
                li7.s1(i).I3("stickers", zi5Var, 1, null);
                break;
            case 2:
                ((x78) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                li7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                adb adbVar = (adb) this.f;
                li7.s1(adbVar.a).I3(getURL(), adbVar.B1, 1, null);
                adbVar.dismiss();
                break;
            default:
                am.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj(Object obj, String str, byte b) {
        super(str, (bvb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj(String str, bvb bvbVar) {
        super(str, bvbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(String str, e eVar) {
        super(str, (bvb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
