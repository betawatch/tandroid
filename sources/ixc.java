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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ixc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ixc(Object obj, Object obj2, byte b) {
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
        w6d w6dVar = (w6d) this.b;
        v6d v6dVar = (v6d) this.c;
        w6dVar.getClass();
        byte[] bArr = new byte[65536];
        try {
            inputStream = v6dVar.b.getInputStream();
        } catch (Exception unused) {
            w6dVar.d(v6dVar, true);
            return;
        }
        while (true) {
            synchronized (w6dVar.a) {
                while (!w6dVar.u && w6dVar.m.get(Integer.valueOf(v6dVar.a)) == v6dVar && (!w6dVar.t || !v6dVar.e || v6dVar.c == 0)) {
                    w6dVar.a.wait();
                }
                if (w6dVar.u || w6dVar.m.get(Integer.valueOf(v6dVar.a)) != v6dVar) {
                    break;
                }
                int read = inputStream.read(bArr, 0, (int) Math.min(65536L, v6dVar.c));
                if (read < 0) {
                    w6dVar.d(v6dVar, true);
                    return;
                }
                if (read != 0) {
                    byte[] bArr2 = new byte[read];
                    System.arraycopy(bArr, 0, bArr2, 0, read);
                    synchronized (w6dVar.a) {
                        if (w6dVar.u || w6dVar.m.get(Integer.valueOf(v6dVar.a)) != v6dVar || !w6dVar.t) {
                            break;
                        }
                        v6dVar.c -= read;
                        w6dVar.n(2, v6dVar.a, bArr2);
                    }
                }
                w6dVar.d(v6dVar, true);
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
        pn1 pn1Var;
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
                xp7[] xp7VarArr = (xp7[]) this.b;
                xp7VarArr[0].setOnDismissListener(new rg8((TLRPC.User) this.c, (byte) 17));
                xp7VarArr[0].dismiss();
                return;
            case 1:
                ((dy0) this.b).a((Canvas) this.c);
                return;
            case 2:
                ((zyc) this.b).e((Canvas) this.c);
                return;
            case 3:
                ((zyc) this.b).f((Canvas) this.c);
                return;
            case 4:
                ((ViewGroup) this.c).removeView(((kzc) this.b).h);
                return;
            case 5:
                mzc mzcVar = (mzc) this.b;
                ozc ozcVar = (ozc) this.c;
                mzcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = mzcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = mzcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, mzcVar.j);
                        EGLSurface eGLSurface2 = ozcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(mzcVar.i, eGLSurface2);
                        }
                        ozcVar.h = EGL14.EGL_NO_SURFACE;
                        if (mzcVar.f.length == 0) {
                            mzcVar.b();
                        }
                    }
                    return;
                } finally {
                    ozcVar.b.release();
                }
            case 6:
                ((fkc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 7:
                t0d t0dVar = (t0d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (t0dVar.b1 || userFull == null) {
                    return;
                }
                t0dVar.D1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                t0dVar.d(cardVar);
                return;
            case 8:
                w0d w0dVar = (w0d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof pyc) {
                    w0dVar.getClass();
                    if (c41.a(eVar)) {
                        c41.b0(eVar).I(R.raw.contact_check, ag6.M0(2131742680, null), ag6.M0(2131742679, null)).j();
                    }
                }
                w0dVar.finishFragment();
                return;
            case 9:
                c1d c1dVar = (c1d) this.b;
                m75 m75Var = (m75) this.c;
                c1dVar.getClass();
                m75Var.C();
                c1dVar.a.g3.O(true);
                return;
            case 10:
                c1d c1dVar2 = (c1d) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c1dVar2.getResourceProvider(), c1dVar2.getParentActivity());
                alertDialog$Builder.a.S = ag6.M0(2131742723, null);
                alertDialog$Builder.a.U = ag6.M0(2131742725, null);
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.j(ag6.M0(2131742728, null), new q3a(c1dVar2, cVar, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                qd[] qdVarArr = (qd[]) this.b;
                Runnable runnable = (Runnable) this.c;
                qdVarArr[0].dismiss();
                runnable.run();
                return;
            case 12:
                ((ViewGroup) this.c).removeView(((j2d) this.b).h);
                return;
            case 13:
                b4d b4dVar = (b4d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    b4dVar.a.E0(true);
                    return;
                }
                return;
            case 14:
                h4d h4dVar = (h4d) this.b;
                String str3 = (String) this.c;
                h4dVar.d.clear();
                h4dVar.e.clear();
                h4dVar.f = true;
                h4dVar.F(str3, "", true);
                h4dVar.h = str3;
                h4dVar.f();
                h4dVar.E = null;
                return;
            case 15:
                h4d h4dVar2 = (h4d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = h4dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                kh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                kh7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str4 = h4dVar2.y;
                h4dVar2.y = null;
                h4dVar2.F(str4, "", false);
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
                ((ju) this.b).g0.a((Integer) this.c);
                return;
            case 18:
                b8 b8Var = (b8) this.b;
                b8Var.setEnabled(((w5d) this.c).b() != null);
                b8Var.animate().alpha(b8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 19:
                p5d p5dVar = (p5d) this.b;
                String str5 = (String) this.c;
                kh7 messagesController = p5dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str5;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new rc7(messagesController, b));
                p5dVar.a.g3.O(true);
                return;
            case 20:
                w5d w5dVar = (w5d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = w5dVar.a;
                w5dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    kh7.s1(i5).k4(tL_messages_webPage.users, false);
                    kh7.s1(i5).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    w5dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            w5dVar.h = webPage;
                        }
                    }
                    w5dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    w5dVar.h = null;
                }
                if (!tla.s0 && webPage2 != null && (pn1Var = w5dVar.l) != null) {
                    pn1Var.run();
                }
                w5dVar.c();
                return;
            case 21:
                ((w5d) this.b).m.remove((ixc) this.c);
                return;
            case 22:
                final n6d n6dVar = (n6d) this.b;
                n6dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: m6d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str6 = (String) obj;
                        n6d n6dVar2 = n6d.this;
                        String[] strArr = n6dVar2.c;
                        strArr[0] = strArr[0].replace(n6dVar2.d, "/signature/".concat(str6.substring(1, str6.length() - 1)));
                        n6dVar2.b.countDown();
                    }
                });
                return;
            case 23:
                a();
                return;
            case 24:
                w6d w6dVar = (w6d) this.b;
                String str6 = (String) this.c;
                w6dVar.getClass();
                try {
                    byte[] decode = Base64.decode(str6.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        w6dVar.h();
                    } else {
                        w6dVar.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e2) {
                    ef4.g(e2, true);
                    w6dVar.h();
                    return;
                }
            case 25:
                ((w6d) this.b).m((byte[]) this.c);
                return;
            case 26:
                o7d o7dVar = (o7d) this.b;
                String str7 = (String) this.c;
                p7d p7dVar = o7dVar.a;
                Activity parentActivity = p7dVar.getParentActivity();
                e97 e97Var = p7dVar.n;
                if (parentActivity != null) {
                    if (e21.a) {
                        ef4.b(str7);
                    }
                    str7.getClass();
                    if (str7.equals("share_game")) {
                        e97Var.k.with_my_score = false;
                    } else if (str7.equals("share_score")) {
                        e97Var.k.with_my_score = true;
                    }
                    p7dVar.showDialog(fla.B0(p7dVar.getParentActivity(), e97Var, null, false, p7dVar.h));
                    return;
                }
                return;
            case 27:
                q8d q8dVar = (q8d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                q8dVar.t = tL_messageMediaWidget;
                q8dVar.s = tL_messageMediaWidget.public_data_hash;
                t8d.a(q8dVar, t8d.D(tL_messageMediaWidget.chat_data), t8d.D(tL_messageMediaWidget.public_data));
                return;
            case 28:
                ((xn3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            default:
                ak7 ak7Var = (ak7) this.b;
                q8d q8dVar2 = (q8d) this.c;
                long j = q8dVar2.c;
                int i6 = q8dVar2.d;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ak7Var.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i6, new Object[0]);
                        try {
                            if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                                str2 = queryFinalized.stringValue(0);
                            }
                            queryFinalized.dispose();
                            SQLiteCursor queryFinalized2 = ak7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i6 + " ORDER BY date DESC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    arrayList.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                                } catch (Exception e3) {
                                    e = e3;
                                    str = str2;
                                    sQLiteCursor = queryFinalized2;
                                    ak7Var.p(e, true);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    str2 = str;
                                    Object[] objArr2 = {str2, arrayList};
                                    ArrayList arrayList2 = (ArrayList) objArr2[1];
                                    sQLiteCursor2 = arrayList2.isEmpty();
                                    if (sQLiteCursor2 == 0) {
                                    }
                                    pl.e3(new n8d(q8dVar2, objArr2, objArr == true ? 1 : 0));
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
                    r8d k = t8d.k(q8dVar2.a());
                    synchronized (k) {
                        if (k.a.isEmpty()) {
                            for (int i7 = 0; i7 < arrayList22.size() && i7 < 4; i7++) {
                                k.a.add((int[]) arrayList22.get(i7));
                            }
                        }
                    }
                }
                pl.e3(new n8d(q8dVar2, objArr22, objArr == true ? 1 : 0));
                return;
        }
    }
}
