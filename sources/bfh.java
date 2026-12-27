// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bfh extends c4 implements ru9 {
    public static final Parcelable.Creator<bfh> CREATOR = new gah(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // ru9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.p(parcel, 2, this.b);
        s4h.m(parcel, 3, this.c);
        s4h.s(parcel, r);
    }
}
