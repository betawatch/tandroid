// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iab extends r8b {
    public final /* synthetic */ jab P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iab(jab jabVar, Context context, stb stbVar) {
        super(stbVar, context, false);
        this.P = jabVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        nab nabVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nabVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nabVar.E1, TLObject.FLAG_30));
    }
}
