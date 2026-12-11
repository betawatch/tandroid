// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nj1 extends vw3 {
    public final /* synthetic */ byte d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj1(Context context, bva bvaVar, e eVar, int i, boolean z, ewb ewbVar, byte b) {
        super(context, bvaVar, eVar, i, z, ewbVar);
        this.d0 = b;
    }

    @Override // vw3
    public final void g() {
        switch (this.d0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(am.n);
                    break;
                }
                break;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(am.n);
                    break;
                }
                break;
        }
    }
}
