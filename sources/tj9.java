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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj9 implements dv3, gk9, thc, sk3, ed, l3a, sq9, mg0, yl0, nq5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, kb9, nf9, jb9, lbb, sh2, ti7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sk3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ti7
    public final void a(String str) {
        ebb storiesController;
        foa foaVar = ((ela) this.b).d;
        storiesController = foaVar.getStoriesController();
        storiesController.q(foaVar.m1, str, new yka(foaVar, (byte) 1));
    }

    @Override // sh2
    public final void b() {
        mja mjaVar = (mja) this.b;
        float progress = 1.0f - (mjaVar.d.getProgress() * 0.143f);
        ne0 ne0Var = mjaVar.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        mjaVar.invalidate();
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        bw9 bw9Var = (bw9) this.b;
        if (!z || z2) {
            return;
        }
        bw9Var.a();
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                v0a v0aVar = (v0a) obj;
                zx0 zx0Var = v0aVar.c;
                z77 E = zx0Var.E(i);
                v0a v0aVar2 = (v0a) zx0Var.d;
                if (E == null) {
                    return false;
                }
                if (!v0aVar.J.j0()) {
                    v0aVar.J.i();
                    zx0Var.l(0, v0aVar2.r);
                }
                if (v0aVar.J.j0()) {
                    v0aVar.J.s(E, view, 0);
                    if (!v0aVar.J.j0()) {
                        zx0Var.l(0, v0aVar2.r);
                    }
                    ri4 ri4Var = v0aVar.K;
                    int e1 = E.e1();
                    ri4Var.a = z77.B0(E.k);
                    ri4Var.b = e1;
                }
                return true;
            default:
                return ((g7a) obj).U0(i, view);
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
        uj9 uj9Var = (uj9) this.b;
        uj9Var.c = i;
        uj9Var.e(i);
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

    @Override // gk9
    public final hx5 e(xk9 xk9Var) {
        return hx5.K((rl9) ((bc9) this.b).b, xk9Var);
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((in9[]) this.b)[0] == null || !(view instanceof er9)) {
            return;
        }
        ((er9) view).A();
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // l3a
    public final void g(float f) {
        z77 z77Var = ((wo9) this.b).Z;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(z77Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0125  */
    @Override // jb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        long j;
        p7a p7aVar = (p7a) this.b;
        LinkedHashMap linkedHashMap = p7aVar.c2;
        o7a o7aVar = p7aVar.P1;
        HashSet hashSet = p7aVar.V1;
        if (view instanceof xpb) {
            linkedHashMap.clear();
            p7aVar.Y0(true);
        } else if (view instanceof a8a) {
            a8a a8aVar = (a8a) view;
            TLRPC.User user = a8aVar.getUser();
            TLRPC.Chat chat = a8aVar.getChat();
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
            if ((hashSet.size() == 11 && p7aVar.i2 == 1) || (hashSet.size() == zn0.g() + 1 && p7aVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                p7aVar.a1();
                return;
            }
            o7aVar.b(true, hashSet, new k7a(p7aVar, (byte) 1), null);
            p7aVar.d1(true, false);
            if (chat == null || ae2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    p7aVar.T0();
                }
            } else {
                Context context = p7aVar.n1.getContext();
                atb atbVar = p7aVar.H0;
                j = 1;
                ht htVar = new ht((Object) p7aVar, j2, (byte) 29);
                k7a k7aVar = new k7a(p7aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                boolean V = ae2.V(chat);
                String M0 = ue6.M0(V ? 2131753382 : 2131753380, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(V ? 2131753381 : 2131753379, null);
                alertDialog$Builder.j(ue6.M0(2131754479, "Add"), new o(atomicBoolean, k7aVar, (byte) 19));
                alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), new ew9((byte) 27));
                alertDialog$Builder.i(new ff(atomicBoolean, htVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof r7a) {
                return;
            }
            long hashCode = ((r7a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == zn0.i() + j && p7aVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                p7aVar.a1();
                return;
            }
            o7aVar.b(true, hashSet, new k7a(p7aVar, (byte) 3), p7aVar.b2);
            if (TextUtils.isEmpty(p7aVar.e2)) {
                p7aVar.d1(true, false);
                return;
            }
            p7aVar.e2 = null;
            o7aVar.setText("");
            p7aVar.d1(false, false);
            p7aVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof r7a) {
        }
    }

    @Override // lbb
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                u8a u8aVar = (u8a) obj;
                if (u8aVar != null) {
                    u8aVar.c();
                    break;
                }
                break;
            default:
                xab xabVar = (xab) obj;
                if (z) {
                    xabVar.p(30, false);
                    break;
                }
                break;
        }
    }

    public final void k(Canvas canvas) {
        xv9 xv9Var = (xv9) this.b;
        Paint paint = xv9Var.K;
        RectF rectF = xv9Var.d;
        xv9Var.d(canvas);
        yv9 yv9Var = xv9Var.P;
        FrameLayout frameLayout = yv9Var.h;
        TextureView textureView = yv9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - yv9Var.U) * gl.M(12.0f);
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

    @Override // yl0
    public final int m(atb atbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // dv3
    public final void p() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                lk9 lk9Var = (lk9) obj;
                xk9 xk9Var = lk9Var.d;
                xk0 xk0Var = lk9Var.f;
                if (xk0Var != null) {
                    xk0Var.s = true;
                    xk0Var.r = xk9Var.r2;
                }
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = gr9.f(xk9Var.getText());
                    }
                }
                rm9 rm9Var = lk9Var.h;
                if (rm9Var != null && lk9Var.f != null) {
                    rm9Var.a.c4();
                    break;
                }
                break;
            case 7:
                ((jq9) obj).g();
                break;
            default:
                rq9 rq9Var = (rq9) obj;
                xk0 xk0Var2 = rq9Var.a;
                if (xk0Var2 != null) {
                    xk0Var2.s = true;
                    xk0Var2.r = rq9Var.r.r2;
                }
                rq9Var.w();
                qm9 qm9Var = rq9Var.F;
                if (qm9Var != null && rq9Var.a != null) {
                    qm9Var.a.c4();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (fg7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // sk3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                un9 un9Var = (un9) obj;
                if (arrayList.isEmpty() || ((ui7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                un9Var.run(((ui7) arrayList.get(0)).a);
                yk3Var.finishFragment();
                return true;
            default:
                fk3 fk3Var = (fk3) obj;
                int i3 = fk3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = fk3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((z77) hashMap.get((ri4) it.next()));
                }
                hashMap.clear();
                fk3Var.R(false);
                if (arrayList.size() > 1 || ((ui7) arrayList.get(0)).a == dgc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ui7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            oca.B(k5.a(i3).a).q0(mca.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        oca.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    yk3Var.finishFragment();
                } else {
                    long j3 = ((ui7) arrayList.get(0)).a;
                    Bundle l = et2.l("scrollToTopOnResume", true);
                    if (!bh3.B(j3)) {
                        if (bh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    ov1 ov1Var = new ov1(l);
                    yk3Var.presentFragment(ov1Var, true);
                    ov1Var.bc(arrayList2);
                }
                return true;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ((we7) this.b).run();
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

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // nf9
    public final void t(long j, n28 n28Var) {
        g1e.a(j, n28Var, ((j4a) this.b).c);
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // l3a
    public final void i(float f) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
