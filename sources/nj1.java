// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nj1 extends nx3 {
    public final /* synthetic */ byte d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj1(Context context, oya oyaVar, e eVar, int i, boolean z, k0c k0cVar, byte b) {
        super(context, oyaVar, eVar, i, z, k0cVar);
        this.d0 = b;
    }

    @Override // nx3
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
