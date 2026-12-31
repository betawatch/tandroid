// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class mza implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;

    public /* synthetic */ mza(l0b l0bVar, boolean[] zArr, fwc fwcVar, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, k8a k8aVar) {
        this.e = l0bVar;
        this.f = zArr;
        this.h = fwcVar;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = k8aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        e0d e0dVar;
        c2c c2cVar;
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        int i3 = 0;
        switch (b) {
            case 0:
                ((boolean[]) obj2)[0] = true;
                ((l0b) obj3).g((fwc) tLObject2, this.b, this.d, this.c, (TLRPC.TL_textWithEntities) tLObject, (k8a) obj);
                break;
            default:
                neb nebVar = (neb) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                wme wmeVar = (wme) tLObject2;
                jxb jxbVar = (jxb) tLObject;
                jva jvaVar = (jva) obj;
                j63 j63Var = nebVar.a;
                int i4 = nebVar.c;
                if (!(tLObject3 instanceof g8d)) {
                    if (jxbVar != null) {
                        if (!jxbVar.text.startsWith("STORY_LIVE_ALREADY_")) {
                            tcb tcbVar = nebVar.u0;
                            if (tcbVar != null) {
                                new j41(tcbVar.c, j63Var).f0(jxbVar, true);
                                jvaVar.run();
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j63Var, nebVar.b);
                            String M0 = rf6.M0(2131748462, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = rf6.M0(2131748463, null);
                            c50.v(null, 2131747363, alertDialog$Builder, null);
                            break;
                        }
                    }
                } else {
                    g8d g8dVar = (g8d) tLObject3;
                    gg7.w1(i4).d4(g8dVar, false);
                    tdb tdbVar = nebVar.F0;
                    if (tdbVar != null) {
                        tdbVar.destroy(true, null);
                    }
                    ArrayList z0 = gg7.z0(g8dVar, o7d.class);
                    int size = z0.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            Object obj4 = z0.get(i5);
                            i5++;
                            o7d o7dVar = (o7d) obj4;
                            i = i3;
                            if (o7dVar.random_id == wmeVar.random_id) {
                                i2 = o7dVar.id;
                            } else {
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            i2 = -1;
                        }
                    }
                    ArrayList z02 = gg7.z0(g8dVar, m7d.class);
                    int size2 = z02.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj5 = z02.get(i6);
                        i6++;
                        e0d e0dVar2 = ((m7d) obj5).story;
                        if (e0dVar2 != null && (e0dVar2.id == i2 || i2 == -1)) {
                            e0dVar = e0dVar2;
                            if (e0dVar != null) {
                                mfc mfcVar = e0dVar.media;
                                if (mfcVar instanceof ngc) {
                                    c2cVar = ((ngc) mfcVar).call;
                                    if (c2cVar != null) {
                                        id6 id6Var = id6.Q;
                                        if (id6Var != null) {
                                            id6Var.h();
                                            if (id6.Q != null) {
                                                id6.Q = null;
                                                ws7 f = ws7.f(i4);
                                                Object[] objArr = new Object[1];
                                                objArr[i] = Long.valueOf(id6.Q.j());
                                                f.k(ws7.H2, objArr);
                                            }
                                        }
                                        pm.i3(new fj3(nebVar, this.b, e0dVar, this.c, c2cVar, this.d), 100L);
                                        break;
                                    }
                                }
                            }
                            c2cVar = null;
                            if (c2cVar != null) {
                            }
                        }
                    }
                    e0dVar = null;
                    if (e0dVar != null) {
                    }
                    c2cVar = null;
                    if (c2cVar != null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ mza(neb nebVar, TLObject tLObject, wme wmeVar, boolean z, long j, boolean z2, jxb jxbVar, jva jvaVar) {
        this.e = nebVar;
        this.f = tLObject;
        this.h = wmeVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = jxbVar;
        this.r = jvaVar;
    }
}
