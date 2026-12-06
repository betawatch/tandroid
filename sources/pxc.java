// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.SystemClock;
import android.util.Base64;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class pxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pxc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x009e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        InputStream inputStream;
        d7d d7dVar = (d7d) this.b;
        c7d c7dVar = (c7d) this.c;
        d7dVar.getClass();
        byte[] bArr = new byte[65536];
        try {
            inputStream = c7dVar.b.getInputStream();
        } catch (Exception unused) {
            d7dVar.d(c7dVar, true);
            return;
        }
        while (true) {
            synchronized (d7dVar.a) {
                while (!d7dVar.u && d7dVar.m.get(Integer.valueOf(c7dVar.a)) == c7dVar && (!d7dVar.t || !c7dVar.e || c7dVar.c == 0)) {
                    d7dVar.a.wait();
                }
                if (d7dVar.u || d7dVar.m.get(Integer.valueOf(c7dVar.a)) != c7dVar) {
                    break;
                }
                int read = inputStream.read(bArr, 0, (int) Math.min(65536L, c7dVar.c));
                if (read < 0) {
                    d7dVar.d(c7dVar, true);
                    return;
                }
                if (read != 0) {
                    byte[] bArr2 = new byte[read];
                    System.arraycopy(bArr, 0, bArr2, 0, read);
                    synchronized (d7dVar.a) {
                        if (d7dVar.u || d7dVar.m.get(Integer.valueOf(c7dVar.a)) != c7dVar || !d7dVar.t) {
                            break;
                        }
                        c7dVar.c -= read;
                        d7dVar.n(2, c7dVar.a, bArr2);
                    }
                }
                d7dVar.d(c7dVar, true);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00be  */
    /* JADX WARN: Type inference failed for: r2v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v30 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TLRPC.WebPage webPage;
        vn1 vn1Var;
        Exception e;
        String str;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r2 = null;
        r2 = null;
        String str2 = null;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                dq7[] dq7VarArr = (dq7[]) this.b;
                dq7VarArr[0].setOnDismissListener(new yg8((TLRPC.User) this.c, (byte) 17));
                dq7VarArr[0].dismiss();
                return;
            case 1:
                ((iy0) this.b).a((Canvas) this.c);
                return;
            case 2:
                ((gzc) this.b).e((Canvas) this.c);
                return;
            case 3:
                ((gzc) this.b).f((Canvas) this.c);
                return;
            case 4:
                ((ViewGroup) this.c).removeView(((rzc) this.b).h);
                return;
            case 5:
                tzc tzcVar = (tzc) this.b;
                vzc vzcVar = (vzc) this.c;
                tzcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = tzcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = tzcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, tzcVar.j);
                        EGLSurface eGLSurface2 = vzcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(tzcVar.i, eGLSurface2);
                        }
                        vzcVar.h = EGL14.EGL_NO_SURFACE;
                        if (tzcVar.f.length == 0) {
                            tzcVar.b();
                        }
                    }
                    return;
                } finally {
                    vzcVar.b.release();
                }
            case 6:
                ((mkc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 7:
                a1d a1dVar = (a1d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (a1dVar.b1 || userFull == null) {
                    return;
                }
                a1dVar.D1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                a1dVar.d(cardVar);
                return;
            case 8:
                d1d d1dVar = (d1d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof wyc) {
                    d1dVar.getClass();
                    if (h41.a(eVar)) {
                        h41.b0(eVar).I(R.raw.contact_check, fg6.M0(2131742681, null), fg6.M0(2131742680, null)).j();
                    }
                }
                d1dVar.finishFragment();
                return;
            case 9:
                j1d j1dVar = (j1d) this.b;
                s75 s75Var = (s75) this.c;
                j1dVar.getClass();
                s75Var.C();
                j1dVar.a.h3.O(true);
                return;
            case 10:
                j1d j1dVar2 = (j1d) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j1dVar2.getResourceProvider(), j1dVar2.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131742724, null);
                alertDialog$Builder.a.U = fg6.M0(2131742726, null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131742729, null), new b7a(j1dVar2, cVar, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                wd[] wdVarArr = (wd[]) this.b;
                Runnable runnable = (Runnable) this.c;
                wdVarArr[0].dismiss();
                runnable.run();
                return;
            case 12:
                ((ViewGroup) this.c).removeView(((q2d) this.b).h);
                return;
            case 13:
                i4d i4dVar = (i4d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    i4dVar.a.E0(true);
                    return;
                }
                return;
            case 14:
                o4d o4dVar = (o4d) this.b;
                String str3 = (String) this.c;
                o4dVar.d.clear();
                o4dVar.e.clear();
                o4dVar.f = true;
                o4dVar.F(str3, "", true);
                o4dVar.h = str3;
                o4dVar.f();
                o4dVar.E = null;
                return;
            case 15:
                o4d o4dVar2 = (o4d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = o4dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                qh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                qh7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str4 = o4dVar2.y;
                o4dVar2.y = null;
                o4dVar2.F(str4, "", false);
                return;
            case 16:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 17:
                ((ou) this.b).g0.a((Integer) this.c);
                return;
            case 18:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((d6d) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 19:
                w5d w5dVar = (w5d) this.b;
                String str5 = (String) this.c;
                qh7 messagesController = w5dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str5;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new yc7(messagesController, b));
                w5dVar.a.h3.O(true);
                return;
            case 20:
                d6d d6dVar = (d6d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = d6dVar.a;
                d6dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    qh7.s1(i5).k4(tL_messages_webPage.users, false);
                    qh7.s1(i5).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    d6dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            d6dVar.h = webPage;
                        }
                    }
                    d6dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    d6dVar.h = null;
                }
                if (!fma.s0 && webPage2 != null && (vn1Var = d6dVar.l) != null) {
                    vn1Var.run();
                }
                d6dVar.c();
                return;
            case 21:
                ((d6d) this.b).m.remove((pxc) this.c);
                return;
            case 22:
                final u6d u6dVar = (u6d) this.b;
                u6dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: t6d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str6 = (String) obj;
                        u6d u6dVar2 = u6d.this;
                        String[] strArr = u6dVar2.c;
                        strArr[0] = strArr[0].replace(u6dVar2.d, "/signature/".concat(str6.substring(1, str6.length() - 1)));
                        u6dVar2.b.countDown();
                    }
                });
                return;
            case 23:
                a();
                return;
            case 24:
                d7d d7dVar = (d7d) this.b;
                String str6 = (String) this.c;
                d7dVar.getClass();
                try {
                    byte[] decode = Base64.decode(str6.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        d7dVar.h();
                    } else {
                        d7dVar.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e2) {
                    if4.g(e2, true);
                    d7dVar.h();
                    return;
                }
            case 25:
                ((d7d) this.b).m((byte[]) this.c);
                return;
            case 26:
                v7d v7dVar = (v7d) this.b;
                String str7 = (String) this.c;
                w7d w7dVar = v7dVar.a;
                Activity parentActivity = w7dVar.getParentActivity();
                k97 k97Var = w7dVar.n;
                if (parentActivity != null) {
                    if (j21.a) {
                        if4.b(str7);
                    }
                    str7.getClass();
                    if (str7.equals("share_game")) {
                        k97Var.k.with_my_score = false;
                    } else if (str7.equals("share_score")) {
                        k97Var.k.with_my_score = true;
                    }
                    w7dVar.showDialog(qla.B0(w7dVar.getParentActivity(), k97Var, null, false, w7dVar.h));
                    return;
                }
                return;
            case 27:
                w8d w8dVar = (w8d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                w8dVar.t = tL_messageMediaWidget;
                w8dVar.s = tL_messageMediaWidget.public_data_hash;
                z8d.a(w8dVar, z8d.D(tL_messageMediaWidget.chat_data), z8d.D(tL_messageMediaWidget.public_data));
                return;
            case 28:
                ((do3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            default:
                gk7 gk7Var = (gk7) this.b;
                w8d w8dVar2 = (w8d) this.c;
                long j = w8dVar2.c;
                int i6 = w8dVar2.d;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = gk7Var.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i6, new Object[0]);
                        try {
                            if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                                str2 = queryFinalized.stringValue(0);
                            }
                            queryFinalized.dispose();
                            SQLiteCursor queryFinalized2 = gk7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i6 + " ORDER BY date DESC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    arrayList.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                                } catch (Exception e3) {
                                    e = e3;
                                    str = str2;
                                    sQLiteCursor = queryFinalized2;
                                    gk7Var.p(e, true);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    str2 = str;
                                    Object[] objArr2 = {str2, arrayList};
                                    ArrayList arrayList2 = (ArrayList) objArr2[1];
                                    sQLiteCursor2 = arrayList2.isEmpty();
                                    if (sQLiteCursor2 == 0) {
                                    }
                                    ul.e3(new u8d(w8dVar2, objArr2, objArr == true ? 1 : 0));
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteCursor2 = queryFinalized2;
                                    if (sQLiteCursor2 != 0) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            }
                            queryFinalized2.dispose();
                        } catch (Exception e4) {
                            e = e4;
                            str = str2;
                            sQLiteCursor = queryFinalized;
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor2 = queryFinalized;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str = null;
                }
                Object[] objArr22 = {str2, arrayList};
                ArrayList arrayList22 = (ArrayList) objArr22[1];
                sQLiteCursor2 = arrayList22.isEmpty();
                if (sQLiteCursor2 == 0) {
                    x8d k = z8d.k(w8dVar2.a());
                    synchronized (k) {
                        if (k.a.isEmpty()) {
                            for (int i7 = 0; i7 < arrayList22.size() && i7 < 4; i7++) {
                                k.a.add((int[]) arrayList22.get(i7));
                            }
                        }
                    }
                }
                ul.e3(new u8d(w8dVar2, objArr22, objArr == true ? 1 : 0));
                return;
        }
    }
}
