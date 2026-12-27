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
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lse implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lse(Object obj, Object obj2, byte b) {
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
                ((VoIPService) this.b).lambda$startGroupCall$24((fcc) this.c);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((fv1) this.c);
                return;
            case 2:
                lue lueVar = (lue) this.b;
                String str = (String) this.c;
                lueVar.q0 = false;
                if (lueVar.c == 0) {
                    bue bueVar = lueVar.R;
                    if (bueVar != null) {
                        bueVar.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str == null || str.trim().isEmpty()) {
                    mk4.b("VoiceLive: field: style failed");
                    bue bueVar2 = lueVar.R;
                    if (bueVar2 != null) {
                        bueVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                lueVar.m0 = str.trim();
                lueVar.n0 = lueVar.a().size();
                bue bueVar3 = lueVar.R;
                if (bueVar3 != null) {
                    bueVar3.setRevertShown(true);
                    lueVar.R.setRebuildNext(true);
                }
                lueVar.r();
                bue bueVar4 = lueVar.R;
                if (bueVar4 != null) {
                    bueVar4.setRebuildNext(false);
                    lueVar.R.setBusy(false);
                    return;
                }
                return;
            case 3:
                lue lueVar2 = (lue) this.b;
                bue bueVar5 = (bue) this.c;
                if (lueVar2.c == 0 && lueVar2.R == bueVar5 && bueVar5.T) {
                    bueVar5.T = false;
                    bueVar5.h0 = -1;
                    bueVar5.invalidate();
                    return;
                }
                return;
            case 4:
                lue lueVar3 = (lue) this.b;
                n7 n7Var = (n7) this.c;
                if (lueVar3.e0 == n7Var) {
                    an.J3(n7Var);
                    return;
                }
                return;
            case 5:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 6:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((jhe) this.c);
                return;
            case 7:
                jve jveVar = (jve) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                x5b x5bVar = (x5b) jveVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new lse(x5bVar, atomicBoolean, (byte) 8), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 8:
                x5b x5bVar2 = (x5b) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (x5bVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) x5bVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 9:
                jhe jheVar = (jhe) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                jheVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 10:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(qo6.M0(2131748418, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new zn6(an.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 11:
                ((es5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 12:
                pxe pxeVar = (pxe) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                k1f k1fVar = new k1f();
                k1fVar.v0(nftitem);
                pxeVar.presentFragment(k1fVar);
                return;
            case 13:
                lz7[] lz7VarArr = (lz7[]) this.b;
                lz7VarArr[0].setOnDismissListener(new ar8((TLRPC.User) this.c, (byte) 18));
                lz7VarArr[0].dismiss();
                return;
            case 14:
                ((vz0) this.b).a((Canvas) this.c);
                return;
            case 15:
                ((zxe) this.b).e((Canvas) this.c);
                return;
            case 16:
                ((zxe) this.b).f((Canvas) this.c);
                return;
            case 17:
                ((ViewGroup) this.c).removeView(((kye) this.b).h);
                return;
            case 18:
                mye myeVar = (mye) this.b;
                oye oyeVar = (oye) this.c;
                myeVar.getClass();
                try {
                    EGLDisplay eGLDisplay = myeVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = myeVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, myeVar.j);
                        EGLSurface eGLSurface2 = oyeVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(myeVar.i, eGLSurface2);
                        }
                        oyeVar.h = EGL14.EGL_NO_SURFACE;
                        if (myeVar.f.length == 0) {
                            myeVar.b();
                        }
                    }
                    return;
                } finally {
                    oyeVar.b.release();
                }
            case 19:
                ((qhe) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 20:
                uze uzeVar = (uze) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (uzeVar.e1 || userFull == null) {
                    return;
                }
                uzeVar.G1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                uzeVar.d(cardVar);
                return;
            case 21:
                yze yzeVar = (yze) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof pxe) {
                    yzeVar.getClass();
                    if (x51.a(eVar)) {
                        x51.b0(eVar).I(R.raw.contact_check, qo6.M0(2131742531, null), qo6.M0(2131742530, null)).j();
                    }
                }
                yzeVar.finishFragment();
                return;
            case 22:
                f0f f0fVar = (f0f) this.b;
                hf5 hf5Var = (hf5) this.c;
                f0fVar.getClass();
                hf5Var.C();
                f0fVar.a.j3.O(true);
                return;
            case 23:
                f0f f0fVar2 = (f0f) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f0fVar2.getResourceProvider(), f0fVar2.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131742574, null);
                alertDialog$Builder.a.X = qo6.M0(2131742576, null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131742579, null), new ire(f0fVar2, cVar, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 24:
                df[] dfVarArr = (df[]) this.b;
                Runnable runnable = (Runnable) this.c;
                dfVarArr[0].dismiss();
                runnable.run();
                return;
            case 25:
                ((ViewGroup) this.c).removeView(((o1f) this.b).h);
                return;
            case 26:
                e3f e3fVar = (e3f) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    e3fVar.a.M0(true);
                    return;
                }
                return;
            case 27:
                j3f j3fVar = (j3f) this.b;
                String str2 = (String) this.c;
                j3fVar.d.clear();
                j3fVar.e.clear();
                j3fVar.f = true;
                j3fVar.F(str2, "", true);
                j3fVar.h = str2;
                j3fVar.f();
                j3fVar.H = null;
                return;
            case 28:
                j3f j3fVar2 = (j3f) this.b;
                ijc ijcVar = (ijc) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = j3fVar2.I;
                i = ((e) wallpapersListActivity).currentAccount;
                kq7.w1(i).q4(ijcVar.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                kq7.w1(i2).j4(ijcVar.chats, false);
                wallpapersListActivity.getMessagesStorage().r1(ijcVar.users, ijcVar.chats, true, true);
                String str3 = j3fVar2.y;
                j3fVar2.y = null;
                j3fVar2.F(str3, "", false);
                return;
            default:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
        }
    }
}
