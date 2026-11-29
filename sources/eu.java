// default package

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ eu(l11 l11Var, ie[] ieVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = l11Var;
        this.f = ieVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xa9 L;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                o oVar = (o) this.e;
                TLObject tLObject = (TLObject) this.b;
                int i2 = this.c;
                TLRPC.WebPage webPage = (TLRPC.WebPage) this.f;
                s67 s67Var = (s67) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof TLRPC.TL_messages_webPage;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ye7.t1(i2).k4(tL_messages_webPage.users, false);
                    ye7.t1(i2).d4(tL_messages_webPage.chats, false);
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
                                    m[] mVarArr = oVar.v0;
                                    if (i >= mVarArr.length) {
                                        if (s67Var != null) {
                                            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                            tL_messages_messages.messages.add(s67Var.k);
                                            nh7.a0(i2).i1(-2, 0, s67Var.r1 ? 1 : 0, s67.B0(s67Var.k), 0L, tL_messages_messages, false);
                                            break;
                                        }
                                    } else {
                                        ey eyVar = mVarArr[i].c;
                                        if (eyVar.F == webPage && (L = oVar.v0[i].b.L(eyVar.b() - 1)) != null) {
                                            oVar.v0[i].c.y(L);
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
                        if (!oVar.e0.isEmpty() && oVar.e0.get(0) == webPage) {
                            if (s67Var != null) {
                                s67Var.k.media.webpage = tL_webPage;
                                TLRPC.TL_messages_messages tL_messages_messages2 = new TLRPC.TL_messages_messages();
                                tL_messages_messages2.messages.add(s67Var.k);
                                nh7.a0(i2).i1(-2, 0, s67Var.r1 ? 1 : 0, s67.B0(s67Var.k), 0L, tL_messages_messages2, false);
                            }
                            ArrayList arrayList = oVar.e0;
                            if (z3) {
                                arrayList.add(tL_webPage);
                            } else {
                                arrayList.set(0, tL_webPage);
                            }
                            if (oVar.e0.size() == 1) {
                                a.b.getSharedPreferences("articles", 0).edit().remove("article" + tL_webPage.id).commit();
                                oVar.c0(z3 ? 1 : 0, tL_webPage, false);
                                if (str != null) {
                                    oVar.T(str, false);
                                }
                            }
                        }
                        zj6 zj6Var = new zj6(1);
                        zj6Var.k(tL_webPage.id, tL_webPage);
                        nh7 a0 = nh7.a0(i2);
                        if (!nh7.s0(zj6Var)) {
                            a0.a.c(new gf7(a0, zj6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            case 1:
                l11 l11Var = (l11) this.e;
                ie[] ieVarArr = (ie[]) this.f;
                TLObject tLObject3 = (TLObject) this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (l11Var != null) {
                    l11Var.b();
                } else {
                    try {
                        ieVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    ieVarArr[0] = null;
                }
                if (tLObject3 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject3;
                    ye7.t1(i5).k4(webpagepreview.users, false);
                    ye7.t1(i5).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        TLRPC.WebPage webPage2 = tL_messageMediaWebPage.webpage;
                        if ((webPage2 instanceof TLRPC.TL_webPage) && webPage2.cached_page != null) {
                            op7.f(i5).k(92, tL_messageMediaWebPage.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (hb4.h != null && uri2.equals(hb4.i)) {
                                hb4.i = null;
                                if (!z) {
                                    kb4 kb4Var = hb4.h;
                                    kb4Var.g = "open_link";
                                    kb4Var.h = "external";
                                }
                            }
                            if (z) {
                                m11.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (hb4.h != null) {
                    hb4.i = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
            default:
                xn3 xn3Var = (xn3) this.e;
                int[] iArr = (int[]) this.b;
                String str2 = (String) this.n;
                String str3 = (String) this.f;
                boolean z6 = this.d;
                int i6 = this.c;
                Runnable runnable = (Runnable) this.h;
                if (!xn3Var.l) {
                    xn3Var.g = iArr;
                    cg cgVar = xn3Var.d;
                    jp3 jp3Var = (jp3) cgVar.c;
                    int i7 = cgVar.b;
                    wn3 wn3Var = (wn3) cgVar.d;
                    if (!jp3Var.h && i7 == jp3Var.p) {
                        String p = DictationAsr.p(str2, str3, z6);
                        jp3Var.o = p;
                        if (!p.trim().isEmpty()) {
                            xn3 xn3Var2 = jp3Var.n;
                            String str4 = xn3Var2 != null ? xn3Var2.n : null;
                            if (str4 == null) {
                                str4 = wn3Var.t();
                            }
                            jp3Var.k(str4);
                        }
                        int length = i6 <= 0 ? str2.length() : DictationAsr.p(str2, str3.substring(0, i6), z6).length();
                        if (!jp3Var.g) {
                            jp3Var.c.g(length, jp3Var.o);
                        }
                    }
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ eu(xn3 xn3Var, int[] iArr, String str, String str2, boolean z, int i, Runnable runnable) {
        this.e = xn3Var;
        this.b = iArr;
        this.n = str;
        this.f = str2;
        this.d = z;
        this.c = i;
        this.h = runnable;
    }

    public /* synthetic */ eu(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, s67 s67Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = s67Var;
        this.d = z;
        this.n = str;
    }
}
