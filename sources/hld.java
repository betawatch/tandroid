// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_getProfileWidgetPublicData;
import org.telegram.tlgen.TLMethod_messages_getWidgetPublicData;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class hld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hld(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        dnd dndVar;
        TLMethod_messages_getWidgetPublicData tLMethod_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                dld dldVar = (dld) obj;
                cn.h3(new cld(dldVar.a, dldVar.b, b2), 500L);
                return;
            case 1:
                gnd.s((dnd) obj);
                return;
            case 2:
                fnd fndVar = (fnd) obj;
                int i = fndVar.a;
                long j = fndVar.c;
                for (dnd dndVar2 : gnd.a.values()) {
                    if (dndVar2.b == i && !dndVar2.k && dndVar2.z != 0) {
                        if (j != 0) {
                            dndVar = (dndVar2.o && dndVar2.n == j) ? dndVar2 : null;
                        } else if (dndVar2.l == fndVar.b && dndVar2.d > 0) {
                        }
                        if (dndVar != null) {
                            gnd.E();
                            return;
                        }
                        int i2 = dndVar.b;
                        if (j != 0) {
                            TLMethod_bots_getProfileWidgetPublicData tLMethod_bots_getProfileWidgetPublicData = new TLMethod_bots_getProfileWidgetPublicData();
                            tLMethod_bots_getProfileWidgetPublicData.bot = cq7.w1(i2).s1(j);
                            tLMethod_bots_getProfileWidgetPublicData.hash = fndVar.d;
                            tLMethod_messages_getWidgetPublicData = tLMethod_bots_getProfileWidgetPublicData;
                        } else {
                            TLMethod_messages_getWidgetPublicData tLMethod_messages_getWidgetPublicData2 = new TLMethod_messages_getWidgetPublicData();
                            tLMethod_messages_getWidgetPublicData2.peer = cq7.w1(i2).n1(dndVar.c);
                            tLMethod_messages_getWidgetPublicData2.msg_id = dndVar.d;
                            tLMethod_messages_getWidgetPublicData2.hash = fndVar.d;
                            tLMethod_messages_getWidgetPublicData = tLMethod_messages_getWidgetPublicData2;
                        }
                        fndVar.f = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getWidgetPublicData, new aja(fndVar, (byte) 28));
                        return;
                    }
                }
                if (dndVar != null) {
                }
                break;
            case 3:
                jnd jndVar = (jnd) obj;
                synchronized (jndVar.H.a) {
                    if (!jndVar.n && jndVar.e <= 0) {
                        if (jndVar.H.s() <= 1) {
                            x xVar = jndVar.H;
                            if (xVar.k) {
                                break;
                            }
                        }
                        jndVar.H.p(jndVar);
                        jndVar.H.w();
                        return;
                    }
                    return;
                }
            case 4:
                ypd ypdVar = (ypd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + ypdVar.a.getAction() + " finishing.");
                ypdVar.b.trySetResult(null);
                return;
            default:
                fld fldVar = (fld) obj;
                ((d9a) fldVar.e).i(new bfd(fldVar, (byte) 10));
                return;
        }
    }
}
