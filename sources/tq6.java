// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tq6 extends FrameLayout implements e8c {
    public final h8c a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public tq6(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(d8c.e(l8c.u0(l8c.xi, h8cVar), 8.0f));
        addView(frameLayout, mgf.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        p5bVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        p5bVar.setGravity(17);
        p5bVar.setDrawablePadding(cn.M(8.0f));
        n9c.W(p5bVar, l8c.Bi, h8cVar);
        p5bVar.setTextSize(14);
        p5bVar.l(xo6.M0(2131751359, null), false);
        p5bVar.setLeftDrawable(R.drawable.filled_directions);
        p5bVar.setTypeface(cn.o());
        frameLayout.addView(p5bVar, mgf.c(-1.0f, -1));
        frameLayout.setOutlineProvider(d5d.b);
        frameLayout.setClipToOutline(true);
        anf.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int u0 = l8c.u0(l8c.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != l8c.I.o())) {
                this.d = l8c.I.o();
                this.c = u0;
                l8c.G1(frameLayout.getBackground(), u0, false);
                l8c.G1(frameLayout.getBackground(), d8c.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
