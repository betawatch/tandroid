// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tig extends tcg {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tig(WearAuthListenerService wearAuthListenerService) {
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
            if (vyh.a(this.c).b() && tei.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!tei.a(this.c, callingUid)) {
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

    @Override // tcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        xah xahVar;
        byte b = 23;
        if (i == 13) {
            mih mihVar = (mih) jug.a(parcel, mih.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                xahVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                xahVar = queryLocalInterface instanceof xah ? (xah) queryLocalInterface : new xah(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            jug.b(parcel);
            T(new qt4(this, mihVar, xahVar, b), "onRequestReceived", mihVar);
            return true;
        }
        if (i == 14) {
            jug.b(parcel);
            return true;
        }
        byte b2 = 17;
        byte b3 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) jug.a(parcel, DataHolder.CREATOR);
                jug.b(parcel);
                Runnable g9gVar = new g9g(this, dataHolder, b2);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(g9gVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (mih) jug.a(parcel, mih.CREATOR);
                jug.b(parcel);
                T(new azg(this, obj, z, b3), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (dmh) jug.a(parcel, dmh.CREATOR);
                jug.b(parcel);
                T(new yw(this, obj2, b2), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (dmh) jug.a(parcel, dmh.CREATOR);
                jug.b(parcel);
                T(new yw((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(dmh.CREATOR);
                jug.b(parcel);
                T(new yw((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (p9i) jug.a(parcel, p9i.CREATOR);
                jug.b(parcel);
                T(new yw(this, obj4, b3), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (dqg) jug.a(parcel, dqg.CREATOR);
                jug.b(parcel);
                T(new azg(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (dmg) jug.a(parcel, dmg.CREATOR);
                jug.b(parcel);
                T(new yw((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (vuh) jug.a(parcel, vuh.CREATOR);
                jug.b(parcel);
                T(new yw((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
