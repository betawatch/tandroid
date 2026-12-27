// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum lb4 implements Parcelable {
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

    public static final Parcelable.Creator<lb4> CREATOR = new bqh(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    lb4(int i) {
        this.a = i;
    }

    public static lb4 a(int i) {
        for (lb4 lb4Var : values()) {
            if (i == lb4Var.a) {
                return lb4Var;
            }
        }
        Locale locale = Locale.US;
        throw new kb4(jl4.p(i, "Error code ", " is not supported"));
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
