// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g7b extends p5b {
    public final /* synthetic */ h7b S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7b(h7b h7bVar, Context context, wue wueVar) {
        super(wueVar, context, false);
        this.S = h7bVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        l7b l7bVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(l7bVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(l7bVar.H1, TLObject.FLAG_30));
    }
}
