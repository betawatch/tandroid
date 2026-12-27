// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class enf extends c4 {
    public static final Parcelable.Creator<enf> CREATOR = new vjf((byte) 24);
    public final xof a;
    public final int b;
    public final int c;
    public final int d;

    public enf(xof xofVar, int i, int i2, int i3) {
        this.a = xofVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(lj1 lj1Var) {
        xof xofVar = this.a;
        int i = this.b;
        if (i == 1) {
            lj1Var.a(xofVar);
            return;
        }
        if (i == 2) {
            lj1Var.b(xofVar);
            return;
        }
        if (i == 3) {
            lj1Var.c(xofVar);
        } else {
            if (i == 4) {
                lj1Var.d(xofVar);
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
        StringBuilder m = uwb.m("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        m.append(num2);
        m.append(", appErrorCode=");
        m.append(this.d);
        m.append("]");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        s4h.s(parcel, r);
    }
}
