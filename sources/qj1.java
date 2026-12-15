// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qj1 extends lx3 {
    public final /* synthetic */ byte d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj1(Context context, mwa mwaVar, e eVar, int i, boolean z, yxb yxbVar, byte b) {
        super(context, mwaVar, eVar, i, z, yxbVar);
        this.d0 = b;
    }

    @Override // lx3
    public final void g() {
        switch (this.d0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(bm.n);
                    break;
                }
                break;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(bm.n);
                    break;
                }
                break;
        }
    }
}
