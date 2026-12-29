// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mk1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        o2c o2cVar;
        int i = 0;
        switch (this.a) {
            case 0:
                nm.h3(new li7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                nm.h3(new di(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                nm.h3(new li7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                nm.h3(new di(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                nm.h3(new di(this.c, (Object) tLObject, this.d, this.b, (byte) 19));
                break;
            case 5:
                sr6 sr6Var = (sr6) this.c;
                o2c o2cVar2 = (o2c) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    ned nedVar = (ned) tLObject;
                    if (nedVar.invites.size() > 0 && o2cVar2 != null) {
                        while (i < nedVar.invites.size()) {
                            if (nedVar.invites.get(i).link.equals(o2cVar2.link)) {
                                o2cVar = nedVar.invites.remove(i);
                                nm.h3(new hr6(sr6Var, o2cVar, tL_error, tLObject, z, (byte) 1));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                o2cVar = null;
                nm.h3(new hr6(sr6Var, o2cVar, tL_error, tLObject, z, (byte) 1));
            case 6:
                nm.h3(new di((zz6) this.c, tL_error, tLObject, (String) this.d, this.b));
                break;
            case 7:
                nm.h3(new di(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                mk7 mk7Var = (mk7) this.c;
                boolean z2 = this.b;
                awd awdVar = (awd) this.d;
                mk7Var.getClass();
                nm.h3(new di((Object) mk7Var, (Object) tLObject, z2, (Object) awdVar, (byte) 28));
                break;
            case 9:
                nm.h3(new kz6(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                nm.h3(new pj7(this.c, this.d, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                nm.h3(new pj7(this.c, this.d, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                ov7 ov7Var = (ov7) this.c;
                ao1 ao1Var = (ao1) this.d;
                boolean z3 = this.b;
                ov7Var.getClass();
                nm.h3(new pj7((Object) ov7Var, tLObject, (Object) ao1Var, z3, (byte) 4));
                break;
            case 13:
                nm.h3(new li7(this.c, (Object) tL_error, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                q5a q5aVar = (q5a) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                sp6 sp6Var = q5aVar.h;
                ArrayList arrayList = q5aVar.g;
                int i2 = q5aVar.m;
                if (tL_error == null) {
                    g9d g9dVar = (g9d) tLObject;
                    q5aVar.n = str.toLowerCase();
                    mk7.w1(i2).o4(g9dVar.users, false);
                    mk7.w1(i2).h4(g9dVar.chats, false);
                    arrayList.clear();
                    sp6Var.b();
                    arrayList.addAll(g9dVar.participants);
                    long e = t9f.h(i2).e();
                    int size = g9dVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i);
                        long G1 = dc7.G1(channelParticipant.peer);
                        if (z4 || G1 != e) {
                            sp6Var.k(G1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new li7((yua) this.c, this.b, tLObject, tL_error, (tua) this.d));
                break;
            default:
                nm.h3(new pj7((beb) this.c, tLObject, this.b, (ze) this.d));
                break;
        }
    }

    public /* synthetic */ mk1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
