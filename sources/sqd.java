// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sqd extends c4 {
    public static final Parcelable.Creator<sqd> CREATOR = new ind((byte) 24);
    public final lsd a;
    public final int b;
    public final int c;
    public final int d;

    public sqd(lsd lsdVar, int i, int i2, int i3) {
        this.a = lsdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(zh1 zh1Var) {
        lsd lsdVar = this.a;
        int i = this.b;
        if (i == 1) {
            zh1Var.a(lsdVar);
            return;
        }
        if (i == 2) {
            zh1Var.b(lsdVar);
            return;
        }
        if (i == 3) {
            zh1Var.c(lsdVar);
        } else {
            if (i == 4) {
                zh1Var.d(lsdVar);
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
        StringBuilder l = kwb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
