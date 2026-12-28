// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sj1 extends zx3 {
    public final /* synthetic */ byte g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sj1(Context context, zua zuaVar, e eVar, int i, boolean z, wie wieVar, byte b) {
        super(context, zuaVar, eVar, i, z, wieVar);
        this.g0 = b;
    }

    @Override // zx3
    public final void g() {
        switch (this.g0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(nm.n);
                    break;
                }
                break;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(nm.n);
                    break;
                }
                break;
        }
    }
}
