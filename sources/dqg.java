// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dqg extends e4 {
    public static final Parcelable.Creator<dqg> CREATOR = new wmg((byte) 24);
    public final wrg a;
    public final int b;
    public final int c;
    public final int d;

    public dqg(wrg wrgVar, int i, int i2, int i3) {
        this.a = wrgVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(hh1 hh1Var) {
        wrg wrgVar = this.a;
        int i = this.b;
        if (i == 1) {
            hh1Var.a(wrgVar);
            return;
        }
        if (i == 2) {
            hh1Var.b(wrgVar);
            return;
        }
        if (i == 3) {
            hh1Var.c(wrgVar);
        } else {
            if (i == 4) {
                hh1Var.d(wrgVar);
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
        StringBuilder n = dja.n("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        n.append(num2);
        n.append(", appErrorCode=");
        n.append(this.d);
        n.append("]");
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        c9i.s(parcel, r);
    }
}
