// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ha7 extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final /* synthetic */ ia7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha7(ia7 ia7Var, Context context) {
        super(context);
        this.c = ia7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
        int i = 0;
        while (i < 2) {
            LinearLayout i2 = nm9.i(context, 0);
            for (int i3 = 0; i3 < 2; i3++) {
                LinearLayout i4 = nm9.i(context, 1);
                LinearLayout i5 = nm9.i(context, 0);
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
                i2.addView(i4, vxe.l(1.0f, -1, -2));
            }
            addView(i2, vxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, i == 0 ? 16.0f : 0.0f));
            i++;
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = etb.G6;
            ia7 ia7Var = this.c;
            textView.setTextColor(etb.v0(i2, ia7Var.getResourceProvider()));
            this.b[i].setTextColor(etb.v0(etb.z6, ia7Var.getResourceProvider()));
        }
    }
}
