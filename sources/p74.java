// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum p74 implements Parcelable {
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

    public static final Parcelable.Creator<p74> CREATOR = new nvf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    p74(int i) {
        this.a = i;
    }

    public static p74 a(int i) {
        for (p74 p74Var : values()) {
            if (i == p74Var.a) {
                return p74Var;
            }
        }
        Locale locale = Locale.US;
        throw new o74(io4.n(i, "Error code ", " is not supported"));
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
