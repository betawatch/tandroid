// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fff extends c4 implements dj9 {
    public static final Parcelable.Creator<fff> CREATOR = new laf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // dj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.p(parcel, 2, this.b);
        y3f.m(parcel, 3, this.c);
        y3f.s(parcel, r);
    }
}
