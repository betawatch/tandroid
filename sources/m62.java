// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class m62 extends b86 {
    public final /* synthetic */ lr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(lr0 lr0Var, Context context) {
        super(context);
        this.r = lr0Var;
    }

    @Override // b86
    public final int k(int i, View view) {
        int topScrollOffset;
        int k = super.k(i, view);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.r.R;
        int paddingTop = chatAttachAlertPhotoLayout.Q.getPaddingTop();
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return k - (paddingTop - topScrollOffset);
    }

    @Override // b86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
