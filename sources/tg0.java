// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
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
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.webrtc.voiceengine.WebRtcAudioRecord;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg0 implements ed, b94, v46, efc, afc, b99, it7, v1d, c18, zk0, a99, hna, gna, lpa, xeb, WebRtcAudioRecord.WebRtcAudioRecordSamplesReadyCallback, p89, CameraView.CameraViewDelegate, jc1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                lr5 I0 = gl.I0(i5dVar, false);
                sr0 sr0Var = ((rr0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = sr0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sr0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    sr0Var.requestLayout();
                    sr0Var.j();
                }
                break;
            case 15:
                hy0 hy0Var = (hy0) obj;
                hy0Var.s = i5dVar.a.f(2).d;
                hy0Var.invalidate();
                break;
            default:
                lr5 I02 = gl.I0(i5dVar, false);
                o11 o11Var = ((p11) obj).a;
                if (o11Var != null) {
                    o11Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                break;
        }
        return i5d.b;
    }

    @Override // c18
    public final void a(e18 e18Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        kha.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        ep7.e().k(ep7.o0, e18Var);
    }

    @Override // hna
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        l99 l99Var = (l99) recyclerView;
        uk0.a(l99Var, canvas, rectF, l99Var, (ina) this.b);
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        e61 e61Var = (e61) this.b;
        ArrayList arrayList = e61Var.c;
        byte b = 1;
        if (((d61) arrayList.get(i)).a != 1) {
            if (((d61) arrayList.get(i)).a == 2) {
                v51 v51Var = ((d61) arrayList.get(i)).c;
                py5 py5Var = new py5(e61Var, view.getContext());
                py5Var.h(false);
                py5Var.setParentWindow(ij.N(e61Var, py5Var, view, f, f2));
                py5Var.setCallback(new b61(e61Var, v51Var, b));
                return;
            }
            if (((d61) arrayList.get(i)).a == 4) {
                hd hdVar = ij.L(e61Var.getParentActivity(), sc6.M0(2131747632, null), sc6.M0(2131747633, null), sc6.M0(2131751555, null), new fv0(e61Var, (byte) 11), null).a;
                hdVar.show();
                hdVar.h();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = e61Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        dk3 dk3Var = new dk3(bundle);
        dk3Var.E2 = new i01((Object) e61Var, (Object) dk3Var, (byte) 3);
        e61Var.presentFragment(dk3Var);
    }

    @Override // b99
    public final boolean e(int i, View view) {
        oia oiaVar = ((gr0) this.b).a0;
        if (oiaVar.H.F1 || !(view instanceof vla)) {
            return false;
        }
        y57 messageObject = ((vla) view).getMessageObject();
        if (oiaVar.c(messageObject)) {
            oiaVar.g(messageObject);
            return true;
        }
        oiaVar.e(messageObject);
        return true;
    }

    @Override // p89
    public final void f() {
        ((sz4) this.b).g();
    }

    @Override // gna
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override // afc
    public final Object h(Integer num, Object obj) {
        oia oiaVar = (oia) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new jr0(oiaVar.a, sc6.M0(2131746412, null), new cf2(oiaVar, (byte) 8)).show();
        return Boolean.TRUE;
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        kqb kqbVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                ((vo0) obj3).Y((tac) obj);
                break;
            default:
                zs0 zs0Var = (zs0) obj3;
                tac tacVar = (tac) obj;
                at0 at0Var = zs0Var.r;
                if (!(tacVar.H instanceof TL_stars.StarsTransaction)) {
                    if (zs0Var.h) {
                        zs0Var.h = false;
                        zs0Var.a();
                        break;
                    }
                } else {
                    Context context = zs0Var.getContext();
                    long j = at0Var.b;
                    i = ((e) at0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) tacVar.H;
                    kqbVar = ((e) at0Var).resourceProvider;
                    b2b.k1(context, true, j, i, starsTransaction, kqbVar);
                    break;
                }
                break;
        }
    }

    @Override // gna
    public final RecyclerView j(View view) {
        return ((m61) this.b).a(view);
    }

    @Override // v1d
    public final void k(WebView webView, qx qxVar, Uri uri, boolean z, dw5 dw5Var) {
        nv0 nv0Var = (nv0) this.b;
        rv0 rv0Var = nv0Var.R;
        if (webView != nv0Var || rv0Var == null) {
            return;
        }
        if (webView != rv0Var.a || qxVar.b) {
            rv0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = rv0.i(uri == null ? null : uri.toString());
        if (rv0Var.u0 && (TextUtils.isEmpty(rv0Var.H0) || !TextUtils.equals(rv0Var.H0, i) || !TextUtils.equals(rv0Var.H0, rv0Var.getOriginHost()))) {
            rv0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        pv0 d = rv0Var.d();
        try {
            qxVar.b(0);
            String str = (String) qxVar.c;
            if (str == null || str.length() > 1048576) {
                rv0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                rv0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                gl.d3(new tb7((Object) rv0Var, (Object) webView, (Object) d, (Object) string, (Object) jSONObject.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            yc4.g(e, true);
        }
    }

    @Override // lpa
    public final void l(int i) {
        kha.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // xeb
    public final void m(Canvas canvas, RectF rectF, float f) {
        l81 l81Var = (l81) ((wbd) this.b).b;
        Paint paint = l81Var.x;
        TextPaint textPaint = l81Var.e;
        paint.setAlpha((int) (80.0f * f));
        float S1 = gl.S1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, S1, S1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / gl.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(l81Var.i0 + 1), rectF.centerX(), rectF.centerY() + gl.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // zk0
    public final void o(Canvas canvas, int i) {
        ((a21) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        na1 na1Var = (na1) this.b;
        HandlerThread handlerThread = na1Var.e;
        handlerThread.start();
        na1Var.f = new Handler(handlerThread.getLooper());
        gl.e3(na1Var.f0, 0L);
        if (na1Var.d0()) {
            hsa hsaVar = na1Var.F;
            if (hsaVar != null) {
                hsaVar.d();
                na1Var.F = null;
            }
            hsa hsaVar2 = new hsa(new tl4(0.0f));
            na1Var.F = hsaVar2;
            hsaVar2.b(new ha1(na1Var, (byte) 1));
            na1Var.F.a(new iw0(na1Var, (byte) 3));
            na1Var.F.m = new isa(500.0f);
            na1Var.F.m.a(0.8f);
            na1Var.F.m.b(250.0f);
            na1Var.F.h();
        }
    }

    @Override // org.webrtc.voiceengine.WebRtcAudioRecord.WebRtcAudioRecordSamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(WebRtcAudioRecord.AudioSamples audioSamples) {
        CallAudioDevice.lambda$setOnRecordedSamples$0((CallAudioDevice.SamplesCallback) this.b, audioSamples);
    }

    @Override // gna
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        ((Switch) this.b).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ug0 ug0Var = (ug0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ug0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 3:
                ((z4a) obj).run();
                break;
            case 4:
                ((z4a) obj).run();
                break;
            case 5:
                ((ew4) obj).run();
                break;
            case 6:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    qw4.a1(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 14:
                ((tb7) obj).run();
                break;
            case 22:
                s61 s61Var = (s61) obj;
                r61 r61Var = new r61(b2, s61Var.getContext(), objArr2 == true ? 1 : 0);
                r61Var.J();
                r61Var.c0 = false;
                r61Var.setCancelable(false);
                Context context = s61Var.getContext();
                st stVar = new st(context, (byte) 4);
                m49 m49Var = new m49(context);
                m49Var.setAutoRepeat(true);
                m49Var.f(R.raw.utyan_cache, ep7.f2, ep7.f2, null);
                stVar.addView(m49Var, que.d(ep7.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                m49Var.d();
                hn hnVar = new hn(context, false, true, true);
                stVar.b = hnVar;
                t43 t43Var = t43.g;
                hnVar.b(0.35f, 120L, t43Var);
                hnVar.setGravity(1);
                int i2 = pqb.j5;
                nrb.U(hnVar, i2, null);
                hnVar.setTextSize(gl.M(24.0f));
                hnVar.setTypeface(gl.o());
                stVar.addView(hnVar, que.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                t61 t61Var = new t61(context);
                Paint paint = new Paint(1);
                t61Var.a = paint;
                Paint paint2 = new Paint(1);
                t61Var.b = paint2;
                t61Var.d = new lm(350L, t61Var, t43Var);
                int i3 = pqb.N6;
                paint.setColor(pqb.w0(null, i3, false));
                paint2.setColor(pqb.p1(0.2f, pqb.w0(null, i3, false)));
                stVar.c = t61Var;
                stVar.addView(t61Var, que.d(ep7.O3, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                me4.w(textView, i2, null, 1, 16.0f);
                textView.setText(sc6.M0(2131752003, null));
                stVar.addView(textView, que.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                nrb.X(textView2, i2, null);
                ks2.r(14.0f, 1, 2131752002, textView2, null);
                stVar.addView(textView2, que.d(ep7.O3, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                stVar.f(0.0f);
                r61Var.O = stVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                va7 va7Var = new va7(s61Var, stVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                gl.e3(new va7(s61Var, zArr, jArr, r61Var, (byte) 18), 150L);
                a71 a71Var = s61Var.d;
                p pVar = new p((Object) fArr, (Object) zArr2, (Object) va7Var, (byte) 5);
                q61 q61Var = new q61(zArr, stVar, jArr, r61Var, (byte) 0);
                e71 e71Var = a71Var.e0;
                if (e71Var != null) {
                    e71Var.d();
                }
                m61 m61Var = a71Var.N;
                if (m61Var != null) {
                    m61Var.e();
                    a71Var.N.f(false);
                }
                a71Var.getFileLoader().c();
                a71Var.getFileLoader().getClass();
                tc4.K.c(new i61(a71Var, pVar, q61Var, objArr == true ? 1 : 0));
                a71Var.e0 = null;
                m61 m61Var2 = a71Var.N;
                if (m61Var2 != null) {
                    m61Var2.setCacheModel(null);
                    break;
                }
                break;
            default:
                jeb jebVar = ((zdb) ((bc1) obj)).S1;
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.s(null, null, true);
                }
                ndb ndbVar = jebVar.w1;
                if (ndbVar != null) {
                    ndbVar.n0();
                }
                zdb zdbVar = jebVar.d1;
                if (zdbVar != null) {
                    zdbVar.setHasRoundVideo(false);
                }
                rab rabVar = jebVar.L1;
                if (rabVar != null) {
                    File file = rabVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        rabVar = jebVar.L1;
                        rabVar.o0 = null;
                    }
                    if (rabVar.p0 != null) {
                        try {
                            new File(jebVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        jebVar.L1.p0 = null;
                        break;
                    }
                }
                break;
        }
    }

    @Override // lpa
    public final void n() {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
