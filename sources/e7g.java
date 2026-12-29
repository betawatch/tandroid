// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e7g extends c4 implements do9 {
    public static final Parcelable.Creator<e7g> CREATOR = new f7g((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public e7g(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // do9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.k(parcel, 3, this.c, i);
        n0i.s(parcel, r);
    }
}
