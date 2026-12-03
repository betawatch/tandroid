// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ced extends c4 implements tj9 {
    public static final Parcelable.Creator<ced> CREATOR = new jcd((byte) 10);
    public final ArrayList a;
    public final String b;

    public ced(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // tj9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.n(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.s(parcel, r);
    }
}
