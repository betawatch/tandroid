// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rg6(sg6 sg6Var, int i, byte b) {
        this.a = b;
        this.b = sg6Var;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[LOOP:3: B:35:0x00cb->B:36:0x00cd, LOOP_END] */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int size;
        int i;
        a1c a1cVar;
        switch (this.a) {
            case 0:
                sg6 sg6Var = this.b;
                int i2 = this.c;
                sg6Var.getClass();
                nm.h3(new ua6((Object) sg6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                sg6 sg6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                sg6Var2.I = false;
                if (!(tLObject instanceof ezc)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            sg6Var2.w(tL_error);
                            break;
                        } else {
                            nm.h3(new qg6(sg6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(sg6Var2.e).q4(ezcVar.users, false);
                    gj7.w1(sg6Var2.e).j4(ezcVar.chats, false);
                    ArrayList z0 = gj7.z0(ezcVar, hvc.class);
                    int size2 = z0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = z0.get(i4);
                        i4++;
                        sg6Var2.s = ((hvc) obj).call;
                    }
                    nm.h3(new j66(sg6Var2, gj7.A0(ezcVar, lvc.class), (byte) 22));
                    gj7.w1(sg6Var2.e).f4(ezcVar, false);
                    boolean z = sg6Var2.q() || ((a1cVar = sg6Var2.s) != null && a1cVar.rtmp_stream);
                    ArrayList z02 = gj7.z0(ezcVar, mvc.class);
                    int size3 = z02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = z02.get(i5);
                        i5++;
                        mvc mvcVar = (mvc) obj2;
                        if (mvcVar.call.id == sg6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < mvcVar.participants.size()) {
                                    if (fj3.n(mvcVar.participants.get(i6).peer) == sg6Var2.b) {
                                        sg6Var2.y = mvcVar.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (sg6Var2.y != null) {
                                ArrayList z03 = gj7.z0(ezcVar, jvc.class);
                                size = z03.size();
                                vxb vxbVar = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = z03.get(i);
                                    i++;
                                    vxbVar = ((jvc) obj3).params;
                                }
                                vs8.r(sg6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                sg6Var2.x = true;
                                if (!sg6Var2.w || !sg6Var2.c()) {
                                    j8e j8eVar = new j8e();
                                    j8eVar.call = sg6Var2.f;
                                    j8eVar.source = i3;
                                    ConnectionsManager.getInstance(sg6Var2.e).sendRequest(j8eVar, new pg6(sg6Var2, b));
                                    break;
                                } else {
                                    sg6Var2.y(vxbVar, z);
                                    nm.h3(new qg6(sg6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList z032 = gj7.z0(ezcVar, jvc.class);
                    size = z032.size();
                    vxb vxbVar2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    vs8.r(sg6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    sg6Var2.x = true;
                    if (!sg6Var2.w) {
                    }
                    j8e j8eVar2 = new j8e();
                    j8eVar2.call = sg6Var2.f;
                    j8eVar2.source = i3;
                    ConnectionsManager.getInstance(sg6Var2.e).sendRequest(j8eVar2, new pg6(sg6Var2, b));
                }
                break;
        }
    }
}
