// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bmd extends c4 {
    public static final Parcelable.Creator<bmd> CREATOR = new rid((byte) 24);
    public final und a;
    public final int b;
    public final int c;
    public final int d;

    public bmd(und undVar, int i, int i2, int i3) {
        this.a = undVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(qg1 qg1Var) {
        und undVar = this.a;
        int i = this.b;
        if (i == 1) {
            qg1Var.a(undVar);
            return;
        }
        if (i == 2) {
            qg1Var.b(undVar);
            return;
        }
        if (i == 3) {
            qg1Var.c(undVar);
        } else {
            if (i == 4) {
                qg1Var.d(undVar);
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
        StringBuilder m = irb.m("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        m.append(num2);
        m.append(", appErrorCode=");
        m.append(this.d);
        m.append("]");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }
}
