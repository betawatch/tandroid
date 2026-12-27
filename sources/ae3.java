// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ae3 extends FrameLayout {
    public final j4b a;
    public long b;

    public ae3(Context context, bqd bqdVar) {
        super(context);
        j4b j4bVar = new j4b(context);
        j4bVar.setTextSize(16);
        hrd.W(j4bVar, fqd.d5, bqdVar);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        addView(j4bVar);
        j4b j4bVar2 = new j4b(context);
        this.a = j4bVar2;
        j4bVar2.setTextSize(16);
        hrd.W(j4bVar2, fqd.F6, bqdVar);
        j4bVar2.setGravity(oo6.a0 ? 3 : 5);
        addView(j4bVar2);
        j4bVar.l(oo6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = oo6.a0;
        j4bVar.setLayoutParams(hyg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = oo6.a0;
        j4bVar2.setLayoutParams(hyg.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        hrd.h(fqd.b5, bqdVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(oo6.a0("formatDateAtTime", null, 2131742129, oo6.D0().p0().format(date), oo6.D0().o0().format(date)), false);
    }
}
