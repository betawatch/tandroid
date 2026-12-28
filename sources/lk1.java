// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lk1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xzb xzbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                nm.h3(new gh7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                nm.h3(new di(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                nm.h3(new gh7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                nm.h3(new di(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                nm.h3(new di(this.c, (Object) tLObject, this.d, this.b, (byte) 19));
                break;
            case 5:
                xq6 xq6Var = (xq6) this.c;
                xzb xzbVar2 = (xzb) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    tbd tbdVar = (tbd) tLObject;
                    if (tbdVar.invites.size() > 0 && xzbVar2 != null) {
                        while (i < tbdVar.invites.size()) {
                            if (tbdVar.invites.get(i).link.equals(xzbVar2.link)) {
                                xzbVar = tbdVar.invites.remove(i);
                                nm.h3(new mq6(xq6Var, xzbVar, tL_error, tLObject, z, (byte) 1));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                xzbVar = null;
                nm.h3(new mq6(xq6Var, xzbVar, tL_error, tLObject, z, (byte) 1));
            case 6:
                nm.h3(new di((sy6) this.c, tL_error, tLObject, (String) this.d, this.b));
                break;
            case 7:
                nm.h3(new di(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                gj7 gj7Var = (gj7) this.c;
                boolean z2 = this.b;
                ftd ftdVar = (ftd) this.d;
                gj7Var.getClass();
                nm.h3(new di((Object) gj7Var, (Object) tLObject, z2, (Object) ftdVar, (byte) 28));
                break;
            case 9:
                nm.h3(new dy6(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                nm.h3(new ki7(this.c, this.d, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                nm.h3(new ki7(this.c, this.d, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                gu7 gu7Var = (gu7) this.c;
                zn1 zn1Var = (zn1) this.d;
                boolean z3 = this.b;
                gu7Var.getClass();
                nm.h3(new ki7((Object) gu7Var, tLObject, (Object) zn1Var, z3, (byte) 4));
                break;
            case 13:
                nm.h3(new gh7(this.c, (Object) tL_error, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                v3a v3aVar = (v3a) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                xo6 xo6Var = v3aVar.h;
                ArrayList arrayList = v3aVar.g;
                int i2 = v3aVar.m;
                if (tL_error == null) {
                    m6d m6dVar = (m6d) tLObject;
                    v3aVar.n = str.toLowerCase();
                    gj7.w1(i2).q4(m6dVar.users, false);
                    gj7.w1(i2).j4(m6dVar.chats, false);
                    arrayList.clear();
                    xo6Var.b();
                    arrayList.addAll(m6dVar.participants);
                    long e = b6f.h(i2).e();
                    int size = m6dVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i);
                        long G1 = xa7.G1(channelParticipant.peer);
                        if (z4 || G1 != e) {
                            xo6Var.k(G1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new gh7((eta) this.c, this.b, tLObject, tL_error, (zsa) this.d));
                break;
            default:
                nm.h3(new ki7((icb) this.c, tLObject, this.b, (ze) this.d));
                break;
        }
    }

    public /* synthetic */ lk1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
