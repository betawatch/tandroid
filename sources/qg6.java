// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qg6 extends FrameLayout implements vsb {
    public final ysb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public qg6(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(usb.e(ctb.v0(ctb.Fi, ysbVar), 8.0f));
        addView(frameLayout, uxe.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        dra draVar = new dra(context);
        draVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        draVar.setGravity(17);
        draVar.setDrawablePadding(gl.M(8.0f));
        aub.W(draVar, ctb.Ji, ysbVar);
        draVar.setTextSize(14);
        draVar.l(ve6.M0(2131751393, null), false);
        draVar.setLeftDrawable(R.drawable.filled_directions);
        draVar.setTypeface(gl.o());
        frameLayout.addView(draVar, uxe.c(-1.0f, -1));
        frameLayout.setOutlineProvider(bnc.b);
        frameLayout.setClipToOutline(true);
        f4f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            int v0 = ctb.v0(ctb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != ctb.I.o())) {
                this.d = ctb.I.o();
                this.c = v0;
                ctb.F1(frameLayout.getBackground(), v0, false);
                ctb.F1(frameLayout.getBackground(), usb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
