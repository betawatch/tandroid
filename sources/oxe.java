// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oxe extends View {
    public final HashMap a;
    public final /* synthetic */ pxe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oxe(pxe pxeVar, Activity activity) {
        super(activity);
        this.b = pxeVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        xxe xxeVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < xxeVar.b.size(); i5++) {
            if (xxeVar.b.get(i5) != null && ((qxe) xxeVar.b.get(i5)).c != null) {
                String str = ((qxe) xxeVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(yle.y0[0].measureText(str) <= ((float) (((size - nm.M(fj6.a0 ? 18.0f : (xxeVar.isInPreviewMode() ? 11 : 50) + 4)) - (fj6.a0 ? nm.M((xxeVar.isInPreviewMode() ? 11 : 50) + 13) : nm.M(22.0f))) - ((int) Math.ceil((double) yle.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = nm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((qxe) xxeVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((qxe) xxeVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((xxeVar.R.getMeasuredHeight() - xxeVar.R.getPaddingTop()) - xxeVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
