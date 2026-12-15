// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u9c extends View {
    public final HashMap a;
    public final /* synthetic */ v9c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9c(v9c v9cVar, Activity activity) {
        super(activity);
        this.b = v9cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        dac dacVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < dacVar.b.size(); i5++) {
            if (dacVar.b.get(i5) != null && ((w9c) dacVar.b.get(i5)).c != null) {
                String str = ((w9c) dacVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(gyb.y0[0].measureText(str) <= ((float) (((size - bm.M(ki6.a0 ? 18.0f : (dacVar.isInPreviewMode() ? 11 : 50) + 4)) - (ki6.a0 ? bm.M((dacVar.isInPreviewMode() ? 11 : 50) + 13) : bm.M(22.0f))) - ((int) Math.ceil((double) gyb.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = bm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((w9c) dacVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((w9c) dacVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((dacVar.O.getMeasuredHeight() - dacVar.O.getPaddingTop()) - dacVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
