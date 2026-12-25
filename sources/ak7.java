// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ak7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ bk7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak7(bk7 bk7Var, Context context) {
        super(context);
        this.c = bk7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout j = hd9.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = hd9.j(context, 1);
                LinearLayout j3 = hd9.j(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(cn.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                j3.addView(this.a[i3]);
                j2.addView(j3);
                j2.addView(this.b[i3]);
                j.addView(j2, eff.l(1.0f, -1, -2));
            }
            addView(j, eff.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = d7c.A6;
            bk7 bk7Var = this.c;
            textView.setTextColor(d7c.u0(i2, bk7Var.getResourceProvider()));
            this.b[i].setTextColor(d7c.u0(d7c.t6, bk7Var.getResourceProvider()));
        }
    }
}
