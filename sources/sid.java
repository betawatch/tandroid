// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sid extends c4 {
    public static final Parcelable.Creator<sid> CREATOR = new rgd((byte) 12);
    public final int a;
    public final mv2 b;
    public final djd c;

    public sid(int i, mv2 mv2Var, djd djdVar) {
        this.a = i;
        this.b = mv2Var;
        this.c = djdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 2, this.b, i);
        m9f.k(parcel, 3, this.c, i);
        m9f.s(parcel, r);
    }
}
