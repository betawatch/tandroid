// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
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
import java.io.Closeable;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cxa implements hfb, kd2, by7, OnCompleteListener, rg9, lld, lmd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public cxa(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.c = new zkc();
                break;
        }
    }

    public static String j(cxa cxaVar) {
        List<String> list = (List) cxaVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) cxaVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                eg6.i("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                eg6.i("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                we1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!we1.a.matcher(str2).matches()) {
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

    @Override // kd2
    public final boolean C1(um umVar) {
        return false;
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // kd2
    public final xk8 I1() {
        return null;
    }

    @Override // kd2
    public final boolean J() {
        return false;
    }

    @Override // kd2
    public final boolean K1(long j) {
        return ((jrb) this.c).r;
    }

    @Override // kd2
    public final boolean L() {
        return false;
    }

    @Override // kd2
    public final int M() {
        return 0;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final boolean Y() {
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    public final View a(int i, int i2, int i3, int i4) {
        x22 x22Var = (x22) this.c;
        soc socVar = (soc) this.b;
        int z = socVar.z();
        int I = socVar.I();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View Q = socVar.Q(i);
            int r = socVar.r(Q);
            int T = socVar.T(Q);
            x22Var.b = z;
            x22Var.c = I;
            x22Var.d = r;
            x22Var.e = T;
            if (i3 != 0) {
                x22Var.a = i3;
                if (x22Var.a()) {
                    return Q;
                }
            }
            if (i4 != 0) {
                x22Var.a = i4;
                if (x22Var.a()) {
                    view = Q;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // lmd
    public final void a0(String str, long j, int i, wld wldVar, long j2, long j3) {
        int i2;
        emd emdVar = (emd) this.c;
        if (((lmd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(emdVar.i)};
                zi6 zi6Var = emdVar.a;
                Log.w(zi6Var.a, zi6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((vg9) emdVar.h.a).i.iterator();
                while (it.hasNext()) {
                    ((ug9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((lmd) this.b).a0(str, j, i2, wldVar, j2, j3);
        }
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 11:
                cgd cgdVar = new cgd((wd4) this.b, (TaskCompletionSource) obj2, b);
                tfd tfdVar = (tfd) ((qgd) obj).k();
                xo xoVar = (xo) this.c;
                Parcel c = tfdVar.c();
                hfd.c(c, cgdVar);
                hfd.b(c, xoVar);
                c.writeStrongBinder(null);
                tfdVar.d(c, 2);
                return;
            default:
                wd4 wd4Var = (wd4) this.b;
                d0e d0eVar = (d0e) obj;
                ybe ybeVar = new ybe(wd4Var, (TaskCompletionSource) obj2);
                Context context = wd4Var.a;
                try {
                    i = ubd.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                wf9 wf9Var = (wf9) this.c;
                wf9Var.f = i;
                f6e f6eVar = (f6e) d0eVar.k();
                ap apVar = new ap(new xr2(-1, -1, 0, true), true);
                apVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = ptd.a;
                obtain.writeStrongBinder(ybeVar);
                obtain.writeInt(1);
                wf9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                apVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    f6eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // kd2
    public final boolean b() {
        return false;
    }

    @Override // kd2
    public final boolean b0() {
        return false;
    }

    public final String c(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final boolean d(View view) {
        x22 x22Var = (x22) this.c;
        soc socVar = (soc) this.b;
        int z = socVar.z();
        int I = socVar.I();
        int r = socVar.r(view);
        int T = socVar.T(view);
        x22Var.b = z;
        x22Var.c = I;
        x22Var.d = r;
        x22Var.e = T;
        x22Var.a = 24579;
        return x22Var.a();
    }

    @Override // hfb
    public final String e() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // kd2
    public final boolean f() {
        return true;
    }

    @Override // hfb
    public final Closeable h(MediaExtractor mediaExtractor) {
        ifb ifbVar = new ifb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(ifbVar);
        return ifbVar;
    }

    @Override // kd2
    public final boolean h2(int i) {
        return false;
    }

    public final synchronized void i(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    vnd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    vnd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override // kd2
    public final utb k2() {
        return null;
    }

    @Override // kd2
    public final boolean l1() {
        return false;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 9:
                kcd kcdVar = (kcd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (kcdVar.f) {
                    kcdVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((bec) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // lmd
    public final void s0(String str, long j, long j2, long j3) {
        lmd lmdVar = (lmd) this.b;
        if (lmdVar != null) {
            lmdVar.s0(str, j, j2, j3);
        }
    }

    @Override // kd2
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((jrb) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return "Bounds{lower=" + ((uu5) this.b) + " upper=" + ((uu5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        cqc cqcVar = (cqc) this.c;
        zad i = gpc.i(view, zadVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = cqcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            zad b = gpc.b(cqcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override // kd2
    public final boolean x0(long j) {
        return ((jrb) this.c).s;
    }

    @Override // kd2
    public final boolean y1() {
        return false;
    }

    @Override // lld
    public final Object zzp() {
        ljd ljdVar = (ljd) this.b;
        uid uidVar = (uid) this.c;
        uidVar.getClass();
        Map a = ljd.e() ? ((Boolean) ljd.c(new mv2("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() : false ? uidVar.a() : uidVar.e;
        if (a == null) {
            synchronized (uidVar.d) {
                HashMap hashMap = uidVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = uidVar.a();
                    uidVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(ljdVar.b);
    }

    @Override // kd2
    public final void B1() {
    }

    @Override // kd2
    public final void S0() {
    }

    @Override // kd2
    public final void c2() {
    }

    @Override // kd2
    public final void g() {
    }

    @Override // kd2
    public final void j2() {
    }

    @Override // kd2
    public final void q() {
    }

    @Override // kd2
    public final void q0() {
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
    }

    @Override // kd2
    public final void S(k97 k97Var) {
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void X(int i) {
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void f0(String str) {
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void J1(String str, String str2) {
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
    }

    public /* synthetic */ cxa(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ cxa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ cxa(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ cxa(String str, List list) {
        this.a = (byte) 22;
        this.b = str;
        this.c = list;
    }

    public cxa(bec becVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 12;
        this.b = taskCompletionSource;
        Objects.requireNonNull(becVar);
        this.c = becVar;
    }

    public cxa(y5d y5dVar) {
        this.a = (byte) 20;
        this.c = y5dVar == null ? null : y5dVar.b;
    }

    public cxa(Context context) {
        this.a = (byte) 2;
        r4f.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public cxa(int i) {
        this.a = (byte) 0;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public cxa(soc socVar) {
        this.a = (byte) 4;
        this.b = socVar;
        x22 x22Var = new x22();
        x22Var.a = 0;
        this.c = x22Var;
    }

    public /* synthetic */ cxa(byte b, boolean z) {
        this.a = b;
    }

    public cxa(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 8;
        this.b = iad.f(bounds);
        this.c = iad.e(bounds);
    }

    public cxa(cqc cqcVar) {
        this.a = (byte) 5;
        this.c = cqcVar;
        this.b = new Rect();
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // kd2
    public final void p0(qd2 qd2Var, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
