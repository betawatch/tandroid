// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fod extends c4 {
    public static final Parcelable.Creator<fod> CREATOR = new ukd((byte) 24);
    public final ypd a;
    public final int b;
    public final int c;
    public final int d;

    public fod(ypd ypdVar, int i, int i2, int i3) {
        this.a = ypdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ph1 ph1Var) {
        ypd ypdVar = this.a;
        int i = this.b;
        if (i == 1) {
            ph1Var.a(ypdVar);
            return;
        }
        if (i == 2) {
            ph1Var.b(ypdVar);
            return;
        }
        if (i == 3) {
            ph1Var.c(ypdVar);
        } else {
            if (i == 4) {
                ph1Var.d(ypdVar);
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
        StringBuilder l = ttb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        v4f.s(parcel, r);
    }
}
