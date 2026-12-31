// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class hd6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hd6(id6 id6Var, int i, byte b) {
        this.a = b;
        this.b = id6Var;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[LOOP:3: B:35:0x00cb->B:36:0x00cd, LOOP_END] */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, jxb jxbVar) {
        int size;
        int i;
        tyb tybVar;
        switch (this.a) {
            case 0:
                id6 id6Var = this.b;
                int i2 = this.c;
                id6Var.getClass();
                pm.h3(new l76((Object) id6Var, i2, (Object) tLObject, (Object) jxbVar, (byte) 1));
                break;
            default:
                id6 id6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                id6Var2.I = false;
                if (!(tLObject instanceof g8d)) {
                    if (jxbVar != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                            id6Var2.w(jxbVar);
                            break;
                        } else {
                            pm.h3(new gd6(id6Var2, (byte) 7));
                            break;
                        }
                    }
                } else {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(id6Var2.e).o4(g8dVar.users, false);
                    gg7.w1(id6Var2.e).h4(g8dVar.chats, false);
                    ArrayList z0 = gg7.z0(g8dVar, i4d.class);
                    int size2 = z0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = z0.get(i4);
                        i4++;
                        id6Var2.s = ((i4d) obj).call;
                    }
                    pm.h3(new b36(id6Var2, gg7.A0(g8dVar, m4d.class), (byte) 22));
                    gg7.w1(id6Var2.e).d4(g8dVar, false);
                    boolean z = id6Var2.q() || ((tybVar = id6Var2.s) != null && tybVar.rtmp_stream);
                    ArrayList z02 = gg7.z0(g8dVar, n4d.class);
                    int size3 = z02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = z02.get(i5);
                        i5++;
                        n4d n4dVar = (n4d) obj2;
                        if (n4dVar.call.id == id6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < n4dVar.participants.size()) {
                                    if (nth.n(n4dVar.participants.get(i6).peer) == id6Var2.b) {
                                        id6Var2.y = n4dVar.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (id6Var2.y != null) {
                                ArrayList z03 = gg7.z0(g8dVar, k4d.class);
                                size = z03.size();
                                nub nubVar = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = z03.get(i);
                                    i++;
                                    nubVar = ((k4d) obj3).params;
                                }
                                qp8.r(id6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                id6Var2.x = true;
                                if (!id6Var2.w || !id6Var2.c()) {
                                    hke hkeVar = new hke();
                                    hkeVar.call = id6Var2.f;
                                    hkeVar.source = i3;
                                    ConnectionsManager.getInstance(id6Var2.e).sendRequest(hkeVar, new fd6(id6Var2, b));
                                    break;
                                } else {
                                    id6Var2.y(nubVar, z);
                                    pm.h3(new gd6(id6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList z032 = gg7.z0(g8dVar, k4d.class);
                    size = z032.size();
                    nub nubVar2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    qp8.r(id6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    id6Var2.x = true;
                    if (!id6Var2.w) {
                    }
                    hke hkeVar2 = new hke();
                    hkeVar2.call = id6Var2.f;
                    hkeVar2.source = i3;
                    ConnectionsManager.getInstance(id6Var2.e).sendRequest(hkeVar2, new fd6(id6Var2, b));
                }
                break;
        }
    }
}
