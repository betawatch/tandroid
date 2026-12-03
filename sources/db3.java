// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class db3 extends FrameLayout {
    public final ura a;
    public long b;

    public db3(Context context, stb stbVar) {
        super(context);
        ura uraVar = new ura(context);
        uraVar.setTextSize(16);
        vub.W(uraVar, xtb.j5, stbVar);
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        addView(uraVar);
        ura uraVar2 = new ura(context);
        this.a = uraVar2;
        uraVar2.setTextSize(16);
        vub.W(uraVar2, xtb.L6, stbVar);
        uraVar2.setGravity(pf6.a0 ? 3 : 5);
        addView(uraVar2);
        uraVar.l(pf6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = pf6.a0;
        uraVar.setLayoutParams(tye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = pf6.a0;
        uraVar2.setLayoutParams(tye.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        vub.h(xtb.h5, stbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(pf6.a0("formatDateAtTime", null, 2131742327, pf6.D0().p0().format(date), pf6.D0().o0().format(date)), false);
    }
}
