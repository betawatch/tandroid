// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum q74 implements Parcelable {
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

    public static final Parcelable.Creator<q74> CREATOR = new rvf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    q74(int i) {
        this.a = i;
    }

    public static q74 a(int i) {
        for (q74 q74Var : values()) {
            if (i == q74Var.a) {
                return q74Var;
            }
        }
        Locale locale = Locale.US;
        throw new p74(jo4.n(i, "Error code ", " is not supported"));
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
