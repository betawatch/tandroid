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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pse implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pse(Object obj, Object obj2, byte b) {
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
                xse xseVar = (xse) this.b;
                mse mseVar = (mse) this.c;
                if (xseVar.c == 0 && xseVar.R == mseVar && mseVar.T) {
                    mseVar.T = false;
                    mseVar.h0 = -1;
                    mseVar.invalidate();
                    return;
                }
                return;
            case 1:
                xse xseVar2 = (xse) this.b;
                n7 n7Var = (n7) this.c;
                if (xseVar2.e0 == n7Var) {
                    an.J3(n7Var);
                    return;
                }
                return;
            case 2:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 3:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((xfe) this.c);
                return;
            case 4:
                vte vteVar = (vte) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                y4b y4bVar = (y4b) vteVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new pse(y4bVar, atomicBoolean, (byte) 5), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 5:
                y4b y4bVar2 = (y4b) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (y4bVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) y4bVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 6:
                xfe xfeVar = (xfe) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                xfeVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 7:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(oo6.M0(2131748418, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new xn6(an.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 8:
                ((cs5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 9:
                bwe bweVar = (bwe) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                vze vzeVar = new vze();
                vzeVar.v0(nftitem);
                bweVar.presentFragment(vzeVar);
                return;
            case 10:
                xy7[] xy7VarArr = (xy7[]) this.b;
                xy7VarArr[0].setOnDismissListener(new aq8((TLRPC.User) this.c, (byte) 18));
                xy7VarArr[0].dismiss();
                return;
            case 11:
                ((vz0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((kwe) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((kwe) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((vwe) this.b).h);
                return;
            case 15:
                xwe xweVar = (xwe) this.b;
                zwe zweVar = (zwe) this.c;
                xweVar.getClass();
                try {
                    EGLDisplay eGLDisplay = xweVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = xweVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, xweVar.j);
                        EGLSurface eGLSurface2 = zweVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(xweVar.i, eGLSurface2);
                        }
                        zweVar.h = EGL14.EGL_NO_SURFACE;
                        if (xweVar.f.length == 0) {
                            xweVar.b();
                        }
                    }
                    return;
                } finally {
                    zweVar.b.release();
                }
            case 16:
                ((ege) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                gye gyeVar = (gye) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (gyeVar.e1 || userFull == null) {
                    return;
                }
                gyeVar.G1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                gyeVar.d(cardVar);
                return;
            case 18:
                kye kyeVar = (kye) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof bwe) {
                    kyeVar.getClass();
                    if (w51.a(eVar)) {
                        w51.b0(eVar).I(R.raw.contact_check, oo6.M0(2131742531, null), oo6.M0(2131742530, null)).j();
                    }
                }
                kyeVar.finishFragment();
                return;
            case 19:
                rye ryeVar = (rye) this.b;
                ff5 ff5Var = (ff5) this.c;
                ryeVar.getClass();
                ff5Var.C();
                ryeVar.a.j3.O(true);
                return;
            case 20:
                rye ryeVar2 = (rye) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ryeVar2.getResourceProvider(), ryeVar2.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131742574, null);
                alertDialog$Builder.a.X = oo6.M0(2131742576, null);
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.j(oo6.M0(2131742579, null), new tpe(ryeVar2, cVar, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                df[] dfVarArr = (df[]) this.b;
                Runnable runnable = (Runnable) this.c;
                dfVarArr[0].dismiss();
                runnable.run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((zze) this.b).h);
                return;
            case 23:
                p1f p1fVar = (p1f) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    p1fVar.a.M0(true);
                    return;
                }
                return;
            case 24:
                u1f u1fVar = (u1f) this.b;
                String str = (String) this.c;
                u1fVar.d.clear();
                u1fVar.e.clear();
                u1fVar.f = true;
                u1fVar.F(str, "", true);
                u1fVar.h = str;
                u1fVar.f();
                u1fVar.H = null;
                return;
            case 25:
                u1f u1fVar2 = (u1f) this.b;
                aic aicVar = (aic) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = u1fVar2.I;
                i = ((e) wallpapersListActivity).currentAccount;
                wp7.w1(i).q4(aicVar.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                wp7.w1(i2).j4(aicVar.chats, false);
                wallpapersListActivity.getMessagesStorage().r1(aicVar.users, aicVar.chats, true, true);
                String str2 = u1fVar2.y;
                u1fVar2.y = null;
                u1fVar2.F(str2, "", false);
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
                ((tv) this.b).j0.a((Integer) this.c);
                return;
            case 28:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((i3f) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            default:
                a3f a3fVar = (a3f) this.b;
                String str3 = (String) this.c;
                wp7 messagesController = a3fVar.getMessagesController();
                messagesController.getClass();
                jtc jtcVar = new jtc();
                jtcVar.url = str3;
                jtcVar.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(jtcVar, new zk7(messagesController, (byte) 2));
                a3fVar.a.j3.O(true);
                return;
        }
    }
}
