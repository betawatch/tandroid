// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ded extends c4 implements tj9 {
    public static final Parcelable.Creator<ded> CREATOR = new kcd((byte) 10);
    public final ArrayList a;
    public final String b;

    public ded(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // tj9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.n(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
