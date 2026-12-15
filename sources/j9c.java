// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j9c extends View {
    public final HashMap a;
    public final /* synthetic */ k9c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9c(k9c k9cVar, Activity activity) {
        super(activity);
        this.b = k9cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        s9c s9cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < s9cVar.b.size(); i5++) {
            if (s9cVar.b.get(i5) != null && ((l9c) s9cVar.b.get(i5)).c != null) {
                String str = ((l9c) s9cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(vxb.y0[0].measureText(str) <= ((float) (((size - bm.M(fi6.a0 ? 18.0f : (s9cVar.isInPreviewMode() ? 11 : 50) + 4)) - (fi6.a0 ? bm.M((s9cVar.isInPreviewMode() ? 11 : 50) + 13) : bm.M(22.0f))) - ((int) Math.ceil((double) vxb.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = bm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((l9c) s9cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((l9c) s9cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((s9cVar.O.getMeasuredHeight() - s9cVar.O.getPaddingTop()) - s9cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
