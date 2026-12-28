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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qkf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qkf(Object obj, Object obj2, byte b) {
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
                ykf ykfVar = (ykf) this.b;
                nkf nkfVar = (nkf) this.c;
                if (ykfVar.c == 0 && ykfVar.R == nkfVar && nkfVar.T) {
                    nkfVar.T = false;
                    nkfVar.h0 = -1;
                    nkfVar.invalidate();
                    return;
                }
                return;
            case 1:
                ykf ykfVar2 = (ykf) this.b;
                l7 l7Var = (l7) this.c;
                if (ykfVar2.e0 == l7Var) {
                    nm.J3(l7Var);
                    return;
                }
                return;
            case 2:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 3:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((w7f) this.c);
                return;
            case 4:
                wlf wlfVar = (wlf) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                ck9 ck9Var = (ck9) wlfVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new qkf(ck9Var, atomicBoolean, (byte) 5), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 5:
                ck9 ck9Var2 = (ck9) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (ck9Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) ck9Var2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 6:
                w7f w7fVar = (w7f) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                w7fVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 7:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ki6.M0(2131748418, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new th6(nm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 8:
                ((pm5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 9:
                cof cofVar = (cof) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                wrf wrfVar = new wrf();
                wrfVar.v0(nftitem);
                cofVar.presentFragment(wrfVar);
                return;
            case 10:
                fs7[] fs7VarArr = (fs7[]) this.b;
                fs7VarArr[0].setOnDismissListener(new ri8((qzc) this.c, (byte) 18));
                fs7VarArr[0].dismiss();
                return;
            case 11:
                ((vy0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((lof) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((lof) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((wof) this.b).h);
                return;
            case 15:
                yof yofVar = (yof) this.b;
                apf apfVar = (apf) this.c;
                yofVar.getClass();
                try {
                    EGLDisplay eGLDisplay = yofVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = yofVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, yofVar.j);
                        EGLSurface eGLSurface2 = apfVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(yofVar.i, eGLSurface2);
                        }
                        apfVar.h = EGL14.EGL_NO_SURFACE;
                        if (yofVar.f.length == 0) {
                            yofVar.b();
                        }
                    }
                    return;
                } finally {
                    apfVar.b.release();
                }
            case 16:
                ((d8f) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                hqf hqfVar = (hqf) this.b;
                rzc rzcVar = (rzc) this.c;
                if (hqfVar.e1 || rzcVar == null) {
                    return;
                }
                hqfVar.G1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = rzcVar.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                hqfVar.d(cardVar);
                return;
            case 18:
                lqf lqfVar = (lqf) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof cof) {
                    lqfVar.getClass();
                    if (u41.a(eVar)) {
                        u41.b0(eVar).I(R.raw.contact_check, ki6.M0(2131742531, null), ki6.M0(2131742530, null)).j();
                    }
                }
                lqfVar.finishFragment();
                return;
            case 19:
                sqf sqfVar = (sqf) this.b;
                db5 db5Var = (db5) this.c;
                sqfVar.getClass();
                db5Var.C();
                sqfVar.a.j3.O(true);
                return;
            case 20:
                sqf sqfVar2 = (sqf) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sqfVar2.getResourceProvider(), sqfVar2.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131742574, null);
                alertDialog$Builder.a.X = ki6.M0(2131742576, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131742579, null), new vhf(sqfVar2, cVar, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                ze[] zeVarArr = (ze[]) this.b;
                Runnable runnable = (Runnable) this.c;
                zeVarArr[0].dismiss();
                runnable.run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((asf) this.b).h);
                return;
            case 23:
                otf otfVar = (otf) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    otfVar.a.M0(true);
                    return;
                }
                return;
            case 24:
                ttf ttfVar = (ttf) this.b;
                String str = (String) this.c;
                ttfVar.d.clear();
                ttfVar.e.clear();
                ttfVar.f = true;
                ttfVar.F(str, "", true);
                ttfVar.h = str;
                ttfVar.f();
                ttfVar.H = null;
                return;
            case 25:
                ttf ttfVar2 = (ttf) this.b;
                l7d l7dVar = (l7d) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = ttfVar2.I;
                i = ((e) wallpapersListActivity).currentAccount;
                gj7.w1(i).q4(l7dVar.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                gj7.w1(i2).j4(l7dVar.chats, false);
                wallpapersListActivity.getMessagesStorage().r1(l7dVar.users, l7dVar.chats, true, true);
                String str2 = ttfVar2.y;
                ttfVar2.y = null;
                ttfVar2.F(str2, "", false);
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
                ((fv) this.b).j0.a((Integer) this.c);
                return;
            case 28:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((hvf) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            default:
                yuf yufVar = (yuf) this.b;
                String str3 = (String) this.c;
                gj7 messagesController = yufVar.getMessagesController();
                messagesController.getClass();
                wmd wmdVar = new wmd();
                wmdVar.url = str3;
                wmdVar.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(wmdVar, new le7(messagesController, (byte) 2));
                yufVar.a.j3.O(true);
                return;
        }
    }
}
