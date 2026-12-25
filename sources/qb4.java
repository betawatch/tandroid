// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum qb4 implements Parcelable {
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

    public static final Parcelable.Creator<qb4> CREATOR = new a7g(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    qb4(int i) {
        this.a = i;
    }

    public static qb4 a(int i) {
        for (qb4 qb4Var : values()) {
            if (i == qb4Var.a) {
                return qb4Var;
            }
        }
        Locale locale = Locale.US;
        throw new pb4(pl4.p(i, "Error code ", " is not supported"));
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
