// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ita extends LinearLayout implements ypd {
    public final bqd a;
    public final nj6 b;
    public final nj6 c;
    public final y71 d;
    public final y71 e;

    public ita(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        setOrientation(1);
        int i = fqd.A6;
        nj6 a = q7h.a(context, 15.0f, i, true, bqdVar);
        this.b = a;
        a.setGravity(17);
        addView(a, hyg.t(-1, -2, 55, 32, 20, 32, 0));
        nj6 a2 = q7h.a(context, 13.0f, i, false, bqdVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, hyg.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        y71 g = uwb.g(24, bqdVar, context, true);
        this.d = g;
        y71 g2 = uwb.g(24, bqdVar, context, true);
        this.e = g2;
        linearLayout.addView(g, hyg.q(0, 42, 1.0f, q28.w1, 0, 0, 12, 0));
        linearLayout.addView(g2, hyg.q(0, 42, 1.0f, q28.w1, 0, 0, 0, 0));
        addView(linearLayout, hyg.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.b.setTextColor(fqd.u0(i, bqdVar));
        this.c.setTextColor(fqd.u0(i, bqdVar));
    }
}
