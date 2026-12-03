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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jk9 implements yv3, wk9, oic, ml3, nd, b4a, ir9, ah0, lm0, jr5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, cc9, dg9, bc9, ecb, gi2, nj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        rw9 rw9Var = (rw9) this.b;
        if (!z || z2) {
            return;
        }
        rw9Var.a();
    }

    @Override // ml3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // nj7
    public final void a(String str) {
        xbb storiesController;
        uoa uoaVar = ((ula) this.b).d;
        storiesController = uoaVar.getStoriesController();
        storiesController.q(uoaVar.m1, str, new lla(uoaVar, (byte) 1));
    }

    @Override // gi2
    public final void b() {
        cka ckaVar = (cka) this.b;
        float progress = 1.0f - (ckaVar.d.getProgress() * 0.143f);
        bf0 bf0Var = ckaVar.a;
        bf0Var.setScaleX(progress);
        bf0Var.setScaleY(progress);
        ckaVar.invalidate();
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                l1a l1aVar = (l1a) obj;
                my0 my0Var = l1aVar.c;
                u87 E = my0Var.E(i);
                l1a l1aVar2 = (l1a) my0Var.d;
                if (E == null) {
                    return false;
                }
                if (!l1aVar.J.x0()) {
                    l1aVar.J.i();
                    my0Var.m(0, l1aVar2.r);
                }
                if (l1aVar.J.x0()) {
                    l1aVar.J.s(E, view, 0);
                    if (!l1aVar.J.x0()) {
                        my0Var.m(0, l1aVar2.r);
                    }
                    mj4 mj4Var = l1aVar.K;
                    int f1 = E.f1();
                    mj4Var.a = u87.B0(E.k);
                    mj4Var.b = f1;
                }
                return true;
            default:
                return ((v7a) obj).U0(i, view);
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

    public final void d(int i) {
        kk9 kk9Var = (kk9) this.b;
        kk9Var.c = i;
        kk9Var.e(i);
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

    @Override // wk9
    public final dy5 e(nl9 nl9Var) {
        return dy5.K((hm9) ((gw8) this.b).b, nl9Var);
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((xn9[]) this.b)[0] == null || !(view instanceof ur9)) {
            return;
        }
        ((ur9) view).A();
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // b4a
    public final void g(float f) {
        u87 u87Var = ((mp9) this.b).Z;
        if (u87Var == null) {
            return;
        }
        u87Var.b0 = f;
        MediaController.z().k0(u87Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0125  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        long j;
        e8a e8aVar = (e8a) this.b;
        LinkedHashMap linkedHashMap = e8aVar.c2;
        d8a d8aVar = e8aVar.P1;
        HashSet hashSet = e8aVar.V1;
        if (view instanceof qqb) {
            linkedHashMap.clear();
            e8aVar.Y0(true);
        } else if (view instanceof p8a) {
            p8a p8aVar = (p8a) view;
            TLRPC.User user = p8aVar.getUser();
            TLRPC.Chat chat = p8aVar.getChat();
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
            if ((hashSet.size() == 11 && e8aVar.i2 == 1) || (hashSet.size() == mo0.g() + 1 && e8aVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                e8aVar.a1();
                return;
            }
            d8aVar.b(true, hashSet, new z7a(e8aVar, (byte) 1), null);
            e8aVar.d1(true, false);
            if (chat == null || oe2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    e8aVar.T0();
                }
            } else {
                Context context = e8aVar.n1.getContext();
                stb stbVar = e8aVar.H0;
                j = 1;
                wt wtVar = new wt((Object) e8aVar, j2, (byte) 29);
                z7a z7aVar = new z7a(e8aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                boolean V = oe2.V(chat);
                String M0 = qf6.M0(V ? 2131753382 : 2131753380, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(V ? 2131753381 : 2131753379, null);
                alertDialog$Builder.j(qf6.M0(2131754479, "Add"), new o(atomicBoolean, z7aVar, (byte) 19));
                alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), new dx9((byte) 26));
                alertDialog$Builder.i(new pf(atomicBoolean, wtVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof g8a) {
                return;
            }
            long hashCode = ((g8a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == mo0.i() + j && e8aVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                e8aVar.a1();
                return;
            }
            d8aVar.b(true, hashSet, new z7a(e8aVar, (byte) 3), e8aVar.b2);
            if (TextUtils.isEmpty(e8aVar.e2)) {
                e8aVar.d1(true, false);
                return;
            }
            e8aVar.e2 = null;
            d8aVar.setText("");
            e8aVar.d1(false, false);
            e8aVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof g8a) {
        }
    }

    @Override // ecb
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                j9a j9aVar = (j9a) obj;
                if (j9aVar != null) {
                    j9aVar.c();
                    break;
                }
                break;
            default:
                qbb qbbVar = (qbb) obj;
                if (z) {
                    qbbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    public final void k(Canvas canvas) {
        nw9 nw9Var = (nw9) this.b;
        Paint paint = nw9Var.K;
        RectF rectF = nw9Var.d;
        nw9Var.d(canvas);
        ow9 ow9Var = nw9Var.P;
        FrameLayout frameLayout = ow9Var.h;
        TextureView textureView = ow9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - ow9Var.U) * pl.M(12.0f);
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

    @Override // lm0
    public final int l(stb stbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ((rf7) this.b).run();
    }

    @Override // yv3
    public final void o() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                bl9 bl9Var = (bl9) obj;
                nl9 nl9Var = bl9Var.d;
                kl0 kl0Var = bl9Var.f;
                if (kl0Var != null) {
                    kl0Var.s = true;
                    kl0Var.r = nl9Var.r2;
                }
                if (kl0Var != null) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = wr9.f(nl9Var.getText());
                    }
                }
                gn9 gn9Var = bl9Var.h;
                if (gn9Var != null && bl9Var.f != null) {
                    gn9Var.a.d4();
                    break;
                }
                break;
            case 7:
                ((zq9) obj).g();
                break;
            default:
                hr9 hr9Var = (hr9) obj;
                kl0 kl0Var2 = hr9Var.a;
                if (kl0Var2 != null) {
                    kl0Var2.s = true;
                    kl0Var2.r = hr9Var.r.r2;
                }
                hr9Var.w();
                fn9 fn9Var = hr9Var.F;
                if (fn9Var != null && hr9Var.a != null) {
                    fn9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // dg9
    public final void q(long j, d38 d38Var) {
        f2e.a(j, d38Var, ((z4a) this.b).c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (ah7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // ml3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jo9 jo9Var = (jo9) obj;
                if (arrayList.isEmpty() || ((oj7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                jo9Var.run(((oj7) arrayList.get(0)).a);
                sl3Var.finishFragment();
                return true;
            default:
                zk3 zk3Var = (zk3) obj;
                int i3 = zk3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = zk3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((u87) hashMap.get((mj4) it.next()));
                }
                hashMap.clear();
                zk3Var.Q(false);
                if (arrayList.size() > 1 || ((oj7) arrayList.get(0)).a == ygc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((oj7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            dda.B(k5.a(i3).a).q0(bda.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        dda.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    sl3Var.finishFragment();
                } else {
                    long j3 = ((oj7) arrayList.get(0)).a;
                    Bundle k = zt2.k("scrollToTopOnResume", true);
                    if (!vh3.B(j3)) {
                        if (vh3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    cw1 cw1Var = new cw1(k);
                    sl3Var.presentFragment(cw1Var, true);
                    cw1Var.bc(arrayList2);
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

    @Override // ml3
    public final boolean t(sl3 sl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // b4a
    public final void i(float f) {
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
