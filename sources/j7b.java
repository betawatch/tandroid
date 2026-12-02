// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j7b extends LinearLayout implements ptb {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public j7b(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout j = dn9.j(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout j2 = dn9.j(context, 1);
                LinearLayout j3 = dn9.j(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(ol.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(ol.M(4.0f), 0, 0, 0);
                j3.addView(this.a[i5]);
                j3.addView(this.b[i5]);
                j2.addView(j3);
                j2.addView(this.c[i5]);
                j.addView(j2, tye.l(1.0f, -1, -2));
            }
            addView(j, tye.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(l7b l7bVar) {
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(l7bVar.b);
        textViewArr[1].setText(l7bVar.f);
        textViewArr[2].setText(l7bVar.j);
        textViewArr[3].setText(l7bVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(l7bVar.c);
        textViewArr2[0].setTag(Integer.valueOf(l7bVar.d ? xtb.x6 : xtb.p7));
        textViewArr2[1].setText(l7bVar.g);
        textViewArr2[1].setTag(Integer.valueOf(l7bVar.h ? xtb.x6 : xtb.p7));
        textViewArr2[2].setText(l7bVar.k);
        textViewArr2[2].setTag(Integer.valueOf(l7bVar.l ? xtb.x6 : xtb.p7));
        textViewArr2[3].setText(l7bVar.o);
        textViewArr2[3].setTag(Integer.valueOf(l7bVar.p ? xtb.x6 : xtb.p7));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(l7bVar.a);
        textViewArr3[1].setText(l7bVar.e);
        textViewArr3[2].setText(l7bVar.i);
        textViewArr3[3].setText(l7bVar.m);
        updateColors();
    }

    @Override // ptb
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 == null || (textViewArr = this.b) == null || (textViewArr2 = this.c) == null) {
            return;
        }
        for (int i = 0; i < textViewArr3.length; i++) {
            TextView textView = textViewArr3[i];
            int i2 = xtb.G6;
            textView.setTextColor(xtb.w0(null, i2, false));
            textViewArr2[i].setTextColor(xtb.w0(null, xtb.z6, false));
            Integer num = (Integer) textViewArr[i].getTag();
            if (num != null) {
                textViewArr[i].setTextColor(xtb.w0(null, num.intValue(), false));
            } else {
                textViewArr[i].setTextColor(xtb.w0(null, i2, false));
            }
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
