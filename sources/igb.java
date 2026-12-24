// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class igb extends reb {
    public final /* synthetic */ jgb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public igb(jgb jgbVar, Context context, k0c k0cVar) {
        super(k0cVar, context, false);
        this.P = jgbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ngb ngbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ngbVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ngbVar.E1, TLObject.FLAG_30));
    }
}
