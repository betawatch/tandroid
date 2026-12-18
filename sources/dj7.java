// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dj7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ ej7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj7(ej7 ej7Var, Context context) {
        super(context);
        this.c = ej7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout k = le9.k(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout k2 = le9.k(context, 1);
                LinearLayout k3 = le9.k(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(cm.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                k3.addView(this.a[i3]);
                k2.addView(k3);
                k2.addView(this.b[i3]);
                k.addView(k2, zdf.l(1.0f, -1, -2));
            }
            addView(k, zdf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = j6c.A6;
            ej7 ej7Var = this.c;
            textView.setTextColor(j6c.u0(i2, ej7Var.getResourceProvider()));
            this.b[i].setTextColor(j6c.u0(j6c.t6, ej7Var.getResourceProvider()));
        }
    }
}
