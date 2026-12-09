// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nb3 extends FrameLayout {
    public final qua a;
    public long b;

    public nb3(Context context, iwb iwbVar) {
        super(context);
        qua quaVar = new qua(context);
        quaVar.setTextSize(16);
        lxb.W(quaVar, nwb.j5, iwbVar);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        addView(quaVar);
        qua quaVar2 = new qua(context);
        this.a = quaVar2;
        quaVar2.setTextSize(16);
        lxb.W(quaVar2, nwb.L6, iwbVar);
        quaVar2.setGravity(kh6.a0 ? 3 : 5);
        addView(quaVar2);
        quaVar.l(kh6.a0("BoostingDateAndTime", null, 2131753525, new Object[0]), false);
        boolean z = kh6.a0;
        quaVar.setLayoutParams(k1f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = kh6.a0;
        quaVar2.setLayoutParams(k1f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        lxb.h(nwb.h5, iwbVar, this);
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
        this.a.l(kh6.a0("formatDateAtTime", null, 2131742274, kh6.D0().p0().format(date), kh6.D0().o0().format(date)), false);
    }
}
