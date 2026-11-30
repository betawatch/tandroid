// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ne6 extends FrameLayout implements hqb {
    public final kqb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public ne6(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(gqb.e(pqb.v0(pqb.Fi, kqbVar), 8.0f));
        addView(frameLayout, que.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        qoaVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        qoaVar.setGravity(17);
        qoaVar.setDrawablePadding(gl.M(8.0f));
        nrb.W(qoaVar, pqb.Ji, kqbVar);
        qoaVar.setTextSize(14);
        qoaVar.l(sc6.M0(2131751393, null), false);
        qoaVar.setLeftDrawable(R.drawable.filled_directions);
        qoaVar.setTypeface(gl.o());
        frameLayout.addView(qoaVar, que.c(-1.0f, -1));
        frameLayout.setOutlineProvider(pkc.b);
        frameLayout.setClipToOutline(true);
        g1f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            int v0 = pqb.v0(pqb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != pqb.I.o())) {
                this.d = pqb.I.o();
                this.c = v0;
                pqb.F1(frameLayout.getBackground(), v0, false);
                pqb.F1(frameLayout.getBackground(), gqb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
