// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Base64;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.TextView;
import java.io.InputStream;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mad implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mad(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TLRPC.WebPage webPage;
        ro1 ro1Var;
        InputStream inputStream;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(on6.M0(2131748461, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new xm6(cm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 1:
                ((gr5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 2:
                dy7[] dy7VarArr = (dy7[]) this.b;
                dy7VarArr[0].setOnDismissListener(new rp8((TLRPC.User) this.c, (byte) 17));
                dy7VarArr[0].dismiss();
                return;
            case 3:
                ((bz0) this.b).a((Canvas) this.c);
                return;
            case 4:
                ((ecd) this.b).e((Canvas) this.c);
                return;
            case 5:
                ((ecd) this.b).f((Canvas) this.c);
                return;
            case 6:
                ((ViewGroup) this.c).removeView(((pcd) this.b).h);
                return;
            case 7:
                rcd rcdVar = (rcd) this.b;
                tcd tcdVar = (tcd) this.c;
                rcdVar.getClass();
                try {
                    EGLDisplay eGLDisplay = rcdVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = rcdVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, rcdVar.j);
                        EGLSurface eGLSurface2 = tcdVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(rcdVar.i, eGLSurface2);
                        }
                        tcdVar.h = EGL14.EGL_NO_SURFACE;
                        if (rcdVar.f.length == 0) {
                            rcdVar.b();
                        }
                    }
                    return;
                } finally {
                    tcdVar.b.release();
                }
            case 8:
                ((yvc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 9:
                zdd zddVar = (zdd) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (zddVar.e1 || userFull == null) {
                    return;
                }
                zddVar.G1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                zddVar.d(cardVar);
                return;
            case 10:
                ced cedVar = (ced) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof vbd) {
                    cedVar.getClass();
                    if (d51.a(eVar)) {
                        d51.b0(eVar).I(R.raw.contact_check, on6.M0(2131742604, null), on6.M0(2131742603, null)).j();
                    }
                }
                cedVar.finishFragment();
                return;
            case 11:
                jed jedVar = (jed) this.b;
                ge5 ge5Var = (ge5) this.c;
                jedVar.getClass();
                ge5Var.C();
                jedVar.a.k3.O(true);
                return;
            case 12:
                jed jedVar2 = (jed) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jedVar2.getResourceProvider(), jedVar2.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131742647, null);
                alertDialog$Builder.a.X = on6.M0(2131742649, null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131742652, null), new fed(jedVar2, cVar, c == true ? 1 : 0));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                ee[] eeVarArr = (ee[]) this.b;
                Runnable runnable = (Runnable) this.c;
                eeVarArr[0].dismiss();
                runnable.run();
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((rfd) this.b).h);
                return;
            case 15:
                jhd jhdVar = (jhd) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    jhdVar.a.M0(true);
                    return;
                }
                return;
            case 16:
                ohd ohdVar = (ohd) this.b;
                String str = (String) this.c;
                ohdVar.d.clear();
                ohdVar.e.clear();
                ohdVar.f = true;
                ohdVar.F(str, "", true);
                ohdVar.h = str;
                ohdVar.f();
                ohdVar.H = null;
                return;
            case 17:
                ohd ohdVar2 = (ohd) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = ohdVar2.I;
                i = ((e) wallpapersListActivity).currentAccount;
                ep7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                ep7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = ohdVar2.y;
                ohdVar2.y = null;
                ohdVar2.F(str2, "", false);
                return;
            case 18:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 19:
                ((vu) this.b).j0.a((Integer) this.c);
                return;
            case 20:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((djd) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 21:
                uid uidVar = (uid) this.b;
                String str3 = (String) this.c;
                ep7 messagesController = uidVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str3;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new kk7(messagesController, b));
                uidVar.a.k3.O(true);
                return;
            case 22:
                djd djdVar = (djd) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = djdVar.a;
                djdVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ep7.s1(i5).k4(tL_messages_webPage.users, false);
                    ep7.s1(i5).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    djdVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            djdVar.h = webPage;
                        }
                    }
                    djdVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    djdVar.h = null;
                }
                if (!hwa.s0 && webPage2 != null && (ro1Var = djdVar.l) != null) {
                    ro1Var.run();
                }
                djdVar.c();
                return;
            case 23:
                ((djd) this.b).m.remove((mad) this.c);
                return;
            case 24:
                final ujd ujdVar = (ujd) this.b;
                ujdVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: tjd
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str4 = (String) obj;
                        ujd ujdVar2 = ujd.this;
                        String[] strArr = ujdVar2.c;
                        strArr[0] = strArr[0].replace(ujdVar2.d, "/signature/".concat(str4.substring(1, str4.length() - 1)));
                        ujdVar2.b.countDown();
                    }
                });
                return;
            case 25:
                dkd dkdVar = (dkd) this.b;
                ckd ckdVar = (ckd) this.c;
                dkdVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = ckdVar.b.getInputStream();
                } catch (Exception unused) {
                    dkdVar.d(ckdVar, true);
                    return;
                }
                while (true) {
                    synchronized (dkdVar.a) {
                        while (!dkdVar.u && dkdVar.m.get(Integer.valueOf(ckdVar.a)) == ckdVar && (!dkdVar.t || !ckdVar.e || ckdVar.c == 0)) {
                            dkdVar.a.wait();
                        }
                        if (!dkdVar.u && dkdVar.m.get(Integer.valueOf(ckdVar.a)) == ckdVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, ckdVar.c));
                            if (read < 0) {
                                dkdVar.d(ckdVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (dkdVar.a) {
                                    if (!dkdVar.u && dkdVar.m.get(Integer.valueOf(ckdVar.a)) == ckdVar && dkdVar.t) {
                                        ckdVar.c -= read;
                                        dkdVar.n(2, ckdVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        dkdVar.d(ckdVar, true);
                        return;
                    }
                }
                return;
            case 26:
                dkd dkdVar2 = (dkd) this.b;
                String str4 = (String) this.c;
                dkdVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str4.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        dkdVar2.h();
                    } else {
                        dkdVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    pj4.g(e, true);
                    dkdVar2.h();
                    return;
                }
            case 27:
                ((dkd) this.b).m((byte[]) this.c);
                return;
            case 28:
                vkd vkdVar = (vkd) this.b;
                String str5 = (String) this.c;
                wkd wkdVar = vkdVar.a;
                Activity parentActivity = wkdVar.getParentActivity();
                ug7 ug7Var = wkdVar.n;
                if (parentActivity != null) {
                    if (g31.a) {
                        pj4.b(str5);
                    }
                    str5.getClass();
                    if (str5.equals("share_game")) {
                        ug7Var.k.with_my_score = false;
                    } else if (str5.equals("share_score")) {
                        ug7Var.k.with_my_score = true;
                    }
                    wkdVar.showDialog(tva.B0(wkdVar.getParentActivity(), ug7Var, null, false, wkdVar.h));
                    return;
                }
                return;
            default:
                xld xldVar = (xld) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                xldVar.t = tL_messageMediaWidget;
                xldVar.s = tL_messageMediaWidget.public_data_hash;
                amd.a(xldVar, amd.D(tL_messageMediaWidget.chat_data), amd.D(tL_messageMediaWidget.public_data));
                return;
        }
    }
}
