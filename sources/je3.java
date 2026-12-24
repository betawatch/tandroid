// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class je3 extends FrameLayout {
    public final p5b a;
    public long b;

    public je3(Context context, h8c h8cVar) {
        super(context);
        p5b p5bVar = new p5b(context);
        p5bVar.setTextSize(16);
        n9c.W(p5bVar, l8c.d5, h8cVar);
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        addView(p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.a = p5bVar2;
        p5bVar2.setTextSize(16);
        n9c.W(p5bVar2, l8c.F6, h8cVar);
        p5bVar2.setGravity(xo6.a0 ? 3 : 5);
        addView(p5bVar2);
        p5bVar.l(xo6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = xo6.a0;
        p5bVar.setLayoutParams(mgf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = xo6.a0;
        p5bVar2.setLayoutParams(mgf.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        n9c.h(l8c.b5, h8cVar, this);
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
        this.a.l(xo6.a0("formatDateAtTime", null, 2131742126, xo6.D0().p0().format(date), xo6.D0().o0().format(date)), false);
    }
}
