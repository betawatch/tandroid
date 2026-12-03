// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a72 extends x86 {
    public final /* synthetic */ yr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a72(yr0 yr0Var, Context context) {
        super(context);
        this.r = yr0Var;
    }

    @Override // x86
    public final int k(int i, View view) {
        int topScrollOffset;
        int k = super.k(i, view);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.r.R;
        int paddingTop = chatAttachAlertPhotoLayout.Q.getPaddingTop();
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return k - (paddingTop - topScrollOffset);
    }

    @Override // x86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
