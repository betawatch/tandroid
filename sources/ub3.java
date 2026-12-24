// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ub3 extends FrameLayout {
    public final xxa a;
    public long b;

    public ub3(Context context, k0c k0cVar) {
        super(context);
        xxa xxaVar = new xxa(context);
        xxaVar.setTextSize(16);
        r1c.W(xxaVar, p0c.d5, k0cVar);
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        addView(xxaVar);
        xxa xxaVar2 = new xxa(context);
        this.a = xxaVar2;
        xxaVar2.setTextSize(16);
        r1c.W(xxaVar2, p0c.F6, k0cVar);
        xxaVar2.setGravity(wi6.a0 ? 3 : 5);
        addView(xxaVar2);
        xxaVar.l(wi6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = wi6.a0;
        xxaVar.setLayoutParams(n6f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = wi6.a0;
        xxaVar2.setLayoutParams(n6f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        r1c.h(p0c.b5, k0cVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(wi6.a0("formatDateAtTime", null, 2131742157, wi6.D0().p0().format(date), wi6.D0().o0().format(date)), false);
    }
}
