// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pj extends mic {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, byte b) {
        super("@stickers", (xwb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // mic, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                xj5 xj5Var = ((vj5) this.f).d;
                i = ((e) xj5Var).currentAccount;
                mj7.s1(i).I3("stickers", xj5Var, 1, null);
                break;
            case 2:
                ((d98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                mj7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                qeb qebVar = (qeb) this.f;
                mj7.s1(qebVar.a).I3(getURL(), qebVar.B1, 1, null);
                qebVar.dismiss();
                break;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, String str, byte b) {
        super(str, (xwb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(String str, xwb xwbVar) {
        super(str, xwbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(String str, e eVar) {
        super(str, (xwb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
