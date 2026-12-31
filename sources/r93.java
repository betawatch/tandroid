// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r93 extends FrameLayout {
    public final kpa a;
    public long b;

    public r93(Context context, wue wueVar) {
        super(context);
        kpa kpaVar = new kpa(context);
        kpaVar.setTextSize(16);
        bwe.W(kpaVar, ave.d5, wueVar);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        addView(kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.a = kpaVar2;
        kpaVar2.setTextSize(16);
        bwe.W(kpaVar2, ave.F6, wueVar);
        kpaVar2.setGravity(rf6.a0 ? 3 : 5);
        addView(kpaVar2);
        kpaVar.l(rf6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = rf6.a0;
        kpaVar.setLayoutParams(g2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = rf6.a0;
        kpaVar2.setLayoutParams(g2i.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        bwe.h(ave.b5, wueVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(rf6.a0("formatDateAtTime", null, 2131742092, rf6.D0().p0().format(date), rf6.D0().o0().format(date)), false);
    }
}
