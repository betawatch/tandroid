// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pj extends wgc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, byte b) {
        super("@stickers", (fvb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // wgc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                aj5 aj5Var = ((yi5) this.f).d;
                i = ((e) aj5Var).currentAccount;
                xi7.s1(i).I3("stickers", aj5Var, 1, null);
                break;
            case 2:
                ((h88) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                xi7.s1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                fdb fdbVar = (fdb) this.f;
                xi7.s1(fdbVar.a).I3(getURL(), fdbVar.B1, 1, null);
                fdbVar.dismiss();
                break;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(Object obj, String str, byte b) {
        super(str, (fvb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj(String str, fvb fvbVar) {
        super(str, fvbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(String str, e eVar) {
        super(str, (fvb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
