// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ib3 extends FrameLayout {
    public final tta a;
    public long b;

    public ib3(Context context, nvb nvbVar) {
        super(context);
        tta ttaVar = new tta(context);
        ttaVar.setTextSize(16);
        qwb.W(ttaVar, svb.j5, nvbVar);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        addView(ttaVar);
        tta ttaVar2 = new tta(context);
        this.a = ttaVar2;
        ttaVar2.setTextSize(16);
        qwb.W(ttaVar2, svb.L6, nvbVar);
        ttaVar2.setGravity(fg6.a0 ? 3 : 5);
        addView(ttaVar2);
        ttaVar.l(fg6.a0("BoostingDateAndTime", null, 2131753525, new Object[0]), false);
        boolean z = fg6.a0;
        ttaVar.setLayoutParams(n0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = fg6.a0;
        ttaVar2.setLayoutParams(n0f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        qwb.h(svb.h5, nvbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(fg6.a0("formatDateAtTime", null, 2131742283, fg6.D0().p0().format(date), fg6.D0().o0().format(date)), false);
    }
}
