// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ka3 extends FrameLayout {
    public final era a;
    public long b;

    public ka3(Context context, atb atbVar) {
        super(context);
        era eraVar = new era(context);
        eraVar.setTextSize(16);
        cub.W(eraVar, etb.j5, atbVar);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        addView(eraVar);
        era eraVar2 = new era(context);
        this.a = eraVar2;
        eraVar2.setTextSize(16);
        cub.W(eraVar2, etb.L6, atbVar);
        eraVar2.setGravity(ue6.a0 ? 3 : 5);
        addView(eraVar2);
        eraVar.l(ue6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = ue6.a0;
        eraVar.setLayoutParams(vxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = ue6.a0;
        eraVar2.setLayoutParams(vxe.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        cub.h(etb.h5, atbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(ue6.a0("formatDateAtTime", null, 2131742328, ue6.D0().p0().format(date), ue6.D0().o0().format(date)), false);
    }
}
