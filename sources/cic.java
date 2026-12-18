// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cic extends View {
    public final HashMap a;
    public final /* synthetic */ dic b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cic(dic dicVar, Activity activity) {
        super(activity);
        this.b = dicVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        lic licVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = cm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < licVar.b.size(); i5++) {
            if (licVar.b.get(i5) != null && ((eic) licVar.b.get(i5)).c != null) {
                String str = ((eic) licVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(j6c.y0[0].measureText(str) <= ((float) (((size - cm.M(on6.a0 ? 18.0f : (licVar.isInPreviewMode() ? 11 : 50) + 4)) - (on6.a0 ? cm.M((licVar.isInPreviewMode() ? 11 : 50) + 13) : cm.M(22.0f))) - ((int) Math.ceil((double) j6c.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = cm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((eic) licVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((eic) licVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((licVar.R.getMeasuredHeight() - licVar.R.getPaddingTop()) - licVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
