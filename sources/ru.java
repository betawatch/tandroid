// default package

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ru(d21 d21Var, ze[] zeVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = d21Var;
        this.f = zeVarArr;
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
        kg9 N;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                l lVar = (l) this.e;
                TLObject tLObject = this.b;
                int i2 = this.c;
                j2d j2dVar = (j2d) this.f;
                xa7 xa7Var = (xa7) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof ked;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    ked kedVar = (ked) tLObject;
                    gj7.w1(i2).q4(kedVar.users, false);
                    gj7.w1(i2).j4(kedVar.chats, false);
                    tLObject2 = kedVar.webpage;
                }
                if (!(tLObject2 instanceof k2d)) {
                    if (tLObject2 instanceof n2d) {
                        n2d n2dVar = (n2d) tLObject2;
                        fhc fhcVar = j2dVar.cached_page;
                        if (fhcVar != null) {
                            int i3 = fhcVar.views;
                            int i4 = n2dVar.cached_page_views;
                            if (i3 != i4) {
                                fhcVar.views = i4;
                                fhcVar.flags |= 8;
                                while (true) {
                                    k[] kVarArr = lVar.y0;
                                    if (i >= kVarArr.length) {
                                        if (xa7Var != null) {
                                            rcd rcdVar = new rcd();
                                            rcdVar.messages.add(xa7Var.k);
                                            xl7.b0(i2).m1(-2, 0, xa7Var.r1 ? 1 : 0, xa7.E0(xa7Var.k), 0L, rcdVar, false);
                                            break;
                                        }
                                    } else {
                                        my myVar = kVarArr[i].c;
                                        if (myVar.I == j2dVar && (N = lVar.y0[i].b.N(myVar.b() - 1)) != null) {
                                            lVar.y0[i].c.y(N);
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    k2d k2dVar = (k2d) tLObject2;
                    if (k2dVar.cached_page != null) {
                        if (!lVar.h0.isEmpty() && lVar.h0.get(0) == j2dVar) {
                            if (xa7Var != null) {
                                xa7Var.k.media.webpage = k2dVar;
                                rcd rcdVar2 = new rcd();
                                rcdVar2.messages.add(xa7Var.k);
                                xl7.b0(i2).m1(-2, 0, xa7Var.r1 ? 1 : 0, xa7.E0(xa7Var.k), 0L, rcdVar2, false);
                            }
                            ArrayList arrayList = lVar.h0;
                            if (z3) {
                                arrayList.add(k2dVar);
                            } else {
                                arrayList.set(0, k2dVar);
                            }
                            if (lVar.h0.size() == 1) {
                                a.b.getSharedPreferences("articles", 0).edit().remove("article" + k2dVar.id).commit();
                                lVar.c0(z3 ? 1 : 0, k2dVar, false);
                                if (str != null) {
                                    lVar.T(str, false);
                                }
                            }
                        }
                        xo6 xo6Var = new xo6(1);
                        xo6Var.k(k2dVar.id, k2dVar);
                        xl7 b0 = xl7.b0(i2);
                        if (!xl7.t0(xo6Var)) {
                            b0.a.b(new oj7(b0, xo6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            default:
                d21 d21Var = (d21) this.e;
                ze[] zeVarArr = (ze[]) this.f;
                TLObject tLObject3 = this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (d21Var != null) {
                    d21Var.b();
                } else {
                    try {
                        zeVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    zeVarArr[0] = null;
                }
                if (tLObject3 instanceof led) {
                    led ledVar = (led) tLObject3;
                    gj7.w1(i5).q4(ledVar.users, false);
                    gj7.w1(i5).j4(ledVar.chats, false);
                    TLRPC.MessageMedia messageMedia = ledVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        j2d j2dVar2 = tL_messageMediaWebPage.webpage;
                        if ((j2dVar2 instanceof k2d) && j2dVar2.cached_page != null) {
                            yv7.f(i5).k(94, tL_messageMediaWebPage.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (ue4.i != null && uri2.equals(ue4.j)) {
                                ue4.j = null;
                                if (!z) {
                                    xe4 xe4Var = ue4.i;
                                    xe4Var.g = "open_link";
                                    xe4Var.h = "external";
                                }
                            }
                            if (z) {
                                e21.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (ue4.i != null) {
                    ue4.j = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
        }
    }

    public /* synthetic */ ru(l lVar, TLObject tLObject, int i, j2d j2dVar, xa7 xa7Var, boolean z, String str) {
        this.e = lVar;
        this.b = tLObject;
        this.c = i;
        this.f = j2dVar;
        this.h = xa7Var;
        this.d = z;
        this.n = str;
    }
}
