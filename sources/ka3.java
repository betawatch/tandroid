// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ka3 extends FrameLayout {
    public final dra a;
    public long b;

    public ka3(Context context, ysb ysbVar) {
        super(context);
        dra draVar = new dra(context);
        draVar.setTextSize(16);
        aub.W(draVar, ctb.j5, ysbVar);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        addView(draVar);
        dra draVar2 = new dra(context);
        this.a = draVar2;
        draVar2.setTextSize(16);
        aub.W(draVar2, ctb.L6, ysbVar);
        draVar2.setGravity(ve6.a0 ? 3 : 5);
        addView(draVar2);
        draVar.l(ve6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = ve6.a0;
        draVar.setLayoutParams(uxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = ve6.a0;
        draVar2.setLayoutParams(uxe.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        aub.h(ctb.h5, ysbVar, this);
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
        this.a.l(ve6.a0("formatDateAtTime", null, 2131742333, ve6.D0().p0().format(date), ve6.D0().o0().format(date)), false);
    }
}
