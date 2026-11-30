// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g3c extends View {
    public final HashMap a;
    public final /* synthetic */ h3c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3c(h3c h3cVar, Activity activity) {
        super(activity);
        this.b = h3cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        r3c r3cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = hl.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < r3cVar.b.size(); i5++) {
            if (r3cVar.b.get(i5) != null && ((i3c) r3cVar.b.get(i5)).c != null) {
                String str = ((i3c) r3cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(xrb.A0[0].measureText(str) <= ((float) (((size - hl.M(xd6.a0 ? 18.0f : (r3cVar.isInPreviewMode() ? 11 : 50) + 4)) - (xd6.a0 ? hl.M((r3cVar.isInPreviewMode() ? 11 : 50) + 13) : hl.M(22.0f))) - ((int) Math.ceil((double) xrb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = hl.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((i3c) r3cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((i3c) r3cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((r3cVar.O.getMeasuredHeight() - r3cVar.O.getPaddingTop()) - r3cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
