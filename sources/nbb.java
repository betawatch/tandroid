// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nbb extends LinearLayout implements rle {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public nbb(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout j = y69.j(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout j2 = y69.j(context, 1);
                LinearLayout j3 = y69.j(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(nm.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(nm.M(4.0f), 0, 0, 0);
                j3.addView(this.a[i5]);
                j3.addView(this.b[i5]);
                j2.addView(j3);
                j2.addView(this.c[i5]);
                j.addView(j2, euh.l(1.0f, -1, -2));
            }
            addView(j, euh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(pbb pbbVar) {
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(pbbVar.b);
        textViewArr[1].setText(pbbVar.f);
        textViewArr[2].setText(pbbVar.j);
        textViewArr[3].setText(pbbVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(pbbVar.c);
        textViewArr2[0].setTag(Integer.valueOf(pbbVar.d ? yle.r6 : yle.j7));
        textViewArr2[1].setText(pbbVar.g);
        textViewArr2[1].setTag(Integer.valueOf(pbbVar.h ? yle.r6 : yle.j7));
        textViewArr2[2].setText(pbbVar.k);
        textViewArr2[2].setTag(Integer.valueOf(pbbVar.l ? yle.r6 : yle.j7));
        textViewArr2[3].setText(pbbVar.o);
        textViewArr2[3].setTag(Integer.valueOf(pbbVar.p ? yle.r6 : yle.j7));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(pbbVar.a);
        textViewArr3[1].setText(pbbVar.e);
        textViewArr3[2].setText(pbbVar.i);
        textViewArr3[3].setText(pbbVar.m);
        updateColors();
    }

    @Override // rle
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 == null || (textViewArr = this.b) == null || (textViewArr2 = this.c) == null) {
            return;
        }
        for (int i = 0; i < textViewArr3.length; i++) {
            TextView textView = textViewArr3[i];
            int i2 = yle.A6;
            textView.setTextColor(yle.v0(null, i2, false));
            textViewArr2[i].setTextColor(yle.v0(null, yle.t6, false));
            Integer num = (Integer) textViewArr[i].getTag();
            if (num != null) {
                textViewArr[i].setTextColor(yle.v0(null, num.intValue(), false));
            } else {
                textViewArr[i].setTextColor(yle.v0(null, i2, false));
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
