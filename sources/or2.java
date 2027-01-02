// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class or2 extends pr2 {
    public final double d;
    public final double e;
    public final double f;
    public final double g;
    public final int h;
    public volatile double i;

    public or2(String str, double d, double d2, double d3, double d4, int i) {
        super(str);
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = i;
        this.i = d;
    }

    @Override // pr2
    public final boolean b(SharedPreferences.Editor editor, e7c e7cVar) {
        if (!(e7cVar instanceof i7c)) {
            return false;
        }
        double d = ((i7c) e7cVar).value;
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return false;
        }
        double max = Math.max(this.e, Math.min(this.f, d));
        if (max == this.i || Math.abs(max - this.i) < this.g) {
            return false;
        }
        this.i = max;
        editor.putLong(e(), Double.doubleToRawLongBits(max));
        return true;
    }

    @Override // pr2
    public final boolean c(SharedPreferences.Editor editor) {
        if (this.h != 2) {
            return false;
        }
        double d = this.i;
        double d2 = this.d;
        if (d == d2) {
            return false;
        }
        this.i = d2;
        editor.remove(e());
        return true;
    }

    @Override // pr2
    public final void d(SharedPreferences sharedPreferences) {
        if (!sharedPreferences.contains(e())) {
            this.i = this.d;
            return;
        }
        try {
            try {
                this.i = Math.max(this.e, Math.min(this.f, Double.longBitsToDouble(sharedPreferences.getLong(e(), 0L))));
            } catch (ClassCastException e) {
                xc4.g(e, true);
                this.i = this.d;
            }
        } catch (ClassCastException unused) {
            this.i = Math.max(this.e, Math.min(this.f, sharedPreferences.getFloat(e(), (float) this.d)));
        }
    }

    public final String toString() {
        return this.a + "=" + this.i;
    }
}
