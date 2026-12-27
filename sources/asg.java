// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class asg extends c4 {
    public static final Parcelable.Creator<asg> CREATOR = new wrg(13);
    public final String a;
    public final String b;
    public final String c;

    public asg(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return w50.k(uwb.m("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.l(parcel, 2, this.b);
        s4h.l(parcel, 3, this.c);
        s4h.s(parcel, r);
    }
}
