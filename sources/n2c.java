// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum n2c implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("present"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("supported"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("not-supported");

    public static final Parcelable.Creator<n2c> CREATOR = new ind((byte) 8);
    public final String a;

    n2c(String str) {
        this.a = str;
    }

    public static n2c a(String str) {
        for (n2c n2cVar : values()) {
            if (str.equals(n2cVar.a)) {
                return n2cVar;
            }
        }
        throw new o2c(bh4.y("TokenBindingStatus ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
