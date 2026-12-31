// default package

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qu(t11 t11Var, bf[] bfVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = t11Var;
        this.f = bfVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rc9 N;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                l lVar = (l) this.e;
                TLObject tLObject = this.b;
                int i2 = this.c;
                tcd tcdVar = (tcd) this.f;
                z77 z77Var = (z77) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof spd;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    spd spdVar = (spd) tLObject;
                    gg7.w1(i2).o4(spdVar.users, false);
                    gg7.w1(i2).h4(spdVar.chats, false);
                    tLObject2 = spdVar.webpage;
                }
                if (!(tLObject2 instanceof edd)) {
                    if (tLObject2 instanceof hdd) {
                        hdd hddVar = (hdd) tLObject2;
                        vjc vjcVar = tcdVar.cached_page;
                        if (vjcVar != null) {
                            int i3 = vjcVar.views;
                            int i4 = hddVar.cached_page_views;
                            if (i3 != i4) {
                                vjcVar.views = i4;
                                vjcVar.flags |= 8;
                                while (true) {
                                    k[] kVarArr = lVar.y0;
                                    if (i >= kVarArr.length) {
                                        if (z77Var != null) {
                                            rnd rndVar = new rnd();
                                            rndVar.messages.add(z77Var.k);
                                            wi7.c0(i2).n1(-2, 0, z77Var.r1 ? 1 : 0, z77.E0(z77Var.k), 0L, rndVar, false);
                                            break;
                                        }
                                    } else {
                                        iy iyVar = kVarArr[i].c;
                                        if (iyVar.I == tcdVar && (N = lVar.y0[i].b.N(iyVar.b() - 1)) != null) {
                                            lVar.y0[i].c.y(N);
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    edd eddVar = (edd) tLObject2;
                    if (eddVar.cached_page != null) {
                        if (!lVar.h0.isEmpty() && lVar.h0.get(0) == tcdVar) {
                            if (z77Var != null) {
                                z77Var.k.media.webpage = eddVar;
                                rnd rndVar2 = new rnd();
                                rndVar2.messages.add(z77Var.k);
                                wi7.c0(i2).n1(-2, 0, z77Var.r1 ? 1 : 0, z77.E0(z77Var.k), 0L, rndVar2, false);
                            }
                            ArrayList arrayList = lVar.h0;
                            if (z3) {
                                arrayList.add(eddVar);
                            } else {
                                arrayList.set(0, eddVar);
                            }
                            if (lVar.h0.size() == 1) {
                                a.b.getSharedPreferences("articles", 0).edit().remove("article" + eddVar.id).commit();
                                lVar.c0(z3 ? 1 : 0, eddVar, false);
                                if (str != null) {
                                    lVar.T(str, false);
                                }
                            }
                        }
                        bm6 bm6Var = new bm6(1);
                        bm6Var.k(eddVar.id, eddVar);
                        wi7 c0 = wi7.c0(i2);
                        if (!wi7.u0(bm6Var)) {
                            c0.a.b(new ng7(c0, bm6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            default:
                t11 t11Var = (t11) this.e;
                bf[] bfVarArr = (bf[]) this.f;
                TLObject tLObject3 = this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (t11Var != null) {
                    t11Var.b();
                } else {
                    try {
                        bfVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    bfVarArr[0] = null;
                }
                if (tLObject3 instanceof tpd) {
                    tpd tpdVar = (tpd) tLObject3;
                    gg7.w1(i5).o4(tpdVar.users, false);
                    gg7.w1(i5).h4(tpdVar.chats, false);
                    mfc mfcVar = tpdVar.media;
                    if (mfcVar instanceof ogc) {
                        ogc ogcVar = (ogc) mfcVar;
                        tcd tcdVar2 = ogcVar.webpage;
                        if ((tcdVar2 instanceof edd) && tcdVar2.cached_page != null) {
                            ws7.f(i5).k(94, ogcVar.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (sc4.i != null && uri2.equals(sc4.j)) {
                                sc4.j = null;
                                if (!z) {
                                    vc4 vc4Var = sc4.i;
                                    vc4Var.g = "open_link";
                                    vc4Var.h = "external";
                                }
                            }
                            if (z) {
                                j4h.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (sc4.i != null) {
                    sc4.j = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
        }
    }

    public /* synthetic */ qu(l lVar, TLObject tLObject, int i, tcd tcdVar, z77 z77Var, boolean z, String str) {
        this.e = lVar;
        this.b = tLObject;
        this.c = i;
        this.f = tcdVar;
        this.h = z77Var;
        this.d = z;
        this.n = str;
    }
}
