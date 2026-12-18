// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kp6 extends FrameLayout implements c6c {
    public final f6c a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public kp6(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(b6c.e(j6c.u0(j6c.xi, f6cVar), 8.0f));
        addView(frameLayout, zdf.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        t3bVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        t3bVar.setGravity(17);
        t3bVar.setDrawablePadding(cm.M(8.0f));
        m7c.W(t3bVar, j6c.Bi, f6cVar);
        t3bVar.setTextSize(14);
        t3bVar.l(on6.M0(2131751395, null), false);
        t3bVar.setLeftDrawable(R.drawable.filled_directions);
        t3bVar.setTypeface(cm.o());
        frameLayout.addView(t3bVar, zdf.c(-1.0f, -1));
        frameLayout.setOutlineProvider(t2d.b);
        frameLayout.setClipToOutline(true);
        nkf.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            int u0 = j6c.u0(j6c.xi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (u0 != this.c || this.d != j6c.I.o())) {
                this.d = j6c.I.o();
                this.c = u0;
                j6c.F1(frameLayout.getBackground(), u0, false);
                j6c.F1(frameLayout.getBackground(), b6c.b(u0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
