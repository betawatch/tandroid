// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum a74 implements Parcelable {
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

    public static final Parcelable.Creator<a74> CREATOR = new stf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    a74(int i) {
        this.a = i;
    }

    public static a74 a(int i) {
        for (a74 a74Var : values()) {
            if (i == a74Var.a) {
                return a74Var;
            }
        }
        Locale locale = Locale.US;
        throw new z64(bh4.n(i, "Error code ", " is not supported"));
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
