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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ fu(k21 k21Var, ee[] eeVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = k21Var;
        this.f = eeVarArr;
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
        co9 N;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                o oVar = (o) this.e;
                TLObject tLObject = this.b;
                int i2 = this.c;
                TLRPC.WebPage webPage = (TLRPC.WebPage) this.f;
                ug7 ug7Var = (ug7) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof TLRPC.TL_messages_webPage;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ep7.s1(i2).k4(tL_messages_webPage.users, false);
                    ep7.s1(i2).d4(tL_messages_webPage.chats, false);
                    tLObject2 = tL_messages_webPage.webpage;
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
                                        if (ug7Var != null) {
                                            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                            tL_messages_messages.messages.add(ug7Var.k);
                                            sr7.a0(i2).l1(-2, 0, ug7Var.r1 ? 1 : 0, ug7.B0(ug7Var.k), 0L, tL_messages_messages, false);
                                            break;
                                        }
                                    } else {
                                        dy dyVar = mVarArr[i].c;
                                        if (dyVar.I == webPage && (N = oVar.y0[i].b.N(dyVar.b() - 1)) != null) {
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
                            if (ug7Var != null) {
                                ug7Var.k.media.webpage = tL_webPage;
                                TLRPC.TL_messages_messages tL_messages_messages2 = new TLRPC.TL_messages_messages();
                                tL_messages_messages2.messages.add(ug7Var.k);
                                sr7.a0(i2).l1(-2, 0, ug7Var.r1 ? 1 : 0, ug7.B0(ug7Var.k), 0L, tL_messages_messages2, false);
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
                        cu6 cu6Var = new cu6(1);
                        cu6Var.k(tL_webPage.id, tL_webPage);
                        sr7 a0 = sr7.a0(i2);
                        if (!sr7.s0(cu6Var)) {
                            a0.a.b(new mp7(a0, cu6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            default:
                k21 k21Var = (k21) this.e;
                ee[] eeVarArr = (ee[]) this.f;
                TLObject tLObject3 = this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (k21Var != null) {
                    k21Var.b();
                } else {
                    try {
                        eeVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    eeVarArr[0] = null;
                }
                if (tLObject3 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject3;
                    ep7.s1(i5).k4(webpagepreview.users, false);
                    ep7.s1(i5).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        TLRPC.WebPage webPage2 = tL_messageMediaWebPage.webpage;
                        if ((webPage2 instanceof TLRPC.TL_webPage) && webPage2.cached_page != null) {
                            v18.f(i5).k(94, tL_messageMediaWebPage.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (qh4.h != null && uri2.equals(qh4.i)) {
                                qh4.i = null;
                                if (!z) {
                                    th4 th4Var = qh4.h;
                                    th4Var.g = "open_link";
                                    th4Var.h = "external";
                                }
                            }
                            if (z) {
                                l21.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (qh4.h != null) {
                    qh4.i = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
        }
    }

    public /* synthetic */ fu(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, ug7 ug7Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = ug7Var;
        this.d = z;
        this.n = str;
    }
}
