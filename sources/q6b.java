// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q6b extends LinearLayout implements xsb {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public q6b(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout i4 = nm9.i(context, 0);
            for (int i5 = 0; i5 < 2; i5++) {
                LinearLayout i6 = nm9.i(context, 1);
                LinearLayout i7 = nm9.i(context, 0);
                int i8 = (i3 << 1) + i5;
                this.a[i8] = new TextView(context);
                this.b[i8] = new TextView(context);
                this.c[i8] = new TextView(context);
                this.a[i8].setTypeface(gl.o());
                this.a[i8].setTextSize(1, 17.0f);
                this.c[i8].setTextSize(1, 13.0f);
                this.c[i8].setGravity(3);
                this.b[i8].setTextSize(1, 13.0f);
                this.b[i8].setPadding(gl.M(4.0f), 0, 0, 0);
                i7.addView(this.a[i8]);
                i7.addView(this.b[i8]);
                i6.addView(i7);
                i6.addView(this.c[i8]);
                i4.addView(i6, vxe.l(1.0f, -1, -2));
            }
            addView(i4, vxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(s6b s6bVar) {
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(s6bVar.b);
        textViewArr[1].setText(s6bVar.f);
        textViewArr[2].setText(s6bVar.j);
        textViewArr[3].setText(s6bVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(s6bVar.c);
        textViewArr2[0].setTag(Integer.valueOf(s6bVar.d ? etb.x6 : etb.p7));
        textViewArr2[1].setText(s6bVar.g);
        textViewArr2[1].setTag(Integer.valueOf(s6bVar.h ? etb.x6 : etb.p7));
        textViewArr2[2].setText(s6bVar.k);
        textViewArr2[2].setTag(Integer.valueOf(s6bVar.l ? etb.x6 : etb.p7));
        textViewArr2[3].setText(s6bVar.o);
        textViewArr2[3].setTag(Integer.valueOf(s6bVar.p ? etb.x6 : etb.p7));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(s6bVar.a);
        textViewArr3[1].setText(s6bVar.e);
        textViewArr3[2].setText(s6bVar.i);
        textViewArr3[3].setText(s6bVar.m);
        updateColors();
    }

    @Override // xsb
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 == null || (textViewArr = this.b) == null || (textViewArr2 = this.c) == null) {
            return;
        }
        for (int i = 0; i < textViewArr3.length; i++) {
            TextView textView = textViewArr3[i];
            int i2 = etb.G6;
            textView.setTextColor(etb.w0(null, i2, false));
            textViewArr2[i].setTextColor(etb.w0(null, etb.z6, false));
            Integer num = (Integer) textViewArr[i].getTag();
            if (num != null) {
                textViewArr[i].setTextColor(etb.w0(null, num.intValue(), false));
            } else {
                textViewArr[i].setTextColor(etb.w0(null, i2, false));
            }
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
