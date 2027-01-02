// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ef6 extends FrameLayout implements xue {
    public final ave a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public ef6(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(wue.e(eve.u0(eve.xi, aveVar), 8.0f));
        addView(frameLayout, f2i.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        nka nkaVar = new nka(context);
        nkaVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        nkaVar.setGravity(17);
        nkaVar.setDrawablePadding(pm.M(8.0f));
        fwe.W(nkaVar, eve.Bi, aveVar);
        nkaVar.setTextSize(14);
        nkaVar.l(md6.M0(2131751359, null), false);
        nkaVar.setLeftDrawable(R.drawable.filled_directions);
        nkaVar.setTypeface(pm.o());
        frameLayout.addView(nkaVar, f2i.c(-1.0f, -1));
        frameLayout.setOutlineProvider(xqf.b);
        frameLayout.setClipToOutline(true);
        bai.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // xue
    public final void updateColors() {
        try {
            int u0 = eve.u0(eve.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != eve.I.o())) {
                this.d = eve.I.o();
                this.c = u0;
                eve.G1(frameLayout.getBackground(), u0, false);
                eve.G1(frameLayout.getBackground(), wue.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
