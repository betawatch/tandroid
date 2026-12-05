// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class db3 extends FrameLayout {
    public final gta a;
    public long b;

    public db3(Context context, hvb hvbVar) {
        super(context);
        gta gtaVar = new gta(context);
        gtaVar.setTextSize(16);
        jwb.W(gtaVar, lvb.j5, hvbVar);
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        addView(gtaVar);
        gta gtaVar2 = new gta(context);
        this.a = gtaVar2;
        gtaVar2.setTextSize(16);
        jwb.W(gtaVar2, lvb.L6, hvbVar);
        gtaVar2.setGravity(ag6.a0 ? 3 : 5);
        addView(gtaVar2);
        gtaVar.l(ag6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = ag6.a0;
        gtaVar.setLayoutParams(j0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = ag6.a0;
        gtaVar2.setLayoutParams(j0f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        jwb.h(lvb.h5, hvbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(ag6.a0("formatDateAtTime", null, 2131742282, ag6.D0().p0().format(date), ag6.D0().o0().format(date)), false);
    }
}
