// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class l66 extends c4 {
    public static final Parcelable.Creator<l66> CREATOR = new grf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.h(parcel, 2, this.a);
        nlf.l(parcel, 4, this.b);
        nlf.l(parcel, 5, this.c);
        nlf.h(parcel, 6, this.d);
        boolean z = this.e;
        nlf.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.l(parcel, 8, this.f);
        nlf.s(parcel, r);
    }
}
