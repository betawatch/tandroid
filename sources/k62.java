// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k62 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k62(bob bobVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = bobVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // ege
    public final void a(Object obj) {
        k5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        final byte b2 = 0;
        char c = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((y62) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                fm8 fm8Var = ((cl8) obj3).a;
                TLRPC.User user = fm8Var.H2.getAdapter().A0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = fm8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = fm8Var.n0.f;
                accountInstance = fm8Var.getAccountInstance();
                long j2 = j;
                xoa.R(this.c, fm8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, fm8Var.s1.a, eVar, this.b);
                fm8Var.F1.setFieldText("");
                fm8Var.U(l.longValue() <= 0);
                c57.e0(fm8Var.g2).x0(j2, false);
                break;
            case 2:
                bob bobVar = (bob) obj3;
                List list = (List) obj2;
                dob dobVar = bobVar.q;
                TLObject g2 = wp7.w1(bobVar.c).g2(bobVar.D);
                bobVar.G = false;
                if (g2 == null) {
                    bobVar.J = 0;
                    bobVar.H = "";
                    an.r(dobVar);
                    an.h3(dobVar);
                    break;
                } else {
                    bobVar.q(i, list, z);
                    break;
                }
            default:
                final rbe rbeVar = (rbe) obj2;
                final e91 e91Var = new e91(obj3, i, obj, (byte) 8);
                if (!z) {
                    sbe sbeVar = rbeVar.i;
                    if (!rbeVar.a) {
                        hsc hscVar = new hsc();
                        hscVar.hash = rbeVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sbeVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(hscVar, new RequestDelegate() { // from class: pbe
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        rbe rbeVar2 = rbeVar;
                                        rbeVar2.getClass();
                                        an.h3(new qbe(rbeVar2, tLObject, e91Var, tL_error));
                                        break;
                                    case 1:
                                        rbe rbeVar3 = rbeVar;
                                        rbeVar3.getClass();
                                        an.h3(new qbe(rbeVar3, e91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        rbe rbeVar4 = rbeVar;
                                        rbeVar4.getClass();
                                        an.h3(new qbe(rbeVar4, e91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        stc stcVar = new stc();
                        stcVar.deleted = true;
                        stcVar.bot = wp7.w1(sbeVar.a).s1(rbeVar.c);
                        stcVar.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(sbeVar.a).sendRequest(stcVar, new RequestDelegate() { // from class: pbe
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        rbe rbeVar2 = rbeVar;
                                        rbeVar2.getClass();
                                        an.h3(new qbe(rbeVar2, tLObject, e91Var, tL_error));
                                        break;
                                    case 1:
                                        rbe rbeVar3 = rbeVar;
                                        rbeVar3.getClass();
                                        an.h3(new qbe(rbeVar3, e91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        rbe rbeVar4 = rbeVar;
                                        rbeVar4.getClass();
                                        an.h3(new qbe(rbeVar4, e91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    sbe sbeVar2 = rbeVar.i;
                    if (!rbeVar.a) {
                        zpc zpcVar = new zpc();
                        zpcVar.hash = rbeVar.b;
                        zpcVar.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(sbeVar2.a).sendRequest(zpcVar, new RequestDelegate() { // from class: pbe
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        rbe rbeVar2 = rbeVar;
                                        rbeVar2.getClass();
                                        an.h3(new qbe(rbeVar2, tLObject, e91Var, tL_error));
                                        break;
                                    case 1:
                                        rbe rbeVar3 = rbeVar;
                                        rbeVar3.getClass();
                                        an.h3(new qbe(rbeVar3, e91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        rbe rbeVar4 = rbeVar;
                                        rbeVar4.getClass();
                                        an.h3(new qbe(rbeVar4, e91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        dqc dqcVar = new dqc();
                        dqcVar.bot_id = wp7.w1(sbeVar2.a).s1(rbeVar.c);
                        ConnectionsManager.getInstance(sbeVar2.a).sendRequestTyped(dqcVar, new pm7(rbeVar, e91Var, (byte) 19));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ k62(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ k62(boolean[] zArr, int i, boolean z, rbe rbeVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = rbeVar;
    }
}
