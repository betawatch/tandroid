// default package

import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gwc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                mwc mwcVar = (mwc) this.b;
                dwc dwcVar = (dwc) this.c;
                if (mwcVar.c == 0 && mwcVar.L == dwcVar && dwcVar.R) {
                    dwcVar.R = false;
                    dwcVar.f0 = -1;
                    dwcVar.invalidate();
                    return;
                }
                return;
            case 1:
                mwc mwcVar2 = (mwc) this.b;
                n7 n7Var = (n7) this.c;
                if (mwcVar2.Y == n7Var) {
                    bm.H3(n7Var);
                    return;
                }
                return;
            case 2:
                mwc mwcVar3 = (mwc) this.b;
                String str = (String) this.c;
                mwcVar3.k0 = false;
                if (mwcVar3.c == 0) {
                    dwc dwcVar2 = mwcVar3.L;
                    if (dwcVar2 != null) {
                        dwcVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str == null || str.trim().isEmpty()) {
                    mf4.b("VoiceLive: field: style failed");
                    dwc dwcVar3 = mwcVar3.L;
                    if (dwcVar3 != null) {
                        dwcVar3.setBusy(false);
                        return;
                    }
                    return;
                }
                mwcVar3.g0 = str.trim();
                mwcVar3.h0 = mwcVar3.b().size();
                dwc dwcVar4 = mwcVar3.L;
                if (dwcVar4 != null) {
                    dwcVar4.setRevertShown(true);
                    mwcVar3.L.setRebuildNext(true);
                }
                mwcVar3.p();
                dwc dwcVar5 = mwcVar3.L;
                if (dwcVar5 != null) {
                    dwcVar5.setRebuildNext(false);
                    mwcVar3.L.setBusy(false);
                    return;
                }
                return;
            case 3:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 4:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((zkc) this.c);
                return;
            case 5:
                kxc kxcVar = (kxc) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                yxa yxaVar = (yxa) kxcVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new gwc(yxaVar, atomicBoolean, (byte) 6), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 6:
                yxa yxaVar2 = (yxa) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (yxaVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) yxaVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 7:
                zkc zkcVar = (zkc) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                zkcVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 8:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(kh6.M0(2131748514, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new tg6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 9:
                ((pl5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 10:
                lr7[] lr7VarArr = (lr7[]) this.b;
                lr7VarArr[0].setOnDismissListener(new di8((TLRPC.User) this.c, (byte) 17));
                lr7VarArr[0].dismiss();
                return;
            case 11:
                ((ny0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((yzc) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((yzc) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((j0d) this.b).h);
                return;
            case 15:
                l0d l0dVar = (l0d) this.b;
                n0d n0dVar = (n0d) this.c;
                l0dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = l0dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = l0dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, l0dVar.j);
                        EGLSurface eGLSurface2 = n0dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(l0dVar.i, eGLSurface2);
                        }
                        n0dVar.h = EGL14.EGL_NO_SURFACE;
                        if (l0dVar.f.length == 0) {
                            l0dVar.b();
                        }
                    }
                    return;
                } finally {
                    n0dVar.b.release();
                }
            case 16:
                ((glc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                t1d t1dVar = (t1d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (t1dVar.b1 || userFull == null) {
                    return;
                }
                t1dVar.D1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                t1dVar.d(cardVar);
                return;
            case 18:
                w1d w1dVar = (w1d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof ozc) {
                    w1dVar.getClass();
                    if (m41.a(eVar)) {
                        m41.b0(eVar).I(R.raw.contact_check, kh6.M0(2131742672, null), kh6.M0(2131742671, null)).j();
                    }
                }
                w1dVar.finishFragment();
                return;
            case 19:
                c2d c2dVar = (c2d) this.b;
                x85 x85Var = (x85) this.c;
                c2dVar.getClass();
                x85Var.C();
                c2dVar.a.h3.O(true);
                return;
            case 20:
                c2d c2dVar2 = (c2d) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c2dVar2.getResourceProvider(), c2dVar2.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131742715, null);
                alertDialog$Builder.a.U = kh6.M0(2131742717, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131742720, null), new v7a(c2dVar2, cVar, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                de[] deVarArr = (de[]) this.b;
                Runnable runnable = (Runnable) this.c;
                deVarArr[0].dismiss();
                runnable.run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((m3d) this.b).h);
                return;
            case 23:
                e5d e5dVar = (e5d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    e5dVar.a.E0(true);
                    return;
                }
                return;
            case 24:
                j5d j5dVar = (j5d) this.b;
                String str2 = (String) this.c;
                j5dVar.d.clear();
                j5dVar.e.clear();
                j5dVar.f = true;
                j5dVar.F(str2, "", true);
                j5dVar.h = str2;
                j5dVar.f();
                j5dVar.E = null;
                return;
            case 25:
                j5d j5dVar2 = (j5d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = j5dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                xi7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                xi7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = j5dVar2.y;
                j5dVar2.y = null;
                j5dVar2.F(str3, "", false);
                return;
            case 26:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 27:
                ((tu) this.b).g0.a((Integer) this.c);
                return;
            case 28:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((x6d) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            default:
                p6d p6dVar = (p6d) this.b;
                String str4 = (String) this.c;
                xi7 messagesController = p6dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new de7(messagesController, (byte) 2));
                p6dVar.a.h3.O(true);
                return;
        }
    }
}
