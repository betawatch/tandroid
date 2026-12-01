// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m4c extends View {
    public final HashMap a;
    public final /* synthetic */ n4c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4c(n4c n4cVar, Activity activity) {
        super(activity);
        this.b = n4cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        w4c w4cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < w4cVar.b.size(); i5++) {
            if (w4cVar.b.get(i5) != null && ((o4c) w4cVar.b.get(i5)).c != null) {
                String str = ((o4c) w4cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(ctb.A0[0].measureText(str) <= ((float) (((size - gl.M(ve6.a0 ? 18.0f : (w4cVar.isInPreviewMode() ? 11 : 50) + 4)) - (ve6.a0 ? gl.M((w4cVar.isInPreviewMode() ? 11 : 50) + 13) : gl.M(22.0f))) - ((int) Math.ceil((double) ctb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = gl.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((o4c) w4cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((o4c) w4cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((w4cVar.O.getMeasuredHeight() - w4cVar.O.getPaddingTop()) - w4cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
