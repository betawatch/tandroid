// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ovd extends jpd {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovd(WearAuthListenerService wearAuthListenerService) {
        super("com.google.android.gms.wearable.internal.IWearableListener", (byte) 12);
        this.c = wearAuthListenerService;
        this.b = -1;
    }

    public final boolean T(Runnable runnable, String str, Object obj) {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", String.format("%s: %s %s", str, this.c.a.toString(), obj));
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.b) {
            if (ubf.a(this.c).b() && hof.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!hof.a(this.c, callingUid)) {
                    Log.e("WearableLS", "Caller is not GooglePlayServices; caller UID: " + callingUid);
                    return false;
                }
                this.b = callingUid;
            }
        }
        synchronized (this.c.f) {
            WearAuthListenerService wearAuthListenerService = this.c;
            if (wearAuthListenerService.h) {
                return false;
            }
            wearAuthListenerService.b.post(runnable);
            return true;
        }
    }

    @Override // jpd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        tne tneVar;
        byte b = 23;
        if (i == 13) {
            jve jveVar = (jve) d7e.a(parcel, jve.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                tneVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                tneVar = queryLocalInterface instanceof tne ? (tne) queryLocalInterface : new tne(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            d7e.b(parcel);
            T(new a15(this, jveVar, tneVar, b), "onRequestReceived", jveVar);
            return true;
        }
        if (i == 14) {
            d7e.b(parcel);
            return true;
        }
        byte b2 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) d7e.a(parcel, DataHolder.CREATOR);
                d7e.b(parcel);
                Runnable ceeVar = new cee(this, dataHolder);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(ceeVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (jve) d7e.a(parcel, jve.CREATOR);
                d7e.b(parcel);
                T(new vbe(this, obj, z, b2), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (aze) d7e.a(parcel, aze.CREATOR);
                d7e.b(parcel);
                T(new rw((Binder) this, obj2, (byte) 17), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (aze) d7e.a(parcel, aze.CREATOR);
                d7e.b(parcel);
                T(new rw((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(aze.CREATOR);
                d7e.b(parcel);
                T(new rw((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (mmf) d7e.a(parcel, mmf.CREATOR);
                d7e.b(parcel);
                T(new rw(this, obj4, b2), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (x2e) d7e.a(parcel, x2e.CREATOR);
                d7e.b(parcel);
                T(new vbe(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (wyd) d7e.a(parcel, wyd.CREATOR);
                d7e.b(parcel);
                T(new rw((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (u7f) d7e.a(parcel, u7f.CREATOR);
                d7e.b(parcel);
                T(new rw((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
