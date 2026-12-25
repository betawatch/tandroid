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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f5b implements tm0, pqb, wf2, a78, OnCompleteListener, iq9, szd, q0e {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public f5b(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new pxc();
                break;
        }
    }

    public static String h(f5b f5bVar) {
        List<String> list = (List) f5bVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) f5bVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                to6.k("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                to6.k("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                tg1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!tg1.a.matcher(str2).matches()) {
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

    @Override // wf2
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // wf2
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // wf2
    public final boolean G() {
        return false;
    }

    @Override // wf2
    public final cu8 G1() {
        return null;
    }

    @Override // wf2
    public final boolean I() {
        return false;
    }

    @Override // wf2
    public final boolean I1(long j) {
        return ((v2c) this.c).r;
    }

    @Override // tm0
    public final bl6 J(l67 l67Var) {
        bl6 J = ((re) this.b).J(l67Var);
        if (J == null) {
            return null;
        }
        return e4.o(J, new h05(this, (byte) 2));
    }

    @Override // wf2
    public final int N() {
        return 0;
    }

    @Override // wf2
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override // wf2
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override // wf2
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // wf2
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override // wf2
    public final gy1 R() {
        return null;
    }

    @Override // wf2
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override // wf2
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final boolean W() {
        return false;
    }

    @Override // wf2
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override // tm0
    public final bl6 Y(byte[] bArr) {
        return e4.o(((re) this.b).Y(bArr), new h05(this, (byte) 2));
    }

    public final View a(int i, int i2, int i3, int i4) {
        u42 u42Var = (u42) this.c;
        n2d n2dVar = (n2d) this.b;
        int g0 = n2dVar.g0();
        int T0 = n2dVar.T0();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View L1 = n2dVar.L1(i);
            int C = n2dVar.C(L1);
            int U1 = n2dVar.U1(L1);
            u42Var.b = g0;
            u42Var.c = T0;
            u42Var.d = C;
            u42Var.e = U1;
            if (i3 != 0) {
                u42Var.a = i3;
                if (u42Var.a()) {
                    return L1;
                }
            }
            if (i4 != 0) {
                u42Var.a = i4;
                if (u42Var.a()) {
                    view = L1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // wf2
    public final boolean a0() {
        return false;
    }

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 12:
                kud kudVar = new kud((fj4) this.b, (TaskCompletionSource) obj2, b);
                bud budVar = (bud) ((avd) obj).k();
                gq gqVar = (gq) this.c;
                Parcel c = budVar.c();
                ptd.c(c, kudVar);
                ptd.b(c, gqVar);
                c.writeStrongBinder(null);
                budVar.d(c, 2);
                return;
            default:
                fj4 fj4Var = (fj4) this.b;
                jee jeeVar = (jee) obj;
                cqe cqeVar = new cqe(fj4Var, (TaskCompletionSource) obj2);
                Context context = fj4Var.a;
                try {
                    i = cqd.a(context).c(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                np9 np9Var = (np9) this.c;
                np9Var.f = i;
                kke kkeVar = (kke) jeeVar.k();
                jq jqVar = new jq(new tu2(-1, -1, 0, true), true);
                jqVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = t7e.a;
                obtain.writeStrongBinder(cqeVar);
                obtain.writeInt(1);
                np9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                jqVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    kkeVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // wf2
    public final boolean b() {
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

    @Override // pqb
    public final boolean d() {
        return true;
    }

    @Override // wf2
    public final boolean d1() {
        return false;
    }

    public final boolean e(View view) {
        u42 u42Var = (u42) this.c;
        n2d n2dVar = (n2d) this.b;
        int g0 = n2dVar.g0();
        int T0 = n2dVar.T0();
        int C = n2dVar.C(view);
        int U1 = n2dVar.U1(view);
        u42Var.b = g0;
        u42Var.c = T0;
        u42Var.d = C;
        u42Var.e = U1;
        u42Var.a = 24579;
        return u42Var.a();
    }

    @Override // wf2
    public final /* synthetic */ boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override // wf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // wf2
    public final boolean f() {
        return true;
    }

    @Override // wf2
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override // wf2
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    public final synchronized void g(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    b2e.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    b2e.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // wf2
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override // wf2
    public final g5c h2() {
        return null;
    }

    @Override // q0e
    public final void l(String str, long j, long j2, long j3) {
        q0e q0eVar = (q0e) this.b;
        if (q0eVar != null) {
            q0eVar.l(str, j, j2, j3);
        }
    }

    @Override // wf2
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // q0e
    public final void m(String str, long j, int i, dod dodVar, long j2, long j3) {
        int i2;
        j0e j0eVar = (j0e) this.c;
        if (((q0e) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(j0eVar.i)};
                pr6 pr6Var = j0eVar.a;
                Log.w(pr6Var.a, pr6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((lq9) j0eVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((kq9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((q0e) this.b).m(str, j, i2, dodVar, j2, j3);
        }
    }

    @Override // pqb
    public final String n() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // wf2
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 10:
                sqd sqdVar = (sqd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (sqdVar.f) {
                    sqdVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((t7b) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // pqb
    public final Closeable p(MediaExtractor mediaExtractor) {
        qqb qqbVar = new qqb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(qqbVar);
        return qqbVar;
    }

    @Override // wf2
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override // wf2
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final String s(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((v2c) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // wf2
    public final int s0() {
        return 0;
    }

    @Override // wf2
    public final boolean s1() {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return "Bounds{lower=" + ((x26) this.b) + " upper=" + ((x26) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // wf2
    public final boolean w0(long j) {
        return ((v2c) this.c).s;
    }

    @Override // wf2
    public final boolean x1(co coVar) {
        return false;
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        y3d y3dVar = (y3d) this.c;
        ipd i = b3d.i(view, ipdVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = y3dVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ipd b = b3d.b(y3dVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // szd
    public final Object zzp() {
        sxd sxdVar = (sxd) this.b;
        exd exdVar = (exd) this.c;
        exdVar.getClass();
        Map a = sxd.e() ? ((Boolean) sxd.c(new mi3("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() : false ? exdVar.a() : exdVar.e;
        if (a == null) {
            synchronized (exdVar.d) {
                HashMap hashMap = exdVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = exdVar.a();
                    exdVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(sxdVar.b);
    }

    @Override // wf2
    public final void Q0() {
    }

    @Override // wf2
    public final void a2() {
    }

    @Override // wf2
    public final void g2() {
    }

    @Override // wf2
    public final void j() {
    }

    @Override // wf2
    public final void n0() {
    }

    @Override // wf2
    public final void q() {
    }

    @Override // wf2
    public final void w1() {
    }

    @Override // wf2
    public final void B0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void D1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void E(dg2 dg2Var) {
    }

    @Override // wf2
    public final void F1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void K0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void M1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void Q(dg2 dg2Var) {
    }

    @Override // wf2
    public final void R0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void S(qh7 qh7Var) {
    }

    @Override // wf2
    public final void U0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void V(int i) {
    }

    @Override // wf2
    public final void W0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void b0(qh7 qh7Var) {
    }

    @Override // wf2
    public final void b2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void c0(String str) {
    }

    @Override // wf2
    public final void c1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void f0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void i1(nh7 nh7Var) {
    }

    @Override // wf2
    public final void i2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void k(dg2 dg2Var) {
    }

    @Override // wf2
    public final void r1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void z(dg2 dg2Var) {
    }

    @Override // wf2
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // wf2
    public final void H1(String str, String str2) {
    }

    @Override // wf2
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override // wf2
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // wf2
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // wf2
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override // wf2
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override // wf2
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // wf2
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override // wf2
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override // wf2
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override // wf2
    public final void z0(dg2 dg2Var, boolean z) {
    }

    public /* synthetic */ f5b(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ f5b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ f5b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ f5b(String str, List list) {
        this.a = (byte) 23;
        this.b = str;
        this.c = list;
    }

    public f5b(t7b t7bVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 13;
        this.b = taskCompletionSource;
        Objects.requireNonNull(t7bVar);
        this.c = t7bVar;
    }

    public f5b(ckd ckdVar) {
        this.a = (byte) 21;
        this.b = ckdVar == null ? null : ckdVar.b;
    }

    public f5b(Context context) {
        this.a = (byte) 3;
        rjf.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public f5b(int i) {
        this.a = (byte) 1;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public f5b(n2d n2dVar) {
        this.a = (byte) 5;
        this.b = n2dVar;
        u42 u42Var = new u42();
        u42Var.a = 0;
        this.c = u42Var;
    }

    public /* synthetic */ f5b(byte b, boolean z) {
        this.a = b;
    }

    public f5b(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 9;
        this.b = rod.f(bounds);
        this.c = rod.e(bounds);
    }

    public f5b(y3d y3dVar) {
        this.a = (byte) 6;
        this.c = y3dVar;
        this.b = new Rect();
    }

    @Override // wf2
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override // wf2
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // wf2
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // wf2
    public final void L0(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void Z1(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void b1(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // wf2
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override // wf2
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // wf2
    public final void v(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // wf2
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
    }

    @Override // wf2
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // wf2
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // wf2
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
    }

    @Override // wf2
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // wf2
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // wf2
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // wf2
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
