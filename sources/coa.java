// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class coa extends ClippingImageView {
    public final /* synthetic */ tna S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coa(Context context, tna tnaVar) {
        super(context);
        this.S = tnaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
