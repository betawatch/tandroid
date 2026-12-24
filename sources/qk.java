// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qk extends ltc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(Object obj, byte b) {
        super("@stickers", (c7c) null);
        this.e = b;
        this.f = obj;
    }

    @Override // ltc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                yp5 yp5Var = ((wp5) this.f).d;
                i = ((e) yp5Var).currentAccount;
                pq7.v1(i).M3("stickers", yp5Var, 1, null);
                break;
            case 2:
                ((hh8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                pq7.v1(i2).M3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                iob iobVar = (iob) this.f;
                pq7.v1(iobVar.a).M3(getURL(), iobVar.E1, 1, null);
                iobVar.dismiss();
                break;
            default:
                cn.g(getURL());
                d61.b0((n71) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(byte b, Object obj, String str) {
        super(str, (c7c) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(String str, c7c c7cVar) {
        super(str, c7cVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(String str, e eVar) {
        super(str, (c7c) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
