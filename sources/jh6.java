// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jh6 extends FrameLayout implements otb {
    public final rtb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public jh6(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(ntb.e(wtb.v0(wtb.Fi, rtbVar), 8.0f));
        addView(frameLayout, sye.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        tra traVar = new tra(context);
        traVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        traVar.setGravity(17);
        traVar.setDrawablePadding(ol.M(8.0f));
        uub.W(traVar, wtb.Ji, rtbVar);
        traVar.setTextSize(14);
        traVar.l(of6.M0(2131751393, null), false);
        traVar.setLeftDrawable(R.drawable.filled_directions);
        traVar.setTypeface(ol.o());
        frameLayout.addView(traVar, sye.c(-1.0f, -1));
        frameLayout.setOutlineProvider(znc.b);
        frameLayout.setClipToOutline(true);
        d5f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // otb
    public final void updateColors() {
        try {
            int v0 = wtb.v0(wtb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != wtb.I.o())) {
                this.d = wtb.I.o();
                this.c = v0;
                wtb.F1(frameLayout.getBackground(), v0, false);
                wtb.F1(frameLayout.getBackground(), ntb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
