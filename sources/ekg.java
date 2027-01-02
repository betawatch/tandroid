// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ekg extends e4 {
    public static final Parcelable.Creator<ekg> CREATOR = new jig((byte) 18);
    public final String a;

    public ekg(String str) {
        c7i.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ekg) {
            return this.a.equals(((ekg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.s(parcel, r);
    }
}
