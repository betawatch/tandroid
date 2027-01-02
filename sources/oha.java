// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oha extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ qha c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oha(qha qhaVar, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = qhaVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        qha qhaVar = this.c;
        switch (b) {
            case 0:
                oha ohaVar = new oha(qhaVar, iw2Var, (byte) 0);
                ohaVar.b = obj;
                return ohaVar;
            default:
                oha ohaVar2 = new oha(qhaVar, iw2Var, (byte) 1);
                ohaVar2.b = obj;
                return ohaVar2;
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        t8a t8aVar = (t8a) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((oha) create(t8aVar, iw2Var)).invokeSuspend(egfVar);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        qha qhaVar = this.c;
        switch (b) {
            case 0:
                d8i.b(obj);
                t8a t8aVar = (t8a) this.b;
                qhaVar.d.getClass();
                return t8a.a(t8aVar, null, uye.a(), null, 5);
            default:
                d8i.b(obj);
                t8a t8aVar2 = (t8a) this.b;
                kq8 kq8Var = qhaVar.f;
                boolean d = qhaVar.d(t8aVar2);
                Map map = t8aVar2.c;
                if (map != null) {
                    kq8Var.getClass();
                    z = false;
                    if (!kq8Var.f) {
                        ArrayList d2 = v4.d(kq8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            mq8 mq8Var = (mq8) obj2;
                            iq8 iq8Var = (iq8) map.get(mq8Var.a);
                            e18 e18Var = iq8Var != null ? new e18(mq8Var, iq8Var) : null;
                            if (e18Var != null) {
                                arrayList.add(e18Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                e18 e18Var2 = (e18) obj3;
                                mq8 mq8Var2 = (mq8) e18Var2.a;
                                iq8 iq8Var2 = (iq8) e18Var2.b;
                                boolean a = mt5.a(kq8Var.a(), mq8Var2.a);
                                int i3 = mq8Var2.b;
                                if (a) {
                                    if (i3 == iq8Var2.a && mt5.a((String) kq8Var.d.getValue(), iq8Var2.b)) {
                                    }
                                } else if (i3 != iq8Var2.a) {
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
                boolean c = qhaVar.c(t8aVar2);
                if (z) {
                    map = kq8Var.b(n24.a);
                } else if (c) {
                    map = kq8Var.b(map);
                }
                x8a x8aVar = z ? null : t8aVar2.a;
                if (!d && !z) {
                    return c ? t8a.a(t8aVar2, null, null, kq8Var.b(map), 3) : t8aVar2;
                }
                x8a a2 = qhaVar.b.a(x8aVar);
                d9a d9aVar = qhaVar.c;
                v4h.b(uqh.a(d9aVar.e), new b9a(d9aVar, a2, null));
                kq8Var.f = true;
                return new t8a(a2, null, map);
        }
    }
}
