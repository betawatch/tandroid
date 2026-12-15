// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class okf extends c4 implements en9 {
    public static final Parcelable.Creator<okf> CREATOR = new uff(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // en9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.p(parcel, 2, this.b);
        o9f.m(parcel, 3, this.c);
        o9f.s(parcel, r);
    }
}
