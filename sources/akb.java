// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class akb extends LinearLayout implements ypd {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public akb(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout j = dd9.j(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout j2 = dd9.j(context, 1);
                LinearLayout j3 = dd9.j(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(an.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(an.M(4.0f), 0, 0, 0);
                j3.addView(this.a[i5]);
                j3.addView(this.b[i5]);
                j2.addView(j3);
                j2.addView(this.c[i5]);
                j.addView(j2, hyg.l(1.0f, -1, -2));
            }
            addView(j, hyg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(ckb ckbVar) {
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(ckbVar.b);
        textViewArr[1].setText(ckbVar.f);
        textViewArr[2].setText(ckbVar.j);
        textViewArr[3].setText(ckbVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(ckbVar.c);
        textViewArr2[0].setTag(Integer.valueOf(ckbVar.d ? fqd.r6 : fqd.j7));
        textViewArr2[1].setText(ckbVar.g);
        textViewArr2[1].setTag(Integer.valueOf(ckbVar.h ? fqd.r6 : fqd.j7));
        textViewArr2[2].setText(ckbVar.k);
        textViewArr2[2].setTag(Integer.valueOf(ckbVar.l ? fqd.r6 : fqd.j7));
        textViewArr2[3].setText(ckbVar.o);
        textViewArr2[3].setTag(Integer.valueOf(ckbVar.p ? fqd.r6 : fqd.j7));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(ckbVar.a);
        textViewArr3[1].setText(ckbVar.e);
        textViewArr3[2].setText(ckbVar.i);
        textViewArr3[3].setText(ckbVar.m);
        updateColors();
    }

    @Override // ypd
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 == null || (textViewArr = this.b) == null || (textViewArr2 = this.c) == null) {
            return;
        }
        for (int i = 0; i < textViewArr3.length; i++) {
            TextView textView = textViewArr3[i];
            int i2 = fqd.A6;
            textView.setTextColor(fqd.v0(null, i2, false));
            textViewArr2[i].setTextColor(fqd.v0(null, fqd.t6, false));
            Integer num = (Integer) textViewArr[i].getTag();
            if (num != null) {
                textViewArr[i].setTextColor(fqd.v0(null, num.intValue(), false));
            } else {
                textViewArr[i].setTextColor(fqd.v0(null, i2, false));
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
