// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jpb implements fd2, lw7, OnCompleteListener, cf9, rjd, rkd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public jpb(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new djc();
                break;
        }
    }

    public static String f(jpb jpbVar) {
        List<String> list = (List) jpbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) jpbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                of6.i("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                of6.i("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                qe1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!qe1.a.matcher(str2).matches()) {
                    StringBuilder sb2 = new StringBuilder(str2.length());
                    for (int i = 0; i < str2.length(); i++) {
                        char charAt = str2.charAt(i);
                        if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == '_' || charAt == '-' || charAt == '.' || charAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                z = false;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        return false;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final ij8 J1() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final boolean L1(long j) {
        return ((ppb) this.c).s;
    }

    @Override // fd2
    public final boolean M() {
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int N() {
        return 0;
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // fd2
    public final boolean R1(t87 t87Var) {
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    public final View a(int i, int i2, int i3, int i4) {
        s22 s22Var = (s22) this.c;
        wmc wmcVar = (wmc) this.b;
        int A = wmcVar.A();
        int K = wmcVar.K();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View R = wmcVar.R(i);
            int r = wmcVar.r(R);
            int T = wmcVar.T(R);
            s22Var.b = A;
            s22Var.c = K;
            s22Var.d = r;
            s22Var.e = T;
            if (i3 != 0) {
                s22Var.a = i3;
                if (s22Var.a()) {
                    return R;
                }
            }
            if (i4 != 0) {
                s22Var.a = i4;
                if (s22Var.a()) {
                    view = R;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 8:
                ied iedVar = new ied((jd4) this.b, (TaskCompletionSource) obj2, b);
                zdd zddVar = (zdd) ((wed) obj).k();
                ro roVar = (ro) this.c;
                Parcel c = zddVar.c();
                ndd.c(c, iedVar);
                ndd.b(c, roVar);
                c.writeStrongBinder(null);
                zddVar.d(c, 2);
                return;
            default:
                jd4 jd4Var = (jd4) this.b;
                kyd kydVar = (kyd) obj;
                eae eaeVar = new eae(jd4Var, (TaskCompletionSource) obj2);
                Context context = jd4Var.a;
                try {
                    i = aad.a(context).c(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                he9 he9Var = (he9) this.c;
                he9Var.f = i;
                l4e l4eVar = (l4e) kydVar.k();
                uo uoVar = new uo(new sr2(-1, -1, 0, true), true);
                uoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = vrd.a;
                obtain.writeStrongBinder(eaeVar);
                obtain.writeInt(1);
                he9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                uoVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    l4eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // fd2
    public final boolean b() {
        return false;
    }

    @Override // rkd
    public final void b0(String str, long j, int i, ckd ckdVar, long j2, long j3) {
        int i2;
        kkd kkdVar = (kkd) this.c;
        if (((rkd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(kkdVar.i)};
                ji6 ji6Var = kkdVar.a;
                Log.w(ji6Var.a, ji6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((ff9) kkdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((ef9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((rkd) this.b).b0(str, j, i2, ckdVar, j2, j3);
        }
    }

    public final boolean c(View view) {
        s22 s22Var = (s22) this.c;
        wmc wmcVar = (wmc) this.b;
        int A = wmcVar.A();
        int K = wmcVar.K();
        int r = wmcVar.r(view);
        int T = wmcVar.T(view);
        s22Var.b = A;
        s22Var.c = K;
        s22Var.d = r;
        s22Var.e = T;
        s22Var.a = 24579;
        return s22Var.a();
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    public final synchronized void e(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    bmd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    bmd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.c = newWakeLock;
                    newWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // fd2
    public final boolean i1() {
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        return false;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final asb l2() {
        return null;
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 6:
                qad qadVar = (qad) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (qadVar.f) {
                    qadVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((qib) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        goc gocVar = (goc) this.c;
        e9d i = knc.i(view, e9dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = gocVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            e9d b = knc.b(gocVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // rkd
    public final void t0(String str, long j, long j2, long j3) {
        rkd rkdVar = (rkd) this.b;
        if (rkdVar != null) {
            rkdVar.t0(str, j, j2, j3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                return "Bounds{lower=" + ((fu5) this.b) + " upper=" + ((fu5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // fd2
    public final String u(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((ppb) this.c).s || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        return false;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return ((ppb) this.c).w;
    }

    @Override // rjd
    public final Object zzp() {
        rhd rhdVar = (rhd) this.b;
        ahd ahdVar = (ahd) this.c;
        ahdVar.getClass();
        Map a = rhd.e() ? ((Boolean) rhd.c(new iv2("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() : false ? ahdVar.a() : ahdVar.e;
        if (a == null) {
            synchronized (ahdVar.d) {
                HashMap hashMap = ahdVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = ahdVar.a();
                    ahdVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(rhdVar.b);
    }

    @Override // fd2
    public final void Q0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // fd2
    public final void k2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void z1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(t87 t87Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void d0(t87 t87Var) {
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void n1(q87 q87Var) {
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void K1(String str, String str2) {
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, r88 r88Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    public /* synthetic */ jpb(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ jpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ jpb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ jpb(String str, List list) {
        this.a = (byte) 19;
        this.b = str;
        this.c = list;
    }

    public jpb(qib qibVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 9;
        this.b = taskCompletionSource;
        Objects.requireNonNull(qibVar);
        this.c = qibVar;
    }

    public jpb(c4d c4dVar) {
        this.a = (byte) 17;
        this.b = c4dVar == null ? null : c4dVar.b;
    }

    public jpb(wmc wmcVar) {
        this.a = (byte) 1;
        this.b = wmcVar;
        s22 s22Var = new s22();
        s22Var.a = 0;
        this.c = s22Var;
    }

    public /* synthetic */ jpb(byte b, boolean z) {
        this.a = b;
    }

    public jpb(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 5;
        this.b = n8d.f(bounds);
        this.c = n8d.e(bounds);
    }

    public jpb(goc gocVar) {
        this.a = (byte) 2;
        this.c = gocVar;
        this.b = new Rect();
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void a2(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fd2
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
