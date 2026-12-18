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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp9 implements wvc, jz3, gv9, vo3, wd, ifa, u1a, wh0, mn0, uy5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, rm9, i68, sq9, qm9, cob {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dp9(hk3 hk3Var, cp9 cp9Var) {
        this.a = (byte) 0;
        this.b = hk3Var;
    }

    @Override // vo3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        gfa gfaVar = (gfa) this.b;
        u16 I0 = cm.I0(codVar, false);
        gfaVar.setPadding(I0.a, I0.b, I0.c, I0.d);
        return cod.b;
    }

    public final void a(int i) {
        uu9 uu9Var = (uu9) this.b;
        uu9Var.c = i;
        uu9Var.e(i);
    }

    public final void b(Canvas canvas) {
        q7a q7aVar = (q7a) this.b;
        Paint paint = q7aVar.N;
        RectF rectF = q7aVar.d;
        q7aVar.d(canvas);
        r7a r7aVar = q7aVar.S;
        FrameLayout frameLayout = r7aVar.h;
        TextureView textureView = r7aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - r7aVar.X) * cm.M(12.0f);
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

    @Override // gv9
    public final y56 c(yv9 yv9Var) {
        return y56.K((tw9) ((kf8) this.b).b, yv9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                rca rcaVar = (rca) obj;
                kz0 kz0Var = rcaVar.c;
                ug7 E = kz0Var.E(i);
                rca rcaVar2 = (rca) kz0Var.d;
                if (E == null) {
                    return false;
                }
                if (!rcaVar.M.k()) {
                    rcaVar.M.c();
                    kz0Var.m(0, rcaVar2.r);
                }
                if (rcaVar.M.k()) {
                    rcaVar.M.g(E, view, 0);
                    if (!rcaVar.M.k()) {
                        kz0Var.m(0, rcaVar2.r);
                    }
                    ho4 ho4Var = rcaVar.N;
                    int f1 = E.f1();
                    ho4Var.a = ug7.B0(E.k);
                    ho4Var.b = f1;
                }
                return true;
            default:
                return ((eja) obj).U0(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // ifa
    public final void e(float f) {
        ug7 ug7Var = ((xz9) this.b).c0;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        MediaController.x().f0(ug7Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0123  */
    @Override // qm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        long j;
        nja njaVar = (nja) this.b;
        LinkedHashMap linkedHashMap = njaVar.f2;
        mja mjaVar = njaVar.S1;
        HashSet hashSet = njaVar.Y1;
        if (view instanceof b3c) {
            linkedHashMap.clear();
            njaVar.Y0(true);
        } else if (view instanceof yja) {
            yja yjaVar = (yja) view;
            TLRPC.User user = yjaVar.getUser();
            TLRPC.Chat chat = yjaVar.getChat();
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
            if ((hashSet.size() == 11 && njaVar.l2 == 1) || (hashSet.size() == np0.g() + 1 && njaVar.l2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                njaVar.a1();
                return;
            }
            mjaVar.b(true, hashSet, new ija(njaVar, (byte) 1), null);
            njaVar.d1(true, false);
            if (chat == null || dg2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    njaVar.T0();
                }
            } else {
                Context context = njaVar.q1.getContext();
                f6c f6cVar = njaVar.K0;
                j = 1;
                byte b = 4;
                hw9 hw9Var = new hw9(njaVar, j2, b);
                ija ijaVar = new ija(njaVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                boolean V = dg2.V(chat);
                String M0 = on6.M0(V ? 2131753384 : 2131753382, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(V ? 2131753383 : 2131753381, null);
                alertDialog$Builder.j(on6.M0(2131754479, "Add"), new n(atomicBoolean, ijaVar, (byte) 19));
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), new ffa((byte) 8));
                alertDialog$Builder.i(new cg(atomicBoolean, hw9Var, b));
                alertDialog$Builder.o();
            }
            if (view instanceof pja) {
                return;
            }
            long hashCode = ((pja) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == np0.i() + j && njaVar.l2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                njaVar.a1();
                return;
            }
            mjaVar.b(true, hashSet, new ija(njaVar, (byte) 3), njaVar.e2);
            if (TextUtils.isEmpty(njaVar.h2)) {
                njaVar.d1(true, false);
                return;
            }
            njaVar.h2 = null;
            mjaVar.setText("");
            njaVar.d1(false, false);
            njaVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof pja) {
        }
    }

    @Override // cob
    public final void h(boolean z) {
        tka tkaVar = (tka) this.b;
        if (tkaVar != null) {
            tkaVar.c();
        }
    }

    @Override // jz3
    public final void i() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                lv9 lv9Var = (lv9) obj;
                yv9 yv9Var = lv9Var.d;
                mm0 mm0Var = lv9Var.f;
                if (mm0Var != null) {
                    mm0Var.s = true;
                    mm0Var.r = yv9Var.u2;
                }
                if (mm0Var != null) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = i2a.f(yv9Var.getText());
                    }
                }
                sx9 sx9Var = lv9Var.h;
                if (sx9Var != null && lv9Var.f != null) {
                    sx9Var.a.d4();
                    break;
                }
                break;
            case 9:
                ((l1a) obj).g();
                break;
            default:
                t1a t1aVar = (t1a) obj;
                mm0 mm0Var2 = t1aVar.a;
                if (mm0Var2 != null) {
                    mm0Var2.s = true;
                    mm0Var2.r = t1aVar.r.u2;
                }
                t1aVar.w();
                rx9 rx9Var = t1aVar.I;
                if (rx9Var != null && t1aVar.a != null) {
                    rx9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // sq9
    public final void j(long j, jd8 jd8Var) {
        khe.a(j, jd8Var, ((jga) this.b).c);
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                nr9 nr9Var = (nr9) obj3;
                zqc zqcVar = (zqc) obj;
                or9 or9Var = nr9Var.w;
                if (zqcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = nr9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = nr9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = nr9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = zqcVar.m;
                                int i = or9.u1;
                                or9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = or9.u1;
                                    or9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(zqcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = or9.u1;
                                or9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(zqcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = or9.u1;
                            or9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
            default:
                View view = (View) obj2;
                if (((ky9[]) obj3)[0] != null && (view instanceof g2a)) {
                    ((g2a) view).A();
                    break;
                }
                break;
        }
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        ((ho7) this.b).run();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (ep7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // vo3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                wy9 wy9Var = (wy9) obj;
                if (arrayList.isEmpty() || ((rr7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                wy9Var.run(((rr7) arrayList.get(0)).a);
                bp3Var.finishFragment();
                return true;
            default:
                io3 io3Var = (io3) obj;
                int i3 = io3Var.N0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = io3Var.F0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((ug7) hashMap.get((ho4) it.next()));
                }
                hashMap.clear();
                io3Var.R(false);
                if (arrayList.size() > 1 || ((rr7) arrayList.get(0)).a == ztc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((rr7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            noa.B(k5.a(i3).a).q0(loa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        noa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bp3Var.finishFragment();
                } else {
                    long j3 = ((rr7) arrayList.get(0)).a;
                    Bundle m = xv2.m("scrollToTopOnResume", true);
                    if (!gl3.B(j3)) {
                        if (gl3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    zw1 zw1Var = new zw1(m);
                    bp3Var.presentFragment(zw1Var, true);
                    zw1Var.ic(arrayList2);
                }
                return true;
        }
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        t7a t7aVar = (t7a) this.b;
        if (!z || z2) {
            return;
        }
        t7aVar.a();
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ dp9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ifa
    public final void g(float f) {
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
