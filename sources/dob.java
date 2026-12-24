// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dob extends mmb {
    public final /* synthetic */ eob S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dob(eob eobVar, Context context, h8c h8cVar) {
        super(h8cVar, context, false);
        this.S = eobVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        iob iobVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iobVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(iobVar.H1, TLObject.FLAG_30));
    }
}
