// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o4c extends View {
    public final HashMap a;
    public final /* synthetic */ p4c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4c(p4c p4cVar, Activity activity) {
        super(activity);
        this.b = p4cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        y4c y4cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < y4cVar.b.size(); i5++) {
            if (y4cVar.b.get(i5) != null && ((q4c) y4cVar.b.get(i5)).c != null) {
                String str = ((q4c) y4cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(etb.A0[0].measureText(str) <= ((float) (((size - gl.M(ue6.a0 ? 18.0f : (y4cVar.isInPreviewMode() ? 11 : 50) + 4)) - (ue6.a0 ? gl.M((y4cVar.isInPreviewMode() ? 11 : 50) + 13) : gl.M(22.0f))) - ((int) Math.ceil((double) etb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = gl.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((q4c) y4cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((q4c) y4cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((y4cVar.O.getMeasuredHeight() - y4cVar.O.getPaddingTop()) - y4cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
