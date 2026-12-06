// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r7 {
    public final byte a;
    public byte b;
    public int c;
    public d99 d;
    public CharSequence e;
    public boolean f;
    public View g;
    public dq1 h;
    public byte i;
    public View j;
    public aq1 k;
    public byte l = 0;
    public byte m = 0;
    public Integer n;
    public Integer o;

    /* JADX WARN: Multi-variable type inference failed */
    public r7(int i) {
        this.a = i;
    }

    public final void a(int i, int i2) {
        Integer num = this.n;
        if (num == null || this.o == null || num.intValue() != i || this.o.intValue() != i2) {
            this.n = Integer.valueOf(i);
            this.o = Integer.valueOf(i2);
            View view = this.j;
            if (view instanceof c8) {
                ((c8) view).d(i, i2);
            }
        }
    }

    public final void b(int i) {
        if (i != this.c) {
            this.c = i;
            View view = this.j;
            if (view instanceof c8) {
                ((c8) view).setIcon(i);
            }
        }
    }

    public final void c(aq1 aq1Var) {
        this.k = aq1Var;
        View view = this.j;
        if (view != null) {
            view.setOnClickListener(aq1Var);
        }
    }

    public final void d(CharSequence charSequence) {
        this.e = charSequence;
        View view = this.j;
        if (view instanceof c8) {
            ((c8) view).setText(charSequence);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i) {
        this.l = i;
        View view = this.j;
        if (view != null) {
            view.setVisibility(i);
        }
    }
}
