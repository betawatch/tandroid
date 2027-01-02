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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf0 implements zo5, j15, te, s84, d56, vjf, rjf, q79, vu7, y7g, o28, pm0, p79, qia, pia, ila, q9b, e79, CameraView.CameraViewDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tf0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        ((Switch) this.b).invalidate();
    }

    @Override // qia
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        a89 a89Var = (a89) recyclerView;
        mm0.a(a89Var, canvas, rectF, a89Var, (ria) this.b);
    }

    @Override // e79
    public final void b() {
        ((n15) this.b).g();
    }

    @Override // o28
    public final void c(q28 q28Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        yda.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        jq7.e().k(jq7.q0, q28Var);
    }

    @Override // pia
    public final float e(RecyclerView recyclerView) {
        return ria.j(recyclerView);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        bfa bfaVar = ((ns0) this.b).J;
        if (bfaVar.L.r1 || !(view instanceof bha)) {
            return false;
        }
        n57 messageObject = ((bha) view).getMessageObject();
        if (bfaVar.c(messageObject)) {
            bfaVar.g(messageObject);
            return true;
        }
        bfaVar.e(messageObject);
        return true;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        e71 e71Var = (e71) this.b;
        ArrayList arrayList = e71Var.c;
        byte b = 1;
        if (((d71) arrayList.get(i)).a != 1) {
            if (((d71) arrayList.get(i)).a == 2) {
                w61 w61Var = ((d71) arrayList.get(i)).c;
                yy5 yy5Var = new yy5(e71Var, view.getContext());
                yy5Var.h(false);
                yy5Var.setParentWindow(sk.N(e71Var, yy5Var, view, f, f2));
                yy5Var.setCallback(new c71(e71Var, w61Var, b));
                return;
            }
            if (((d71) arrayList.get(i)).a == 4) {
                bf bfVar = sk.L(e71Var.getParentActivity(), md6.M0(2131747445, null), md6.M0(2131747446, null), md6.M0(2131751521, null), new zs0(e71Var, (byte) 15), null).a;
                bfVar.show();
                bfVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = e71Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        dk3 dk3Var = new dk3(bundle);
        dk3Var.H2 = new j11((Object) e71Var, (Object) dk3Var, (byte) 3);
        e71Var.presentFragment(dk3Var);
    }

    @Override // rjf
    public final Object h(Integer num, Object obj) {
        bfa bfaVar = (bfa) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new qs0(bfaVar.a, md6.M0(2131746224, null), new fe2(bfaVar, (byte) 7)).show();
        return Boolean.TRUE;
    }

    @Override // pia
    public final RecyclerView i(View view) {
        return ((m71) this.b).a(view);
    }

    @Override // y7g
    public final void j(WebView webView, xy xyVar, Uri uri, boolean z, tw5 tw5Var) {
        ow0 ow0Var = (ow0) this.b;
        sw0 sw0Var = ow0Var.U;
        if (webView != ow0Var || sw0Var == null) {
            return;
        }
        if (webView != sw0Var.a || xyVar.b) {
            sw0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = sw0.i(uri == null ? null : uri.toString());
        if (sw0Var.x0 && (TextUtils.isEmpty(sw0Var.K0) || !TextUtils.equals(sw0Var.K0, i) || !TextUtils.equals(sw0Var.K0, sw0Var.getOriginHost()))) {
            sw0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        qw0 d = sw0Var.d();
        try {
            xyVar.b(0);
            String str = (String) xyVar.c;
            if (str == null || str.length() > 1048576) {
                sw0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject c = y8i.c(str);
            String string = c.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                sw0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                pm.h3(new ib7((Object) sw0Var, (Object) webView, (Object) d, (Object) string, (Object) c.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            xc4.g(e, true);
        }
    }

    @Override // ila
    public final void k(int i) {
        yda.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        ave aveVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((gq0) obj3).g0((zef) obj);
                break;
            default:
                cu0 cu0Var = (cu0) obj3;
                zef zefVar = (zef) obj;
                du0 du0Var = cu0Var.r;
                if (!(zefVar.H instanceof nyc)) {
                    if (cu0Var.h) {
                        cu0Var.h = false;
                        cu0Var.a();
                        break;
                    }
                } else {
                    Context context = cu0Var.getContext();
                    long j = du0Var.b;
                    i = ((e) du0Var).currentAccount;
                    nyc nycVar = (nyc) zefVar.H;
                    aveVar = ((e) du0Var).resourceProvider;
                    oxa.t1(context, true, j, i, nycVar, aveVar);
                    break;
                }
                break;
        }
    }

    @Override // q9b
    public final void m(Canvas canvas, RectF rectF, float f) {
        k91 k91Var = (k91) ((pk6) this.b).b;
        Paint paint = k91Var.x;
        TextPaint textPaint = k91Var.e;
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
            canvas.drawText(Integer.toString(k91Var.l0 + 1), rectF.centerX(), rectF.centerY() + pm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // pm0
    public final void n(Canvas canvas, int i) {
        ((c31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // pia
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        s98.a(recyclerView);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        hb1 hb1Var = (hb1) this.b;
        HandlerThread handlerThread = hb1Var.e;
        handlerThread.start();
        hb1Var.f = new Handler(handlerThread.getLooper());
        pm.i3(hb1Var.i0, 0L);
        if (hb1Var.l0()) {
            eoa eoaVar = hb1Var.I;
            if (eoaVar != null) {
                eoaVar.d();
                hb1Var.I = null;
            }
            eoa eoaVar2 = new eoa(new jl4(0.0f));
            hb1Var.I = eoaVar2;
            eoaVar2.b(new bb1(hb1Var, (byte) 1));
            hb1Var.I.a(new jx0(hb1Var, (byte) 3));
            hb1Var.I.m = new foa(500.0f);
            hb1Var.I.m.a(0.8f);
            hb1Var.I.m.b(250.0f);
            hb1Var.I.h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                mi0 mi0Var = (mi0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    mi0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 6:
                ((z1a) obj).run();
                break;
            case 7:
                ((z1a) obj).run();
                break;
            case 8:
                ((qw4) obj).run();
                break;
            case 9:
                lqd lqdVar = (lqd) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    fx4.V0(R, lqdVar.gift_code_slug, null);
                    break;
                }
                break;
            case 17:
                ((ib7) obj).run();
                break;
            default:
                s71 s71Var = (s71) obj;
                Object[] objArr = 0;
                r71 r71Var = new r71((byte) 0, s71Var.getContext(), 0 == true ? 1 : 0);
                r71Var.D();
                r71Var.e0 = false;
                r71Var.setCancelable(false);
                Context context = s71Var.getContext();
                ey9 ey9Var = new ey9(context, (byte) 5);
                p39 p39Var = new p39(context);
                p39Var.setAutoRepeat(true);
                p39Var.f(R.raw.utyan_cache, jq7.f2, jq7.f2, null);
                ey9Var.addView(p39Var, f2i.d(jq7.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                p39Var.d();
                xo xoVar = new xo(context, false, true, true);
                ey9Var.b = xoVar;
                q33 q33Var = q33.g;
                xoVar.b(0.35f, 120L, q33Var);
                xoVar.setGravity(1);
                int i2 = eve.d5;
                fwe.U(xoVar, i2, null);
                xoVar.setTextSize(pm.M(24.0f));
                xoVar.setTypeface(pm.o());
                ey9Var.addView(xoVar, f2i.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                t71 t71Var = new t71(context);
                Paint paint = new Paint(1);
                t71Var.a = paint;
                Paint paint2 = new Paint(1);
                t71Var.b = paint2;
                t71Var.d = new un(350L, t71Var, q33Var);
                int i3 = eve.H6;
                paint.setColor(eve.v0(null, i3, false));
                paint2.setColor(eve.q1(0.2f, eve.v0(null, i3, false)));
                ey9Var.c = t71Var;
                ey9Var.addView(t71Var, f2i.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                vd4.x(textView, i2, null, 1, 16.0f);
                textView.setText(md6.M0(2131751969, null));
                ey9Var.addView(textView, f2i.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                fwe.X(textView2, i2, null);
                s98.l(14.0f, 1, 2131751968, textView2, null);
                ey9Var.addView(textView2, f2i.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                ey9Var.f(0.0f);
                r71Var.Q = ey9Var;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                v97 v97Var = new v97(s71Var, ey9Var, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                pm.i3(new v97(s71Var, zArr, jArr, r71Var, (byte) 18), 150L);
                b81 b81Var = s71Var.d;
                p pVar = new p((Object) fArr, (Object) zArr2, (Object) v97Var, (byte) 5);
                q71 q71Var = new q71(zArr, ey9Var, jArr, r71Var, (byte) 0);
                f81 f81Var = b81Var.h0;
                if (f81Var != null) {
                    f81Var.d();
                }
                m71 m71Var = b81Var.Q;
                if (m71Var != null) {
                    m71Var.e();
                    b81Var.Q.f(false);
                }
                b81Var.getFileLoader().c();
                b81Var.getFileLoader().getClass();
                sc4.N.b(new i71(b81Var, pVar, q71Var, objArr == true ? 1 : 0));
                b81Var.h0 = null;
                m71 m71Var2 = b81Var.Q;
                if (m71Var2 != null) {
                    m71Var2.setCacheModel(null);
                    break;
                }
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                wr5 J0 = pm.J0(mbgVar, false);
                xs0 xs0Var = ((ws0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = xs0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xs0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    xs0Var.requestLayout();
                    xs0Var.h();
                }
                break;
            case 18:
                hz0 hz0Var = (hz0) obj;
                hz0Var.s = mbgVar.a.f(2).d;
                hz0Var.invalidate();
                break;
            default:
                wr5 J02 = pm.J0(mbgVar, false);
                q21 q21Var = ((r21) obj).a;
                if (q21Var != null) {
                    q21Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                break;
        }
        return mbg.b;
    }

    @Override // j15
    public final void s(int i) {
        wh0 wh0Var = (wh0) this.b;
        n15 n15Var = wh0Var.a;
        c15 c15Var = wh0Var.h;
        if (Build.VERSION.SDK_INT < 31 || c15Var == null) {
            return;
        }
        if (wh0Var.m || n15.f().a) {
            if (h3h.a(i, 4) || h3h.a(i, 2)) {
                x15 e = n15Var.e();
                ViewGroup viewGroup = wh0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), wh0Var.n.getWidth(), wh0Var.o.getY() + wh0Var.o.getHeight());
                }
                c15Var.g(e);
            }
            c15Var.c = wh0Var.p;
            c15Var.d = wh0Var.n;
            c15Var.f(!(n15Var.j > 0));
            int i2 = n15Var.k;
            int i3 = n15Var.l;
            c15Var.t = i2;
            c15Var.u = i3;
            c15Var.h();
            c15Var.e();
            Runnable runnable = wh0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vf0 vf0Var = (vf0) this.b;
        if (!z || z2) {
            return;
        }
        vf0Var.b();
    }

    @Override // ila
    public final void u() {
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
