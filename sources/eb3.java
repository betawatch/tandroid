// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eb3 extends FrameLayout {
    public final hua a;
    public long b;

    public eb3(Context context, wie wieVar) {
        super(context);
        hua huaVar = new hua(context);
        huaVar.setTextSize(16);
        cke.W(huaVar, aje.d5, wieVar);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        addView(huaVar);
        hua huaVar2 = new hua(context);
        this.a = huaVar2;
        huaVar2.setTextSize(16);
        cke.W(huaVar2, aje.F6, wieVar);
        huaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(huaVar2);
        huaVar.l(ki6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = ki6.a0;
        huaVar.setLayoutParams(nqh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = ki6.a0;
        huaVar2.setLayoutParams(nqh.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        cke.h(aje.b5, wieVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(ki6.a0("formatDateAtTime", null, 2131742129, ki6.D0().p0().format(date), ki6.D0().o0().format(date)), false);
    }
}
