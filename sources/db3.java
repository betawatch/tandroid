// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class db3 extends FrameLayout {
    public final tra a;
    public long b;

    public db3(Context context, rtb rtbVar) {
        super(context);
        tra traVar = new tra(context);
        traVar.setTextSize(16);
        uub.W(traVar, wtb.j5, rtbVar);
        traVar.setGravity(of6.a0 ? 5 : 3);
        addView(traVar);
        tra traVar2 = new tra(context);
        this.a = traVar2;
        traVar2.setTextSize(16);
        uub.W(traVar2, wtb.L6, rtbVar);
        traVar2.setGravity(of6.a0 ? 3 : 5);
        addView(traVar2);
        traVar.l(of6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = of6.a0;
        traVar.setLayoutParams(sye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = of6.a0;
        traVar2.setLayoutParams(sye.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        uub.h(wtb.h5, rtbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(of6.a0("formatDateAtTime", null, 2131742327, of6.D0().p0().format(date), of6.D0().o0().format(date)), false);
    }
}
