// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum s64 implements Parcelable {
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

    public static final Parcelable.Creator<s64> CREATOR = new frf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    s64(int i) {
        this.a = i;
    }

    public static s64 a(int i) {
        for (s64 s64Var : values()) {
            if (i == s64Var.a) {
                return s64Var;
            }
        }
        Locale locale = Locale.US;
        throw new r64(jg4.n(i, "Error code ", " is not supported"));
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
