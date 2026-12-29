// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tig extends c4 {
    public static final Parcelable.Creator<tig> CREATOR = new mfg((byte) 24);
    public final nkg a;
    public final int b;
    public final int c;
    public final int d;

    public tig(nkg nkgVar, int i, int i2, int i3) {
        this.a = nkgVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ci1 ci1Var) {
        nkg nkgVar = this.a;
        int i = this.b;
        if (i == 1) {
            ci1Var.a(nkgVar);
            return;
        }
        if (i == 2) {
            ci1Var.b(nkgVar);
            return;
        }
        if (i == 3) {
            ci1Var.c(nkgVar);
        } else {
            if (i == 4) {
                ci1Var.d(nkgVar);
                return;
            }
            Log.w("ChannelEventParcelable", "Unknown type: " + i);
        }
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        String num = i != 1 ? i != 2 ? i != 3 ? i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED" : "INPUT_CLOSED" : "CHANNEL_CLOSED" : "CHANNEL_OPENED";
        int i2 = this.c;
        String num2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? Integer.toString(i2) : "CLOSE_REASON_LOCAL_CLOSE" : "CLOSE_REASON_REMOTE_CLOSE" : "CLOSE_REASON_DISCONNECTED" : "CLOSE_REASON_NORMAL";
        StringBuilder n = mob.n("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        n.append(num2);
        n.append(", appErrorCode=");
        n.append(this.d);
        n.append("]");
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }
}
