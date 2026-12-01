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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg9 implements qhc, ev3, fk9, sk3, ed, k3a, rq9, mg0, yl0, oq5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, jb9, mf9, ib9, kbb, sh2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fg9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sk3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // sh2
    public final void a() {
        lja ljaVar = (lja) this.b;
        float progress = 1.0f - (ljaVar.d.getProgress() * 0.143f);
        ne0 ne0Var = ljaVar.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        ljaVar.invalidate();
    }

    @Override // fk9
    public final ix5 b(wk9 wk9Var) {
        return ix5.K((ql9) ((ac9) this.b).b, wk9Var);
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        aw9 aw9Var = (aw9) this.b;
        if (!z || z2) {
            return;
        }
        aw9Var.a();
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                t0a t0aVar = (t0a) obj;
                zx0 zx0Var = t0aVar.c;
                a87 E = zx0Var.E(i);
                t0a t0aVar2 = (t0a) zx0Var.d;
                if (E == null) {
                    return false;
                }
                if (!t0aVar.J.j0()) {
                    t0aVar.J.i();
                    zx0Var.l(0, t0aVar2.r);
                }
                if (t0aVar.J.j0()) {
                    t0aVar.J.s(E, view, 0);
                    if (!t0aVar.J.j0()) {
                        zx0Var.l(0, t0aVar2.r);
                    }
                    si4 si4Var = t0aVar.K;
                    int e1 = E.e1();
                    si4Var.a = a87.B0(E.k);
                    si4Var.b = e1;
                }
                return true;
            default:
                return ((f7a) obj).U0(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    public final void d(int i) {
        tj9 tj9Var = (tj9) this.b;
        tj9Var.c = i;
        tj9Var.e(i);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // ev3
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                kk9 kk9Var = (kk9) obj;
                wk9 wk9Var = kk9Var.d;
                xk0 xk0Var = kk9Var.f;
                if (xk0Var != null) {
                    xk0Var.s = true;
                    xk0Var.r = wk9Var.r2;
                }
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = fr9.f(wk9Var.getText());
                    }
                }
                qm9 qm9Var = kk9Var.h;
                if (qm9Var != null && kk9Var.f != null) {
                    qm9Var.a.c4();
                    break;
                }
                break;
            case 8:
                ((hq9) obj).g();
                break;
            default:
                qq9 qq9Var = (qq9) obj;
                xk0 xk0Var2 = qq9Var.a;
                if (xk0Var2 != null) {
                    xk0Var2.s = true;
                    xk0Var2.r = qq9Var.r.r2;
                }
                qq9Var.w();
                pm9 pm9Var = qq9Var.F;
                if (pm9Var != null && qq9Var.a != null) {
                    pm9Var.a.c4();
                    break;
                }
                break;
        }
    }

    @Override // mf9
    public final void f(long j, m28 m28Var) {
        f1e.a(j, m28Var, ((i4a) this.b).c);
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // k3a
    public final void g(float f) {
        a87 a87Var = ((uo9) this.b).Z;
        if (a87Var == null) {
            return;
        }
        a87Var.b0 = f;
        MediaController.z().k0(a87Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0125  */
    @Override // ib9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        long j;
        o7a o7aVar = (o7a) this.b;
        LinkedHashMap linkedHashMap = o7aVar.c2;
        n7a n7aVar = o7aVar.P1;
        HashSet hashSet = o7aVar.V1;
        if (view instanceof vpb) {
            linkedHashMap.clear();
            o7aVar.Y0(true);
        } else if (view instanceof z7a) {
            z7a z7aVar = (z7a) view;
            TLRPC.User user = z7aVar.getUser();
            TLRPC.Chat chat = z7aVar.getChat();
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
            if ((hashSet.size() == 11 && o7aVar.i2 == 1) || (hashSet.size() == zn0.g() + 1 && o7aVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                o7aVar.a1();
                return;
            }
            n7aVar.b(true, hashSet, new j7a(o7aVar, (byte) 1), null);
            o7aVar.d1(true, false);
            if (chat == null || ae2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    o7aVar.T0();
                }
            } else {
                Context context = o7aVar.n1.getContext();
                ysb ysbVar = o7aVar.H0;
                j = 1;
                ht htVar = new ht((Object) o7aVar, j2, (byte) 29);
                j7a j7aVar = new j7a(o7aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
                boolean V = ae2.V(chat);
                String M0 = ve6.M0(V ? 2131753382 : 2131753380, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(V ? 2131753381 : 2131753379, null);
                alertDialog$Builder.j(ve6.M0(2131754479, "Add"), new o(atomicBoolean, j7aVar, (byte) 19));
                alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), new dw9((byte) 27));
                alertDialog$Builder.i(new ff(atomicBoolean, htVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof q7a) {
                return;
            }
            long hashCode = ((q7a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == zn0.i() + j && o7aVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                o7aVar.a1();
                return;
            }
            n7aVar.b(true, hashSet, new j7a(o7aVar, (byte) 3), o7aVar.b2);
            if (TextUtils.isEmpty(o7aVar.e2)) {
                o7aVar.d1(true, false);
                return;
            }
            o7aVar.e2 = null;
            n7aVar.setText("");
            o7aVar.d1(false, false);
            o7aVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof q7a) {
        }
    }

    @Override // kbb
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                t8a t8aVar = (t8a) obj;
                if (t8aVar != null) {
                    t8aVar.c();
                    break;
                }
                break;
            default:
                wab wabVar = (wab) obj;
                if (z) {
                    wabVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hg9 hg9Var = (hg9) obj3;
                fdc fdcVar = (fdc) obj;
                ig9 ig9Var = hg9Var.w;
                if (fdcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = hg9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = hg9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = hg9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = fdcVar.m;
                                int i = ig9.r1;
                                ig9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = ig9.r1;
                                    ig9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(fdcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = ig9.r1;
                                ig9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(fdcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = ig9.r1;
                            ig9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
            default:
                View view = (View) obj2;
                if (((hn9[]) obj3)[0] != null && (view instanceof dr9)) {
                    ((dr9) view).A();
                    break;
                }
                break;
        }
    }

    @Override // yl0
    public final int l(ysb ysbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void m(Canvas canvas) {
        wv9 wv9Var = (wv9) this.b;
        Paint paint = wv9Var.K;
        RectF rectF = wv9Var.d;
        wv9Var.d(canvas);
        xv9 xv9Var = wv9Var.P;
        FrameLayout frameLayout = xv9Var.h;
        TextureView textureView = xv9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - xv9Var.U) * gl.M(12.0f);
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

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (fg7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // sk3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                tn9 tn9Var = (tn9) obj;
                if (arrayList.isEmpty() || ((ui7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                tn9Var.run(((ui7) arrayList.get(0)).a);
                yk3Var.finishFragment();
                return true;
            default:
                fk3 fk3Var = (fk3) obj;
                int i3 = fk3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = fk3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((a87) hashMap.get((si4) it.next()));
                }
                hashMap.clear();
                fk3Var.R(false);
                if (arrayList.size() > 1 || ((ui7) arrayList.get(0)).a == bgc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ui7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            nca.B(k5.a(i3).a).q0(lca.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        nca.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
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
                    ov1Var.ac(arrayList2);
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
            case 16:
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

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // k3a
    public final void i(float f) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
