// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m83 extends FrameLayout {
    public final nka a;
    public long b;

    public m83(Context context, ave aveVar) {
        super(context);
        nka nkaVar = new nka(context);
        nkaVar.setTextSize(16);
        fwe.W(nkaVar, eve.d5, aveVar);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        addView(nkaVar);
        nka nkaVar2 = new nka(context);
        this.a = nkaVar2;
        nkaVar2.setTextSize(16);
        fwe.W(nkaVar2, eve.F6, aveVar);
        nkaVar2.setGravity(md6.a0 ? 3 : 5);
        addView(nkaVar2);
        nkaVar.l(md6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = md6.a0;
        nkaVar.setLayoutParams(f2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = md6.a0;
        nkaVar2.setLayoutParams(f2i.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        fwe.h(eve.b5, aveVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(md6.a0("formatDateAtTime", null, 2131742030, md6.D0().p0().format(date), md6.D0().o0().format(date)), false);
    }
}
