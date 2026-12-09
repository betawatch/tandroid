// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i72 extends sa6 {
    public final /* synthetic */ is0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i72(is0 is0Var, Context context) {
        super(context);
        this.r = is0Var;
    }

    @Override // sa6
    public final int k(int i, View view) {
        int topScrollOffset;
        int k = super.k(i, view);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.r.R;
        int paddingTop = chatAttachAlertPhotoLayout.Q.getPaddingTop();
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return k - (paddingTop - topScrollOffset);
    }

    @Override // sa6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
