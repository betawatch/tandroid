// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q9c extends View {
    public final HashMap a;
    public final /* synthetic */ r9c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9c(r9c r9cVar, Activity activity) {
        super(activity);
        this.b = r9cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        z9c z9cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < z9cVar.b.size(); i5++) {
            if (z9cVar.b.get(i5) != null && ((s9c) z9cVar.b.get(i5)).c != null) {
                String str = ((s9c) z9cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(cyb.y0[0].measureText(str) <= ((float) (((size - bm.M(hi6.a0 ? 18.0f : (z9cVar.isInPreviewMode() ? 11 : 50) + 4)) - (hi6.a0 ? bm.M((z9cVar.isInPreviewMode() ? 11 : 50) + 13) : bm.M(22.0f))) - ((int) Math.ceil((double) cyb.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = bm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((s9c) z9cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((s9c) z9cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((z9cVar.O.getMeasuredHeight() - z9cVar.O.getPaddingTop()) - z9cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
