// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g5c extends View {
    public final HashMap a;
    public final /* synthetic */ h5c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5c(h5c h5cVar, Activity activity) {
        super(activity);
        this.b = h5cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        q5c q5cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < q5cVar.b.size(); i5++) {
            if (q5cVar.b.get(i5) != null && ((i5c) q5cVar.b.get(i5)).c != null) {
                String str = ((i5c) q5cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(wtb.A0[0].measureText(str) <= ((float) (((size - ol.M(of6.a0 ? 18.0f : (q5cVar.isInPreviewMode() ? 11 : 50) + 4)) - (of6.a0 ? ol.M((q5cVar.isInPreviewMode() ? 11 : 50) + 13) : ol.M(22.0f))) - ((int) Math.ceil((double) wtb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = ol.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((i5c) q5cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((i5c) q5cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((q5cVar.O.getMeasuredHeight() - q5cVar.O.getPaddingTop()) - q5cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
