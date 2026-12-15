// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ckf extends c4 implements an9 {
    public static final Parcelable.Creator<ckf> CREATOR = new iff(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // an9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.p(parcel, 2, this.b);
        c9f.m(parcel, 3, this.c);
        c9f.s(parcel, r);
    }
}
