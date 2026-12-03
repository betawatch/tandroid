// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lh6 extends FrameLayout implements ptb {
    public final stb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public lh6(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(otb.e(wtb.v0(wtb.Fi, stbVar), 8.0f));
        addView(frameLayout, sye.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        ura uraVar = new ura(context);
        uraVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        uraVar.setGravity(17);
        uraVar.setDrawablePadding(pl.M(8.0f));
        uub.W(uraVar, wtb.Ji, stbVar);
        uraVar.setTextSize(14);
        uraVar.l(qf6.M0(2131751393, null), false);
        uraVar.setLeftDrawable(R.drawable.filled_directions);
        uraVar.setTypeface(pl.o());
        frameLayout.addView(uraVar, sye.c(-1.0f, -1));
        frameLayout.setOutlineProvider(aoc.b);
        frameLayout.setClipToOutline(true);
        d5f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            int v0 = wtb.v0(wtb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != wtb.I.o())) {
                this.d = wtb.I.o();
                this.c = v0;
                wtb.F1(frameLayout.getBackground(), v0, false);
                wtb.F1(frameLayout.getBackground(), otb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
