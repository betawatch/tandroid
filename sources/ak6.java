// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ak6 extends FrameLayout implements oxb {
    public final rxb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public ak6(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(nxb.e(vxb.u0(vxb.xi, rxbVar), 8.0f));
        addView(frameLayout, x2f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        sva svaVar = new sva(context);
        svaVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        svaVar.setGravity(17);
        svaVar.setDrawablePadding(bm.M(8.0f));
        xyb.W(svaVar, vxb.Bi, rxbVar);
        svaVar.setTextSize(14);
        svaVar.l(fi6.M0(2131751395, null), false);
        svaVar.setLeftDrawable(R.drawable.filled_directions);
        svaVar.setTypeface(bm.o());
        frameLayout.addView(svaVar, x2f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(zrc.b);
        frameLayout.setClipToOutline(true);
        h9f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // oxb
    public final void updateColors() {
        try {
            int u0 = vxb.u0(vxb.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != vxb.I.o())) {
                this.d = vxb.I.o();
                this.c = u0;
                vxb.F1(frameLayout.getBackground(), u0, false);
                vxb.F1(frameLayout.getBackground(), nxb.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
