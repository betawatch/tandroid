package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(m9f m9fVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        o9f o9fVar = remoteActionCompat.a;
        boolean z = true;
        if (m9fVar.e(1)) {
            o9fVar = m9fVar.h();
        }
        remoteActionCompat.a = (IconCompat) o9fVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (m9fVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((n9f) m9fVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (m9fVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((n9f) m9fVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) m9fVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (m9fVar.e(5)) {
            z2 = ((n9f) m9fVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!m9fVar.e(6)) {
            z = z3;
        } else if (((n9f) m9fVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, m9f m9fVar) {
        m9fVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        m9fVar.i(1);
        m9fVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        m9fVar.i(2);
        Parcel parcel = ((n9f) m9fVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        m9fVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        m9fVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        m9fVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        m9fVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
