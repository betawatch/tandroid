// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum la4 implements Parcelable {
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

    public static final Parcelable.Creator<la4> CREATOR = new x5g(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    la4(int i) {
        this.a = i;
    }

    public static la4 a(int i) {
        for (la4 la4Var : values()) {
            if (i == la4Var.a) {
                return la4Var;
            }
        }
        Locale locale = Locale.US;
        throw new ka4(nk4.p(i, "Error code ", " is not supported"));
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
