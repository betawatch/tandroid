// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mq6 extends FrameLayout implements hrd {
    public final krd a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public mq6(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(grd.e(ord.u0(ord.xi, krdVar), 8.0f));
        addView(frameLayout, tzg.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        i5bVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        i5bVar.setGravity(17);
        i5bVar.setDrawablePadding(an.M(8.0f));
        qsd.W(i5bVar, ord.Bi, krdVar);
        i5bVar.setTextSize(14);
        i5bVar.l(qo6.M0(2131751359, null), false);
        i5bVar.setLeftDrawable(R.drawable.filled_directions);
        i5bVar.setTypeface(an.o());
        frameLayout.addView(i5bVar, tzg.c(-1.0f, -1));
        frameLayout.setOutlineProvider(joe.b);
        frameLayout.setClipToOutline(true);
        m6h.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            int u0 = ord.u0(ord.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != ord.I.o())) {
                this.d = ord.I.o();
                this.c = u0;
                ord.G1(frameLayout.getBackground(), u0, false);
                ord.G1(frameLayout.getBackground(), grd.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
