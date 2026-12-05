// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mb7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ nb7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb7(nb7 nb7Var, Context context) {
        super(context);
        this.c = nb7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout i2 = io9.i(context, 0);
            for (int i3 = 0; i3 < 2; i3++) {
                LinearLayout i4 = io9.i(context, 1);
                LinearLayout i5 = io9.i(context, 0);
                int i6 = (i << 1) + i3;
                this.a[i6] = new TextView(context);
                this.b[i6] = new TextView(context);
                this.a[i6].setTypeface(pl.o());
                this.a[i6].setTextSize(1, 17.0f);
                this.b[i6].setTextSize(1, 13.0f);
                this.b[i6].setGravity(3);
                i5.addView(this.a[i6]);
                i4.addView(i5);
                i4.addView(this.b[i6]);
                i2.addView(i4, j0f.l(1.0f, -1, -2));
            }
            addView(i2, j0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = lvb.G6;
            nb7 nb7Var = this.c;
            textView.setTextColor(lvb.v0(i2, nb7Var.getResourceProvider()));
            this.b[i].setTextColor(lvb.v0(lvb.z6, nb7Var.getResourceProvider()));
        }
    }
}
