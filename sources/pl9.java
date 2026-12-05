// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl9 implements zv3, cm9, dkc, ll3, nd, j5a, ms9, ah0, lm0, qr5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, jd9, ih9, id9, tdb, fi2, yj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pl9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // yj7
    public final void a(String str) {
        mdb storiesController;
        bqa bqaVar = ((cna) this.b).d;
        storiesController = bqaVar.getStoriesController();
        storiesController.q(bqaVar.m1, str, new sma(bqaVar, (byte) 1));
    }

    @Override // fi2
    public final void b() {
        ila ilaVar = (ila) this.b;
        float progress = 1.0f - (ilaVar.d.getProgress() * 0.143f);
        bf0 bf0Var = ilaVar.a;
        bf0Var.setScaleX(progress);
        bf0Var.setScaleY(progress);
        ilaVar.invalidate();
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        zx9 zx9Var = (zx9) this.b;
        if (!z || z2) {
            return;
        }
        zx9Var.a();
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                r2a r2aVar = (r2a) obj;
                my0 my0Var = r2aVar.c;
                e97 E = my0Var.E(i);
                r2a r2aVar2 = (r2a) my0Var.d;
                if (E == null) {
                    return false;
                }
                if (!r2aVar.J.A0()) {
                    r2aVar.J.j();
                    my0Var.m(0, r2aVar2.r);
                }
                if (r2aVar.J.A0()) {
                    r2aVar.J.n(E, view, 0);
                    if (!r2aVar.J.A0()) {
                        my0Var.m(0, r2aVar2.r);
                    }
                    wj4 wj4Var = r2aVar.K;
                    int f1 = E.f1();
                    wj4Var.a = e97.B0(E.k);
                    wj4Var.b = f1;
                }
                return true;
            default:
                return ((c9a) obj).U0(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // cm9
    public final ny5 d(tm9 tm9Var) {
        return ny5.K((nn9) ((e59) this.b).b, tm9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // zv3
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                hm9 hm9Var = (hm9) obj;
                tm9 tm9Var = hm9Var.d;
                kl0 kl0Var = hm9Var.f;
                if (kl0Var != null) {
                    kl0Var.s = true;
                    kl0Var.r = tm9Var.r2;
                }
                if (kl0Var != null) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = bt9.f(tm9Var.getText());
                    }
                }
                mo9 mo9Var = hm9Var.h;
                if (mo9Var != null && hm9Var.f != null) {
                    mo9Var.a.c4();
                    break;
                }
                break;
            case 7:
                ((ds9) obj).g();
                break;
            default:
                ls9 ls9Var = (ls9) obj;
                kl0 kl0Var2 = ls9Var.a;
                if (kl0Var2 != null) {
                    kl0Var2.s = true;
                    kl0Var2.r = ls9Var.r.r2;
                }
                ls9Var.w();
                lo9 lo9Var = ls9Var.F;
                if (lo9Var != null && ls9Var.a != null) {
                    lo9Var.a.c4();
                    break;
                }
                break;
        }
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0123  */
    @Override // id9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        long j;
        l9a l9aVar = (l9a) this.b;
        LinkedHashMap linkedHashMap = l9aVar.c2;
        k9a k9aVar = l9aVar.P1;
        HashSet hashSet = l9aVar.V1;
        byte b = 1;
        if (view instanceof dsb) {
            linkedHashMap.clear();
            l9aVar.Y0(true);
        } else if (view instanceof w9a) {
            w9a w9aVar = (w9a) view;
            TLRPC.User user = w9aVar.getUser();
            TLRPC.Chat chat = w9aVar.getChat();
            long j2 = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j2))) {
                hashSet.remove(Long.valueOf(j2));
            } else {
                hashSet.add(Long.valueOf(j2));
                Long valueOf = Long.valueOf(j2);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if ((hashSet.size() == 11 && l9aVar.i2 == 1) || (hashSet.size() == mo0.g() + 1 && l9aVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                l9aVar.a1();
                return;
            }
            k9aVar.b(true, hashSet, new g9a(l9aVar, (byte) 1), null);
            l9aVar.d1(true, false);
            if (chat == null || ne2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    l9aVar.T0();
                }
            } else {
                Context context = l9aVar.n1.getContext();
                hvb hvbVar = l9aVar.H0;
                j = 1;
                wt wtVar = new wt((Object) l9aVar, j2, (byte) 29);
                g9a g9aVar = new g9a(l9aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
                boolean V = ne2.V(chat);
                String M0 = ag6.M0(V ? 2131753382 : 2131753380, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(V ? 2131753381 : 2131753379, null);
                alertDialog$Builder.j(ag6.M0(2131754479, "Add"), new o(atomicBoolean, g9aVar, (byte) 19));
                alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), new rla(b));
                alertDialog$Builder.i(new pf(atomicBoolean, wtVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof n9a) {
                return;
            }
            long hashCode = ((n9a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == mo0.i() + j && l9aVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                l9aVar.a1();
                return;
            }
            k9aVar.b(true, hashSet, new g9a(l9aVar, (byte) 3), l9aVar.b2);
            if (TextUtils.isEmpty(l9aVar.e2)) {
                l9aVar.d1(true, false);
                return;
            }
            l9aVar.e2 = null;
            k9aVar.setText("");
            l9aVar.d1(false, false);
            l9aVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof n9a) {
        }
    }

    @Override // j5a
    public final void g(float f) {
        e97 e97Var = ((qq9) this.b).Z;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        MediaController.z().k0(e97Var, f);
    }

    @Override // tdb
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                qaa qaaVar = (qaa) obj;
                if (qaaVar != null) {
                    qaaVar.c();
                    break;
                }
                break;
            default:
                fdb fdbVar = (fdb) obj;
                if (z) {
                    fdbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((dp9[]) this.b)[0] == null || !(view instanceof zs9)) {
            return;
        }
        ((zs9) view).A();
    }

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void l(int i) {
        ql9 ql9Var = (ql9) this.b;
        ql9Var.c = i;
        ql9Var.e(i);
    }

    public final void m(Canvas canvas) {
        vx9 vx9Var = (vx9) this.b;
        Paint paint = vx9Var.K;
        RectF rectF = vx9Var.d;
        vx9Var.d(canvas);
        wx9 wx9Var = vx9Var.P;
        FrameLayout frameLayout = wx9Var.h;
        TextureView textureView = wx9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - wx9Var.U) * pl.M(12.0f);
        rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
        canvas.clipRect(rectF);
        paint.setColor(-16777216);
        canvas.drawRoundRect(rectF, M, M, paint);
        if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            canvas.concat(textureView.getMatrix());
            textureView.draw(canvas);
        }
        canvas.restore();
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ((ag7) this.b).run();
    }

    @Override // ih9
    public final void q(long j, l48 l48Var) {
        v3e.a(j, l48Var, ((h6a) this.b).c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (kh7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // ll3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                pp9 pp9Var = (pp9) obj;
                if (arrayList.isEmpty() || ((zj7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                pp9Var.run(((zj7) arrayList.get(0)).a);
                rl3Var.finishFragment();
                return true;
            default:
                yk3 yk3Var = (yk3) obj;
                int i3 = yk3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = yk3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((e97) hashMap.get((wj4) it.next()));
                }
                hashMap.clear();
                yk3Var.Q(false);
                if (arrayList.size() > 1 || ((zj7) arrayList.get(0)).a == nic.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((zj7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            kea.B(k5.a(i3).a).q0(iea.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        kea.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                } else {
                    long j3 = ((zj7) arrayList.get(0)).a;
                    Bundle l = zt2.l("scrollToTopOnResume", true);
                    if (!uh3.B(j3)) {
                        if (uh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    bw1 bw1Var = new bw1(l);
                    rl3Var.presentFragment(bw1Var, true);
                    bw1Var.cc(arrayList2);
                }
                return true;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // j5a
    public final void h(float f) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
