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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh0 implements t45, vd, nb4, xa6, aqc, wpc, rh9, l18, jdd, l98, gm0, qh9, awa, zva, qya, lob, eh9, CameraView.CameraViewDelegate, sd1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                hx5 J0 = bm.J0(bhdVar, false);
                ws0 ws0Var = ((vs0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = ws0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ws0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ws0Var.requestLayout();
                    ws0Var.h();
                }
                break;
            case 16:
                lz0 lz0Var = (lz0) obj;
                lz0Var.s = bhdVar.a.f(2).d;
                lz0Var.invalidate();
                break;
            default:
                hx5 J02 = bm.J0(bhdVar, false);
                t21 t21Var = ((u21) obj).a;
                if (t21Var != null) {
                    t21Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                break;
        }
        return bhd.b;
    }

    @Override // l98
    public final void a(n98 n98Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        hqa.A = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.d0();
        xw7.e().k(xw7.q0, n98Var);
    }

    @Override // awa
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        bi9 bi9Var = (bi9) recyclerView;
        dm0.a(bi9Var, canvas, rectF, bi9Var, (bwa) this.b);
    }

    @Override // eh9
    public final void d() {
        ((x45) this.b).g();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        lra lraVar = ((ls0) this.b).G;
        if (lraVar.I.o1 || !(view instanceof nua)) {
            return false;
        }
        fc7 messageObject = ((nua) view).getMessageObject();
        if (lraVar.c(messageObject)) {
            lraVar.g(messageObject);
            return true;
        }
        lraVar.e(messageObject);
        return true;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        m71 m71Var = (m71) this.b;
        ArrayList arrayList = m71Var.c;
        byte b = 1;
        if (((l71) arrayList.get(i)).a != 1) {
            if (((l71) arrayList.get(i)).a == 2) {
                d71 d71Var = ((l71) arrayList.get(i)).c;
                o46 o46Var = new o46(m71Var, view.getContext());
                o46Var.h(false);
                o46Var.setParentWindow(dk.N(m71Var, o46Var, view, f, f2));
                o46Var.setCallback(new j71(m71Var, d71Var, b));
                return;
            }
            if (((l71) arrayList.get(i)).a == 4) {
                de deVar = dk.L(m71Var.getParentActivity(), wi6.M0(2131747506, null), wi6.M0(2131747507, null), wi6.M0(2131751554, null), new ys0(m71Var, (byte) 14), null).a;
                deVar.show();
                deVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = m71Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new n11((Object) m71Var, (Object) om3Var, (byte) 3);
        m71Var.presentFragment(om3Var);
    }

    @Override // zva
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override // zva
    public final RecyclerView h(View view) {
        return ((u71) this.b).a(view);
    }

    @Override // wpc
    public final Object i(Integer num, Object obj) {
        lra lraVar = (lra) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new os0(lraVar.a, wi6.M0(2131746285, null), new ah2(lraVar, (byte) 8)).show();
        return Boolean.TRUE;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        k0c k0cVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                ((cq0) obj3).a0((ykc) obj);
                break;
            default:
                eu0 eu0Var = (eu0) obj3;
                ykc ykcVar = (ykc) obj;
                fu0 fu0Var = eu0Var.r;
                if (!(ykcVar.H instanceof TL_stars.StarsTransaction)) {
                    if (eu0Var.h) {
                        eu0Var.h = false;
                        eu0Var.a();
                        break;
                    }
                } else {
                    Context context = eu0Var.getContext();
                    long j = fu0Var.b;
                    i = ((e) fu0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) ykcVar.H;
                    k0cVar = ((e) fu0Var).resourceProvider;
                    fbb.m1(context, true, j, i, starsTransaction, k0cVar);
                    break;
                }
                break;
        }
    }

    @Override // jdd
    public final void k(WebView webView, oy oyVar, Uri uri, boolean z, d26 d26Var) {
        qw0 qw0Var = (qw0) this.b;
        vw0 vw0Var = qw0Var.R;
        if (webView != qw0Var || vw0Var == null) {
            return;
        }
        if (webView != vw0Var.a || oyVar.b) {
            vw0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = vw0.i(uri == null ? null : uri.toString());
        if (vw0Var.u0 && (TextUtils.isEmpty(vw0Var.H0) || !TextUtils.equals(vw0Var.H0, i) || !TextUtils.equals(vw0Var.H0, vw0Var.getOriginHost()))) {
            vw0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        sw0 d = vw0Var.d();
        try {
            oyVar.a(0);
            String str = (String) oyVar.c;
            if (str == null || str.length() > 1048576) {
                vw0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                vw0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                bm.g3(new di7((Object) vw0Var, (Object) webView, (Object) d, (Object) string, (Object) jSONObject.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            zf4.g(e, true);
        }
    }

    @Override // qya
    public final void l(int i) {
        hqa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // lob
    public final void m(Canvas canvas, RectF rectF, float f) {
        v91 v91Var = (v91) ((mnd) this.b).b;
        Paint paint = v91Var.x;
        TextPaint textPaint = v91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float V1 = bm.V1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / bm.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(v91Var.i0 + 1), rectF.centerX(), rectF.centerY() + bm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // gm0
    public final void n(Canvas canvas, int i) {
        ((f31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // t45
    public final void o(int i) {
        oh0 oh0Var = (oh0) this.b;
        x45 x45Var = oh0Var.a;
        m45 m45Var = oh0Var.h;
        if (Build.VERSION.SDK_INT < 31 || m45Var == null) {
            return;
        }
        if (oh0Var.m || x45.f().a) {
            if (q7e.a(i, 4) || q7e.a(i, 2)) {
                h55 e = x45Var.e();
                ViewGroup viewGroup = oh0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), oh0Var.n.getWidth(), oh0Var.o.getY() + oh0Var.o.getHeight());
                }
                m45Var.g(e);
            }
            m45Var.c = oh0Var.p;
            m45Var.d = oh0Var.n;
            m45Var.f(!(x45Var.j > 0));
            int i2 = x45Var.k;
            int i3 = x45Var.l;
            m45Var.t = i2;
            m45Var.u = i3;
            m45Var.h();
            m45Var.e();
            Runnable runnable = oh0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        wb1 wb1Var = (wb1) this.b;
        HandlerThread handlerThread = wb1Var.e;
        handlerThread.start();
        wb1Var.f = new Handler(handlerThread.getLooper());
        bm.h3(wb1Var.f0, 0L);
        if (wb1Var.f0()) {
            l1b l1bVar = wb1Var.F;
            if (l1bVar != null) {
                l1bVar.d();
                wb1Var.F = null;
            }
            l1b l1bVar2 = new l1b(new to4(0.0f));
            wb1Var.F = l1bVar2;
            l1bVar2.b(new qb1(wb1Var, (byte) 1));
            wb1Var.F.a(new mx0(wb1Var, (byte) 3));
            wb1Var.F.m = new m1b(500.0f);
            wb1Var.F.m.a(0.8f);
            wb1Var.F.m.b(250.0f);
            wb1Var.F.h();
        }
    }

    @Override // zva
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void u(de deVar, int i) {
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
                    zf4.g(e, true);
                    return;
                }
            case 4:
                ((kda) obj).run();
                break;
            case 5:
                ((kda) obj).run();
                break;
            case 6:
                ((e05) obj).run();
                break;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    u05.V0(R, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 15:
                ((di7) obj).run();
                break;
            case 23:
                a81 a81Var = (a81) obj;
                z71 z71Var = new z71(b2, a81Var.getContext(), objArr2 == true ? 1 : 0);
                z71Var.F();
                z71Var.b0 = false;
                z71Var.setCancelable(false);
                Context context = a81Var.getContext();
                byte b3 = 5;
                k9a k9aVar = new k9a(context, b3);
                fd9 fd9Var = new fd9(context);
                fd9Var.setAutoRepeat(true);
                fd9Var.f(R.raw.utyan_cache, xw7.f2, xw7.f2, null);
                k9aVar.addView(fd9Var, o6f.d(xw7.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                fd9Var.d();
                jo joVar = new jo(context, false, true, true);
                k9aVar.b = joVar;
                a73 a73Var = a73.g;
                joVar.b(0.35f, 120L, a73Var);
                joVar.setGravity(1);
                int i2 = p0c.d5;
                r1c.U(joVar, i2, null);
                joVar.setTextSize(bm.M(24.0f));
                joVar.setTypeface(bm.o());
                k9aVar.addView(joVar, o6f.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                b81 b81Var = new b81(context);
                Paint paint = new Paint(1);
                b81Var.a = paint;
                Paint paint2 = new Paint(1);
                b81Var.b = paint2;
                b81Var.d = new gn(350L, b81Var, a73Var);
                int i3 = p0c.H6;
                paint.setColor(p0c.v0(null, i3, false));
                paint2.setColor(p0c.p1(0.2f, p0c.v0(null, i3, false)));
                k9aVar.c = b81Var;
                k9aVar.addView(b81Var, o6f.d(xw7.P3, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                xu2.s(textView, i2, null, 1, 16.0f);
                textView.setText(wi6.M0(2131752002, null));
                k9aVar.addView(textView, o6f.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                r1c.X(textView2, i2, null);
                xu2.p(14.0f, 1, 2131752001, textView2, null);
                k9aVar.addView(textView2, o6f.d(xw7.P3, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                k9aVar.f(0.0f);
                z71Var.N = k9aVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                og7 og7Var = new og7(a81Var, k9aVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                bm.h3(new og7(a81Var, zArr, jArr, z71Var, (byte) 18), 150L);
                i81 i81Var = a81Var.d;
                p pVar = new p(fArr, zArr2, og7Var, b3);
                y71 y71Var = new y71(zArr, k9aVar, jArr, z71Var, (byte) 0);
                m81 m81Var = i81Var.e0;
                if (m81Var != null) {
                    m81Var.d();
                }
                u71 u71Var = i81Var.N;
                if (u71Var != null) {
                    u71Var.e();
                    i81Var.N.f(false);
                }
                i81Var.getFileLoader().c();
                i81Var.getFileLoader().getClass();
                uf4.K.b(new q71(i81Var, pVar, y71Var, objArr == true ? 1 : 0));
                i81Var.e0 = null;
                u71 u71Var2 = i81Var.N;
                if (u71Var2 != null) {
                    u71Var2.setCacheModel(null);
                    break;
                }
                break;
            default:
                xnb xnbVar = ((onb) ((jd1) obj)).S1;
                nnb nnbVar = xnbVar.Y0;
                if (nnbVar != null) {
                    nnbVar.s(null, null, true);
                }
                bnb bnbVar = xnbVar.w1;
                if (bnbVar != null) {
                    bnbVar.h0();
                }
                onb onbVar = xnbVar.d1;
                if (onbVar != null) {
                    onbVar.setHasRoundVideo(false);
                }
                hkb hkbVar = xnbVar.L1;
                if (hkbVar != null) {
                    File file = hkbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        hkbVar = xnbVar.L1;
                        hkbVar.o0 = null;
                    }
                    if (hkbVar.p0 != null) {
                        try {
                            new File(xnbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        xnbVar.L1.p0 = null;
                        break;
                    }
                }
                break;
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override // qya
    public final void p() {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
