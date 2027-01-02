// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fb6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fb6(gb6 gb6Var, int i, byte b) {
        this.a = b;
        this.b = gb6Var;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[LOOP:3: B:35:0x00cb->B:36:0x00cd, LOOP_END] */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, bvb bvbVar) {
        int size;
        int i;
        lwb lwbVar;
        switch (this.a) {
            case 0:
                gb6 gb6Var = this.b;
                int i2 = this.c;
                gb6Var.getClass();
                pm.h3(new g56((Object) gb6Var, i2, (Object) tLObject, (Object) bvbVar, (byte) 1));
                break;
            default:
                gb6 gb6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                gb6Var2.I = false;
                if (!(tLObject instanceof k8d)) {
                    if (bvbVar != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(bvbVar.text)) {
                            gb6Var2.w(bvbVar);
                            break;
                        } else {
                            pm.h3(new eb6(gb6Var2, (byte) 7));
                            break;
                        }
                    }
                } else {
                    k8d k8dVar = (k8d) tLObject;
                    rd7.w1(gb6Var2.e).o4(k8dVar.users, false);
                    rd7.w1(gb6Var2.e).h4(k8dVar.chats, false);
                    ArrayList z0 = rd7.z0(k8dVar, m4d.class);
                    int size2 = z0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = z0.get(i4);
                        i4++;
                        gb6Var2.s = ((m4d) obj).call;
                    }
                    pm.h3(new y06(gb6Var2, rd7.A0(k8dVar, q4d.class), (byte) 22));
                    rd7.w1(gb6Var2.e).d4(k8dVar, false);
                    boolean z = gb6Var2.q() || ((lwbVar = gb6Var2.s) != null && lwbVar.rtmp_stream);
                    ArrayList z02 = rd7.z0(k8dVar, r4d.class);
                    int size3 = z02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = z02.get(i5);
                        i5++;
                        r4d r4dVar = (r4d) obj2;
                        if (r4dVar.call.id == gb6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < r4dVar.participants.size()) {
                                    if (pth.n(r4dVar.participants.get(i6).peer) == gb6Var2.b) {
                                        gb6Var2.y = r4dVar.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (gb6Var2.y != null) {
                                ArrayList z03 = rd7.z0(k8dVar, o4d.class);
                                size = z03.size();
                                vpb vpbVar = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = z03.get(i);
                                    i++;
                                    vpbVar = ((o4d) obj3).params;
                                }
                                qm8.r(gb6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                gb6Var2.x = true;
                                if (!gb6Var2.w || !gb6Var2.c()) {
                                    pke pkeVar = new pke();
                                    pkeVar.call = gb6Var2.f;
                                    pkeVar.source = i3;
                                    ConnectionsManager.getInstance(gb6Var2.e).sendRequest(pkeVar, new db6(gb6Var2, b));
                                    break;
                                } else {
                                    gb6Var2.y(vpbVar, z);
                                    pm.h3(new eb6(gb6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList z032 = rd7.z0(k8dVar, o4d.class);
                    size = z032.size();
                    vpb vpbVar2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    qm8.r(gb6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    gb6Var2.x = true;
                    if (!gb6Var2.w) {
                    }
                    pke pkeVar2 = new pke();
                    pkeVar2.call = gb6Var2.f;
                    pkeVar2.source = i3;
                    ConnectionsManager.getInstance(gb6Var2.e).sendRequest(pkeVar2, new db6(gb6Var2, b));
                }
                break;
        }
    }
}
