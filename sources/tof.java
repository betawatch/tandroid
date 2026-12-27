// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tof extends c4 {
    public static final Parcelable.Creator<tof> CREATOR = new klf((byte) 24);
    public final mqf a;
    public final int b;
    public final int c;
    public final int d;

    public tof(mqf mqfVar, int i, int i2, int i3) {
        this.a = mqfVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(mj1 mj1Var) {
        mqf mqfVar = this.a;
        int i = this.b;
        if (i == 1) {
            mj1Var.a(mqfVar);
            return;
        }
        if (i == 2) {
            mj1Var.b(mqfVar);
            return;
        }
        if (i == 3) {
            mj1Var.c(mqfVar);
        } else {
            if (i == 4) {
                mj1Var.d(mqfVar);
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
        StringBuilder m = ayb.m("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        m.append(num2);
        m.append(", appErrorCode=");
        m.append(this.d);
        m.append("]");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }
}
