// default package

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ dv(e31 e31Var, df[] dfVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = e31Var;
        this.f = dfVarArr;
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
        qo9 N;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                o oVar = (o) this.e;
                TLObject tLObject = this.b;
                int i2 = this.c;
                TLRPC.WebPage webPage = (TLRPC.WebPage) this.f;
                hh7 hh7Var = (hh7) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof lmc;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    lmc lmcVar = (lmc) tLObject;
                    wp7.w1(i2).q4(lmcVar.users, false);
                    wp7.w1(i2).j4(lmcVar.chats, false);
                    tLObject2 = lmcVar.webpage;
                }
                if (!(tLObject2 instanceof TLRPC.TL_webPage)) {
                    if (tLObject2 instanceof TLRPC.TL_webPageNotModified) {
                        TLRPC.TL_webPageNotModified tL_webPageNotModified = (TLRPC.TL_webPageNotModified) tLObject2;
                        TL_iv.Page page = webPage.cached_page;
                        if (page != null) {
                            int i3 = page.views;
                            int i4 = tL_webPageNotModified.cached_page_views;
                            if (i3 != i4) {
                                page.views = i4;
                                page.flags |= 8;
                                while (true) {
                                    m[] mVarArr = oVar.y0;
                                    if (i >= mVarArr.length) {
                                        if (hh7Var != null) {
                                            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                            tL_messages_messages.messages.add(hh7Var.k);
                                            ms7.b0(i2).m1(-2, 0, hh7Var.r1 ? 1 : 0, hh7.E0(hh7Var.k), 0L, tL_messages_messages, false);
                                            break;
                                        }
                                    } else {
                                        bz bzVar = mVarArr[i].c;
                                        if (bzVar.I == webPage && (N = oVar.y0[i].b.N(bzVar.b() - 1)) != null) {
                                            oVar.y0[i].c.y(N);
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) tLObject2;
                    if (tL_webPage.cached_page != null) {
                        if (!oVar.h0.isEmpty() && oVar.h0.get(0) == webPage) {
                            if (hh7Var != null) {
                                hh7Var.k.media.webpage = tL_webPage;
                                TLRPC.TL_messages_messages tL_messages_messages2 = new TLRPC.TL_messages_messages();
                                tL_messages_messages2.messages.add(hh7Var.k);
                                ms7.b0(i2).m1(-2, 0, hh7Var.r1 ? 1 : 0, hh7.E0(hh7Var.k), 0L, tL_messages_messages2, false);
                            }
                            ArrayList arrayList = oVar.h0;
                            if (z3) {
                                arrayList.add(tL_webPage);
                            } else {
                                arrayList.set(0, tL_webPage);
                            }
                            if (oVar.h0.size() == 1) {
                                a.b.getSharedPreferences("articles", 0).edit().remove("article" + tL_webPage.id).commit();
                                oVar.c0(z3 ? 1 : 0, tL_webPage, false);
                                if (str != null) {
                                    oVar.T(str, false);
                                }
                            }
                        }
                        dv6 dv6Var = new dv6(1);
                        dv6Var.k(tL_webPage.id, tL_webPage);
                        ms7 b0 = ms7.b0(i2);
                        if (!ms7.t0(dv6Var)) {
                            b0.a.b(new eq7(b0, dv6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            default:
                e31 e31Var = (e31) this.e;
                df[] dfVarArr = (df[]) this.f;
                TLObject tLObject3 = this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (e31Var != null) {
                    e31Var.b();
                } else {
                    try {
                        dfVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    dfVarArr[0] = null;
                }
                if (tLObject3 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject3;
                    wp7.w1(i5).q4(webpagepreview.users, false);
                    wp7.w1(i5).j4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        TLRPC.WebPage webPage2 = tL_messageMediaWebPage.webpage;
                        if ((webPage2 instanceof TLRPC.TL_webPage) && webPage2.cached_page != null) {
                            q28.f(i5).k(94, tL_messageMediaWebPage.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (mi4.i != null && uri2.equals(mi4.j)) {
                                mi4.j = null;
                                if (!z) {
                                    pi4 pi4Var = mi4.i;
                                    pi4Var.g = "open_link";
                                    pi4Var.h = "external";
                                }
                            }
                            if (z) {
                                f31.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (mi4.i != null) {
                    mi4.j = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
        }
    }

    public /* synthetic */ dv(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, hh7 hh7Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = hh7Var;
        this.d = z;
        this.n = str;
    }
}
