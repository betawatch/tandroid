// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qkf extends c4 implements gn9 {
    public static final Parcelable.Creator<qkf> CREATOR = new wff(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // gn9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.p(parcel, 2, this.b);
        q9f.m(parcel, 3, this.c);
        q9f.s(parcel, r);
    }
}
