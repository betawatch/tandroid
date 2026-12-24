// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jl1 extends g14 {
    public final /* synthetic */ byte g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jl1(Context context, i6b i6bVar, e eVar, int i, boolean z, h8c h8cVar, byte b) {
        super(context, i6bVar, eVar, i, z, h8cVar);
        this.g0 = b;
    }

    @Override // g14
    public final void g() {
        switch (this.g0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(cn.n);
                    break;
                }
                break;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(cn.n);
                    break;
                }
                break;
        }
    }
}
