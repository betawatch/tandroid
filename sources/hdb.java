// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hdb implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdb b;

    public /* synthetic */ hdb(pdb pdbVar, byte b) {
        this.a = b;
        this.b = pdbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        pdb pdbVar = this.b;
        switch (b) {
            case 0:
                udb udbVar = pdbVar.a0;
                udbVar.m1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = udbVar.u1;
                hashSet.clear();
                if (udbVar.E1 && udbVar.A1) {
                    udbVar.A1 = false;
                }
                ngc ngcVar = udbVar.Q1;
                if (ngcVar != null) {
                    ngcVar.a(udbVar.m1);
                }
                aeb aebVar = udbVar.R1;
                if (aebVar != null) {
                    aebVar.a(new HashSet(hashSet));
                }
                pdbVar.h(true);
                break;
            case 1:
                udb udbVar2 = pdbVar.a0;
                int i = udb.X1;
                udbVar2.H0(new sdb(5, udbVar2.a, (ArrayList) obj), new g98(udbVar2, b2), false);
                break;
            case 2:
                udb udbVar3 = pdbVar.a0;
                HashSet hashSet2 = udbVar3.u1;
                hashSet2.add(Integer.valueOf(((t9b) obj).a));
                pdbVar.h(true);
                aeb aebVar2 = udbVar3.R1;
                if (aebVar2 != null) {
                    aebVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                pdbVar.J = str;
                pdbVar.h(false);
                break;
        }
    }
}
