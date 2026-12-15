// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class f72 extends ob6 {
    public final /* synthetic */ js0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f72(js0 js0Var, Context context) {
        super(context);
        this.r = js0Var;
    }

    @Override // ob6
    public final int k(int i, View view) {
        int topScrollOffset;
        int k = super.k(i, view);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.r.R;
        int paddingTop = chatAttachAlertPhotoLayout.Q.getPaddingTop();
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return k - (paddingTop - topScrollOffset);
    }

    @Override // ob6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
