// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class be3 extends FrameLayout {
    public final i5b a;
    public long b;

    public be3(Context context, krd krdVar) {
        super(context);
        i5b i5bVar = new i5b(context);
        i5bVar.setTextSize(16);
        qsd.W(i5bVar, ord.d5, krdVar);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        addView(i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.a = i5bVar2;
        i5bVar2.setTextSize(16);
        qsd.W(i5bVar2, ord.F6, krdVar);
        i5bVar2.setGravity(qo6.a0 ? 3 : 5);
        addView(i5bVar2);
        i5bVar.l(qo6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = qo6.a0;
        i5bVar.setLayoutParams(tzg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = qo6.a0;
        i5bVar2.setLayoutParams(tzg.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        qsd.h(ord.b5, krdVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(qo6.a0("formatDateAtTime", null, 2131742129, qo6.D0().p0().format(date), qo6.D0().o0().format(date)), false);
    }
}
