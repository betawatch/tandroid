// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum f44 implements Parcelable {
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

    public static final Parcelable.Creator<f44> CREATOR = new vsi(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    f44(int i) {
        this.a = i;
    }

    public static f44 a(int i) {
        for (f44 f44Var : values()) {
            if (i == f44Var.a) {
                return f44Var;
            }
        }
        Locale locale = Locale.US;
        throw new e44(vd4.q(i, "Error code ", " is not supported"));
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
