// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c4d extends c4 {
    public static final Parcelable.Creator<c4d> CREATOR = new wff((byte) 9);
    public String a;
    public String b;
    public a2c c;
    public alc d;
    public alc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.k(parcel, 4, this.c, i);
        q9f.k(parcel, 5, this.d, i);
        q9f.k(parcel, 6, this.e, i);
        q9f.s(parcel, r);
    }
}
