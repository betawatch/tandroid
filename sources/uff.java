// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uff extends o9f {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uff(WearAuthListenerService wearAuthListenerService) {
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
            if (yvg.a(this.c).b() && t8h.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!t8h.a(this.c, callingUid)) {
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

    @Override // o9f
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        a8g a8gVar;
        byte b = 23;
        if (i == 13) {
            ofg ofgVar = (ofg) krf.a(parcel, ofg.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                a8gVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                a8gVar = queryLocalInterface instanceof a8g ? (a8g) queryLocalInterface : new a8g(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            krf.b(parcel);
            T(new y15(this, ofgVar, a8gVar, b), "onRequestReceived", ofgVar);
            return true;
        }
        if (i == 14) {
            krf.b(parcel);
            return true;
        }
        byte b2 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) krf.a(parcel, DataHolder.CREATOR);
                krf.b(parcel);
                Runnable xmfVar = new xmf(this, dataHolder);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(xmfVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (ofg) krf.a(parcel, ofg.CREATOR);
                krf.b(parcel);
                T(new dwf(this, obj, z, b2), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (fjg) krf.a(parcel, fjg.CREATOR);
                krf.b(parcel);
                T(new px((Binder) this, obj2, (byte) 17), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (fjg) krf.a(parcel, fjg.CREATOR);
                krf.b(parcel);
                T(new px((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(fjg.CREATOR);
                krf.b(parcel);
                T(new px((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (r6h) krf.a(parcel, r6h.CREATOR);
                krf.b(parcel);
                T(new px(this, obj4, b2), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (enf) krf.a(parcel, enf.CREATOR);
                krf.b(parcel);
                T(new dwf(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (cjf) krf.a(parcel, cjf.CREATOR);
                krf.b(parcel);
                T(new px((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (yrg) krf.a(parcel, yrg.CREATOR);
                krf.b(parcel);
                T(new px((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
