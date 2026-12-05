// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    public static final Parcelable.Creator<s64> CREATOR = new tsf(7);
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
        throw new r64(tg4.o(i, "Error code ", " is not supported"));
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
