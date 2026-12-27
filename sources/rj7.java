// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rj7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ sj7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj7(sj7 sj7Var, Context context) {
        super(context);
        this.c = sj7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout j = dd9.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = dd9.j(context, 1);
                LinearLayout j3 = dd9.j(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(an.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                j3.addView(this.a[i3]);
                j2.addView(j3);
                j2.addView(this.b[i3]);
                j.addView(j2, hyg.l(1.0f, -1, -2));
            }
            addView(j, hyg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = fqd.A6;
            sj7 sj7Var = this.c;
            textView.setTextColor(fqd.u0(i2, sj7Var.getResourceProvider()));
            this.b[i].setTextColor(fqd.u0(fqd.t6, sj7Var.getResourceProvider()));
        }
    }
}
