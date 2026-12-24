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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class awb implements rd2, l18, OnCompleteListener, pk9, lrd, lsd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public awb(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new pqc();
                break;
        }
    }

    public static String e(awb awbVar) {
        List<String> list = (List) awbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) awbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                vi6.i("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                vi6.i("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                af1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!af1.a.matcher(str2).matches()) {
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

    @Override // rd2
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override // rd2
    public final int B0() {
        return 0;
    }

    @Override // rd2
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override // rd2
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // rd2
    public final boolean F1() {
        return false;
    }

    @Override // rd2
    public final boolean G0(long j) {
        return ((gwb) this.c).s;
    }

    @Override // rd2
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override // rd2
    public final boolean N() {
        return false;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        yvc yvcVar = (yvc) this.c;
        bhd i = cvc.i(view, bhdVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = yvcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            bhd b = cvc.b(yvcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // rd2
    public final boolean P() {
        return false;
    }

    @Override // rd2
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // rd2
    public final int U() {
        return 0;
    }

    @Override // rd2
    public final qo8 V1() {
        return null;
    }

    @Override // rd2
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override // rd2
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override // rd2
    public final boolean X1(long j) {
        return ((gwb) this.c).r;
    }

    @Override // rd2
    public final jw1 Y() {
        return null;
    }

    @Override // rd2
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final View a(int i, int i2, int i3, int i4) {
        q22 q22Var = (q22) this.c;
        ouc oucVar = (ouc) this.b;
        int o0 = oucVar.o0();
        int d1 = oucVar.d1();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View Z1 = oucVar.Z1(i);
            int K = oucVar.K(Z1);
            int i22 = oucVar.i2(Z1);
            q22Var.b = o0;
            q22Var.c = d1;
            q22Var.d = K;
            q22Var.e = i22;
            if (i3 != 0) {
                q22Var.a = i3;
                if (q22Var.a()) {
                    return Z1;
                }
            }
            if (i4 != 0) {
                q22Var.a = i4;
                if (q22Var.a()) {
                    view = Z1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 8:
                dmd dmdVar = new dmd((ne4) this.b, (TaskCompletionSource) obj2, b);
                uld uldVar = (uld) ((rmd) obj).k();
                fp fpVar = (fp) this.c;
                Parcel c = uldVar.c();
                ild.c(c, dmdVar);
                ild.b(c, fpVar);
                c.writeStrongBinder(null);
                uldVar.d(c, 2);
                return;
            default:
                ne4 ne4Var = (ne4) this.b;
                f6e f6eVar = (f6e) obj;
                zhe zheVar = new zhe(ne4Var, (TaskCompletionSource) obj2);
                Context context = ne4Var.a;
                try {
                    i = vhd.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                uj9 uj9Var = (uj9) this.c;
                uj9Var.f = i;
                fce fceVar = (fce) f6eVar.k();
                ip ipVar = new ip(new ls2(-1, -1, 0, true), true);
                ipVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = qzd.a;
                obtain.writeStrongBinder(zheVar);
                obtain.writeInt(1);
                uj9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                ipVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    fceVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // rd2
    public final boolean b() {
        return false;
    }

    public final boolean c(View view) {
        q22 q22Var = (q22) this.c;
        ouc oucVar = (ouc) this.b;
        int o0 = oucVar.o0();
        int d1 = oucVar.d1();
        int K = oucVar.K(view);
        int i2 = oucVar.i2(view);
        q22Var.b = o0;
        q22Var.c = d1;
        q22Var.d = K;
        q22Var.e = i2;
        q22Var.a = 24579;
        return q22Var.a();
    }

    public final synchronized void d(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    rtd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    rtd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // rd2
    public final boolean e0() {
        return false;
    }

    @Override // rd2
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override // rd2
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    @Override // lsd
    public final void g(String str, long j, int i, wrd wrdVar, long j2, long j3) {
        int i2;
        esd esdVar = (esd) this.c;
        if (((lsd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(esdVar.i)};
                ql6 ql6Var = esdVar.a;
                Log.w(ql6Var.a, ql6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((sk9) esdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((rk9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((lsd) this.b).g(str, j, i2, wrdVar, j2, j3);
        }
    }

    @Override // rd2
    public final boolean h0() {
        return false;
    }

    @Override // rd2
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // rd2
    public final boolean i() {
        return true;
    }

    @Override // rd2
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override // lsd
    public final void l(String str, long j, long j2, long j3) {
        lsd lsdVar = (lsd) this.b;
        if (lsdVar != null) {
            lsdVar.l(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 6:
                lid lidVar = (lid) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (lidVar.f) {
                    lidVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((zob) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // rd2
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // rd2
    public final boolean q1() {
        return false;
    }

    @Override // rd2
    public final /* synthetic */ boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override // rd2
    public final boolean s1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // rd2
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                return "Bounds{lower=" + ((hx5) this.b) + " upper=" + ((hx5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // rd2
    public final boolean u2(int i) {
        return false;
    }

    @Override // rd2
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override // rd2
    public final String w(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((gwb) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // rd2
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // rd2
    public final ryb x2() {
        return null;
    }

    @Override // lrd
    public final Object zzp() {
        lpd lpdVar = (lpd) this.b;
        uod uodVar = (uod) this.c;
        uodVar.getClass();
        Map a = lpd.e() ? ((Boolean) lpd.c(new kf3("gms:phenotype:phenotype_flag:debug_disable_caching", (byte) 3))).booleanValue() : false ? uodVar.a() : uodVar.e;
        if (a == null) {
            synchronized (uodVar.d) {
                HashMap hashMap = uodVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = uodVar.a();
                    uodVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(lpdVar.b);
    }

    @Override // rd2
    public final void J1() {
    }

    @Override // rd2
    public final void a1() {
    }

    @Override // rd2
    public final void k() {
    }

    @Override // rd2
    public final void q2() {
    }

    @Override // rd2
    public final void t() {
    }

    @Override // rd2
    public final void w0() {
    }

    @Override // rd2
    public final void w2() {
    }

    @Override // rd2
    public final void C(yd2 yd2Var) {
    }

    @Override // rd2
    public final void E1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void H(yd2 yd2Var) {
    }

    @Override // rd2
    public final void L0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void S1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void U0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void U1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void V(yd2 yd2Var) {
    }

    @Override // rd2
    public final void X(yd2 yd2Var) {
    }

    @Override // rd2
    public final void Y0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void Z(fc7 fc7Var) {
    }

    @Override // rd2
    public final void a2(yd2 yd2Var) {
    }

    @Override // rd2
    public final void b1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void d0(int i) {
    }

    @Override // rd2
    public final void e1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void g1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void i0(fc7 fc7Var) {
    }

    @Override // rd2
    public final void k0(String str) {
    }

    @Override // rd2
    public final void n0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void o(yd2 yd2Var) {
    }

    @Override // rd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void r2(yd2 yd2Var) {
    }

    @Override // rd2
    public final void v1(cc7 cc7Var) {
    }

    @Override // rd2
    public final void y2(yd2 yd2Var) {
    }

    @Override // rd2
    public final void A1(yd2 yd2Var, int i) {
    }

    @Override // rd2
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override // rd2
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override // rd2
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rd2
    public final void W1(String str, String str2) {
    }

    @Override // rd2
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // rd2
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override // rd2
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // rd2
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override // rd2
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rd2
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override // rd2
    public final void z0(yd2 yd2Var, long j) {
    }

    public /* synthetic */ awb(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ awb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ awb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ awb(String str, List list) {
        this.a = (byte) 19;
        this.b = str;
        this.c = list;
    }

    public awb(zob zobVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 9;
        this.b = taskCompletionSource;
        Objects.requireNonNull(zobVar);
        this.c = zobVar;
    }

    public awb(wbd wbdVar) {
        this.a = (byte) 17;
        this.b = wbdVar == null ? null : wbdVar.b;
    }

    public awb(ouc oucVar) {
        this.a = (byte) 1;
        this.b = oucVar;
        q22 q22Var = new q22();
        q22Var.a = 0;
        this.c = q22Var;
    }

    public /* synthetic */ awb(byte b, boolean z) {
        this.a = b;
    }

    public awb(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 5;
        this.b = kgd.f(bounds);
        this.c = kgd.e(bounds);
    }

    public awb(yvc yvcVar) {
        this.a = (byte) 2;
        this.c = yvcVar;
        this.b = new Rect();
    }

    @Override // rd2
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // rd2
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // rd2
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // rd2
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // rd2
    public final void V0(yd2 yd2Var, float f, float f2) {
    }

    @Override // rd2
    public final void o1(yd2 yd2Var, float f, float f2) {
    }

    @Override // rd2
    public final void p2(yd2 yd2Var, float f, float f2) {
    }

    @Override // rd2
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override // rd2
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // rd2
    public final void z(yd2 yd2Var, float f, float f2) {
    }

    @Override // rd2
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // rd2
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // rd2
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // rd2
    public final void v0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override // rd2
    public final void L(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // rd2
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // rd2
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // rd2
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // rd2
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
