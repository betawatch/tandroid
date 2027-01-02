// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pcb implements yv2, oia, ky9, i25, gb2, ni2, WebMessageListenerBoundaryInterface, ma9, h9a, u9, OnSuccessListener, nig, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ pcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
        tcb tcbVar = (tcb) this.b;
        rcb rcbVar = tcbVar.c;
        if (rcbVar != null) {
            e parentFragment = rcbVar.getParentFragment();
            if (parentFragment instanceof ku1) {
                ((ku1) parentFragment).Jb(dsbVar);
                tcbVar.c.setFieldText("");
            }
        }
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // ni2
    public final boolean D1(float f, float f2) {
        int M = pm.M(9.0f);
        RectF rectF = ((fhf) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // i25
    public final void E(int i, int i2, float f, float f2, Matrix matrix) {
        ((gi7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        w8d f;
        if (((tcb) this.b).I || !yhf.h(yhf.w0).p() || (f = yhf.h(yhf.w0).f()) == null) {
            return null;
        }
        Long i = hif.i(f);
        return Boolean.valueOf(dsbVar != null && (i == null || i.longValue() != dsbVar.id));
    }

    @Override // ky9
    public final int G0() {
        return 0;
    }

    @Override // oia
    public final float G1() {
        return b50.d(9.66f, wh0.h(((epe) this.b).f0), 0);
    }

    @Override // u9
    public final void H(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = fug.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            fug.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // ni2
    public final boolean I1(View view, float f, float f2) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void J0(g8a g8aVar, boolean z) {
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // oia
    public final int L1() {
        return ((epe) this.b).g0;
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        if (((tcb) this.b).H) {
            return false;
        }
        return yhf.h(yhf.w0).p();
    }

    @Override // oia
    public final void N(boolean z) {
        epe epeVar = (epe) this.b;
        wn0 wn0Var = epeVar.c0;
        if (wn0Var != null) {
            wn0Var.a(z, true);
        }
        h45 h45Var = epeVar.s;
        if (h45Var != null) {
            h45Var.invalidate();
        }
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    @Override // ni2
    public final boolean N2() {
        return false;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        p0f p0fVar = (p0f) this.b;
        if (p0fVar.O.getDelegate() != null) {
            return p0fVar.O.getDelegate().O1(p0fVar.O, t1dVar, z);
        }
        return false;
    }

    @Override // ni2
    public final void P0() {
        ((fhf) this.b).h.c(true);
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // yv2
    public final boolean Q(int i) {
        rcb rcbVar = ((tcb) this.b).c;
        if (rcbVar == null) {
            return false;
        }
        e parentFragment = rcbVar.getParentFragment();
        if (!(parentFragment instanceof ku1)) {
            return false;
        }
        ku1 ku1Var = (ku1) parentFragment;
        if (!ku1Var.U4()) {
            return false;
        }
        if (yhf.h(yhf.w0).p()) {
            return true;
        }
        return ku1Var.l() != null && hif.D(ku1Var.l());
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void R0(g8a g8aVar, int i) {
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void S(g8a g8aVar, int i) {
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void X1(g8a g8aVar, String str) {
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // yv2
    public final long a() {
        return 0L;
    }

    @Override // ni2
    public final void a1() {
        ((fhf) this.b).h.c(false);
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 9:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                qgg qggVar = (qgg) ((ygg) obj).k();
                kre kreVar = (kre) this.b;
                Parcel c = qggVar.c();
                ufg.b(c, kreVar);
                try {
                    qggVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 10:
                ghg ghgVar = (ghg) this.b;
                fhg fhgVar = new fhg((TaskCompletionSource) obj2);
                big bigVar = (big) ((hhg) obj).k();
                String str = ghgVar.l;
                Parcel e = bigVar.e();
                int i = mhg.a;
                e.writeStrongBinder(fhgVar);
                e.writeString(str);
                bigVar.f(e, 2);
                return;
            case 11:
                bv5 bv5Var = (bv5) this.b;
                jjg jjgVar = (jjg) obj;
                jjgVar.getClass();
                ajg ajgVar = new ajg((TaskCompletionSource) obj2, b);
                try {
                    upi upiVar = (upi) jjgVar.k();
                    Bundle B = jjgVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = iug.a;
                    obtain.writeInt(1);
                    bv5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(ajgVar);
                    try {
                        upiVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    tdi.a(Status.h, Boolean.FALSE, ajgVar.c);
                    return;
                }
            default:
                jui juiVar = (jui) obj;
                jkg jkgVar = (jkg) juiVar.k();
                bsg bsgVar = ((isg) this.b).l;
                Parcel R = jkgVar.R();
                rtg.d(R, bsgVar);
                jkgVar.W(R, 18);
                jkg jkgVar2 = (jkg) juiVar.k();
                jkgVar2.W(jkgVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override // yv2
    public final boolean b() {
        return false;
    }

    @Override // ni2
    public final void b0(float f, float f2) {
        Runnable runnable = ((fhf) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    @Override // gb2
    public final boolean c() {
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // nig
    public final void d(Bitmap bitmap) {
        dg6 dg6Var = iti.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int f2 = (int) tm6.f(f, 9.0f, 16.0f, 0.5f);
            float f3 = (f2 - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f3, f, height + f3);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, f2, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((iti) this.b).e(0, bitmap2);
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    public final void e(m74 m74Var, j74 j74Var) {
        s9f s9fVar = (s9f) this.b;
        s9fVar.c();
        s9fVar.f.e(-1, new qo9(this, m74Var, j74Var));
        if (s9fVar.a()) {
            c50 c50Var = new c50();
            if (Looper.myLooper() != s9fVar.k) {
                fce.b("Transformer is accessed on the wrong thread.");
                return;
            }
            za3 za3Var = s9fVar.o;
            int i = (za3Var == null ? 0 : za3Var.b(c50Var)) == 2 ? c50Var.a : -1;
            if (s9fVar.s == null) {
                s9fVar.d();
            }
            mv3 mv3Var = s9fVar.s;
            mv3Var.getClass();
            mv3Var.f(i, j74Var, m74Var);
        }
        s9fVar.o = null;
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // yv2
    public final boolean f() {
        rcb rcbVar = ((tcb) this.b).c;
        if (rcbVar == null) {
            return false;
        }
        e parentFragment = rcbVar.getParentFragment();
        if (parentFragment instanceof ku1) {
            return ((ku1) parentFragment).f8();
        }
        return false;
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // ni2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // h9a
    public final void h2(g8a g8aVar, String str) {
        uu6 uu6Var;
        dg6 dg6Var = grg.i;
        grg grgVar = (grg) this.b;
        byte b = 1;
        dg6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(grgVar.e));
        if (grgVar.a.H && grgVar.e == 2) {
            if (grgVar.h == null) {
                dg6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                pa9 a = grgVar.a();
                if (a == null) {
                    dg6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    dg6Var.b("resume SessionState to current session", new Object[0]);
                    m9a m9aVar = grgVar.h;
                    if (m9aVar != null && (uu6Var = m9aVar.a) != null) {
                        pa9.k.b("resume SessionState", new Object[0]);
                        c7i.e("Must be called from the main thread.");
                        if (a.w()) {
                            pa9.x(new bng(a, uu6Var, b));
                        } else {
                            pa9.t();
                        }
                    }
                }
            }
        }
        grgVar.c();
    }

    @Override // h9a
    public final void i(g8a g8aVar, int i) {
        dg6 dg6Var = grg.i;
        dg6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        grg grgVar = (grg) this.b;
        byte b = grgVar.e;
        if (b != 0) {
            if (grgVar.h != null) {
                dg6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), grgVar.h);
                Iterator it = new HashSet(grgVar.b).iterator();
                while (it.hasNext()) {
                    a0i a0iVar = (a0i) it.next();
                    byte b2 = grgVar.e;
                    switch (a0iVar.a) {
                        case 0:
                            g5i.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            g5i g5iVar = (g5i) a0iVar.b;
                            g5iVar.c();
                            ygi b3 = g5iVar.c.b(g5iVar.g);
                            mgi m = ngi.m(b3.d());
                            m.c();
                            ngi.v((ngi) m.b, b2);
                            b3.e((ngi) m.a());
                            g5iVar.a.a((ahi) b3.a(), jq7.H3);
                            g5iVar.i = false;
                            g5iVar.g = null;
                            break;
                    }
                }
            } else {
                dg6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            dg6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (grgVar.e == 2) {
            return;
        }
        grgVar.c();
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        oxe oxeVar = (oxe) this.b;
        oxeVar.q1 = f;
        oxeVar.y1();
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
        xtb xtbVar;
        tcb tcbVar = (tcb) this.b;
        ave aveVar = tcbVar.b;
        if (dsbVar == null) {
            xtbVar = new aub();
        } else {
            ytb ytbVar = new ytb();
            ytbVar.document_id = dsbVar.id;
            xtbVar = ytbVar;
        }
        w8d f = yhf.h(yhf.w0).f();
        Object aubVar = f == null ? new aub() : f.emoji_status;
        rd7.w1(tcbVar.a).A5(xtbVar, null);
        l3b l3bVar = new l3b(this, aubVar, (byte) 25);
        rcb rcbVar = tcbVar.c;
        e parentFragment = rcbVar == null ? null : rcbVar.getParentFragment();
        if (parentFragment != null) {
            if (dsbVar != null) {
                d41.b0(parentFragment).r(dsbVar, md6.M0(2131745068, null), md6.M0(2131743236, null), l3bVar).j();
                return;
            }
            o31 o31Var = new o31(tcbVar.getContext(), aveVar);
            o31Var.b.setText(md6.M0(2131745818, null));
            o31Var.a.setImageResource(R.drawable.msg_settings_premium);
            u31 u31Var = new u31(aveVar, tcbVar.getContext(), true);
            u31Var.b = l3bVar;
            o31Var.setButton(u31Var);
            w31.g(parentFragment, o31Var, 1500).j();
        }
    }

    @Override // i25
    public final long o() {
        return ((gi7) this.b).i0;
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void o1(g8a g8aVar, int i) {
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        ie1.h((ie1) ((gjg) this.b).c, "launchApplication", task);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        byte b;
        xy xyVar;
        xy xyVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) pz0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        pqf[] pqfVarArr = new pqf[ports.length];
        int i = 0;
        while (true) {
            b = 2;
            if (i >= ports.length) {
                break;
            }
            InvocationHandler invocationHandler3 = ports[i];
            pqf pqfVar = new pqf((byte) 2);
            pqfVar.b = (WebMessagePortBoundaryInterface) pz0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            pqfVarArr[i] = pqfVar;
            i++;
        }
        if (c8g.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) pz0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                xyVar = new xy(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    xyVar2 = null;
                    if (xyVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) pz0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((y7g) this.b).j(webView, xyVar2, uri, z, (tw5) jsReplyProxyBoundaryInterface.getOrCreatePeer(new ul(jsReplyProxyBoundaryInterface, b)));
                        return;
                    }
                    return;
                }
                xyVar = new xy(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            xyVar = new xy(webMessageBoundaryInterface.getData());
        }
        xyVar2 = xyVar;
        if (xyVar2 == null) {
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        kii kiiVar;
        mei b;
        ee1 ee1Var = (ee1) this.b;
        Bundle bundle = (Bundle) obj;
        if (kjh.j) {
            Context context = ee1Var.a;
            mb4 mb4Var = ee1Var.f;
            kjh kjhVar = new kjh(context, mb4Var, ee1Var.c, ee1Var.j, ee1Var.g);
            int i = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (!z) {
                    return;
                }
                i = 0;
                z = true;
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String r = vd4.r(packageName, ".client_cast_analytics_data");
            kjhVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            pcf.b(context);
            kjhVar.g = pcf.a().c(s61.e).a("CAST_SENDER_SDK", new g34("proto"), asi.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                kjhVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(r, 0);
            if (i != 0) {
                bre b2 = cre.b();
                b2.a = new lxf(mb4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new a94[]{esg.c};
                b2.b = false;
                b2.d = (char) 8426;
                Task e = mb4Var.e(0, b2.a());
                gti gtiVar = new gti();
                gtiVar.b = kjhVar;
                gtiVar.c = packageName;
                gtiVar.a = i;
                gtiVar.d = sharedPreferences;
                e.addOnSuccessListener(gtiVar);
            }
            if (z) {
                c7i.h(sharedPreferences);
                dg6 dg6Var = kii.i;
                synchronized (kii.class) {
                    kiiVar = kii.k;
                    if (kiiVar == null) {
                        kiiVar = new kii(sharedPreferences, kjhVar, packageName);
                        kii.k = kiiVar;
                    }
                }
                String str = kiiVar.c;
                SharedPreferences sharedPreferences2 = kiiVar.b;
                HashSet hashSet = kiiVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = kiiVar.g;
                hashSet2.clear();
                kiiVar.h = 0L;
                String str2 = kii.j;
                if (str2.equals(string) && str.equals(string2)) {
                    kiiVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                mei b3 = kii.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = kii.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    kiiVar.c(hashSet3);
                    kiiVar.e.post(kiiVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    kiiVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                kii.a(mei.h);
            }
        }
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void r0(g8a g8aVar) {
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
        rcb rcbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(n57.V(dsbVar));
        valueOf.setSpan(new pn(dsbVar, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!pm.g(valueOf) || (rcbVar = ((tcb) this.b).c) == null) {
            return;
        }
        d41.b0(rcbVar.getParentFragment()).i(md6.M0(2131751107, null)).j();
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void x(g8a g8aVar) {
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    @Override // ni2
    public final boolean y0() {
        return true;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // ky9
    public final void M() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ni2
    public final void w(float f, float f2) {
    }

    @Override // ni2
    public final void B(View view, float f, float f2) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    @Override // ni2
    public final void m(View view, float f, float f2) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f, float f2) {
    }

    @Override // ni2
    public final void u2(View view, float f, float f2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f, float f2) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f, float f2) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f, float f2, boolean z) {
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
