// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lue extends View {
    public final HashMap a;
    public final /* synthetic */ mue b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lue(mue mueVar, Activity activity) {
        super(activity);
        this.b = mueVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        uue uueVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < uueVar.b.size(); i5++) {
            if (uueVar.b.get(i5) != null && ((nue) uueVar.b.get(i5)).c != null) {
                String str = ((nue) uueVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(aje.y0[0].measureText(str) <= ((float) (((size - nm.M(ki6.a0 ? 18.0f : (uueVar.isInPreviewMode() ? 11 : 50) + 4)) - (ki6.a0 ? nm.M((uueVar.isInPreviewMode() ? 11 : 50) + 13) : nm.M(22.0f))) - ((int) Math.ceil((double) aje.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = nm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((nue) uueVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((nue) uueVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((uueVar.R.getMeasuredHeight() - uueVar.R.getPaddingTop()) - uueVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
