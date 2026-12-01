// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ia7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ ja7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia7(ja7 ja7Var, Context context) {
        super(context);
        this.c = ja7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout i2 = mm9.i(context, 0);
            for (int i3 = 0; i3 < 2; i3++) {
                LinearLayout i4 = mm9.i(context, 1);
                LinearLayout i5 = mm9.i(context, 0);
                int i6 = (i << 1) + i3;
                this.a[i6] = new TextView(context);
                this.b[i6] = new TextView(context);
                this.a[i6].setTypeface(gl.o());
                this.a[i6].setTextSize(1, 17.0f);
                this.b[i6].setTextSize(1, 13.0f);
                this.b[i6].setGravity(3);
                i5.addView(this.a[i6]);
                i4.addView(i5);
                i4.addView(this.b[i6]);
                i2.addView(i4, uxe.l(1.0f, -1, -2));
            }
            addView(i2, uxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = ctb.G6;
            ja7 ja7Var = this.c;
            textView.setTextColor(ctb.v0(i2, ja7Var.getResourceProvider()));
            this.b[i].setTextColor(ctb.v0(ctb.z6, ja7Var.getResourceProvider()));
        }
    }
}
