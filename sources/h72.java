// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h72 extends oc0 {
    public final /* synthetic */ i72 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h72(i72 i72Var, Context context) {
        super(context);
        this.F = i72Var;
    }

    @Override // oc0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.x;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, TLObject.FLAG_30));
    }
}
