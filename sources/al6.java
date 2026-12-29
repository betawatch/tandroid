// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class al6 extends FrameLayout implements rle {
    public final ule a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public al6(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(qle.e(yle.u0(yle.xi, uleVar), 8.0f));
        addView(frameLayout, euh.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        bwaVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        bwaVar.setGravity(17);
        bwaVar.setDrawablePadding(nm.M(8.0f));
        ane.W(bwaVar, yle.Bi, uleVar);
        bwaVar.setTextSize(14);
        bwaVar.l(fj6.M0(2131751359, null), false);
        bwaVar.setLeftDrawable(R.drawable.filled_directions);
        bwaVar.setTypeface(nm.o());
        frameLayout.addView(bwaVar, euh.c(-1.0f, -1));
        frameLayout.setOutlineProvider(uif.b);
        frameLayout.setClipToOutline(true);
        u0i.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // rle
    public final void updateColors() {
        try {
            int u0 = yle.u0(yle.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != yle.I.o())) {
                this.d = yle.I.o();
                this.c = u0;
                yle.G1(frameLayout.getBackground(), u0, false);
                yle.G1(frameLayout.getBackground(), qle.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
