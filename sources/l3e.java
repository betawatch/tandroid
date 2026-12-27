// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l3e extends View {
    public final HashMap a;
    public final /* synthetic */ m3e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3e(m3e m3eVar, Activity activity) {
        super(activity);
        this.b = m3eVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        u3e u3eVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < u3eVar.b.size(); i5++) {
            if (u3eVar.b.get(i5) != null && ((n3e) u3eVar.b.get(i5)).c != null) {
                String str = ((n3e) u3eVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(ord.y0[0].measureText(str) <= ((float) (((size - an.M(qo6.a0 ? 18.0f : (u3eVar.isInPreviewMode() ? 11 : 50) + 4)) - (qo6.a0 ? an.M((u3eVar.isInPreviewMode() ? 11 : 50) + 13) : an.M(22.0f))) - ((int) Math.ceil((double) ord.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = an.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((n3e) u3eVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((n3e) u3eVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((u3eVar.R.getMeasuredHeight() - u3eVar.R.getPaddingTop()) - u3eVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
