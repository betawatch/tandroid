// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ld7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ md7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld7(md7 md7Var, Context context) {
        super(context);
        this.c = md7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout i2 = qs9.i(context, 0);
            for (int i3 = 0; i3 < 2; i3++) {
                LinearLayout i4 = qs9.i(context, 1);
                LinearLayout i5 = qs9.i(context, 0);
                int i6 = (i << 1) + i3;
                this.a[i6] = new TextView(context);
                this.b[i6] = new TextView(context);
                this.a[i6].setTypeface(bm.o());
                this.a[i6].setTextSize(1, 17.0f);
                this.b[i6].setTextSize(1, 13.0f);
                this.b[i6].setGravity(3);
                i5.addView(this.a[i6]);
                i4.addView(i5);
                i4.addView(this.b[i6]);
                i2.addView(i4, j3f.l(1.0f, -1, -2));
            }
            addView(i2, j3f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = eyb.A6;
            md7 md7Var = this.c;
            textView.setTextColor(eyb.u0(i2, md7Var.getResourceProvider()));
            this.b[i].setTextColor(eyb.u0(eyb.t6, md7Var.getResourceProvider()));
        }
    }
}
