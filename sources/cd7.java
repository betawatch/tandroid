// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cd7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ dd7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd7(dd7 dd7Var, Context context) {
        super(context);
        this.c = dd7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout j = g59.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = g59.j(context, 1);
                LinearLayout j3 = g59.j(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(nm.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                j3.addView(this.a[i3]);
                j2.addView(j3);
                j2.addView(this.b[i3]);
                j.addView(j2, nqh.l(1.0f, -1, -2));
            }
            addView(j, nqh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = aje.A6;
            dd7 dd7Var = this.c;
            textView.setTextColor(aje.u0(i2, dd7Var.getResourceProvider()));
            this.b[i].setTextColor(aje.u0(aje.t6, dd7Var.getResourceProvider()));
        }
    }
}
