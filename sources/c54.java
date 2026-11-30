// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum c54 implements Parcelable {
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

    public static final Parcelable.Creator<c54> CREATOR = new cpf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    c54(int i) {
        this.a = i;
    }

    public static c54 a(int i) {
        for (c54 c54Var : values()) {
            if (i == c54Var.a) {
                return c54Var;
            }
        }
        Locale locale = Locale.US;
        throw new b54(se4.o(i, "Error code ", " is not supported"));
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
