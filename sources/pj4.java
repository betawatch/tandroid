// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pj4 extends na {
    public CharSequence c;
    public mf7 d;
    public sub e;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pj4)) {
            return false;
        }
        pj4 pj4Var = (pj4) obj;
        int i = pj4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, pj4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            mf7 mf7Var = this.d;
            boolean z = mf7Var == null;
            mf7 mf7Var2 = pj4Var.d;
            if (z != (mf7Var2 == null)) {
                return false;
            }
            if (mf7Var != null && mf7Var.a != mf7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            sub subVar = this.e;
            boolean z2 = subVar == null;
            sub subVar2 = pj4Var.e;
            if (z2 != (subVar2 == null)) {
                return false;
            }
            if (subVar != null && subVar.filter.id != subVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}
