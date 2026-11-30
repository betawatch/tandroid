// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n93 extends FrameLayout {
    public final qoa a;
    public long b;

    public n93(Context context, kqb kqbVar) {
        super(context);
        qoa qoaVar = new qoa(context);
        qoaVar.setTextSize(16);
        nrb.W(qoaVar, pqb.j5, kqbVar);
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        addView(qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.a = qoaVar2;
        qoaVar2.setTextSize(16);
        nrb.W(qoaVar2, pqb.L6, kqbVar);
        qoaVar2.setGravity(sc6.a0 ? 3 : 5);
        addView(qoaVar2);
        qoaVar.l(sc6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = sc6.a0;
        qoaVar.setLayoutParams(que.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = sc6.a0;
        qoaVar2.setLayoutParams(que.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        nrb.h(pqb.h5, kqbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(sc6.a0("formatDateAtTime", null, 2131742406, sc6.D0().p0().format(date), sc6.D0().o0().format(date)), false);
    }
}
