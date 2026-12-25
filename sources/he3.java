// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class he3 extends FrameLayout {
    public final q4b a;
    public long b;

    public he3(Context context, z6c z6cVar) {
        super(context);
        q4b q4bVar = new q4b(context);
        q4bVar.setTextSize(16);
        f8c.W(q4bVar, d7c.d5, z6cVar);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        addView(q4bVar);
        q4b q4bVar2 = new q4b(context);
        this.a = q4bVar2;
        q4bVar2.setTextSize(16);
        f8c.W(q4bVar2, d7c.F6, z6cVar);
        q4bVar2.setGravity(uo6.a0 ? 3 : 5);
        addView(q4bVar2);
        q4bVar.l(uo6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = uo6.a0;
        q4bVar.setLayoutParams(eff.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = uo6.a0;
        q4bVar2.setLayoutParams(eff.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        f8c.h(d7c.b5, z6cVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(uo6.a0("formatDateAtTime", null, 2131742129, uo6.D0().p0().format(date), uo6.D0().o0().format(date)), false);
    }
}
