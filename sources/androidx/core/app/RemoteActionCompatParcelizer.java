package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(xhc xhcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        zhc zhcVar = remoteActionCompat.a;
        boolean z = true;
        if (xhcVar.e(1)) {
            zhcVar = xhcVar.h();
        }
        remoteActionCompat.a = (IconCompat) zhcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (xhcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((yhc) xhcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (xhcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((yhc) xhcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) xhcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (xhcVar.e(5)) {
            z2 = ((yhc) xhcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!xhcVar.e(6)) {
            z = z3;
        } else if (((yhc) xhcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, xhc xhcVar) {
        xhcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        xhcVar.i(1);
        xhcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        xhcVar.i(2);
        Parcel parcel = ((yhc) xhcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        xhcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        xhcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        xhcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        xhcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
