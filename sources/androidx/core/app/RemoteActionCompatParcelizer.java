package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(vlc vlcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        xlc xlcVar = remoteActionCompat.a;
        boolean z = true;
        if (vlcVar.e(1)) {
            xlcVar = vlcVar.h();
        }
        remoteActionCompat.a = (IconCompat) xlcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (vlcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((wlc) vlcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (vlcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((wlc) vlcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) vlcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (vlcVar.e(5)) {
            z2 = ((wlc) vlcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!vlcVar.e(6)) {
            z = z3;
        } else if (((wlc) vlcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, vlc vlcVar) {
        vlcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        vlcVar.i(1);
        vlcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        vlcVar.i(2);
        Parcel parcel = ((wlc) vlcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        vlcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        vlcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        vlcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        vlcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
