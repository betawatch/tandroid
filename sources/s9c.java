// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s9c extends View {
    public final HashMap a;
    public final /* synthetic */ t9c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9c(t9c t9cVar, Activity activity) {
        super(activity);
        this.b = t9cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        bac bacVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < bacVar.b.size(); i5++) {
            if (bacVar.b.get(i5) != null && ((u9c) bacVar.b.get(i5)).c != null) {
                String str = ((u9c) bacVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(eyb.y0[0].measureText(str) <= ((float) (((size - bm.M(ii6.a0 ? 18.0f : (bacVar.isInPreviewMode() ? 11 : 50) + 4)) - (ii6.a0 ? bm.M((bacVar.isInPreviewMode() ? 11 : 50) + 13) : bm.M(22.0f))) - ((int) Math.ceil((double) eyb.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = bm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((u9c) bacVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((u9c) bacVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((bacVar.O.getMeasuredHeight() - bacVar.O.getPaddingTop()) - bacVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
