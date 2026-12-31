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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf0 implements xq5, f35, te, ka4, i76, wjf, sjf, hb9, lx7, e8g, e58, sm0, gb9, nna, mna, eqa, zeb, va9, CameraView.CameraViewDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uf0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        wf0 wf0Var = (wf0) this.b;
        if (!z || z2) {
            return;
        }
        wf0Var.b();
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                ut5 J0 = pm.J0(qbgVar, false);
                at0 at0Var = ((zs0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = at0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) at0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    at0Var.requestLayout();
                    at0Var.i();
                }
                break;
            case 18:
                mz0 mz0Var = (mz0) obj;
                mz0Var.s = qbgVar.a.f(2).d;
                mz0Var.invalidate();
                break;
            default:
                ut5 J02 = pm.J0(qbgVar, false);
                v21 v21Var = ((w21) obj).a;
                if (v21Var != null) {
                    v21Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                break;
        }
        return qbg.b;
    }

    @Override // nna
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        rb9 rb9Var = (rb9) recyclerView;
        pm0.a(rb9Var, canvas, rectF, rb9Var, (ona) this.b);
    }

    @Override // va9
    public final void b() {
        ((j35) this.b).g();
    }

    @Override // e58
    public final void c(g58 g58Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        oia.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        ws7.e().k(ws7.q0, g58Var);
    }

    @Override // zeb
    public final void d(Canvas canvas, RectF rectF, float f) {
        q91 q91Var = (q91) ((jt2) this.b).b;
        Paint paint = q91Var.x;
        TextPaint textPaint = q91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float V1 = pm.V1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / pm.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(q91Var.l0 + 1), rectF.centerX(), rectF.centerY() + pm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        k71 k71Var = (k71) this.b;
        ArrayList arrayList = k71Var.c;
        byte b = 1;
        if (((j71) arrayList.get(i)).a != 1) {
            if (((j71) arrayList.get(i)).a == 2) {
                c71 c71Var = ((j71) arrayList.get(i)).c;
                a16 a16Var = new a16(k71Var, view.getContext());
                a16Var.h(false);
                a16Var.setParentWindow(sk.N(k71Var, a16Var, view, f, f2));
                a16Var.setCallback(new i71(k71Var, c71Var, b));
                return;
            }
            if (((j71) arrayList.get(i)).a == 4) {
                bf bfVar = sk.L(k71Var.getParentActivity(), rf6.M0(2131747445, null), rf6.M0(2131747446, null), rf6.M0(2131751521, null), new ct0(k71Var, (byte) 15), null).a;
                bfVar.show();
                bfVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = k71Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        jl3 jl3Var = new jl3(bundle);
        jl3Var.H2 = new o11((Object) k71Var, (Object) jl3Var, (byte) 3);
        k71Var.presentFragment(jl3Var);
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        rja rjaVar = ((qs0) this.b).J;
        if (rjaVar.L.r1 || !(view instanceof wla)) {
            return false;
        }
        z77 messageObject = ((wla) view).getMessageObject();
        if (rjaVar.c(messageObject)) {
            rjaVar.g(messageObject);
            return true;
        }
        rjaVar.e(messageObject);
        return true;
    }

    @Override // mna
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override // sjf
    public final Object h(Integer num, Object obj) {
        rja rjaVar = (rja) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new ts0(rjaVar.a, rf6.M0(2131746224, null), new af2(rjaVar, (byte) 7)).show();
        return Boolean.TRUE;
    }

    @Override // mna
    public final RecyclerView i(View view) {
        return ((s71) this.b).a(view);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        wue wueVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((jq0) obj3).f0((aff) obj);
                break;
            default:
                fu0 fu0Var = (fu0) obj3;
                aff affVar = (aff) obj;
                gu0 gu0Var = fu0Var.r;
                if (!(affVar.H instanceof kyc)) {
                    if (fu0Var.h) {
                        fu0Var.h = false;
                        fu0Var.a();
                        break;
                    }
                } else {
                    Context context = fu0Var.getContext();
                    long j = gu0Var.b;
                    i = ((e) gu0Var).currentAccount;
                    kyc kycVar = (kyc) affVar.H;
                    wueVar = ((e) gu0Var).resourceProvider;
                    n2b.t1(context, true, j, i, kycVar, wueVar);
                    break;
                }
                break;
        }
    }

    @Override // e8g
    public final void k(WebView webView, yy yyVar, Uri uri, boolean z, vy5 vy5Var) {
        sw0 sw0Var = (sw0) this.b;
        ww0 ww0Var = sw0Var.U;
        if (webView != sw0Var || ww0Var == null) {
            return;
        }
        if (webView != ww0Var.a || yyVar.b) {
            ww0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = ww0.i(uri == null ? null : uri.toString());
        if (ww0Var.x0 && (TextUtils.isEmpty(ww0Var.K0) || !TextUtils.equals(ww0Var.K0, i) || !TextUtils.equals(ww0Var.K0, ww0Var.getOriginHost()))) {
            ww0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        uw0 d = ww0Var.d();
        try {
            yyVar.b(0);
            String str = (String) yyVar.c;
            if (str == null || str.length() > 1048576) {
                ww0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject c = l8i.c(str);
            String string = c.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                ww0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                pm.h3(new vd7((Object) ww0Var, (Object) webView, (Object) d, (Object) string, (Object) c.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            qe4.g(e, true);
        }
    }

    @Override // eqa
    public final void m(int i) {
        oia.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // sm0
    public final void n(Canvas canvas, int i) {
        ((h31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        nb1 nb1Var = (nb1) this.b;
        HandlerThread handlerThread = nb1Var.e;
        handlerThread.start();
        nb1Var.f = new Handler(handlerThread.getLooper());
        pm.i3(nb1Var.i0, 0L);
        if (nb1Var.m0()) {
            ata ataVar = nb1Var.I;
            if (ataVar != null) {
                ataVar.d();
                nb1Var.I = null;
            }
            ata ataVar2 = new ata(new dn4(0.0f));
            nb1Var.I = ataVar2;
            ataVar2.b(new hb1(nb1Var, (byte) 1));
            nb1Var.I.a(new nx0(nb1Var, (byte) 3));
            nb1Var.I.m = new bta(500.0f);
            nb1Var.I.m.a(0.8f);
            nb1Var.I.m.b(250.0f);
            nb1Var.I.h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ni0 ni0Var = (ni0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ni0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 6:
                ((k6a) obj).run();
                break;
            case 7:
                ((k6a) obj).run();
                break;
            case 8:
                ((ky4) obj).run();
                break;
            case 9:
                gqd gqdVar = (gqd) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    az4.V0(R, gqdVar.gift_code_slug, null);
                    break;
                }
                break;
            case 17:
                ((vd7) obj).run();
                break;
            default:
                y71 y71Var = (y71) obj;
                Object[] objArr = 0;
                x71 x71Var = new x71((byte) 0, y71Var.getContext(), 0 == true ? 1 : 0);
                x71Var.D();
                x71Var.e0 = false;
                x71Var.setCancelable(false);
                Context context = y71Var.getContext();
                o2a o2aVar = new o2a(context, (byte) 5);
                d79 d79Var = new d79(context);
                d79Var.setAutoRepeat(true);
                d79Var.f(R.raw.utyan_cache, ws7.f2, ws7.f2, null);
                o2aVar.addView(d79Var, g2i.d(ws7.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                d79Var.d();
                xo xoVar = new xo(context, false, true, true);
                o2aVar.b = xoVar;
                t43 t43Var = t43.g;
                xoVar.b(0.35f, 120L, t43Var);
                xoVar.setGravity(1);
                int i2 = ave.d5;
                bwe.U(xoVar, i2, null);
                xoVar.setTextSize(pm.M(24.0f));
                xoVar.setTypeface(pm.o());
                o2aVar.addView(xoVar, g2i.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                z71 z71Var = new z71(context);
                Paint paint = new Paint(1);
                z71Var.a = paint;
                Paint paint2 = new Paint(1);
                z71Var.b = paint2;
                z71Var.d = new un(350L, z71Var, t43Var);
                int i3 = ave.H6;
                paint.setColor(ave.v0(null, i3, false));
                paint2.setColor(ave.q1(0.2f, ave.v0(null, i3, false)));
                o2aVar.c = z71Var;
                o2aVar.addView(z71Var, g2i.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                of4.x(textView, i2, null, 1, 16.0f);
                textView.setText(rf6.M0(2131751969, null));
                o2aVar.addView(textView, g2i.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                bwe.X(textView2, i2, null);
                os2.q(14.0f, 1, 2131751968, textView2, null);
                o2aVar.addView(textView2, g2i.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                o2aVar.f(0.0f);
                x71Var.Q = o2aVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                ic7 ic7Var = new ic7(y71Var, o2aVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                pm.i3(new ic7(y71Var, zArr, jArr, x71Var, (byte) 18), 150L);
                h81 h81Var = y71Var.d;
                p pVar = new p((Object) fArr, (Object) zArr2, (Object) ic7Var, (byte) 5);
                w71 w71Var = new w71(zArr, o2aVar, jArr, x71Var, (byte) 0);
                l81 l81Var = h81Var.h0;
                if (l81Var != null) {
                    l81Var.d();
                }
                s71 s71Var = h81Var.Q;
                if (s71Var != null) {
                    s71Var.e();
                    h81Var.Q.f(false);
                }
                h81Var.getFileLoader().c();
                h81Var.getFileLoader().getClass();
                le4.N.b(new o71(h81Var, pVar, w71Var, objArr == true ? 1 : 0));
                h81Var.h0 = null;
                s71 s71Var2 = h81Var.Q;
                if (s71Var2 != null) {
                    s71Var2.setCacheModel(null);
                    break;
                }
                break;
        }
    }

    @Override // f35
    public final void r(int i) {
        xh0 xh0Var = (xh0) this.b;
        j35 j35Var = xh0Var.a;
        y25 y25Var = xh0Var.h;
        if (Build.VERSION.SDK_INT < 31 || y25Var == null) {
            return;
        }
        if (xh0Var.m || j35.f().a) {
            if (o3h.a(i, 4) || o3h.a(i, 2)) {
                t35 e = j35Var.e();
                ViewGroup viewGroup = xh0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), xh0Var.n.getWidth(), xh0Var.o.getY() + xh0Var.o.getHeight());
                }
                y25Var.g(e);
            }
            y25Var.c = xh0Var.p;
            y25Var.d = xh0Var.n;
            y25Var.f(!(j35Var.j > 0));
            int i2 = j35Var.k;
            int i3 = j35Var.l;
            y25Var.t = i2;
            y25Var.u = i3;
            y25Var.h();
            y25Var.e();
            Runnable runnable = xh0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // mna
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // eqa
    public final void p() {
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
