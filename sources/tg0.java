// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg0 implements rz5, z95, ve, zf4, pg6, cge, yfe, fn9, v68, r4f, te8, un0, en9, k2b, j2b, e5b, bvb, tm9, CameraView.CameraViewDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                r26 J0 = an.J0(h8fVar, false);
                ju0 ju0Var = ((iu0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = ju0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ju0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ju0Var.requestLayout();
                    ju0Var.i();
                }
                break;
            case 18:
                x01 x01Var = (x01) obj;
                x01Var.s = h8fVar.a.f(2).d;
                x01Var.invalidate();
                break;
            default:
                r26 J02 = an.J0(h8fVar, false);
                h41 h41Var = ((i41) obj).a;
                if (h41Var != null) {
                    h41Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                break;
        }
        return h8f.b;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override // r4f
    public final void a(WebView webView, rz rzVar, Uri uri, boolean z, v76 v76Var) {
        cy0 cy0Var = (cy0) this.b;
        hy0 hy0Var = cy0Var.U;
        if (webView != cy0Var || hy0Var == null) {
            return;
        }
        if (webView != hy0Var.a || rzVar.b) {
            hy0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = hy0.i(uri == null ? null : uri.toString());
        if (hy0Var.x0 && (TextUtils.isEmpty(hy0Var.K0) || !TextUtils.equals(hy0Var.K0, i) || !TextUtils.equals(hy0Var.K0, hy0Var.getOriginHost()))) {
            hy0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        ey0 d = hy0Var.d();
        try {
            rzVar.a(0);
            String str = (String) rzVar.c;
            if (str == null || str.length() > 1048576) {
                hy0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject c = p4h.c(str);
            String string = c.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                hy0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                an.h3(new jn7((Object) hy0Var, (Object) webView, (Object) d, (Object) string, (Object) c.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            lk4.g(e, true);
        }
    }

    @Override // te8
    public final void b(ve8 ve8Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        pwa.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        q28.e().k(q28.q0, ve8Var);
    }

    @Override // k2b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        pn9 pn9Var = (pn9) recyclerView;
        rn0.a(pn9Var, canvas, rectF, pn9Var, (l2b) this.b);
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        z81 z81Var = (z81) this.b;
        ArrayList arrayList = z81Var.c;
        byte b = 1;
        if (((y81) arrayList.get(i)).a != 1) {
            if (((y81) arrayList.get(i)).a == 2) {
                q81 q81Var = ((y81) arrayList.get(i)).c;
                fa6 fa6Var = new fa6(z81Var, view.getContext());
                fa6Var.h(false);
                fa6Var.setParentWindow(dl.N(z81Var, fa6Var, view, f, f2));
                fa6Var.setCallback(new w81(z81Var, q81Var, b));
                return;
            }
            if (((y81) arrayList.get(i)).a == 4) {
                df dfVar = dl.L(z81Var.getParentActivity(), oo6.M0(2131747478, null), oo6.M0(2131747479, null), oo6.M0(2131751521, null), new lu0(z81Var, (byte) 15), null).a;
                dfVar.show();
                dfVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = z81Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        yp3 yp3Var = new yp3(bundle);
        yp3Var.H2 = new z21((Object) z81Var, (Object) yp3Var, (byte) 3);
        z81Var.presentFragment(yp3Var);
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        uxa uxaVar = ((yt0) this.b).J;
        if (uxaVar.L.r1 || !(view instanceof w0b)) {
            return false;
        }
        hh7 messageObject = ((w0b) view).getMessageObject();
        if (uxaVar.c(messageObject)) {
            uxaVar.g(messageObject);
            return true;
        }
        uxaVar.e(messageObject);
        return true;
    }

    @Override // tm9
    public final void f() {
        ((da5) this.b).g();
    }

    @Override // j2b
    public final float g(RecyclerView recyclerView) {
        return l2b.j(recyclerView);
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        uxa uxaVar = (uxa) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new bu0(uxaVar.a, oo6.M0(2131746257, null), new xi2(uxaVar, (byte) 7)).show();
        return Boolean.TRUE;
    }

    @Override // j2b
    public final RecyclerView i(View view) {
        return ((h91) this.b).a(view);
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        bqd bqdVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((pr0) obj3).i0((zae) obj);
                break;
            default:
                qv0 qv0Var = (qv0) obj3;
                zae zaeVar = (zae) obj;
                rv0 rv0Var = qv0Var.r;
                if (!(zaeVar.H instanceof TL_stars.StarsTransaction)) {
                    if (qv0Var.h) {
                        qv0Var.h = false;
                        qv0Var.a();
                        break;
                    }
                } else {
                    Context context = qv0Var.getContext();
                    long j = rv0Var.b;
                    i = ((e) rv0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) zaeVar.H;
                    bqdVar = ((e) rv0Var).resourceProvider;
                    xhb.t1(context, true, j, i, starsTransaction, bqdVar);
                    break;
                }
                break;
        }
    }

    @Override // bvb
    public final void k(Canvas canvas, RectF rectF, float f) {
        hb1 hb1Var = (hb1) ((xef) this.b).b;
        Paint paint = hb1Var.x;
        TextPaint textPaint = hb1Var.e;
        paint.setAlpha((int) (80.0f * f));
        float V1 = an.V1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / an.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(hb1Var.l0 + 1), rectF.centerX(), rectF.centerY() + an.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // un0
    public final void l(Canvas canvas, int i) {
        ((t41) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // e5b
    public final void m(int i) {
        pwa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // j2b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        dd9.a(recyclerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                mj0 mj0Var = (mj0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    mj0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 6:
                ((sja) obj).run();
                break;
            case 7:
                ((sja) obj).run();
                break;
            case 8:
                ((z45) obj).run();
                break;
            case 9:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    p55.V0(R, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 17:
                ((jn7) obj).run();
                break;
            default:
                n91 n91Var = (n91) obj;
                Object[] objArr = 0;
                m91 m91Var = new m91((byte) 0, n91Var.getContext(), 0 == true ? 1 : 0);
                m91Var.D();
                m91Var.e0 = false;
                m91Var.setCancelable(false);
                Context context = n91Var.getContext();
                byte b2 = 5;
                qfa qfaVar = new qfa(context, b2);
                ti9 ti9Var = new ti9(context);
                ti9Var.setAutoRepeat(true);
                ti9Var.f(R.raw.utyan_cache, q28.f2, q28.f2, null);
                qfaVar.addView(ti9Var, hyg.d(q28.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                ti9Var.d();
                ip ipVar = new ip(context, false, true, true);
                qfaVar.b = ipVar;
                c93 c93Var = c93.g;
                ipVar.b(0.35f, 120L, c93Var);
                ipVar.setGravity(1);
                int i2 = fqd.d5;
                hrd.U(ipVar, i2, null);
                ipVar.setTextSize(an.M(24.0f));
                ipVar.setTypeface(an.o());
                qfaVar.addView(ipVar, hyg.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                o91 o91Var = new o91(context);
                Paint paint = new Paint(1);
                o91Var.a = paint;
                Paint paint2 = new Paint(1);
                o91Var.b = paint2;
                o91Var.d = new go(350L, o91Var, c93Var);
                int i3 = fqd.H6;
                paint.setColor(fqd.v0(null, i3, false));
                paint2.setColor(fqd.q1(0.2f, fqd.v0(null, i3, false)));
                qfaVar.c = o91Var;
                qfaVar.addView(o91Var, hyg.d(q28.P3, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                jl4.w(textView, i2, null, 1, 16.0f);
                textView.setText(oo6.M0(2131751969, null));
                qfaVar.addView(textView, hyg.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                hrd.X(textView2, i2, null);
                rw2.q(14.0f, 1, 2131751968, textView2, null);
                qfaVar.addView(textView2, hyg.d(q28.P3, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                qfaVar.f(0.0f);
                m91Var.Q = qfaVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                ol7 ol7Var = new ol7(n91Var, qfaVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                an.i3(new ol7(n91Var, zArr, jArr, m91Var, (byte) 18), 150L);
                w91 w91Var = n91Var.d;
                o oVar = new o(fArr, zArr2, ol7Var, b2);
                l91 l91Var = new l91(zArr, qfaVar, jArr, m91Var, (byte) 0);
                aa1 aa1Var = w91Var.h0;
                if (aa1Var != null) {
                    aa1Var.d();
                }
                h91 h91Var = w91Var.Q;
                if (h91Var != null) {
                    h91Var.e();
                    w91Var.Q.f(false);
                }
                w91Var.getFileLoader().c();
                w91Var.getFileLoader().getClass();
                gk4.N.b(new d91(w91Var, oVar, l91Var, objArr == true ? 1 : 0));
                w91Var.h0 = null;
                h91 h91Var2 = w91Var.Q;
                if (h91Var2 != null) {
                    h91Var2.setCacheModel(null);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        id1 id1Var = (id1) this.b;
        HandlerThread handlerThread = id1Var.e;
        handlerThread.start();
        id1Var.f = new Handler(handlerThread.getLooper());
        an.i3(id1Var.i0, 0L);
        if (id1Var.n0()) {
            a8b a8bVar = id1Var.I;
            if (a8bVar != null) {
                a8bVar.d();
                id1Var.I = null;
            }
            a8b a8bVar2 = new a8b(new lt4(0.0f));
            id1Var.I = a8bVar2;
            a8bVar2.b(new cd1(id1Var, (byte) 1));
            id1Var.I.a(new yy0(id1Var, (byte) 3));
            id1Var.I.m = new b8b(500.0f);
            id1Var.I.m.a(0.8f);
            id1Var.I.m.b(250.0f);
            id1Var.I.h();
        }
    }

    @Override // z95
    public final void r(int i) {
        wi0 wi0Var = (wi0) this.b;
        da5 da5Var = wi0Var.a;
        s95 s95Var = wi0Var.h;
        if (Build.VERSION.SDK_INT < 31 || s95Var == null) {
            return;
        }
        if (wi0Var.m || da5.f().a) {
            if (wzf.a(i, 4) || wzf.a(i, 2)) {
                na5 e = da5Var.e();
                ViewGroup viewGroup = wi0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), wi0Var.n.getWidth(), wi0Var.o.getY() + wi0Var.o.getHeight());
                }
                s95Var.g(e);
            }
            s95Var.c = wi0Var.p;
            s95Var.d = wi0Var.n;
            s95Var.f(!(da5Var.j > 0));
            int i2 = da5Var.k;
            int i3 = da5Var.l;
            s95Var.t = i2;
            s95Var.u = i3;
            s95Var.h();
            s95Var.e();
            Runnable runnable = wi0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vg0 vg0Var = (vg0) this.b;
        if (!z || z2) {
            return;
        }
        vg0Var.b();
    }

    @Override // e5b
    public final void p() {
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
