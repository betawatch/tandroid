// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d3a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d3a(st stVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = stVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        st stVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(((i3a) stVar.e).e), TLObject.FLAG_30));
                break;
            default:
                i3a i3aVar = (i3a) stVar.e;
                int i3 = i3aVar.y.J;
                if (i3 >= i3aVar.r.getPaddingTop() && !i3aVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
