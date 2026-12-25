// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class bw6 implements a78, rs, bk6, md1, cga, ue7, jn9, p2b, t36, yo9, cl, al9, SuccessContinuation, via, qn6, fca, oea, qn2 {
    public static bw6 c;
    public final Object a;
    public static final Object b = new Object();
    public static final vef d = new vef(1);

    public bw6(byte b2) {
        jlf jlfVar;
        switch (b2) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.a = new w4(this);
                    break;
                } else {
                    this.a = new x4(this);
                    break;
                }
            case 22:
                this.a = new bjb(ksc.b);
                break;
            default:
                try {
                    jlfVar = (jlf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    jlfVar = d;
                }
                jlf[] jlfVarArr = {vef.b, jlfVar};
                akf akfVar = new akf();
                akfVar.a = jlfVarArr;
                Charset charset = lff.a;
                this.a = akfVar;
                break;
        }
    }

    public static bw6 b0() {
        bw6 bw6Var;
        synchronized (b) {
            bw6Var = c;
            if (bw6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                bw6 bw6Var2 = new bw6(handlerThread.getLooper());
                c = bw6Var2;
                bw6Var = bw6Var2;
            }
        }
        return bw6Var;
    }

    public static Task g0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        u9e.a(1, new d25((Object) callable, (Object) taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    @Override // al9
    public final boolean A() {
        return false;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ob2 ob2Var = (ob2) this.a;
        ob2Var.W(z, i, i2, 0L, false);
        qj7 qj7Var = ob2Var.o0;
        if (qj7Var != null) {
            qj7Var.g();
            ob2Var.o0 = null;
        }
    }

    @Override // md1
    public final void C(String str) {
        ly0 ly0Var = (ly0) this.a;
        try {
            ly0Var.T = System.currentTimeMillis();
            ly0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            rk4.g(e, true);
        }
    }

    @Override // qn2
    public final boolean D() {
        return true;
    }

    @Override // ue7
    public final Paint.FontMetricsInt E() {
        return ((re1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // qn6
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        de8 de8Var = (de8) tn6Var;
        lb3 lb3Var = (lb3) this.a;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        if (i != 0) {
            rkb rkbVar = de8Var.d;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        lb3Var.r.v(new on6(nn6Var), de8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // bk6
    public final void I() {
        ((ff0) this.a).a.invalidate();
    }

    @Override // oea
    public final void K(am3 am3Var) {
        ((eq3) this.a).k5(am3Var);
    }

    @Override // md1
    public final boolean L(String str, fd1 fd1Var) {
        return false;
    }

    @Override // p2b
    public final float N() {
        return y50.d(9.66f, zi0.h(((nm1) this.a).X0), 0);
    }

    @Override // yo9
    public final void O(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).c0 && (view instanceof yn8)) {
            yn8 yn8Var = (yn8) view;
            yn8Var.y.c(yn8Var);
        }
    }

    @Override // al9
    public final boolean Q() {
        return false;
    }

    @Override // p2b
    public final int R() {
        nm1 nm1Var = (nm1) this.a;
        return nm1Var.Y0 + nm1Var.Z0;
    }

    @Override // yo9
    public final boolean T(int i) {
        l17 N = ((ChatAttachAlertPhotoLayout) this.a).V.N(i);
        return N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C));
    }

    @Override // qn6
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        cp6 cp6Var;
        de8 de8Var = (de8) tn6Var;
        lb3 lb3Var = (lb3) this.a;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        re reVar = new re((Object) iOException, i, (byte) 6);
        synchronized (lb3Var.u) {
            size = lb3Var.B.size();
            zv4 listIterator = lb3Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) lb3Var.A.get(((cp6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        ln6 ln6Var = new ln6(false, size, i2, 1, 0);
        lb3Var.n.getClass();
        mn6 e = jxe.e(ln6Var, reVar);
        if (e != null && e.a == 1) {
            Uri uri = de8Var.b.a;
            synchronized (lb3Var.u) {
                zv4 listIterator2 = lb3Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        cp6Var = null;
                        break;
                    }
                    cp6Var = (cp6) listIterator2.next();
                    if (uri.equals(cp6Var.a)) {
                        break;
                    }
                }
                if (cp6Var != null) {
                    lb3Var.A.put(cp6Var.b, Long.valueOf(e.b + j));
                }
            }
            if (cp6Var != null) {
                lb3Var.I.postDelayed(lb3Var.w, 0L);
                lb3Var.r.t(on6Var, de8Var.c, iOException, true);
                lb3Var.n.getClass();
                return ma7.y;
            }
        }
        lb3Var.n.getClass();
        long i3 = jxe.i(reVar);
        rn6 rn6Var = i3 == -9223372036854775807L ? ma7.H : new rn6(0, i3);
        boolean a = rn6Var.a();
        lb3Var.r.t(on6Var, de8Var.c, iOException, !a);
        if (!a) {
            lb3Var.n.getClass();
        }
        return rn6Var;
    }

    @Override // ue7
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        le1 le1Var = ((re1) this.a).f;
        if (le1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(le1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                s24.l(spannableStringBuilder, le1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            le1Var.setText(spannableStringBuilder);
            le1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // fca
    public final boolean X0(int i, View view) {
        return false;
    }

    public v4 Y(int i) {
        return null;
    }

    public v4 Z(int i) {
        return null;
    }

    @Override // fca
    public final void a(float f) {
        nm3 nm3Var = (nm3) this.a;
        mm3[] mm3VarArr = nm3Var.f;
        if (f != 1.0f || mm3VarArr[1].getVisibility() == 0) {
            if (nm3Var.r) {
                mm3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth() - (f * mm3VarArr[0].getMeasuredWidth()));
            } else {
                mm3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                mm3VarArr[1].setTranslationX((f * mm3VarArr[0].getMeasuredWidth()) - mm3VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                mm3 mm3Var = mm3VarArr[0];
                mm3VarArr[0] = mm3VarArr[1];
                mm3VarArr[1] = mm3Var;
                mm3Var.setVisibility(8);
            }
        }
    }

    public final zib a0() {
        Object objectVolatile = ez.a.getObjectVolatile((bjb) this.a, bjb.e);
        if (objectVolatile == g3e.a) {
            objectVolatile = null;
        }
        return (zib) objectVolatile;
    }

    public boolean c0(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // fca
    public final void d(int i, boolean z) {
        nm3 nm3Var = (nm3) this.a;
        mm3[] mm3VarArr = nm3Var.f;
        if (mm3VarArr[0].f == i) {
            return;
        }
        nm3Var.x = i == nm3Var.e.getFirstTabId();
        mm3 mm3Var = mm3VarArr[1];
        mm3Var.f = i;
        mm3Var.setVisibility(0);
        nm3Var.z0(true);
        nm3Var.r = z;
    }

    public final JSONObject d0() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(zr2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        zr2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    zr2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            zr2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            zr2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // cga
    public final int e0() {
        return 0;
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        qh7 messageObject;
        yi1 yi1Var = (yi1) this.a;
        HashSet hashSet = yi1Var.u0;
        if ((view instanceof do1) && (messageObject = ((do1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                yi1Var.i1(true);
                yi1Var.W0();
                yi1Var.I.f();
                return;
            }
        }
        yi1Var.U0(view, f, f2);
    }

    @Override // qn2
    public final boolean f0(float f, float f2) {
        return ((xp3) this.a).i0.isInPreviewMode();
    }

    @Override // oea
    public final void finish() {
        Point point = cn.q;
        if (point.x > point.y) {
            ((eq3) this.a).finishPreviewFragment();
        }
    }

    @Override // yo9
    public final void g(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override // cga
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // qn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(zib zibVar) {
        Object obj;
        Object obj2;
        zibVar.getClass();
        bjb bjbVar = (bjb) this.a;
        do {
            Object objectVolatile = ez.a.getObjectVolatile(bjbVar, bjb.e);
            obj = g3e.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            zib zibVar2 = (zib) obj2;
            if (!(zibVar2 instanceof tl9 ? true : n46.a(zibVar2, ksc.b))) {
                if (!(zibVar2 instanceof nb3)) {
                    if (!(zibVar2 instanceof oq4)) {
                        throw new qu2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (zibVar2 != null) {
                    obj = zibVar2;
                }
            }
            zibVar2 = zibVar;
            if (obj2 == null) {
            }
            if (zibVar2 != null) {
            }
        } while (!bjbVar.d(obj2, obj));
    }

    @Override // qn2
    public final boolean i0(View view, float f, float f2) {
        return false;
    }

    @Override // bk6
    public final boolean j() {
        return false;
    }

    @Override // bk6
    public final boolean k(float f) {
        return false;
    }

    @Override // qn6
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        ((lb3) this.a).x((de8) tn6Var, j, j2);
    }

    @Override // cga
    public final void n(boolean z, float f) {
        q7c q7cVar = (q7c) ((z11) this.a);
        int i = (int) (d7c.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        d7c.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = q7cVar.f.e;
            en9 en9Var = (en9) themeActivity.b.N(themeActivity.j0);
            if (en9Var != null) {
                ((m4c) en9Var.a).setText(uo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (d7c.q * 100.0f))));
            }
            d7c.B(true);
        }
    }

    @Override // md1
    public final void onDismiss() {
        ly0 ly0Var = (ly0) this.a;
        ly0Var.v("scan_qr_popup_closed", null);
        ly0Var.l0 = false;
    }

    @Override // yo9
    public final boolean p(int i) {
        return ((ChatAttachAlertPhotoLayout) this.a).V.d(i) == 0;
    }

    @Override // oea
    public final void r(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            ((eq3) this.a).movePreviewFragment(f);
        }
    }

    @Override // p2b
    public final void s(boolean z) {
        Runnable runnable = ((nm1) this.a).V0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        eta etaVar = (eta) obj;
        zl2 zl2Var = (zl2) this.a;
        if (etaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        t33 t33Var = (t33) zl2Var.c;
        o33 o33Var = t33.r;
        t33Var.h();
        t33Var.m.h((e53) t33Var.e.b, null);
        t33Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // qn6
    public final void u(tn6 tn6Var, long j, long j2) {
        long j3;
        de8 de8Var = (de8) tn6Var;
        lb3 lb3Var = (lb3) this.a;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        lb3Var.n.getClass();
        lb3Var.r.q(on6Var, de8Var.c);
        cb3 cb3Var = (cb3) de8Var.f;
        cb3 cb3Var2 = lb3Var.J;
        int size = cb3Var2 == null ? 0 : cb3Var2.l.size();
        long j4 = cb3Var.b(0).b;
        int i = 0;
        while (i < size && lb3Var.J.b(i).b < j4) {
            i++;
        }
        if (cb3Var.d) {
            if (size - i > cb3Var.l.size()) {
                b2e.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = lb3Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || cb3Var.h * 1000 > j5) {
                    lb3Var.O = 0;
                } else {
                    b2e.g("DashMediaSource", "Loaded stale dynamic manifest: " + cb3Var.h + ", " + lb3Var.P);
                }
            }
            int i2 = lb3Var.O;
            lb3Var.O = i2 + 1;
            if (i2 < lb3Var.n.g(de8Var.c)) {
                lb3Var.I.postDelayed(lb3Var.w, Math.min((lb3Var.O - 1) * 1000, 5000));
                return;
            } else {
                lb3Var.H = new lp2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        lb3Var.J = cb3Var;
        lb3Var.K &= cb3Var.d;
        lb3Var.L = j - j2;
        lb3Var.M = j;
        lb3Var.Q += i;
        Uri uri = de8Var.b.a;
        synchronized (lb3Var.u) {
            zv4 listIterator = lb3Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((cp6) listIterator.next()).a)) {
                    if (cb3Var.m.isEmpty()) {
                        lb3Var.B = x06.u(new cp6(zke.a(de8Var.d.c)));
                    } else {
                        lb3Var.B = cb3Var.m;
                    }
                }
            }
        }
        cb3 cb3Var3 = lb3Var.J;
        if (!cb3Var3.d || lb3Var.N != j3) {
            lb3Var.z(true);
            return;
        }
        x53 x53Var = cb3Var3.i;
        if (x53Var == null) {
            lb3Var.w();
            return;
        }
        String str = x53Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                lb3Var.N = swc.a0(x53Var.c) - lb3Var.M;
                lb3Var.z(true);
                return;
            } catch (be8 e) {
                lb3Var.y(e);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            lb3Var.A(x53Var, new kb3());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            lb3Var.A(x53Var, new zt7());
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            lb3Var.w();
        } else {
            lb3Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // qn2
    public final void v(float f, float f2) {
        dx5 dx5Var;
        dx5Var = ((e) ((xp3) this.a).i0).parentLayout;
        ((ActionBarLayout) dx5Var).p();
    }

    @Override // md1
    public final String v0() {
        return ((ly0) this.a).m0;
    }

    @Override // qn2
    public final boolean x0() {
        return false;
    }

    @Override // al9
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        hi2 hi2Var = (hi2) this.a;
        hi2Var.a.Eb(null, hi2Var.e, hi2Var.b, view, 0.0f, 0.0f, pl9Var, false, z, z2, false);
        cn.g3(new dd2(this, (byte) 4));
    }

    @Override // al9
    public final boolean z() {
        return true;
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        boolean z;
        int b2;
        int c2;
        boolean z2;
        int d2 = ipdVar.d();
        cr crVar = (cr) this.a;
        Context context = crVar.e;
        int d3 = ipdVar.d();
        ActionBarContextView actionBarContextView = crVar.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) crVar.H.getLayoutParams();
            if (crVar.H.isShown()) {
                if (crVar.p0 == null) {
                    crVar.p0 = new Rect();
                    crVar.q0 = new Rect();
                }
                Rect rect = crVar.p0;
                Rect rect2 = crVar.q0;
                rect.set(ipdVar.b(), ipdVar.d(), ipdVar.c(), ipdVar.a());
                ViewGroup viewGroup = crVar.N;
                Method method = y4d.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = crVar.N;
                WeakHashMap weakHashMap = b3d.a;
                ipd a = u2d.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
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
                if (i <= 0 || crVar.P != null) {
                    View view2 = crVar.P;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            crVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    crVar.P = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    crVar.N.addView(crVar.P, -1, layoutParams);
                }
                View view4 = crVar.P;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = crVar.P;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!crVar.U && r7) {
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
                crVar.H.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = crVar.P;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return b3d.i(view, d2 != d3 ? ipdVar.f(ipdVar.b(), d3, ipdVar.c(), ipdVar.a()) : ipdVar);
    }

    @Override // al9
    public final void M() {
    }

    @Override // qn2
    public final void P() {
    }

    @Override // qn2
    public final void U() {
    }

    @Override // bk6
    public final void c() {
    }

    @Override // fca
    public final void e() {
    }

    @Override // bk6
    public final void o() {
    }

    @Override // cga
    public final void w() {
    }

    @Override // md1
    public final void J0(nv7 nv7Var) {
    }

    @Override // rs
    public void S(int i) {
    }

    @Override // ue7
    public final void X(String str) {
    }

    @Override // rs
    public void b(int i) {
    }

    @Override // bk6
    public final void i(boolean z) {
    }

    @Override // qn2
    public final void m(float f, float f2) {
    }

    @Override // ue7
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // qn2
    public final void h(View view, float f, float f2) {
    }

    @Override // qn2
    public final void q(View view, float f, float f2) {
    }

    @Override // qn2
    public final void r0(View view, float f, float f2) {
    }

    @Override // ue7
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }

    public bw6(Looper looper) {
        rp9 rp9Var = new rp9(looper);
        Looper.getMainLooper();
        this.a = rp9Var;
    }

    public /* synthetic */ bw6(Object obj) {
        this.a = obj;
    }

    public bw6(yl4 yl4Var) {
        this.a = new File((File) yl4Var.c, "com.crashlytics.settings.json");
    }

    public bw6(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public bw6(EditText editText) {
        this.a = new la7(editText);
    }

    @Override // al9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
