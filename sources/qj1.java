// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qj1 extends mx3 {
    public final /* synthetic */ byte d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj1(Context context, nwa nwaVar, e eVar, int i, boolean z, ayb aybVar, byte b) {
        super(context, nwaVar, eVar, i, z, aybVar);
        this.d0 = b;
    }

    @Override // mx3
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
