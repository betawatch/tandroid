// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum sb4 implements Parcelable {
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

    public static final Parcelable.Creator<sb4> CREATOR = new j8g(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    sb4(int i) {
        this.a = i;
    }

    public static sb4 a(int i) {
        for (sb4 sb4Var : values()) {
            if (i == sb4Var.a) {
                return sb4Var;
            }
        }
        Locale locale = Locale.US;
        throw new rb4(rl4.p(i, "Error code ", " is not supported"));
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
