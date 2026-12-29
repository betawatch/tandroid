// default package

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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

    public /* synthetic */ ru(e21 e21Var, ze[] zeVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = e21Var;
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
        ci9 N;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                l lVar = (l) this.e;
                TLObject tLObject = this.b;
                int i2 = this.c;
                d5d d5dVar = (d5d) this.f;
                dc7 dc7Var = (dc7) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof ehd;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    ehd ehdVar = (ehd) tLObject;
                    mk7.w1(i2).o4(ehdVar.users, false);
                    mk7.w1(i2).h4(ehdVar.chats, false);
                    tLObject2 = ehdVar.webpage;
                }
                if (!(tLObject2 instanceof e5d)) {
                    if (tLObject2 instanceof h5d) {
                        h5d h5dVar = (h5d) tLObject2;
                        xjc xjcVar = d5dVar.cached_page;
                        if (xjcVar != null) {
                            int i3 = xjcVar.views;
                            int i4 = h5dVar.cached_page_views;
                            if (i3 != i4) {
                                xjcVar.views = i4;
                                xjcVar.flags |= 8;
                                while (true) {
                                    k[] kVarArr = lVar.y0;
                                    if (i >= kVarArr.length) {
                                        if (dc7Var != null) {
                                            kfd kfdVar = new kfd();
                                            kfdVar.messages.add(dc7Var.k);
                                            cn7.c0(i2).n1(-2, 0, dc7Var.r1 ? 1 : 0, dc7.E0(dc7Var.k), 0L, kfdVar, false);
                                            break;
                                        }
                                    } else {
                                        my myVar = kVarArr[i].c;
                                        if (myVar.I == d5dVar && (N = lVar.y0[i].b.N(myVar.b() - 1)) != null) {
                                            lVar.y0[i].c.y(N);
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    e5d e5dVar = (e5d) tLObject2;
                    if (e5dVar.cached_page != null) {
                        if (!lVar.h0.isEmpty() && lVar.h0.get(0) == d5dVar) {
                            if (dc7Var != null) {
                                dc7Var.k.media.webpage = e5dVar;
                                kfd kfdVar2 = new kfd();
                                kfdVar2.messages.add(dc7Var.k);
                                cn7.c0(i2).n1(-2, 0, dc7Var.r1 ? 1 : 0, dc7.E0(dc7Var.k), 0L, kfdVar2, false);
                            }
                            ArrayList arrayList = lVar.h0;
                            if (z3) {
                                arrayList.add(e5dVar);
                            } else {
                                arrayList.set(0, e5dVar);
                            }
                            if (lVar.h0.size() == 1) {
                                a.b.getSharedPreferences("articles", 0).edit().remove("article" + e5dVar.id).commit();
                                lVar.c0(z3 ? 1 : 0, e5dVar, false);
                                if (str != null) {
                                    lVar.T(str, false);
                                }
                            }
                        }
                        sp6 sp6Var = new sp6(1);
                        sp6Var.k(e5dVar.id, e5dVar);
                        cn7 c0 = cn7.c0(i2);
                        if (!cn7.u0(sp6Var)) {
                            c0.a.b(new uk7(c0, sp6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            default:
                e21 e21Var = (e21) this.e;
                ze[] zeVarArr = (ze[]) this.f;
                TLObject tLObject3 = this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (e21Var != null) {
                    e21Var.b();
                } else {
                    try {
                        zeVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    zeVarArr[0] = null;
                }
                if (tLObject3 instanceof fhd) {
                    fhd fhdVar = (fhd) tLObject3;
                    mk7.w1(i5).o4(fhdVar.users, false);
                    mk7.w1(i5).h4(fhdVar.chats, false);
                    TLRPC.MessageMedia messageMedia = fhdVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        d5d d5dVar2 = tL_messageMediaWebPage.webpage;
                        if ((d5dVar2 instanceof e5d) && d5dVar2.cached_page != null) {
                            ex7.f(i5).k(94, tL_messageMediaWebPage.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (ve4.i != null && uri2.equals(ve4.j)) {
                                ve4.j = null;
                                if (!z) {
                                    ye4 ye4Var = ve4.i;
                                    ye4Var.g = "open_link";
                                    ye4Var.h = "external";
                                }
                            }
                            if (z) {
                                f21.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (ve4.i != null) {
                    ve4.j = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
        }
    }

    public /* synthetic */ ru(l lVar, TLObject tLObject, int i, d5d d5dVar, dc7 dc7Var, boolean z, String str) {
        this.e = lVar;
        this.b = tLObject;
        this.c = i;
        this.f = d5dVar;
        this.h = dc7Var;
        this.d = z;
        this.n = str;
    }
}
