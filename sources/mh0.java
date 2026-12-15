// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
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
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh0 implements k45, vd, qb4, la6, anc, wmc, wf9, yz7, ead, u78, hm0, vf9, jua, iua, rwa, nmb, jf9, CameraView.CameraViewDelegate, vd1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        gg9 gg9Var = (gg9) recyclerView;
        em0.a(gg9Var, canvas, rectF, gg9Var, (kua) this.b);
    }

    @Override // u78
    public final void b(w78 w78Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        joa.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.d0();
        uv7.e().k(uv7.q0, w78Var);
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        npa npaVar = ((ps0) this.b).a0;
        if (npaVar.H.F1 || !(view instanceof wsa)) {
            return false;
        }
        db7 messageObject = ((wsa) view).getMessageObject();
        if (npaVar.c(messageObject)) {
            npaVar.g(messageObject);
            return true;
        }
        npaVar.e(messageObject);
        return true;
    }

    @Override // iua
    public final float d(RecyclerView recyclerView) {
        return kua.j(recyclerView);
    }

    @Override // jf9
    public final void e() {
        ((o45) this.b).g();
    }

    @Override // wmc
    public final Object f(Integer num, Object obj) {
        npa npaVar = (npa) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new ss0(npaVar.a, ki6.M0(2131746335, null), new ah2(npaVar, (byte) 8)).show();
        return Boolean.TRUE;
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        p71 p71Var = (p71) this.b;
        ArrayList arrayList = p71Var.c;
        byte b = 1;
        if (((o71) arrayList.get(i)).a != 1) {
            if (((o71) arrayList.get(i)).a == 2) {
                g71 g71Var = ((o71) arrayList.get(i)).c;
                d46 d46Var = new d46(p71Var, view.getContext());
                d46Var.h(false);
                d46Var.setParentWindow(dk.N(p71Var, d46Var, view, f, f2));
                d46Var.setCallback(new m71(p71Var, g71Var, b));
                return;
            }
            if (((o71) arrayList.get(i)).a == 4) {
                de deVar = dk.L(p71Var.getParentActivity(), ki6.M0(2131747555, null), ki6.M0(2131747556, null), ki6.M0(2131751557, null), new ct0(p71Var, (byte) 14), null).a;
                deVar.show();
                deVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = p71Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new q11((Object) p71Var, (Object) om3Var, (byte) 3);
        p71Var.presentFragment(om3Var);
    }

    @Override // iua
    public final RecyclerView h(View view) {
        return ((x71) this.b).a(view);
    }

    @Override // ead
    public final void i(WebView webView, oy oyVar, Uri uri, boolean z, s16 s16Var) {
        uw0 uw0Var = (uw0) this.b;
        zw0 zw0Var = uw0Var.R;
        if (webView != uw0Var || zw0Var == null) {
            return;
        }
        if (webView != zw0Var.a || oyVar.b) {
            zw0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = zw0.i(uri == null ? null : uri.toString());
        if (zw0Var.u0 && (TextUtils.isEmpty(zw0Var.H0) || !TextUtils.equals(zw0Var.H0, i) || !TextUtils.equals(zw0Var.H0, zw0Var.getOriginHost()))) {
            zw0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        ww0 d = zw0Var.d();
        try {
            oyVar.b(0);
            String str = (String) oyVar.c;
            if (str == null || str.length() > 1048576) {
                zw0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                zw0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                bm.f3(new yg7((Object) zw0Var, (Object) webView, (Object) d, (Object) string, (Object) jSONObject.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            cg4.g(e, true);
        }
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        cyb cybVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                ((eq0) obj3).b0((kic) obj);
                break;
            default:
                iu0 iu0Var = (iu0) obj3;
                kic kicVar = (kic) obj;
                ju0 ju0Var = iu0Var.r;
                if (!(kicVar.H instanceof TL_stars.StarsTransaction)) {
                    if (iu0Var.h) {
                        iu0Var.h = false;
                        iu0Var.a();
                        break;
                    }
                } else {
                    Context context = iu0Var.getContext();
                    long j = ju0Var.b;
                    i = ((e) ju0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) kicVar.H;
                    cybVar = ((e) ju0Var).resourceProvider;
                    m9b.m1(context, true, j, i, starsTransaction, cybVar);
                    break;
                }
                break;
        }
    }

    @Override // rwa
    public final void k(int i) {
        joa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // nmb
    public final void m(Canvas canvas, RectF rectF, float f) {
        y91 y91Var = (y91) ((ekd) this.b).a;
        Paint paint = y91Var.x;
        TextPaint textPaint = y91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float U1 = bm.U1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, U1, U1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / bm.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(y91Var.i0 + 1), rectF.centerX(), rectF.centerY() + bm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // hm0
    public final void n(Canvas canvas, int i) {
        ((i31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 1:
                di0 di0Var = (di0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    di0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 4:
                ((pba) obj).run();
                break;
            case 5:
                ((pba) obj).run();
                break;
            case 6:
                ((a05) obj).run();
                break;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    o05.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 15:
                ((yg7) obj).run();
                break;
            case 23:
                d81 d81Var = (d81) obj;
                c81 c81Var = new c81(b2, d81Var.getContext(), objArr2 == true ? 1 : 0);
                c81Var.G();
                c81Var.b0 = false;
                c81Var.setCancelable(false);
                Context context = d81Var.getContext();
                byte b3 = 5;
                p7a p7aVar = new p7a(context, b3);
                jb9 jb9Var = new jb9(context);
                jb9Var.setAutoRepeat(true);
                jb9Var.f(R.raw.utyan_cache, uv7.f2, uv7.f2, null);
                p7aVar.addView(jb9Var, l3f.d(uv7.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                jb9Var.d();
                jo joVar = new jo(context, false, true, true);
                p7aVar.b = joVar;
                f73 f73Var = f73.g;
                joVar.b(0.35f, 120L, f73Var);
                joVar.setGravity(1);
                int i2 = gyb.d5;
                izb.U(joVar, i2, null);
                joVar.setTextSize(bm.M(24.0f));
                joVar.setTypeface(bm.o());
                p7aVar.addView(joVar, l3f.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                e81 e81Var = new e81(context);
                Paint paint = new Paint(1);
                e81Var.a = paint;
                Paint paint2 = new Paint(1);
                e81Var.b = paint2;
                e81Var.d = new gn(350L, e81Var, f73Var);
                int i3 = gyb.H6;
                paint.setColor(gyb.v0(null, i3, false));
                paint2.setColor(gyb.p1(0.2f, gyb.v0(null, i3, false)));
                p7aVar.c = e81Var;
                p7aVar.addView(e81Var, l3f.d(uv7.O3, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                zu2.s(textView, i2, null, 1, 16.0f);
                textView.setText(ki6.M0(2131752005, null));
                p7aVar.addView(textView, l3f.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                izb.X(textView2, i2, null);
                zu2.p(14.0f, 1, 2131752004, textView2, null);
                p7aVar.addView(textView2, l3f.d(uv7.O3, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                p7aVar.f(0.0f);
                c81Var.N = p7aVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                eg7 eg7Var = new eg7(d81Var, p7aVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                bm.g3(new eg7(d81Var, zArr, jArr, c81Var, (byte) 18), 150L);
                l81 l81Var = d81Var.d;
                p pVar = new p(fArr, zArr2, eg7Var, b3);
                b81 b81Var = new b81(zArr, p7aVar, jArr, c81Var, (byte) 0);
                p81 p81Var = l81Var.e0;
                if (p81Var != null) {
                    p81Var.d();
                }
                x71 x71Var = l81Var.N;
                if (x71Var != null) {
                    x71Var.e();
                    l81Var.N.f(false);
                }
                l81Var.getFileLoader().c();
                l81Var.getFileLoader().getClass();
                xf4.K.b(new t71(l81Var, pVar, b81Var, objArr == true ? 1 : 0));
                l81Var.e0 = null;
                x71 x71Var2 = l81Var.N;
                if (x71Var2 != null) {
                    x71Var2.setCacheModel(null);
                    break;
                }
                break;
            default:
                zlb zlbVar = ((plb) ((md1) obj)).S1;
                olb olbVar = zlbVar.Y0;
                if (olbVar != null) {
                    olbVar.s(null, null, true);
                }
                dlb dlbVar = zlbVar.w1;
                if (dlbVar != null) {
                    dlbVar.h0();
                }
                plb plbVar = zlbVar.d1;
                if (plbVar != null) {
                    plbVar.setHasRoundVideo(false);
                }
                iib iibVar = zlbVar.L1;
                if (iibVar != null) {
                    File file = iibVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        iibVar = zlbVar.L1;
                        iibVar.o0 = null;
                    }
                    if (iibVar.p0 != null) {
                        try {
                            new File(zlbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        zlbVar.L1.p0 = null;
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        zb1 zb1Var = (zb1) this.b;
        HandlerThread handlerThread = zb1Var.e;
        handlerThread.start();
        zb1Var.f = new Handler(handlerThread.getLooper());
        bm.g3(zb1Var.f0, 0L);
        if (zb1Var.g0()) {
            pza pzaVar = zb1Var.F;
            if (pzaVar != null) {
                pzaVar.d();
                zb1Var.F = null;
            }
            pza pzaVar2 = new pza(new vo4(0.0f));
            zb1Var.F = pzaVar2;
            pzaVar2.b(new tb1(zb1Var, (byte) 1));
            zb1Var.F.a(new qx0(zb1Var, (byte) 3));
            zb1Var.F.m = new qza(500.0f);
            zb1Var.F.m.a(0.8f);
            zb1Var.F.m.b(250.0f);
            zb1Var.F.h();
        }
    }

    @Override // k45
    public final void q(int i) {
        oh0 oh0Var = (oh0) this.b;
        o45 o45Var = oh0Var.a;
        d45 d45Var = oh0Var.h;
        if (Build.VERSION.SDK_INT < 31 || d45Var == null) {
            return;
        }
        if (oh0Var.m || o45.f().a) {
            if (n4e.a(i, 4) || n4e.a(i, 2)) {
                y45 e = o45Var.e();
                ViewGroup viewGroup = oh0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), oh0Var.n.getWidth(), oh0Var.o.getY() + oh0Var.o.getHeight());
                }
                d45Var.g(e);
            }
            d45Var.c = oh0Var.p;
            d45Var.d = oh0Var.n;
            d45Var.f(!(o45Var.j > 0));
            int i2 = o45Var.k;
            int i3 = o45Var.l;
            d45Var.t = i2;
            d45Var.u = i3;
            d45Var.h();
            d45Var.e();
            Runnable runnable = oh0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // iua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ss9.d(recyclerView);
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                xw5 I0 = bm.I0(rddVar, false);
                at0 at0Var = ((zs0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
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
            case 16:
                pz0 pz0Var = (pz0) obj;
                pz0Var.s = rddVar.a.f(2).d;
                pz0Var.invalidate();
                break;
            default:
                xw5 I02 = bm.I0(rddVar, false);
                w21 w21Var = ((x21) obj).a;
                if (w21Var != null) {
                    w21Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                break;
        }
        return rdd.b;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // rwa
    public final void p() {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
