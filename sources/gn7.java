// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.style.CharacterStyle;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gn7 implements gz2, ps2, v1h, dye, e50, r31, l5a, l59, hd2, kw5, c39, an0, eka, k50 {
    public static final /* synthetic */ gn7 a = new gn7();
    public static final /* synthetic */ gn7 b = new gn7();
    public static final gn7 c = new gn7();
    public static final /* synthetic */ gn7 d = new gn7();
    public static final /* synthetic */ gn7 e = new gn7();
    public static final gn7 f = new gn7();
    public static final gn7 h = new gn7();
    public static final gn7 n = new gn7();
    public static final gn7 r = new gn7();
    public static final gn7 s = new gn7();
    public static final gn7 w = new gn7();
    public static final gn7 x = new gn7();
    public static final /* synthetic */ gn7 y = new gn7();

    public static byte[] g(dv5 dv5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(dv5Var.size());
        Iterator<E> it = dv5Var.iterator();
        while (it.hasNext()) {
            j63 j63Var = (j63) it.next();
            Bundle a2 = j63Var.a();
            Bitmap bitmap = j63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                evh.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a2.putByteArray(j63.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a2);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override // hd2
    public final boolean C0(long j) {
        return false;
    }

    @Override // an0
    public final int D0() {
        return 0;
    }

    @Override // hd2
    public final boolean E1() {
        return false;
    }

    @Override // k50
    public final int F1(int i, int i2, int i3) {
        return (i / i2) * i3;
    }

    @Override // r31
    public final void I(s31 s31Var, c31 c31Var, d31 d31Var, px pxVar) {
        xxa xxaVar = new xxa(s31Var, s31.IN_OUT_OFFSET_Y, s31Var.getHeight());
        xxaVar.m.a(0.8f);
        xxaVar.m.b(400.0f);
        xxaVar.a(new yx0(d31Var, (byte) 2));
        xxaVar.b(new p31(pxVar, s31Var, (byte) 0));
        xxaVar.h();
        c31Var.run();
    }

    @Override // k50
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        if (i2 != 1 && i2 != 2) {
            ji6.l("Output must be 2 or 1 channels");
            return;
        }
        int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            short s3 = shortBuffer.get();
            shortBuffer.position(shortBuffer.position() + 4);
            if (i2 == 2) {
                shortBuffer2.put(s2);
                shortBuffer2.put(s3);
            } else if (i2 == 1) {
                shortBuffer2.put(k4i.h(s2, s3));
            }
        }
    }

    @Override // hd2
    public final boolean J() {
        return false;
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override // hd2
    public final boolean L() {
        return false;
    }

    @Override // hd2
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override // eka
    public final nja M0(q7i q7iVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        i50 i50Var = jSONObject.has("session") ? new i50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new i50(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new nja(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), i50Var, new l20(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // an0
    public final int M1() {
        return 0;
    }

    @Override // hd2
    public final int N() {
        return 0;
    }

    @Override // an0
    public final int O0() {
        return 352321535;
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // hd2
    public final om8 Q1() {
        return null;
    }

    @Override // hd2
    public final hw1 R() {
        return null;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // c39
    public final void S() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // hd2
    public final boolean S1(long j) {
        return false;
    }

    @Override // hd2
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override // hd2
    public final boolean Y() {
        return false;
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // dye
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // hd2
    public final boolean b0() {
        return false;
    }

    @Override // hd2
    public final boolean c() {
        return false;
    }

    @Override // r31
    public final void d(s31 s31Var, c31 c31Var, nt0 nt0Var, h62 h62Var) {
        s31Var.setInOutOffset(s31Var.getMeasuredHeight());
        h62Var.accept(Float.valueOf(s31Var.getTranslationY()));
        xxa xxaVar = new xxa((Object) s31Var, s31.IN_OUT_OFFSET_Y, 0.0f);
        xxaVar.m.a(0.8f);
        xxaVar.m.b(400.0f);
        xxaVar.a(new q31(s31Var, nt0Var, (byte) 0));
        xxaVar.b(new p31(h62Var, s31Var, (byte) 1));
        xxaVar.h();
        c31Var.run();
    }

    @Override // c39
    public final void f(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // hd2
    public final boolean g2(int i) {
        return false;
    }

    @Override // m59
    public final Object get() {
        return j8f.a;
    }

    @Override // kw5
    public final jw5 h(dy3 dy3Var) {
        return new lw5(dy3Var);
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override // hd2
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override // hd2
    public final boolean j() {
        return true;
    }

    @Override // hd2
    public final dhe k2() {
        return null;
    }

    @Override // an0
    public final int l() {
        return 1711276032;
    }

    @Override // an0
    public final int l0() {
        return 872415231;
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override // hd2
    public final boolean n1() {
        return false;
    }

    @Override // hd2
    public final /* synthetic */ boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        return new mjg((pvg) un2Var.b(pvg.class), (w84) un2Var.b(w84.class));
    }

    @Override // an0
    public final float u1() {
        return 0.0f;
    }

    @Override // hd2
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    @Override // hd2
    public final String w(long j) {
        return null;
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override // hd2
    public final int y0() {
        return 0;
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override // v1h
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // hd2
    public final void I1() {
    }

    @Override // hd2
    public final void b1() {
    }

    @Override // hd2
    public final void d2() {
    }

    @Override // l5a
    public final void finish() {
    }

    @Override // hd2
    public final void i2() {
    }

    @Override // hd2
    public final void n() {
    }

    @Override // hd2
    public final void t() {
    }

    @Override // hd2
    public final void t0() {
    }

    @Override // hd2
    public final void A(od2 od2Var) {
    }

    @Override // l5a
    public final void B(xi3 xi3Var) {
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
    }

    @Override // hd2
    public final void F(od2 od2Var) {
    }

    @Override // hd2
    public final void H0(od2 od2Var) {
    }

    @Override // hd2
    public final void O(od2 od2Var) {
    }

    @Override // hd2
    public final void O1(od2 od2Var) {
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
    }

    @Override // hd2
    public final void X(int i) {
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
    }

    @Override // e50
    public final void a(String str) {
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
    }

    @Override // l5a
    public final void e(float f2) {
    }

    @Override // hd2
    public final void e0(String str) {
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
    }

    @Override // hd2
    public final void f1(od2 od2Var) {
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
    }

    @Override // hd2
    public final void p(od2 od2Var) {
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void R1(String str, String str2) {
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // e50
    public final void b(String str, Throwable th) {
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f2, float f3) {
    }

    @Override // hd2
    public final void b2(od2 od2Var, float f2, float f3) {
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f2, float f3) {
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void z(od2 od2Var, float f2, float f3) {
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // hd2
    public final void s0(od2 od2Var, float f2, float f3, boolean z) {
    }

    @Override // hd2
    public final void H(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
