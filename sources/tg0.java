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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg0 implements tz5, aa5, ve, ag4, rg6, ohe, khe, eo9, s78, g6f, tf8, un0, do9, j3b, i3b, d6b, zvb, sn9, CameraView.CameraViewDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                t26 J0 = an.J0(w9fVar, false);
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
                x01Var.s = w9fVar.a.f(2).d;
                x01Var.invalidate();
                break;
            default:
                t26 J02 = an.J0(w9fVar, false);
                i41 i41Var = ((j41) obj).a;
                if (i41Var != null) {
                    i41Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                break;
        }
        return w9f.b;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override // j3b
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        oo9 oo9Var = (oo9) recyclerView;
        rn0.a(oo9Var, canvas, rectF, oo9Var, (k3b) this.b);
    }

    @Override // tf8
    public final void b(vf8 vf8Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        pxa.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        e38.e().k(e38.q0, vf8Var);
    }

    @Override // g6f
    public final void c(WebView webView, rz rzVar, Uri uri, boolean z, x76 x76Var) {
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
            JSONObject c = d6h.c(str);
            String string = c.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                hy0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                an.h3(new yn7((Object) hy0Var, (Object) webView, (Object) d, (Object) string, (Object) c.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            mk4.g(e, true);
        }
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        a91 a91Var = (a91) this.b;
        ArrayList arrayList = a91Var.c;
        byte b = 1;
        if (((z81) arrayList.get(i)).a != 1) {
            if (((z81) arrayList.get(i)).a == 2) {
                r81 r81Var = ((z81) arrayList.get(i)).c;
                ha6 ha6Var = new ha6(a91Var, view.getContext());
                ha6Var.h(false);
                ha6Var.setParentWindow(dl.N(a91Var, ha6Var, view, f, f2));
                ha6Var.setCallback(new x81(a91Var, r81Var, b));
                return;
            }
            if (((z81) arrayList.get(i)).a == 4) {
                df dfVar = dl.L(a91Var.getParentActivity(), qo6.M0(2131747478, null), qo6.M0(2131747479, null), qo6.M0(2131751521, null), new lu0(a91Var, (byte) 15), null).a;
                dfVar.show();
                dfVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = a91Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        zp3 zp3Var = new zp3(bundle);
        zp3Var.H2 = new a31((Object) a91Var, (Object) zp3Var, (byte) 3);
        a91Var.presentFragment(zp3Var);
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        tya tyaVar = ((yt0) this.b).J;
        if (tyaVar.L.r1 || !(view instanceof v1b)) {
            return false;
        }
        vh7 messageObject = ((v1b) view).getMessageObject();
        if (tyaVar.c(messageObject)) {
            tyaVar.g(messageObject);
            return true;
        }
        tyaVar.e(messageObject);
        return true;
    }

    @Override // sn9
    public final void f() {
        ((ea5) this.b).g();
    }

    @Override // i3b
    public final float g(RecyclerView recyclerView) {
        return k3b.j(recyclerView);
    }

    @Override // khe
    public final Object h(Integer num, Object obj) {
        tya tyaVar = (tya) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new bu0(tyaVar.a, qo6.M0(2131746257, null), new yi2(tyaVar, (byte) 7)).show();
        return Boolean.TRUE;
    }

    @Override // i3b
    public final RecyclerView i(View view) {
        return ((i91) this.b).a(view);
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        krd krdVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((pr0) obj3).i0((lce) obj);
                break;
            default:
                qv0 qv0Var = (qv0) obj3;
                lce lceVar = (lce) obj;
                rv0 rv0Var = qv0Var.r;
                if (!(lceVar.H instanceof TL_stars.StarsTransaction)) {
                    if (qv0Var.h) {
                        qv0Var.h = false;
                        qv0Var.a();
                        break;
                    }
                } else {
                    Context context = qv0Var.getContext();
                    long j = rv0Var.b;
                    i = ((e) rv0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) lceVar.H;
                    krdVar = ((e) rv0Var).resourceProvider;
                    wib.t1(context, true, j, i, starsTransaction, krdVar);
                    break;
                }
                break;
        }
    }

    @Override // zvb
    public final void k(Canvas canvas, RectF rectF, float f) {
        ib1 ib1Var = (ib1) ((mgf) this.b).b;
        Paint paint = ib1Var.x;
        TextPaint textPaint = ib1Var.e;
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
            canvas.drawText(Integer.toString(ib1Var.l0 + 1), rectF.centerX(), rectF.centerY() + an.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // un0
    public final void l(Canvas canvas, int i) {
        ((u41) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // d6b
    public final void m(int i) {
        pxa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // i3b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        de9.a(recyclerView);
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
                    mk4.g(e, true);
                    return;
                }
            case 6:
                ((tka) obj).run();
                break;
            case 7:
                ((tka) obj).run();
                break;
            case 8:
                ((a55) obj).run();
                break;
            case 9:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    q55.V0(R, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 17:
                ((yn7) obj).run();
                break;
            default:
                o91 o91Var = (o91) obj;
                Object[] objArr = 0;
                n91 n91Var = new n91((byte) 0, o91Var.getContext(), 0 == true ? 1 : 0);
                n91Var.D();
                n91Var.e0 = false;
                n91Var.setCancelable(false);
                Context context = o91Var.getContext();
                byte b2 = 5;
                pga pgaVar = new pga(context, b2);
                tj9 tj9Var = new tj9(context);
                tj9Var.setAutoRepeat(true);
                tj9Var.f(R.raw.utyan_cache, e38.f2, e38.f2, null);
                pgaVar.addView(tj9Var, tzg.d(e38.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                tj9Var.d();
                ip ipVar = new ip(context, false, true, true);
                pgaVar.b = ipVar;
                d93 d93Var = d93.g;
                ipVar.b(0.35f, 120L, d93Var);
                ipVar.setGravity(1);
                int i2 = ord.d5;
                qsd.U(ipVar, i2, null);
                ipVar.setTextSize(an.M(24.0f));
                ipVar.setTypeface(an.o());
                pgaVar.addView(ipVar, tzg.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                p91 p91Var = new p91(context);
                Paint paint = new Paint(1);
                p91Var.a = paint;
                Paint paint2 = new Paint(1);
                p91Var.b = paint2;
                p91Var.d = new go(350L, p91Var, d93Var);
                int i3 = ord.H6;
                paint.setColor(ord.v0(null, i3, false));
                paint2.setColor(ord.q1(0.2f, ord.v0(null, i3, false)));
                pgaVar.c = p91Var;
                pgaVar.addView(p91Var, tzg.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                kl4.w(textView, i2, null, 1, 16.0f);
                textView.setText(qo6.M0(2131751969, null));
                pgaVar.addView(textView, tzg.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                qsd.X(textView2, i2, null);
                sw2.q(14.0f, 1, 2131751968, textView2, null);
                pgaVar.addView(textView2, tzg.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                pgaVar.f(0.0f);
                n91Var.Q = pgaVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                dm7 dm7Var = new dm7(o91Var, pgaVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                an.i3(new dm7(o91Var, zArr, jArr, n91Var, (byte) 18), 150L);
                x91 x91Var = o91Var.d;
                o oVar = new o(fArr, zArr2, dm7Var, b2);
                m91 m91Var = new m91(zArr, pgaVar, jArr, n91Var, (byte) 0);
                ba1 ba1Var = x91Var.h0;
                if (ba1Var != null) {
                    ba1Var.d();
                }
                i91 i91Var = x91Var.Q;
                if (i91Var != null) {
                    i91Var.e();
                    x91Var.Q.f(false);
                }
                x91Var.getFileLoader().c();
                x91Var.getFileLoader().getClass();
                hk4.N.b(new e91(x91Var, oVar, m91Var, objArr == true ? 1 : 0));
                x91Var.h0 = null;
                i91 i91Var2 = x91Var.Q;
                if (i91Var2 != null) {
                    i91Var2.setCacheModel(null);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        jd1 jd1Var = (jd1) this.b;
        HandlerThread handlerThread = jd1Var.e;
        handlerThread.start();
        jd1Var.f = new Handler(handlerThread.getLooper());
        an.i3(jd1Var.i0, 0L);
        if (jd1Var.n0()) {
            z8b z8bVar = jd1Var.I;
            if (z8bVar != null) {
                z8bVar.d();
                jd1Var.I = null;
            }
            z8b z8bVar2 = new z8b(new mt4(0.0f));
            jd1Var.I = z8bVar2;
            z8bVar2.b(new dd1(jd1Var, (byte) 1));
            jd1Var.I.a(new yy0(jd1Var, (byte) 3));
            jd1Var.I.m = new a9b(500.0f);
            jd1Var.I.m.a(0.8f);
            jd1Var.I.m.b(250.0f);
            jd1Var.I.h();
        }
    }

    @Override // aa5
    public final void r(int i) {
        wi0 wi0Var = (wi0) this.b;
        ea5 ea5Var = wi0Var.a;
        t95 t95Var = wi0Var.h;
        if (Build.VERSION.SDK_INT < 31 || t95Var == null) {
            return;
        }
        if (wi0Var.m || ea5.f().a) {
            if (e1g.a(i, 4) || e1g.a(i, 2)) {
                oa5 e = ea5Var.e();
                ViewGroup viewGroup = wi0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), wi0Var.n.getWidth(), wi0Var.o.getY() + wi0Var.o.getHeight());
                }
                t95Var.g(e);
            }
            t95Var.c = wi0Var.p;
            t95Var.d = wi0Var.n;
            t95Var.f(!(ea5Var.j > 0));
            int i2 = ea5Var.k;
            int i3 = ea5Var.l;
            t95Var.t = i2;
            t95Var.u = i3;
            t95Var.h();
            t95Var.e();
            Runnable runnable = wi0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vg0 vg0Var = (vg0) this.b;
        if (!z || z2) {
            return;
        }
        vg0Var.b();
    }

    @Override // d6b
    public final void p() {
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
