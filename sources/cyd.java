// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cyd extends xrd {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyd(WearAuthListenerService wearAuthListenerService) {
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
            if (hef.a(this.c).b() && uqf.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!uqf.a(this.c, callingUid)) {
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

    @Override // xrd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        iqe iqeVar;
        byte b = 23;
        if (i == 13) {
            xxe xxeVar = (xxe) s9e.a(parcel, xxe.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                iqeVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                iqeVar = queryLocalInterface instanceof iqe ? (iqe) queryLocalInterface : new iqe(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            s9e.b(parcel);
            T(new f25(this, xxeVar, iqeVar, b), "onRequestReceived", xxeVar);
            return true;
        }
        if (i == 14) {
            s9e.b(parcel);
            return true;
        }
        byte b2 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) s9e.a(parcel, DataHolder.CREATOR);
                s9e.b(parcel);
                Runnable f5eVar = new f5e(this, dataHolder);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(f5eVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (xxe) s9e.a(parcel, xxe.CREATOR);
                s9e.b(parcel);
                T(new mee(this, obj, z, b2), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (o1f) s9e.a(parcel, o1f.CREATOR);
                s9e.b(parcel);
                T(new rx((Binder) this, obj2, (byte) 17), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (o1f) s9e.a(parcel, o1f.CREATOR);
                s9e.b(parcel);
                T(new rx((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(o1f.CREATOR);
                s9e.b(parcel);
                T(new rx((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (zof) s9e.a(parcel, zof.CREATOR);
                s9e.b(parcel);
                T(new rx(this, obj4, b2), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (m5e) s9e.a(parcel, m5e.CREATOR);
                s9e.b(parcel);
                T(new mee(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (k1e) s9e.a(parcel, k1e.CREATOR);
                s9e.b(parcel);
                T(new rx((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (haf) s9e.a(parcel, haf.CREATOR);
                s9e.b(parcel);
                T(new rx((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
