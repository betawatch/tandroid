// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d2b extends p0b {
    public final /* synthetic */ e2b S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2b(e2b e2bVar, Context context, ave aveVar) {
        super(aveVar, context, false);
        this.S = e2bVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        i2b i2bVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i2bVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2bVar.H1, TLObject.FLAG_30));
    }
}
