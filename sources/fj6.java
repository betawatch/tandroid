// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fj6 extends FrameLayout implements fwb {
    public final iwb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public fj6(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(ewb.e(nwb.w0(nwb.Di, iwbVar), 8.0f));
        addView(frameLayout, k1f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        qua quaVar = new qua(context);
        quaVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        quaVar.setGravity(17);
        quaVar.setDrawablePadding(bm.M(8.0f));
        lxb.W(quaVar, nwb.Hi, iwbVar);
        quaVar.setTextSize(14);
        quaVar.l(kh6.M0(2131751394, null), false);
        quaVar.setLeftDrawable(R.drawable.filled_directions);
        quaVar.setTypeface(bm.o());
        frameLayout.addView(quaVar, k1f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(qqc.b);
        frameLayout.setClipToOutline(true);
        w7f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // fwb
    public final void updateColors() {
        try {
            int w0 = nwb.w0(nwb.Di, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (w0 != this.c || this.d != nwb.I.o())) {
                this.d = nwb.I.o();
                this.c = w0;
                nwb.H1(frameLayout.getBackground(), w0, false);
                nwb.H1(frameLayout.getBackground(), ewb.b(w0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
