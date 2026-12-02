// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h5c extends View {
    public final HashMap a;
    public final /* synthetic */ i5c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5c(i5c i5cVar, Activity activity) {
        super(activity);
        this.b = i5cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        r5c r5cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < r5cVar.b.size(); i5++) {
            if (r5cVar.b.get(i5) != null && ((j5c) r5cVar.b.get(i5)).c != null) {
                String str = ((j5c) r5cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(xtb.A0[0].measureText(str) <= ((float) (((size - ol.M(pf6.a0 ? 18.0f : (r5cVar.isInPreviewMode() ? 11 : 50) + 4)) - (pf6.a0 ? ol.M((r5cVar.isInPreviewMode() ? 11 : 50) + 13) : ol.M(22.0f))) - ((int) Math.ceil((double) xtb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = ol.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((j5c) r5cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((j5c) r5cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((r5cVar.O.getMeasuredHeight() - r5cVar.O.getPaddingTop()) - r5cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
