// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k2c extends View {
    public final HashMap a;
    public final /* synthetic */ l2c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2c(l2c l2cVar, Activity activity) {
        super(activity);
        this.b = l2cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        u2c u2cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int L = hm.L(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < u2cVar.b.size(); i5++) {
            if (u2cVar.b.get(i5) != null && ((m2c) u2cVar.b.get(i5)).c != null) {
                String str = ((m2c) u2cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(brb.A0[0].measureText(str) <= ((float) (((size - hm.L(nd6.a0 ? 18.0f : (u2cVar.isInPreviewMode() ? 11 : 50) + 4)) - (nd6.a0 ? hm.L((u2cVar.isInPreviewMode() ? 11 : 50) + 13) : hm.L(22.0f))) - ((int) Math.ceil((double) brb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int L2 = hm.L((!bool.booleanValue() ? 20 : 0) + 64);
                if (((m2c) u2cVar.b.get(i5)).c.id == 1) {
                    L = L2;
                }
                if (((m2c) u2cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += L2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((u2cVar.O.getMeasuredHeight() - u2cVar.O.getPaddingTop()) - u2cVar.O.getPaddingBottom()) - i4) + L : 0), TLObject.FLAG_30));
    }
}
