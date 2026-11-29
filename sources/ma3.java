// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ma3 extends FrameLayout {
    public final yoa a;
    public long b;

    public ma3(Context context, wqb wqbVar) {
        super(context);
        yoa yoaVar = new yoa(context);
        yoaVar.setTextSize(16);
        asb.W(yoaVar, brb.j5, wqbVar);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        addView(yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.a = yoaVar2;
        yoaVar2.setTextSize(16);
        asb.W(yoaVar2, brb.L6, wqbVar);
        yoaVar2.setGravity(nd6.a0 ? 3 : 5);
        addView(yoaVar2);
        yoaVar.l(nd6.a0("BoostingDateAndTime", null, 2131753500, new Object[0]), false);
        boolean z = nd6.a0;
        yoaVar.setLayoutParams(dve.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = nd6.a0;
        yoaVar2.setLayoutParams(dve.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        asb.h(brb.h5, wqbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(nd6.a0("formatDateAtTime", null, 2131742382, nd6.D0().p0().format(date), nd6.D0().o0().format(date)), false);
    }
}
