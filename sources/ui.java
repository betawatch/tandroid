// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ui extends xac {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(Object obj, byte b) {
        super("@stickers", (hpb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // xac, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                le5 le5Var = ((je5) this.f).d;
                i = ((e) le5Var).currentAccount;
                ce7.s1(i).H3("stickers", le5Var, 1, null);
                break;
            case 2:
                ((k28) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                ce7.s1(i2).H3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                i7b i7bVar = (i7b) this.f;
                ce7.s1(i7bVar.a).H3(getURL(), i7bVar.F1, 1, null);
                i7bVar.dismiss();
                break;
            default:
                gl.g(getURL());
                e31.b0((o41) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(byte b, Object obj, String str) {
        super(str, (hpb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(String str, hpb hpbVar) {
        super(str, hpbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(String str, e eVar) {
        super(str, (hpb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
