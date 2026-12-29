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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lo7 implements iz2, qs2, p5h, g1f, e50, s31, h7a, d79, id2, mw5, u49, an0, zla, k50 {
    public static final /* synthetic */ lo7 a = new lo7();
    public static final /* synthetic */ lo7 b = new lo7();
    public static final lo7 c = new lo7();
    public static final /* synthetic */ lo7 d = new lo7();
    public static final /* synthetic */ lo7 e = new lo7();
    public static final lo7 f = new lo7();
    public static final lo7 h = new lo7();
    public static final lo7 n = new lo7();
    public static final lo7 r = new lo7();
    public static final lo7 s = new lo7();
    public static final lo7 w = new lo7();
    public static final lo7 x = new lo7();
    public static final /* synthetic */ lo7 y = new lo7();

    public static byte[] g(fv5 fv5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(fv5Var.size());
        Iterator<E> it = fv5Var.iterator();
        while (it.hasNext()) {
            k63 k63Var = (k63) it.next();
            Bundle a2 = k63Var.a();
            Bitmap bitmap = k63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                wyh.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a2.putByteArray(k63.x, byteArrayOutputStream.toByteArray());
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

    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override // id2
    public final boolean C0(long j) {
        return false;
    }

    @Override // an0
    public final int D0() {
        return 0;
    }

    @Override // id2
    public final boolean E1() {
        return false;
    }

    @Override // k50
    public final int F1(int i, int i2, int i3) {
        return (i / i2) * i3;
    }

    @Override // s31
    public final void I(t31 t31Var, d31 d31Var, e31 e31Var, px pxVar) {
        sza szaVar = new sza(t31Var, t31.IN_OUT_OFFSET_Y, t31Var.getHeight());
        szaVar.m.a(0.8f);
        szaVar.m.b(400.0f);
        szaVar.a(new yx0(e31Var, (byte) 2));
        szaVar.b(new q31(pxVar, t31Var, (byte) 0));
        szaVar.h();
        d31Var.run();
    }

    @Override // k50
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        if (i2 != 1 && i2 != 2) {
            ej6.j("Output must be 2 or 1 channels");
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
                shortBuffer2.put(d8i.h(s2, s3));
            }
        }
    }

    @Override // id2
    public final boolean J() {
        return false;
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override // id2
    public final boolean L() {
        return false;
    }

    @Override // id2
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override // id2
    public final int N() {
        return 0;
    }

    @Override // zla
    public final ila N0(jbi jbiVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        i50 i50Var = jSONObject.has("session") ? new i50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new i50(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new ila(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), i50Var, new l20(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // an0
    public final int N1() {
        return 0;
    }

    @Override // an0
    public final int O0() {
        return 352321535;
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // id2
    public final hw1 R() {
        return null;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // id2
    public final go8 R1() {
        return null;
    }

    @Override // u49
    public final void T() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // id2
    public final boolean T1(long j) {
        return false;
    }

    @Override // id2
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override // id2
    public final boolean X() {
        return false;
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override // id2
    public final boolean a0() {
        return false;
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // g1f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // id2
    public final boolean c() {
        return false;
    }

    @Override // s31
    public final void d(t31 t31Var, d31 d31Var, nt0 nt0Var, i62 i62Var) {
        t31Var.setInOutOffset(t31Var.getMeasuredHeight());
        i62Var.accept(Float.valueOf(t31Var.getTranslationY()));
        sza szaVar = new sza((Object) t31Var, t31.IN_OUT_OFFSET_Y, 0.0f);
        szaVar.m.a(0.8f);
        szaVar.m.b(400.0f);
        szaVar.a(new r31(t31Var, nt0Var, (byte) 0));
        szaVar.b(new q31(i62Var, t31Var, (byte) 1));
        szaVar.h();
        d31Var.run();
    }

    @Override // u49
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

    @Override // id2
    public final boolean g2(int i) {
        return false;
    }

    @Override // e79
    public final Object get() {
        return acf.a;
    }

    @Override // mw5
    public final lw5 h(ey3 ey3Var) {
        return new nw5(ey3Var);
    }

    @Override // id2
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override // id2
    public final boolean j() {
        return true;
    }

    @Override // an0
    public final int k0() {
        return 872415231;
    }

    @Override // id2
    public final zje k2() {
        return null;
    }

    @Override // an0
    public final int l() {
        return 1711276032;
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override // id2
    public final boolean n1() {
        return false;
    }

    @Override // id2
    public final /* synthetic */ boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        return new gng((jzg) vn2Var.b(jzg.class), (x84) vn2Var.b(x84.class));
    }

    @Override // an0
    public final float u1() {
        return 0.0f;
    }

    @Override // id2
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    @Override // id2
    public final String w(long j) {
        return null;
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override // id2
    public final int y0() {
        return 0;
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override // p5h
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // id2
    public final void J1() {
    }

    @Override // id2
    public final void b1() {
    }

    @Override // id2
    public final void d2() {
    }

    @Override // h7a
    public final void finish() {
    }

    @Override // id2
    public final void i2() {
    }

    @Override // id2
    public final void n() {
    }

    @Override // id2
    public final void s0() {
    }

    @Override // id2
    public final void t() {
    }

    @Override // id2
    public final void A(pd2 pd2Var) {
    }

    @Override // h7a
    public final void B(yi3 yi3Var) {
    }

    @Override // id2
    public final void D1(pd2 pd2Var) {
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
    }

    @Override // id2
    public final void H0(pd2 pd2Var) {
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
    }

    @Override // id2
    public final void P1(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
    }

    @Override // id2
    public final void W(int i) {
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
    }

    @Override // e50
    public final void a(String str) {
    }

    @Override // id2
    public final void c0(dc7 dc7Var) {
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
    }

    @Override // id2
    public final void d0(String str) {
    }

    @Override // h7a
    public final void e(float f2) {
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
    }

    @Override // id2
    public final void f1(pd2 pd2Var) {
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
    }

    @Override // id2
    public final void k1(pd2 pd2Var) {
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void S1(String str, String str2) {
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // e50
    public final void b(String str, Throwable th) {
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f2, float f3) {
    }

    @Override // id2
    public final void b2(pd2 pd2Var, float f2, float f3) {
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f2, float f3) {
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f2, float f3) {
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // id2
    public final void r0(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    @Override // id2
    public final void H(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
