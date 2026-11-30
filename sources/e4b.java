// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e4b extends LinearLayout implements hqb {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public e4b(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout j = ck9.j(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout j2 = ck9.j(context, 1);
                LinearLayout j3 = ck9.j(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(gl.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(gl.M(4.0f), 0, 0, 0);
                j3.addView(this.a[i5]);
                j3.addView(this.b[i5]);
                j2.addView(j3);
                j2.addView(this.c[i5]);
                j.addView(j2, que.l(1.0f, -1, -2));
            }
            addView(j, que.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(g4b g4bVar) {
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(g4bVar.b);
        textViewArr[1].setText(g4bVar.f);
        textViewArr[2].setText(g4bVar.j);
        textViewArr[3].setText(g4bVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(g4bVar.c);
        textViewArr2[0].setTag(Integer.valueOf(g4bVar.d ? pqb.x6 : pqb.p7));
        textViewArr2[1].setText(g4bVar.g);
        textViewArr2[1].setTag(Integer.valueOf(g4bVar.h ? pqb.x6 : pqb.p7));
        textViewArr2[2].setText(g4bVar.k);
        textViewArr2[2].setTag(Integer.valueOf(g4bVar.l ? pqb.x6 : pqb.p7));
        textViewArr2[3].setText(g4bVar.o);
        textViewArr2[3].setTag(Integer.valueOf(g4bVar.p ? pqb.x6 : pqb.p7));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(g4bVar.a);
        textViewArr3[1].setText(g4bVar.e);
        textViewArr3[2].setText(g4bVar.i);
        textViewArr3[3].setText(g4bVar.m);
        updateColors();
    }

    @Override // hqb
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 == null || (textViewArr = this.b) == null || (textViewArr2 = this.c) == null) {
            return;
        }
        for (int i = 0; i < textViewArr3.length; i++) {
            TextView textView = textViewArr3[i];
            int i2 = pqb.G6;
            textView.setTextColor(pqb.w0(null, i2, false));
            textViewArr2[i].setTextColor(pqb.w0(null, pqb.z6, false));
            Integer num = (Integer) textViewArr[i].getTag();
            if (num != null) {
                textViewArr[i].setTextColor(pqb.w0(null, num.intValue(), false));
            } else {
                textViewArr[i].setTextColor(pqb.w0(null, i2, false));
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
