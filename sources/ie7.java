// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ie7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ je7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(je7 je7Var, Context context) {
        super(context);
        this.c = je7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout j = y69.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = y69.j(context, 1);
                LinearLayout j3 = y69.j(context, 0);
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
                j.addView(j2, euh.l(1.0f, -1, -2));
            }
            addView(j, euh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = yle.A6;
            je7 je7Var = this.c;
            textView.setTextColor(yle.u0(i2, je7Var.getResourceProvider()));
            this.b[i].setTextColor(yle.u0(yle.t6, je7Var.getResourceProvider()));
        }
    }
}
