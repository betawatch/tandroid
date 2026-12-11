// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q7c extends View {
    public final HashMap a;
    public final /* synthetic */ r7c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7c(r7c r7cVar, Activity activity) {
        super(activity);
        this.b = r7cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        z7c z7cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = am.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < z7cVar.b.size(); i5++) {
            if (z7cVar.b.get(i5) != null && ((s7c) z7cVar.b.get(i5)).c != null) {
                String str = ((s7c) z7cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(jwb.A0[0].measureText(str) <= ((float) (((size - am.M(jh6.a0 ? 18.0f : (z7cVar.isInPreviewMode() ? 11 : 50) + 4)) - (jh6.a0 ? am.M((z7cVar.isInPreviewMode() ? 11 : 50) + 13) : am.M(22.0f))) - ((int) Math.ceil((double) jwb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = am.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((s7c) z7cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((s7c) z7cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((z7cVar.O.getMeasuredHeight() - z7cVar.O.getPaddingTop()) - z7cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
