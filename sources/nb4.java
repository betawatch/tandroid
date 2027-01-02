// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nb4 extends e4 {
    public static final Parcelable.Creator<nb4> CREATOR = new vsi((byte) 11);
    public final String a;

    public nb4(String str) {
        c7i.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nb4) {
            return this.a.equals(((nb4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return b50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.s(parcel, r);
    }
}
