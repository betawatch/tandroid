// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fgf extends c4 implements tj9 {
    public static final Parcelable.Creator<fgf> CREATOR = new lbf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // tj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.p(parcel, 2, this.b);
        w4f.m(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
