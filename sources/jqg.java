// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jqg extends e4 {
    public static final Parcelable.Creator<jqg> CREATOR = new bng((byte) 24);
    public final dsg a;
    public final int b;
    public final int c;
    public final int d;

    public jqg(dsg dsgVar, int i, int i2, int i3) {
        this.a = dsgVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(nh1 nh1Var) {
        dsg dsgVar = this.a;
        int i = this.b;
        if (i == 1) {
            nh1Var.a(dsgVar);
            return;
        }
        if (i == 2) {
            nh1Var.b(dsgVar);
            return;
        }
        if (i == 3) {
            nh1Var.c(dsgVar);
        } else {
            if (i == 4) {
                nh1Var.d(dsgVar);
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
        StringBuilder o = loa.o("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        o.append(num2);
        o.append(", appErrorCode=");
        o.append(this.d);
        o.append("]");
        return o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }
}
