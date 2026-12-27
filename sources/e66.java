// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e66 extends c4 {
    public static final Parcelable.Creator<e66> CREATOR = new gah((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.h(parcel, 2, this.a);
        s4h.l(parcel, 4, this.b);
        s4h.l(parcel, 5, this.c);
        s4h.h(parcel, 6, this.d);
        boolean z = this.e;
        s4h.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        s4h.l(parcel, 8, this.f);
        s4h.s(parcel, r);
    }
}
