// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r7 {
    public final byte a;
    public byte b;
    public int c;
    public ia9 d;
    public CharSequence e;
    public boolean f;
    public View g;
    public iq1 h;
    public byte i;
    public View j;
    public fq1 k;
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

    public final void c(fq1 fq1Var) {
        this.k = fq1Var;
        View view = this.j;
        if (view != null) {
            view.setOnClickListener(fq1Var);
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
