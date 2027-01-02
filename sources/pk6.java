// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class pk6 implements vu7, es, ky9, rm0, z02, r9b, fd1, kxe, ft1, cj1, e95, qk, SuccessContinuation, b1a, ub6 {
    public static pk6 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final s0i e = new s0i(1);

    public pk6(byte b) {
        f7i f7iVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new y4(this);
                    break;
                } else {
                    this.b = new z4(this);
                    break;
                }
            case 27:
                this.b = new lya(lff.b);
                break;
            default:
                try {
                    f7iVar = (f7i) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    f7iVar = e;
                }
                f7i[] f7iVarArr = {s0i.b, f7iVar};
                w5i w5iVar = new w5i();
                w5iVar.a = f7iVarArr;
                Charset charset = i1i.a;
                this.b = w5iVar;
                break;
        }
    }

    public static Task C(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zlg.a(1, new qt4((Object) callable, (Object) taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    public static pk6 u() {
        pk6 pk6Var;
        synchronized (c) {
            pk6Var = d;
            if (pk6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                pk6 pk6Var2 = new pk6(handlerThread.getLooper());
                d = pk6Var2;
                pk6Var = pk6Var2;
            }
        }
        return pk6Var;
    }

    @Override // e95
    public final void A() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // e95
    public final void B() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(jya jyaVar) {
        Object obj;
        Object obj2;
        jyaVar.getClass();
        lya lyaVar = (lya) this.b;
        do {
            Object objectVolatile = iy.a.getObjectVolatile(lyaVar, lya.e);
            obj = ipg.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            jya jyaVar2 = (jya) obj2;
            if (!(jyaVar2 instanceof d69 ? true : mt5.a(jyaVar2, lff.b))) {
                if (!(jyaVar2 instanceof s53)) {
                    if (!(jyaVar2 instanceof hi4)) {
                        throw new kp2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (jyaVar2 != null) {
                    obj = jyaVar2;
                }
            }
            jyaVar2 = jyaVar;
            if (obj2 == null) {
            }
            if (jyaVar2 != null) {
            }
        } while (!lyaVar.d(obj2, obj));
    }

    @Override // r9b
    public final void F(long j, int i, p88 p88Var) {
        k91 k91Var = (k91) this.b;
        if (k91Var.b == null) {
            p88Var.run();
        }
        k91Var.b.post(p88Var);
    }

    @Override // ky9
    public final int G0() {
        fy fyVar = (fy) this.b;
        return fyVar.c - fyVar.b;
    }

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        long j3;
        w18 w18Var = (w18) xb6Var;
        q53 q53Var = (q53) this.b;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        q53Var.n.getClass();
        q53Var.r.C(sb6Var, w18Var.c);
        g53 g53Var = (g53) w18Var.f;
        g53 g53Var2 = q53Var.J;
        int size = g53Var2 == null ? 0 : g53Var2.l.size();
        long j4 = g53Var.b(0).b;
        int i = 0;
        while (i < size && q53Var.J.b(i).b < j4) {
            i++;
        }
        if (g53Var.d) {
            if (size - i > g53Var.l.size()) {
                dog.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = q53Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || g53Var.h * 1000 > j5) {
                    q53Var.O = 0;
                } else {
                    dog.g("DashMediaSource", "Loaded stale dynamic manifest: " + g53Var.h + ", " + q53Var.P);
                }
            }
            int i2 = q53Var.O;
            q53Var.O = i2 + 1;
            if (i2 < q53Var.n.e(w18Var.c)) {
                q53Var.I.postDelayed(q53Var.w, Math.min((q53Var.O - 1) * 1000, 5000));
                return;
            } else {
                q53Var.H = new ik2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        q53Var.J = g53Var;
        q53Var.K &= g53Var.d;
        q53Var.L = j - j2;
        q53Var.M = j;
        q53Var.Q += i;
        Uri uri = w18Var.b.a;
        synchronized (q53Var.u) {
            sn4 listIterator = q53Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((ud6) listIterator.next()).a)) {
                    if (g53Var.m.isEmpty()) {
                        q53Var.B = xp5.u(new ud6(dnh.a(w18Var.d.c)));
                    } else {
                        q53Var.B = g53Var.m;
                    }
                }
            }
        }
        g53 g53Var3 = q53Var.J;
        if (!g53Var3.d || q53Var.N != j3) {
            q53Var.z(true);
            return;
        }
        r24 r24Var = g53Var3.i;
        if (r24Var == null) {
            q53Var.w();
            return;
        }
        String str = r24Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                q53Var.N = ojf.a0(r24Var.c) - q53Var.M;
                q53Var.z(true);
                return;
            } catch (u18 e2) {
                q53Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            q53Var.A(r24Var, new p53());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            q53Var.A(r24Var, new kci((byte) 17));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            q53Var.w();
        } else {
            q53Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // e95
    public final void I(float f, float f2, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        p52 p52Var = chatAttachAlertPhotoLayout.V;
        p52Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = p52Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        p52Var.b();
        boolean z2 = p52Var.f;
        b12 b12Var = chatAttachAlertPhotoLayout.b1;
        b12Var.e(chatAttachAlertPhotoLayout.g1, pm.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
        chatAttachAlertPhotoLayout.Z0 = b12Var.c;
        b22 b22Var = chatAttachAlertPhotoLayout.U;
        b22Var.x1(i);
        int i5 = b12Var.d;
        int i6 = b12Var.e;
        a52 a52Var = chatAttachAlertPhotoLayout.T;
        if (a52Var.getPaddingLeft() != i5 || a52Var.getPaddingRight() != i6) {
            a52Var.setPadding(i5, a52Var.getPaddingTop(), i6, a52Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    p52Var.j(i4, i);
                } else {
                    p52Var.s(i4);
                }
            } else if (z2) {
                p52Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            p52Var.g(p52Var.b() - 1);
        }
        boolean z3 = p52Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f2 = f - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        b22Var.g1(i3, Math.round(f2) - a52Var.getPaddingTop());
    }

    @Override // z02
    public final void J(o1 o1Var) {
        int i;
        i = ((e) ((g51) this.b)).currentAccount;
        jq7.f(i).d(o1Var);
    }

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    @Override // e95
    public final boolean P(float f) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.T;
        if (!chatAttachAlertPhotoLayout.K0 || chatAttachAlertPhotoLayout.k1 || chatAttachAlertPhotoLayout.o1 == null || chatAttachAlertPhotoLayout.g1 <= 0 || chatAttachAlertPhotoLayout.q0 || chatAttachAlertPhotoLayout.s0 || chatAttachAlertPhotoLayout.f0) {
            return false;
        }
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        return (f12Var.Q || f12Var.K1 != chatAttachAlertPhotoLayout || f12Var.L1 != null || a52Var.getTranslationY() != 0.0f || a52Var.getFastScroll().n || a52Var.getFastScroll().p0 || PhotoViewer.s0().W0()) ? false : true;
    }

    @Override // rm0
    public final float R0() {
        return 0.0f;
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
        w18 w18Var = (w18) xb6Var;
        q53 q53Var = (q53) this.b;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        if (i != 0) {
            wza wzaVar = w18Var.d;
            rb6Var.d = wzaVar.c;
            rb6Var.e = wzaVar.d;
            rb6Var.f = j2;
            rb6Var.g = wzaVar.b;
        }
        q53Var.r.K(new sb6(rb6Var), w18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // rm0
    public final int T() {
        kd0 kd0Var = (kd0) this.b;
        en0 en0Var = kd0Var.e0;
        return im2.f(kd0Var.f0, 553648127, en0Var.a(en0Var.c));
    }

    @Override // e95
    public final void Y() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        chatAttachAlertPhotoLayout.c1 = (f12Var.m() || f12Var.o()) ? 4 : 3;
        h79 fastScroll = a52Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.g0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new w5((Object) this, (Object) fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.h0();
        int childCount = a52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a52Var.getChildAt(i);
            if (childAt instanceof qa8) {
                childAt.setClipToOutline(false);
            }
        }
        a52Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // kxe
    public final boolean a() {
        ave aveVar;
        ave aveVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                mi1 mi1Var = (mi1) obj;
                aveVar = ((e) mi1Var).resourceProvider;
                if (aveVar == null) {
                    return eve.I.o();
                }
                aveVar2 = ((e) mi1Var).resourceProvider;
                return aveVar2.a();
            default:
                return ((be2) obj).F1;
        }
    }

    @Override // rm0
    public final int a1() {
        return 0;
    }

    @Override // e95
    public final void b0() {
        ((ChatAttachAlertPhotoLayout) this.b).T.P0(true);
    }

    @Override // e95, i95
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // e95
    public final int c0(Object obj) {
        if (!(obj instanceof fu4)) {
            int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
            return indexOf >= 0 ? indexOf : TLObject.FLAG_31;
        }
        cu4 cu4Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (cu4Var == null) {
            return TLObject.FLAG_31;
        }
        fu4 fu4Var = (fu4) obj;
        fu4[] fu4VarArr = cu4Var.e;
        for (int i = 0; i < fu4VarArr.length; i++) {
            fu4 fu4Var2 = fu4VarArr[i];
            if (fu4Var2 == fu4Var || fu4Var2.d(fu4Var)) {
                return ChatAttachAlertPhotoLayout.U1.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    public x4 f(int i) {
        return null;
    }

    @Override // e95
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        z89 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        fy fyVar = (fy) this.b;
        return String.valueOf(Math.round((fyVar.a.getProgress() * (fyVar.c - r0)) + fyVar.b));
    }

    @Override // ft1
    public final void h(String str) {
        ((ku1) ((qo0) this.b).c).Da(str, false);
    }

    @Override // ub6
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        ud6 ud6Var;
        w18 w18Var = (w18) xb6Var;
        q53 q53Var = (q53) this.b;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        pe peVar = new pe((Object) iOException, i, (byte) 10);
        synchronized (q53Var.u) {
            size = q53Var.B.size();
            sn4 listIterator = q53Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) q53Var.A.get(((ud6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        pb6 pb6Var = new pb6(false, size, i2, 1, 0);
        q53Var.n.getClass();
        qb6 d2 = kfi.d(pb6Var, peVar);
        if (d2 != null && d2.a == 1) {
            Uri uri = w18Var.b.a;
            synchronized (q53Var.u) {
                sn4 listIterator2 = q53Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        ud6Var = null;
                        break;
                    }
                    ud6Var = (ud6) listIterator2.next();
                    if (uri.equals(ud6Var.a)) {
                        break;
                    }
                }
                if (ud6Var != null) {
                    q53Var.A.put(ud6Var.b, Long.valueOf(d2.b + j));
                }
            }
            if (ud6Var != null) {
                q53Var.I.postDelayed(q53Var.w, 0L);
                q53Var.r.H(sb6Var, w18Var.c, iOException, true);
                q53Var.n.getClass();
                return yy6.y;
            }
        }
        q53Var.n.getClass();
        long f = kfi.f(peVar);
        vb6 vb6Var = f == -9223372036854775807L ? yy6.H : new vb6(0, f);
        boolean a = vb6Var.a();
        q53Var.r.H(sb6Var, w18Var.c, iOException, !a);
        if (!a) {
            q53Var.n.getClass();
        }
        return vb6Var;
    }

    @Override // kxe
    public final boolean i() {
        switch (this.a) {
            case 15:
                return false;
            default:
                return true;
        }
    }

    @Override // e95
    public final void i0(h95 h95Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        b12 b12Var = chatAttachAlertPhotoLayout.f1;
        p52 p52Var = chatAttachAlertPhotoLayout.V;
        p52Var.b();
        boolean z = p52Var.e;
        boolean z2 = false;
        int M = (z && chatAttachAlertPhotoLayout.j1) ? pm.M(56.0f) : 0;
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, p52Var.s - p52Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        h95Var.j = z2;
        h95Var.k = z3;
        h95Var.l = max;
        h95Var.m = M;
        h95Var.n = paddingBottom;
        int i = h95Var.a;
        while (i <= h95Var.b) {
            b12Var.e(chatAttachAlertPhotoLayout.g1, pm.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
            int i2 = b12Var.c;
            int i3 = b12Var.b;
            int i4 = b12Var.d;
            int i5 = b12Var.a;
            int i6 = i;
            h95Var.p(i6, i2, i2, i3, i4, op1.i(i5, 1, i3, i2 * i5), chatAttachAlertPhotoLayout.y0(i, i2, chatAttachAlertPhotoLayout.h1));
            i = i6 + 1;
        }
    }

    @Override // kxe
    public final void k(boolean z) {
        ave aveVar;
        ave aveVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                mi1 mi1Var = (mi1) obj;
                aveVar = ((e) mi1Var).resourceProvider;
                if (aveVar instanceof li1) {
                    aveVar2 = ((e) mi1Var).resourceProvider;
                    mi1 mi1Var2 = ((li1) aveVar2).a;
                    mi1Var2.N = !mi1Var2.N;
                    mi1Var2.s1();
                    mi1Var2.o1(false);
                }
                mi1Var.j1(a(), false);
                mi1Var.o1(false);
                break;
            default:
                be2 be2Var = (be2) obj;
                ku1 ku1Var = be2Var.t1;
                be2Var.F1 = !be2Var.F1;
                if (be2Var.E1 != null) {
                    be2Var.H1 = true;
                    ku1Var.B7 = true;
                    mbd mbdVar = be2Var.F0() ? null : be2Var.q1.g;
                    oz3 oz3Var = be2Var.E1.a;
                    boolean z2 = oz3Var.a;
                    iu1 iu1Var = be2Var.q1;
                    if (z2) {
                        iu1Var.s(null, mbdVar, z, Boolean.valueOf(be2Var.F1), false);
                    } else {
                        iu1Var.s(oz3Var, mbdVar, z, Boolean.valueOf(be2Var.F1), false);
                    }
                    ku1Var.B7 = false;
                    break;
                }
                break;
        }
    }

    public x4 l(int i) {
        return null;
    }

    @Override // rm0
    public final int l0() {
        return 0;
    }

    @Override // rm0
    public final int m() {
        kd0 kd0Var = (kd0) this.b;
        en0 en0Var = kd0Var.e0;
        return eve.q1(kd0Var.f0, en0Var.a(en0Var.e));
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        fy fyVar = (fy) this.b;
        int round = Math.round(((fyVar.c - r6) * f) + fyVar.b);
        if (round != yda.V0) {
            yda.V0 = round;
            SharedPreferences.Editor edit = rd7.g1().edit();
            edit.putInt("iv_font_size", yda.V0);
            edit.commit();
            fyVar.f.y0[0].getAdapter().H.clear();
            l lVar = fyVar.f;
            for (int i = 0; i < 2; i++) {
                lVar.y0[i].c.f();
                hy hyVar = lVar.y0[i].c;
                ArrayList arrayList = hyVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    oic oicVar = (oic) arrayList.get(i2);
                    if (oicVar != null) {
                        oicVar.cachedWidth = 0;
                        oicVar.cachedHeight = 0;
                    }
                }
                Utilities.e.a(hyVar.P);
                Utilities.e.c(hyVar.P, 100L);
            }
            fyVar.invalidate();
        }
    }

    @Override // e95
    public final float n0() {
        int topScrollOffset;
        topScrollOffset = ((ChatAttachAlertPhotoLayout) this.b).getTopScrollOffset();
        return topScrollOffset + r1.d1.c.m;
    }

    @Override // cj1
    public final void p(boolean z) {
        ((wwf) this.b).setLanguagePillHidden(z);
    }

    @Override // r9b
    public final boolean q(long j, int i, int i2, int i3, s9b s9bVar) {
        k91 k91Var = (k91) this.b;
        if (k91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= k91Var.b.getChildCount()) {
                    break;
                }
                View childAt = k91Var.b.getChildAt(i4);
                if (childAt instanceof h91) {
                    h91 h91Var = (h91) childAt;
                    if (h91Var.n != null) {
                        for (int i5 = 0; i5 < h91Var.n.size(); i5++) {
                            ArrayList arrayList = ((i91) h91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = h91Var.n.keyAt(i5);
                                k91Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) h91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    s9bVar.c = imageReceiver;
                                    tf0 tf0Var = k91Var.m0;
                                    if (tf0Var == null) {
                                        tf0Var = new tf0(this, (byte) 27);
                                        k91Var.m0 = tf0Var;
                                    }
                                    s9bVar.e = tf0Var;
                                    s9bVar.a = h91Var;
                                    s9bVar.g = k91Var.fragmentView;
                                    s9bVar.h = pm.M(36.0f);
                                    s9bVar.i = k91Var.fragmentView.getBottom();
                                    s9bVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    public final jya r() {
        Object objectVolatile = iy.a.getObjectVolatile((lya) this.b, lya.e);
        if (objectVolatile == ipg.a) {
            objectVolatile = null;
        }
        return (jya) objectVolatile;
    }

    @Override // rm0
    public final int r0() {
        kd0 kd0Var = (kd0) this.b;
        en0 en0Var = kd0Var.e0;
        return im2.f(kd0Var.f0, 352321535, en0Var.a(en0Var.d));
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        boolean z;
        int b;
        int c2;
        boolean z2;
        int d2 = mbgVar.d();
        pq pqVar = (pq) this.b;
        Context context = pqVar.e;
        int d3 = mbgVar.d();
        ActionBarContextView actionBarContextView = pqVar.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pqVar.H.getLayoutParams();
            if (pqVar.H.isShown()) {
                if (pqVar.p0 == null) {
                    pqVar.p0 = new Rect();
                    pqVar.q0 = new Rect();
                }
                Rect rect = pqVar.p0;
                Rect rect2 = pqVar.q0;
                rect.set(mbgVar.b(), mbgVar.d(), mbgVar.c(), mbgVar.a());
                ViewGroup viewGroup = pqVar.N;
                Method method = csf.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = pqVar.N;
                WeakHashMap weakHashMap = eqf.a;
                mbg a = xpf.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || pqVar.P != null) {
                    View view2 = pqVar.P;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            pqVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    pqVar.P = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    pqVar.N.addView(pqVar.P, -1, layoutParams);
                }
                View view4 = pqVar.P;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = pqVar.P;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!pqVar.U && r7) {
                    d3 = 0;
                }
                z = r7;
                r7 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r7 = false;
            }
            if (r7) {
                pqVar.H.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = pqVar.P;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return eqf.i(view, d2 != d3 ? mbgVar.f(mbgVar.b(), d3, mbgVar.c(), mbgVar.a()) : mbgVar);
    }

    @Override // cj1
    public final void s(RectF rectF) {
        rectF.set(((wwf) this.b).W);
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    @Override // e95
    public final Object t(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        int size = arrayList.size();
        if (i < size) {
            return arrayList.get(i);
        }
        int i2 = i - size;
        cu4 cu4Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (cu4Var == null) {
            return null;
        }
        fu4[] fu4VarArr = cu4Var.e;
        if (i2 < fu4VarArr.length) {
            return fu4VarArr[i2];
        }
        return null;
    }

    @Override // e95
    public final int t0() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        laa laaVar = (laa) obj;
        xy6 xy6Var = (xy6) this.b;
        if (laaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        fy2 fy2Var = (fy2) xy6Var.c;
        ay2 ay2Var = fy2.r;
        fy2Var.h();
        fy2Var.m.h((pz2) fy2Var.e.b, null);
        fy2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // e95
    public final void u0(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        p52 p52Var = chatAttachAlertPhotoLayout.V;
        a52 a52Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = rd7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = a52Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = a52Var.getChildAt(i3);
            if ((childAt instanceof qa8) && (childAt.getTag() instanceof Integer)) {
                p52Var.L((qa8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (p52Var.b() > 30 && f12Var.V0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.m0();
        f12Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        a52Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
        ((q53) this.b).x((w18) xb6Var, j, j2);
    }

    @Override // cj1
    public final View w() {
        return (wwf) this.b;
    }

    @Override // rm0
    public final int w1() {
        kd0 kd0Var = (kd0) this.b;
        en0 en0Var = kd0Var.e0;
        return eve.q1(kd0Var.f0, en0Var.a(en0Var.b));
    }

    public final void x() {
        n15 n15Var;
        ws0 ws0Var = (ws0) this.b;
        ss0 ss0Var = ws0Var.n;
        n15Var = ((e) ws0Var).glassEngine;
        n15Var.g();
        ey9 ey9Var = ws0Var.c;
        if (ey9Var != null) {
            ey9Var.invalidate();
        }
        if (ws0Var.s == null) {
            pm.r(ss0Var);
            pm.i3(ss0Var, 300L);
        }
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        k72 k72Var = (k72) this.b;
        k72Var.W(z, i, i2, 0L, false);
        h77 h77Var = k72Var.o0;
        if (h77Var != null) {
            h77Var.g();
            k72Var.o0 = null;
        }
    }

    public boolean z(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // ky9
    public final void M() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // z02
    public final void d1() {
    }

    public void b(int i) {
    }

    public void d(int i) {
    }

    @Override // r9b
    public final void j(boolean z) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // ft1
    public final void o(int i) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // ft1
    public final void e(boolean z, boolean z2) {
    }

    public pk6(lm5 lm5Var) {
        this.a = (byte) 8;
        c7i.h(lm5Var);
        this.b = lm5Var;
    }

    public pk6(Looper looper) {
        this.a = (byte) 0;
        v99 v99Var = new v99(looper);
        Looper.getMainLooper();
        this.b = v99Var;
    }

    public /* synthetic */ pk6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
