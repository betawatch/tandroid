// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lb3 extends FrameLayout {
    public final kua a;
    public long b;

    public lb3(Context context, ewb ewbVar) {
        super(context);
        kua kuaVar = new kua(context);
        kuaVar.setTextSize(16);
        hxb.W(kuaVar, jwb.j5, ewbVar);
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        addView(kuaVar);
        kua kuaVar2 = new kua(context);
        this.a = kuaVar2;
        kuaVar2.setTextSize(16);
        hxb.W(kuaVar2, jwb.L6, ewbVar);
        kuaVar2.setGravity(jh6.a0 ? 3 : 5);
        addView(kuaVar2);
        kuaVar.l(jh6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = jh6.a0;
        kuaVar.setLayoutParams(b1f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = jh6.a0;
        kuaVar2.setLayoutParams(b1f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        hxb.h(jwb.h5, ewbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(jh6.a0("formatDateAtTime", null, 2131742260, jh6.D0().p0().format(date), jh6.D0().o0().format(date)), false);
    }
}
