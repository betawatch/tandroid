// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class heb extends qcb {
    public final /* synthetic */ ieb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public heb(ieb iebVar, Context context, ule uleVar) {
        super(uleVar, context, false);
        this.S = iebVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        meb mebVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mebVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mebVar.H1, TLObject.FLAG_30));
    }
}
