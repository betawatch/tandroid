// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum t64 implements Parcelable {
    b(9),
    c(11),
    d(18),
    e(19),
    f(20),
    h(23),
    n(27),
    r(28),
    s(29),
    w(30),
    x(35),
    y(36);

    public static final Parcelable.Creator<t64> CREATOR = new erf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    t64(int i) {
        this.a = i;
    }

    public static t64 a(int i) {
        for (t64 t64Var : values()) {
            if (i == t64Var.a) {
                return t64Var;
            }
        }
        Locale locale = Locale.US;
        throw new s64(en4.n(i, "Error code ", " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
