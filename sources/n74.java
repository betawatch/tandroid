// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum n74 implements Parcelable {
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

    public static final Parcelable.Creator<n74> CREATOR = new dvf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    n74(int i) {
        this.a = i;
    }

    public static n74 a(int i) {
        for (n74 n74Var : values()) {
            if (i == n74Var.a) {
                return n74Var;
            }
        }
        Locale locale = Locale.US;
        throw new m74(go4.n(i, "Error code ", " is not supported"));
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
