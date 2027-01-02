// default package

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qeg extends e4 implements ve9 {
    public static final Parcelable.Creator<qeg> CREATOR = new reg((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public qeg(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // ve9
    public final Status a() {
        return this.b == 0 ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9i.k(parcel, 3, this.c, i);
        c9i.s(parcel, r);
    }
}
