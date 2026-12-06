// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e72 extends m96 {
    public final /* synthetic */ ds0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e72(ds0 ds0Var, Context context) {
        super(context);
        this.r = ds0Var;
    }

    @Override // m96
    public final int k(int i, View view) {
        int topScrollOffset;
        int k = super.k(i, view);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.r.R;
        int paddingTop = chatAttachAlertPhotoLayout.Q.getPaddingTop();
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return k - (paddingTop - topScrollOffset);
    }

    @Override // m96
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
