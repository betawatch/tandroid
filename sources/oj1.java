// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oj1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        cvb cvbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                pm.h3(new fb7(this.c, (Object) bvbVar, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                pm.h3(new hi(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                pm.h3(new fb7(this.c, (Object) bvbVar, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                pm.h3(new hi(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                pm.h3(new hi(this.c, (Object) tLObject, this.d, this.b, (byte) 19));
                break;
            case 5:
                ul6 ul6Var = (ul6) this.c;
                cvb cvbVar2 = (cvb) this.d;
                boolean z = this.b;
                if (bvbVar == null) {
                    zmd zmdVar = (zmd) tLObject;
                    if (zmdVar.invites.size() > 0 && cvbVar2 != null) {
                        while (i < zmdVar.invites.size()) {
                            if (zmdVar.invites.get(i).link.equals(cvbVar2.link)) {
                                cvbVar = zmdVar.invites.remove(i);
                                pm.h3(new ol6(ul6Var, cvbVar, bvbVar, tLObject, z, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                cvbVar = null;
                pm.h3(new ol6(ul6Var, cvbVar, bvbVar, tLObject, z, (byte) 0));
            case 6:
                pm.h3(new hi((ut6) this.c, bvbVar, tLObject, (String) this.d, this.b));
                break;
            case 7:
                pm.h3(new hi(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                rd7 rd7Var = (rd7) this.c;
                boolean z2 = this.b;
                h5e h5eVar = (h5e) this.d;
                rd7Var.getClass();
                pm.h3(new hi((Object) rd7Var, (Object) tLObject, z2, (Object) h5eVar, (byte) 28));
                break;
            case 9:
                pm.h3(new pq6(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                pm.h3(new uc7(this.c, this.d, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                pm.h3(new uc7(this.c, this.d, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                m7g m7gVar = (m7g) this.c;
                um1 um1Var = (um1) this.d;
                boolean z3 = this.b;
                m7gVar.getClass();
                pm.h3(new uc7((Object) m7gVar, tLObject, (Object) um1Var, z3, (byte) 4));
                break;
            case 13:
                pm.h3(new fb7(this.c, (Object) bvbVar, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                jv9 jv9Var = (jv9) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                xj6 xj6Var = jv9Var.h;
                ArrayList arrayList = jv9Var.g;
                int i2 = jv9Var.m;
                if (bvbVar == null) {
                    mhd mhdVar = (mhd) tLObject;
                    jv9Var.n = str.toLowerCase();
                    rd7.w1(i2).o4(mhdVar.users, false);
                    rd7.w1(i2).h4(mhdVar.chats, false);
                    arrayList.clear();
                    xj6Var.b();
                    arrayList.addAll(mhdVar.participants);
                    long e = yhf.h(i2).e();
                    int size = mhdVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = mhdVar.participants.get(i);
                        long G1 = n57.G1(channelParticipant.peer);
                        if (z4 || G1 != e) {
                            xj6Var.k(G1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new fb7((lja) this.c, this.b, tLObject, bvbVar, (gja) this.d));
                break;
            default:
                pm.h3(new uc7((cla) this.c, tLObject, this.b, (bf) this.d));
                break;
        }
    }

    public /* synthetic */ oj1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
