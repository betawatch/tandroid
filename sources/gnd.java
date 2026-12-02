// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gnd extends c4 {
    public static final Parcelable.Creator<gnd> CREATOR = new vjd((byte) 24);
    public final zod a;
    public final int b;
    public final int c;
    public final int d;

    public gnd(zod zodVar, int i, int i2, int i3) {
        this.a = zodVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ch1 ch1Var) {
        zod zodVar = this.a;
        int i = this.b;
        if (i == 1) {
            ch1Var.a(zodVar);
            return;
        }
        if (i == 2) {
            ch1Var.b(zodVar);
            return;
        }
        if (i == 3) {
            ch1Var.c(zodVar);
        } else {
            if (i == 4) {
                ch1Var.d(zodVar);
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
        StringBuilder m = psb.m("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        m.append(num2);
        m.append(", appErrorCode=");
        m.append(this.d);
        m.append("]");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        y3f.s(parcel, r);
    }
}
