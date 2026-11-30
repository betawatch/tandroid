// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q93 extends FrameLayout {
    public final xpa a;
    public long b;

    public q93(Context context, trb trbVar) {
        super(context);
        xpa xpaVar = new xpa(context);
        xpaVar.setTextSize(16);
        vsb.W(xpaVar, xrb.j5, trbVar);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        addView(xpaVar);
        xpa xpaVar2 = new xpa(context);
        this.a = xpaVar2;
        xpaVar2.setTextSize(16);
        vsb.W(xpaVar2, xrb.L6, trbVar);
        xpaVar2.setGravity(xd6.a0 ? 3 : 5);
        addView(xpaVar2);
        xpaVar.l(xd6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = xd6.a0;
        xpaVar.setLayoutParams(rwe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = xd6.a0;
        xpaVar2.setLayoutParams(rwe.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        vsb.h(xrb.h5, trbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(xd6.a0("formatDateAtTime", null, 2131742333, xd6.D0().p0().format(date), xd6.D0().o0().format(date)), false);
    }
}
