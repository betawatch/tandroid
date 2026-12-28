// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p7g extends n1g {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7g(WearAuthListenerService wearAuthListenerService) {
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
            if (unh.a(this.c).b() && e1i.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!e1i.a(this.c, callingUid)) {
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

    @Override // n1g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        wzg wzgVar;
        byte b = 23;
        if (i == 13) {
            l7h l7hVar = (l7h) hjg.a(parcel, l7h.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                wzgVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                wzgVar = queryLocalInterface instanceof wzg ? (wzg) queryLocalInterface : new wzg(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            hjg.b(parcel);
            T(new zx4(this, l7hVar, wzgVar, b), "onRequestReceived", l7hVar);
            return true;
        }
        if (i == 14) {
            hjg.b(parcel);
            return true;
        }
        byte b2 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) hjg.a(parcel, DataHolder.CREATOR);
                hjg.b(parcel);
                Runnable u5gVar = new u5g(this, dataHolder);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(u5gVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (l7h) hjg.a(parcel, l7h.CREATOR);
                hjg.b(parcel);
                T(new zng(this, obj, z, b2), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (cbh) hjg.a(parcel, cbh.CREATOR);
                hjg.b(parcel);
                T(new bx((Binder) this, obj2, (byte) 17), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (cbh) hjg.a(parcel, cbh.CREATOR);
                hjg.b(parcel);
                T(new bx((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(cbh.CREATOR);
                hjg.b(parcel);
                T(new bx((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (nyh) hjg.a(parcel, nyh.CREATOR);
                hjg.b(parcel);
                T(new bx(this, obj4, b2), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (zeg) hjg.a(parcel, zeg.CREATOR);
                hjg.b(parcel);
                T(new zng(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (yag) hjg.a(parcel, yag.CREATOR);
                hjg.b(parcel);
                T(new bx((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (ujh) hjg.a(parcel, ujh.CREATOR);
                hjg.b(parcel);
                T(new bx((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
