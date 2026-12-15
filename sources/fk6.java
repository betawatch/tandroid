// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fk6 extends FrameLayout implements zxb {
    public final cyb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public fk6(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(yxb.e(gyb.u0(gyb.xi, cybVar), 8.0f));
        addView(frameLayout, l3f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        yva yvaVar = new yva(context);
        yvaVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        yvaVar.setGravity(17);
        yvaVar.setDrawablePadding(bm.M(8.0f));
        izb.W(yvaVar, gyb.Bi, cybVar);
        yvaVar.setTextSize(14);
        yvaVar.l(ki6.M0(2131751395, null), false);
        yvaVar.setLeftDrawable(R.drawable.filled_directions);
        yvaVar.setTypeface(bm.o());
        frameLayout.addView(yvaVar, l3f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(lsc.b);
        frameLayout.setClipToOutline(true);
        v9f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            int u0 = gyb.u0(gyb.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != gyb.I.o())) {
                this.d = gyb.I.o();
                this.c = u0;
                gyb.F1(frameLayout.getBackground(), u0, false);
                gyb.F1(frameLayout.getBackground(), yxb.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
