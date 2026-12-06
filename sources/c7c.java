// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c7c extends View {
    public final HashMap a;
    public final /* synthetic */ d7c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7c(d7c d7cVar, Activity activity) {
        super(activity);
        this.b = d7cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        l7c l7cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < l7cVar.b.size(); i5++) {
            if (l7cVar.b.get(i5) != null && ((e7c) l7cVar.b.get(i5)).c != null) {
                String str = ((e7c) l7cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(svb.A0[0].measureText(str) <= ((float) (((size - ul.M(fg6.a0 ? 18.0f : (l7cVar.isInPreviewMode() ? 11 : 50) + 4)) - (fg6.a0 ? ul.M((l7cVar.isInPreviewMode() ? 11 : 50) + 13) : ul.M(22.0f))) - ((int) Math.ceil((double) svb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = ul.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((e7c) l7cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((e7c) l7cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((l7cVar.O.getMeasuredHeight() - l7cVar.O.getPaddingTop()) - l7cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
