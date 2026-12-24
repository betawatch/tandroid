// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hkc extends View {
    public final HashMap a;
    public final /* synthetic */ ikc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hkc(ikc ikcVar, Activity activity) {
        super(activity);
        this.b = ikcVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        qkc qkcVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < qkcVar.b.size(); i5++) {
            if (qkcVar.b.get(i5) != null && ((jkc) qkcVar.b.get(i5)).c != null) {
                String str = ((jkc) qkcVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(l8c.y0[0].measureText(str) <= ((float) (((size - cn.M(xo6.a0 ? 18.0f : (qkcVar.isInPreviewMode() ? 11 : 50) + 4)) - (xo6.a0 ? cn.M((qkcVar.isInPreviewMode() ? 11 : 50) + 13) : cn.M(22.0f))) - ((int) Math.ceil((double) l8c.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = cn.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((jkc) qkcVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((jkc) qkcVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((qkcVar.R.getMeasuredHeight() - qkcVar.R.getPaddingTop()) - qkcVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
