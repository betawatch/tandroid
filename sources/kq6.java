// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kq6 extends FrameLayout implements ypd {
    public final bqd a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public kq6(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(xpd.e(fqd.u0(fqd.xi, bqdVar), 8.0f));
        addView(frameLayout, hyg.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        j4bVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        j4bVar.setGravity(17);
        j4bVar.setDrawablePadding(an.M(8.0f));
        hrd.W(j4bVar, fqd.Bi, bqdVar);
        j4bVar.setTextSize(14);
        j4bVar.l(oo6.M0(2131751359, null), false);
        j4bVar.setLeftDrawable(R.drawable.filled_directions);
        j4bVar.setTypeface(an.o());
        frameLayout.addView(j4bVar, hyg.c(-1.0f, -1));
        frameLayout.setOutlineProvider(ume.b);
        frameLayout.setClipToOutline(true);
        y4h.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int u0 = fqd.u0(fqd.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != fqd.I.o())) {
                this.d = fqd.I.o();
                this.c = u0;
                fqd.G1(frameLayout.getBackground(), u0, false);
                fqd.G1(frameLayout.getBackground(), xpd.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
