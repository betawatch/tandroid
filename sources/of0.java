// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class of0 extends c4 {
    public static final Parcelable.Creator<of0> CREATOR = new p2e((byte) 16);
    public sf0 a;
    public String b;
    public String c;
    public tf0[] d;
    public qf0[] e;
    public String[] f;
    public lf0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.o(parcel, 5, this.d, i);
        q6f.o(parcel, 6, this.e, i);
        q6f.m(parcel, 7, this.f);
        q6f.o(parcel, 8, this.h, i);
        q6f.s(parcel, r);
    }
}
