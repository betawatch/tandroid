// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mid extends c4 implements en9 {
    public static final Parcelable.Creator<mid> CREATOR = new tgd((byte) 10);
    public final ArrayList a;
    public final String b;

    public mid(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // en9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.n(parcel, 1, this.a);
        o9f.l(parcel, 2, this.b);
        o9f.s(parcel, r);
    }
}
