// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class twd extends oqd {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public twd(WearAuthListenerService wearAuthListenerService) {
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
            if (ycf.a(this.c).b() && mpf.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!mpf.a(this.c, callingUid)) {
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

    @Override // oqd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        zoe zoeVar;
        byte b = 23;
        if (i == 13) {
            owe oweVar = (owe) j8e.a(parcel, owe.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                zoeVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                zoeVar = queryLocalInterface instanceof zoe ? (zoe) queryLocalInterface : new zoe(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            j8e.b(parcel);
            T(new d25(this, oweVar, zoeVar, b), "onRequestReceived", oweVar);
            return true;
        }
        if (i == 14) {
            j8e.b(parcel);
            return true;
        }
        byte b2 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) j8e.a(parcel, DataHolder.CREATOR);
                j8e.b(parcel);
                Runnable w3eVar = new w3e(this, dataHolder);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(w3eVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (owe) j8e.a(parcel, owe.CREATOR);
                j8e.b(parcel);
                T(new dde(this, obj, z, b2), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (f0f) j8e.a(parcel, f0f.CREATOR);
                j8e.b(parcel);
                T(new rx((Binder) this, obj2, (byte) 17), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (f0f) j8e.a(parcel, f0f.CREATOR);
                j8e.b(parcel);
                T(new rx((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(f0f.CREATOR);
                j8e.b(parcel);
                T(new rx((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (qnf) j8e.a(parcel, qnf.CREATOR);
                j8e.b(parcel);
                T(new rx(this, obj4, b2), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (d4e) j8e.a(parcel, d4e.CREATOR);
                j8e.b(parcel);
                T(new dde(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (b0e) j8e.a(parcel, b0e.CREATOR);
                j8e.b(parcel);
                T(new rx((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (y8f) j8e.a(parcel, y8f.CREATOR);
                j8e.b(parcel);
                T(new rx((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
