// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uad extends c4 implements ch9 {
    public static final Parcelable.Creator<uad> CREATOR = new b9d((byte) 10);
    public final ArrayList a;
    public final String b;

    public uad(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // ch9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.n(parcel, 1, this.a);
        m1f.l(parcel, 2, this.b);
        m1f.s(parcel, r);
    }
}
