// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h97 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ i97 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h97(i97 i97Var, Context context) {
        super(context);
        this.c = i97Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout i2 = jl9.i(context, 0);
            for (int i3 = 0; i3 < 2; i3++) {
                LinearLayout i4 = jl9.i(context, 1);
                LinearLayout i5 = jl9.i(context, 0);
                int i6 = (i << 1) + i3;
                this.a[i6] = new TextView(context);
                this.b[i6] = new TextView(context);
                this.a[i6].setTypeface(hl.o());
                this.a[i6].setTextSize(1, 17.0f);
                this.b[i6].setTextSize(1, 13.0f);
                this.b[i6].setGravity(3);
                i5.addView(this.a[i6]);
                i4.addView(i5);
                i4.addView(this.b[i6]);
                i2.addView(i4, rwe.l(1.0f, -1, -2));
            }
            addView(i2, rwe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = xrb.G6;
            i97 i97Var = this.c;
            textView.setTextColor(xrb.v0(i2, i97Var.getResourceProvider()));
            this.b[i].setTextColor(xrb.v0(xrb.z6, i97Var.getResourceProvider()));
        }
    }
}
