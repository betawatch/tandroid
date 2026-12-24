// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jcc extends View {
    public final HashMap a;
    public final /* synthetic */ kcc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcc(kcc kccVar, Activity activity) {
        super(activity);
        this.b = kccVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        scc sccVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < sccVar.b.size(); i5++) {
            if (sccVar.b.get(i5) != null && ((lcc) sccVar.b.get(i5)).c != null) {
                String str = ((lcc) sccVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(p0c.y0[0].measureText(str) <= ((float) (((size - bm.M(wi6.a0 ? 18.0f : (sccVar.isInPreviewMode() ? 11 : 50) + 4)) - (wi6.a0 ? bm.M((sccVar.isInPreviewMode() ? 11 : 50) + 13) : bm.M(22.0f))) - ((int) Math.ceil((double) p0c.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = bm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((lcc) sccVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((lcc) sccVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((sccVar.O.getMeasuredHeight() - sccVar.O.getPaddingTop()) - sccVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
