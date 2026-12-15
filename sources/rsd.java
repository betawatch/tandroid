// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rsd extends c4 {
    public static final Parcelable.Creator<rsd> CREATOR = new hpd((byte) 24);
    public final kud a;
    public final int b;
    public final int c;
    public final int d;

    public rsd(kud kudVar, int i, int i2, int i3) {
        this.a = kudVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ai1 ai1Var) {
        kud kudVar = this.a;
        int i = this.b;
        if (i == 1) {
            ai1Var.a(kudVar);
            return;
        }
        if (i == 2) {
            ai1Var.b(kudVar);
            return;
        }
        if (i == 3) {
            ai1Var.c(kudVar);
        } else {
            if (i == 4) {
                ai1Var.d(kudVar);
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
        StringBuilder l = n4c.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q9f.s(parcel, r);
    }
}
