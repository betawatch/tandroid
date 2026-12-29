// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fb3 extends FrameLayout {
    public final bwa a;
    public long b;

    public fb3(Context context, ule uleVar) {
        super(context);
        bwa bwaVar = new bwa(context);
        bwaVar.setTextSize(16);
        ane.W(bwaVar, yle.d5, uleVar);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        addView(bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.a = bwaVar2;
        bwaVar2.setTextSize(16);
        ane.W(bwaVar2, yle.F6, uleVar);
        bwaVar2.setGravity(fj6.a0 ? 3 : 5);
        addView(bwaVar2);
        bwaVar.l(fj6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = fj6.a0;
        bwaVar.setLayoutParams(euh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = fj6.a0;
        bwaVar2.setLayoutParams(euh.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        ane.h(yle.b5, uleVar, this);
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
        this.a.l(fj6.a0("formatDateAtTime", null, 2131742094, fj6.D0().p0().format(date), fj6.D0().o0().format(date)), false);
    }
}
