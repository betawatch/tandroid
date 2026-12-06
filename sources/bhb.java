// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class bhb implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhb b;

    public /* synthetic */ bhb(jhb jhbVar, byte b) {
        this.a = b;
        this.b = jhbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        jhb jhbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = jhbVar.a0;
                ohbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = ohbVar.q1;
                hashSet.clear();
                if (ohbVar.A1 && ohbVar.w1) {
                    ohbVar.w1 = false;
                }
                mkc mkcVar = ohbVar.M1;
                if (mkcVar != null) {
                    mkcVar.a(ohbVar.i1);
                }
                vhb vhbVar = ohbVar.N1;
                if (vhbVar != null) {
                    vhbVar.a(new HashSet(hashSet));
                }
                jhbVar.h(true);
                break;
            case 1:
                ohb ohbVar2 = jhbVar.a0;
                int i = ohb.T1;
                ohbVar2.B0(new mhb(5, ohbVar2.a, (ArrayList) obj), new rc8(ohbVar2, b2), false);
                break;
            case 2:
                ohb ohbVar3 = jhbVar.a0;
                HashSet hashSet2 = ohbVar3.q1;
                hashSet2.add(Integer.valueOf(((pdb) obj).a));
                jhbVar.h(true);
                vhb vhbVar2 = ohbVar3.N1;
                if (vhbVar2 != null) {
                    vhbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                jhbVar.J = str;
                jhbVar.h(false);
                break;
        }
    }
}
