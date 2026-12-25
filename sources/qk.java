// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qk extends csc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(Object obj, byte b) {
        super("@stickers", (v5c) null);
        this.e = b;
        this.f = obj;
    }

    @Override // csc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                up5 up5Var = ((sp5) this.f).d;
                i = ((e) up5Var).currentAccount;
                cq7.w1(i).N3("stickers", up5Var, 1, null);
                break;
            case 2:
                ((hg8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                cq7.w1(i2).N3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                jnb jnbVar = (jnb) this.f;
                cq7.w1(jnbVar.a).N3(getURL(), jnbVar.E1, 1, null);
                jnbVar.dismiss();
                break;
            default:
                cn.g(getURL());
                b61.b0((l71) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(byte b, Object obj, String str) {
        super(str, (v5c) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(String str, v5c v5cVar) {
        super(str, v5cVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(String str, e eVar) {
        super(str, (v5c) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
