// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g56 extends c4 {
    public static final Parcelable.Creator<g56> CREATOR = new cqf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.h(parcel, 2, this.a);
        hkf.l(parcel, 4, this.b);
        hkf.l(parcel, 5, this.c);
        hkf.h(parcel, 6, this.d);
        boolean z = this.e;
        hkf.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.l(parcel, 8, this.f);
        hkf.s(parcel, r);
    }
}
