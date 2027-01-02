// default package

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qu(o11 o11Var, bf[] bfVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = o11Var;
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
        z89 N;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                l lVar = (l) this.e;
                TLObject tLObject = this.b;
                int i2 = this.c;
                xcd xcdVar = (xcd) this.f;
                n57 n57Var = (n57) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof xpd;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    xpd xpdVar = (xpd) tLObject;
                    rd7.w1(i2).o4(xpdVar.users, false);
                    rd7.w1(i2).h4(xpdVar.chats, false);
                    tLObject2 = xpdVar.webpage;
                }
                if (!(tLObject2 instanceof hdd)) {
                    if (tLObject2 instanceof kdd) {
                        kdd kddVar = (kdd) tLObject2;
                        nic nicVar = xcdVar.cached_page;
                        if (nicVar != null) {
                            int i3 = nicVar.views;
                            int i4 = kddVar.cached_page_views;
                            if (i3 != i4) {
                                nicVar.views = i4;
                                nicVar.flags |= 8;
                                while (true) {
                                    k[] kVarArr = lVar.y0;
                                    if (i >= kVarArr.length) {
                                        if (n57Var != null) {
                                            wnd wndVar = new wnd();
                                            wndVar.messages.add(n57Var.k);
                                            hg7.c0(i2).n1(-2, 0, n57Var.r1 ? 1 : 0, n57.E0(n57Var.k), 0L, wndVar, false);
                                            break;
                                        }
                                    } else {
                                        hy hyVar = kVarArr[i].c;
                                        if (hyVar.I == xcdVar && (N = lVar.y0[i].b.N(hyVar.b() - 1)) != null) {
                                            lVar.y0[i].c.y(N);
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    hdd hddVar = (hdd) tLObject2;
                    if (hddVar.cached_page != null) {
                        if (!lVar.h0.isEmpty() && lVar.h0.get(0) == xcdVar) {
                            if (n57Var != null) {
                                n57Var.k.media.webpage = hddVar;
                                wnd wndVar2 = new wnd();
                                wndVar2.messages.add(n57Var.k);
                                hg7.c0(i2).n1(-2, 0, n57Var.r1 ? 1 : 0, n57.E0(n57Var.k), 0L, wndVar2, false);
                            }
                            ArrayList arrayList = lVar.h0;
                            if (z3) {
                                arrayList.add(hddVar);
                            } else {
                                arrayList.set(0, hddVar);
                            }
                            if (lVar.h0.size() == 1) {
                                a.b.getSharedPreferences("articles", 0).edit().remove("article" + hddVar.id).commit();
                                lVar.c0(z3 ? 1 : 0, hddVar, false);
                                if (str != null) {
                                    lVar.T(str, false);
                                }
                            }
                        }
                        xj6 xj6Var = new xj6(1);
                        xj6Var.k(hddVar.id, hddVar);
                        hg7 c0 = hg7.c0(i2);
                        if (!hg7.u0(xj6Var)) {
                            c0.a.b(new yd7(c0, xj6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            default:
                o11 o11Var = (o11) this.e;
                bf[] bfVarArr = (bf[]) this.f;
                TLObject tLObject3 = this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (o11Var != null) {
                    o11Var.b();
                } else {
                    try {
                        bfVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    bfVarArr[0] = null;
                }
                if (tLObject3 instanceof ypd) {
                    ypd ypdVar = (ypd) tLObject3;
                    rd7.w1(i5).o4(ypdVar.users, false);
                    rd7.w1(i5).h4(ypdVar.chats, false);
                    fec fecVar = ypdVar.media;
                    if (fecVar instanceof ifc) {
                        ifc ifcVar = (ifc) fecVar;
                        xcd xcdVar2 = ifcVar.webpage;
                        if ((xcdVar2 instanceof hdd) && xcdVar2.cached_page != null) {
                            jq7.f(i5).k(94, ifcVar.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (ab4.i != null && uri2.equals(ab4.j)) {
                                ab4.j = null;
                                if (!z) {
                                    db4 db4Var = ab4.i;
                                    db4Var.g = "open_link";
                                    db4Var.h = "external";
                                }
                            }
                            if (z) {
                                i4h.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (ab4.i != null) {
                    ab4.j = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
        }
    }

    public /* synthetic */ qu(l lVar, TLObject tLObject, int i, xcd xcdVar, n57 n57Var, boolean z, String str) {
        this.e = lVar;
        this.b = tLObject;
        this.c = i;
        this.f = xcdVar;
        this.h = n57Var;
        this.d = z;
        this.n = str;
    }
}
