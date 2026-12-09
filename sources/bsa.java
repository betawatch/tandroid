// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bsa extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ dsa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bsa(dsa dsaVar, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = dsaVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        dsa dsaVar = this.c;
        switch (b) {
            case 0:
                bsa bsaVar = new bsa(dsaVar, gz2Var, (byte) 0);
                bsaVar.b = obj;
                return bsaVar;
            default:
                bsa bsaVar2 = new bsa(dsaVar, gz2Var, (byte) 1);
                bsaVar2.b = obj;
                return bsaVar2;
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        oha ohaVar = (oha) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
        }
        return ((bsa) create(ohaVar, gz2Var)).invokeSuspend(whcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        dsa dsaVar = this.c;
        switch (b) {
            case 0:
                f7f.b(obj);
                oha ohaVar = (oha) this.b;
                dsaVar.d.getClass();
                return oha.a(ohaVar, null, g0c.a(), null, 5);
            default:
                f7f.b(obj);
                oha ohaVar2 = (oha) this.b;
                mw8 mw8Var = dsaVar.f;
                boolean d = dsaVar.d(ohaVar2);
                Map map = ohaVar2.c;
                if (map != null) {
                    mw8Var.getClass();
                    z = false;
                    if (!mw8Var.f) {
                        ArrayList d2 = t4.d(mw8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            nw8 nw8Var = (nw8) obj2;
                            kw8 kw8Var = (kw8) map.get(nw8Var.a);
                            m58 m58Var = kw8Var != null ? new m58(nw8Var, kw8Var) : null;
                            if (m58Var != null) {
                                arrayList.add(m58Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                m58 m58Var2 = (m58) obj3;
                                nw8 nw8Var2 = (nw8) m58Var2.a;
                                kw8 kw8Var2 = (kw8) m58Var2.b;
                                boolean a = hx5.a(mw8Var.a(), nw8Var2.a);
                                int i3 = nw8Var2.b;
                                if (a) {
                                    if (i3 == kw8Var2.a && hx5.a((String) mw8Var.d.getValue(), kw8Var2.b)) {
                                    }
                                } else if (i3 != kw8Var2.a) {
                                }
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean c = dsaVar.c(ohaVar2);
                if (z) {
                    map = mw8Var.b(k54.a);
                } else if (c) {
                    map = mw8Var.b(map);
                }
                sha shaVar = z ? null : ohaVar2.a;
                if (!d && !z) {
                    return c ? oha.a(ohaVar2, null, null, mw8Var.b(map), 3) : ohaVar2;
                }
                sha a2 = dsaVar.b.a(shaVar);
                yha yhaVar = dsaVar.c;
                x3e.b(vne.a(yhaVar.e), new wha(yhaVar, a2, null));
                mw8Var.f = true;
                return new oha(a2, null, map);
        }
    }
}
