// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ugd extends c4 implements gn9 {
    public static final Parcelable.Creator<ugd> CREATOR = new vgd((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public ugd(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // gn9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.s(parcel, r);
    }
}
