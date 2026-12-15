// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a06 extends c4 {
    public static final Parcelable.Creator<a06> CREATOR = new sff((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.h(parcel, 2, this.a);
        m9f.l(parcel, 4, this.b);
        m9f.l(parcel, 5, this.c);
        m9f.h(parcel, 6, this.d);
        boolean z = this.e;
        m9f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.l(parcel, 8, this.f);
        m9f.s(parcel, r);
    }
}
