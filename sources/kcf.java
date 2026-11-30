// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kcf extends c4 implements sg9 {
    public static final Parcelable.Creator<kcf> CREATOR = new q7f(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // sg9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.p(parcel, 2, this.b);
        a1f.m(parcel, 3, this.c);
        a1f.s(parcel, r);
    }
}
