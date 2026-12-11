// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lqd extends c4 {
    public static final Parcelable.Creator<lqd> CREATOR = new bnd((byte) 24);
    public final fsd a;
    public final int b;
    public final int c;
    public final int d;

    public lqd(fsd fsdVar, int i, int i2, int i3) {
        this.a = fsdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(xh1 xh1Var) {
        fsd fsdVar = this.a;
        int i = this.b;
        if (i == 1) {
            xh1Var.a(fsdVar);
            return;
        }
        if (i == 2) {
            xh1Var.b(fsdVar);
            return;
        }
        if (i == 3) {
            xh1Var.c(fsdVar);
        } else {
            if (i == 4) {
                xh1Var.d(fsdVar);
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
        StringBuilder l = gwb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }
}
