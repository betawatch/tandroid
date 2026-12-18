// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fd3 extends FrameLayout {
    public final t3b a;
    public long b;

    public fd3(Context context, f6c f6cVar) {
        super(context);
        t3b t3bVar = new t3b(context);
        t3bVar.setTextSize(16);
        m7c.W(t3bVar, j6c.d5, f6cVar);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        addView(t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.a = t3bVar2;
        t3bVar2.setTextSize(16);
        m7c.W(t3bVar2, j6c.F6, f6cVar);
        t3bVar2.setGravity(on6.a0 ? 3 : 5);
        addView(t3bVar2);
        t3bVar.l(on6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = on6.a0;
        t3bVar.setLayoutParams(zdf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = on6.a0;
        t3bVar2.setLayoutParams(zdf.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        m7c.h(j6c.b5, f6cVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(on6.a0("formatDateAtTime", null, 2131742202, on6.D0().p0().format(date), on6.D0().o0().format(date)), false);
    }
}
