// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jhf extends dbf {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jhf(WearAuthListenerService wearAuthListenerService) {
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
            if (nxg.a(this.c).b() && hah.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!hah.a(this.c, callingUid)) {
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

    @Override // dbf
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        o9g o9gVar;
        byte b = 23;
        if (i == 13) {
            dhg dhgVar = (dhg) zsf.a(parcel, dhg.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                o9gVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                o9gVar = queryLocalInterface instanceof o9g ? (o9g) queryLocalInterface : new o9g(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            zsf.b(parcel);
            T(new z15(this, dhgVar, o9gVar, b), "onRequestReceived", dhgVar);
            return true;
        }
        if (i == 14) {
            zsf.b(parcel);
            return true;
        }
        byte b2 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) zsf.a(parcel, DataHolder.CREATOR);
                zsf.b(parcel);
                Runnable mofVar = new mof(this, dataHolder);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(mofVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (dhg) zsf.a(parcel, dhg.CREATOR);
                zsf.b(parcel);
                T(new sxf(this, obj, z, b2), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (ukg) zsf.a(parcel, ukg.CREATOR);
                zsf.b(parcel);
                T(new px((Binder) this, obj2, (byte) 17), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (ukg) zsf.a(parcel, ukg.CREATOR);
                zsf.b(parcel);
                T(new px((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(ukg.CREATOR);
                zsf.b(parcel);
                T(new px((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (g8h) zsf.a(parcel, g8h.CREATOR);
                zsf.b(parcel);
                T(new px(this, obj4, b2), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (tof) zsf.a(parcel, tof.CREATOR);
                zsf.b(parcel);
                T(new sxf(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (rkf) zsf.a(parcel, rkf.CREATOR);
                zsf.b(parcel);
                T(new px((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (ntg) zsf.a(parcel, ntg.CREATOR);
                zsf.b(parcel);
                T(new px((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
