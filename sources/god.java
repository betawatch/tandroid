// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class god extends c4 {
    public static final Parcelable.Creator<god> CREATOR = new vkd((byte) 24);
    public final zpd a;
    public final int b;
    public final int c;
    public final int d;

    public god(zpd zpdVar, int i, int i2, int i3) {
        this.a = zpdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ph1 ph1Var) {
        zpd zpdVar = this.a;
        int i = this.b;
        if (i == 1) {
            ph1Var.a(zpdVar);
            return;
        }
        if (i == 2) {
            ph1Var.b(zpdVar);
            return;
        }
        if (i == 3) {
            ph1Var.c(zpdVar);
        } else {
            if (i == 4) {
                ph1Var.d(zpdVar);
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
        StringBuilder l = utb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
