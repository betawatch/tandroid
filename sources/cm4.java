// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cm4 extends la {
    public CharSequence c;
    public sj7 d;
    public i0c e;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cm4)) {
            return false;
        }
        cm4 cm4Var = (cm4) obj;
        int i = cm4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, cm4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            sj7 sj7Var = this.d;
            boolean z = sj7Var == null;
            sj7 sj7Var2 = cm4Var.d;
            if (z != (sj7Var2 == null)) {
                return false;
            }
            if (sj7Var != null && sj7Var.a != sj7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            i0c i0cVar = this.e;
            boolean z2 = i0cVar == null;
            i0c i0cVar2 = cm4Var.e;
            if (z2 != (i0cVar2 == null)) {
                return false;
            }
            if (i0cVar != null && i0cVar.filter.id != i0cVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}
