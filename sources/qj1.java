// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qj1 extends jx3 {
    public final /* synthetic */ byte d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj1(Context context, jwa jwaVar, e eVar, int i, boolean z, rxb rxbVar, byte b) {
        super(context, jwaVar, eVar, i, z, rxbVar);
        this.d0 = b;
    }

    @Override // jx3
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
