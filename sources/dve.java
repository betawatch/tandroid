// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dve implements fq7 {
    public int H;
    public int I;
    public i1d J;
    public boolean K;
    public String L;
    public String M;
    public qzb N;
    public qzb O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public byte Z;
    public String a;
    public int a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public int d0;
    public String e;
    public SparseArray e0;
    public boolean f;
    public ArrayList f0;
    public LongSparseArray g0;
    public boolean h;
    public final LongSparseArray h0;
    public int i0;
    public int j0;
    public String k0;
    public String l0;
    public zue m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public dve(dve dveVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = dveVar.a;
        this.b = dveVar.b;
        this.c = dveVar.c;
        this.d = dveVar.d;
        this.e = dveVar.e;
        this.f = dveVar.f;
        this.h = dveVar.h;
        this.n = dveVar.n;
        this.r = dveVar.r;
        this.s = dveVar.s;
        this.w = dveVar.w;
        this.x = dveVar.x;
        this.y = dveVar.y;
        this.H = dveVar.H;
        this.I = dveVar.I;
        this.J = dveVar.J;
        this.K = dveVar.K;
        this.L = dveVar.L;
        this.M = dveVar.M;
        this.N = dveVar.N;
        this.O = dveVar.O;
        this.P = dveVar.P;
        this.Q = dveVar.Q;
        this.R = dveVar.R;
        this.S = dveVar.S;
        this.T = dveVar.T;
        this.U = dveVar.U;
        this.V = dveVar.V;
        this.W = dveVar.W;
        this.X = dveVar.X;
        this.Y = dveVar.Y;
        this.Z = dveVar.Z;
        this.a0 = dveVar.a0;
        this.b0 = dveVar.b0;
        this.c0 = dveVar.c0;
        this.d0 = dveVar.d0;
        this.e0 = dveVar.e0;
        this.f0 = dveVar.f0;
        this.g0 = dveVar.g0;
        this.j0 = dveVar.j0;
        this.k0 = dveVar.k0;
        this.l0 = dveVar.l0;
        this.m0 = dveVar.m0;
    }

    public static boolean a(cve cveVar, j1d j1dVar) {
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        String str;
        float f;
        nbd nbdVar;
        int intValue = j1dVar.message_colors.size() > 0 ? j1dVar.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue2 = j1dVar.message_colors.size() > 1 ? j1dVar.message_colors.get(1).intValue() | (-16777216) : 0;
        if (intValue == intValue2) {
            intValue2 = 0;
        }
        int intValue3 = j1dVar.message_colors.size() > 2 ? j1dVar.message_colors.get(2).intValue() | (-16777216) : 0;
        int intValue4 = j1dVar.message_colors.size() > 3 ? j1dVar.message_colors.get(3).intValue() | (-16777216) : 0;
        mbd mbdVar = j1dVar.wallpaper;
        if (mbdVar == null || (nbdVar = mbdVar.settings) == null) {
            z = false;
            z2 = true;
            j = 0;
            j2 = 0;
            j3 = 0;
            i = 0;
            i2 = 0;
        } else {
            i = eve.a1(nbdVar.background_color);
            j = j1dVar.wallpaper.settings.second_background_color == 0 ? 4294967296L : eve.a1(r11);
            j2 = j1dVar.wallpaper.settings.third_background_color == 0 ? 4294967296L : eve.a1(r11);
            j3 = j1dVar.wallpaper.settings.fourth_background_color != 0 ? eve.a1(r11) : 4294967296L;
            i2 = pm.u1(j1dVar.wallpaper.settings.rotation, false);
            z = false;
            mbd mbdVar2 = j1dVar.wallpaper;
            z2 = true;
            if (!(mbdVar2 instanceof rbd) && mbdVar2.pattern) {
                str = mbdVar2.slug;
                f = mbdVar2.settings.intensity / 100.0f;
                return (j1dVar.accent_color != cveVar.c && j1dVar.outbox_accent_color == cveVar.d && intValue == cveVar.e && intValue2 == cveVar.f && intValue3 == cveVar.g && intValue4 == cveVar.h && j1dVar.message_colors_animated == cveVar.i && ((long) i) == cveVar.j && j == cveVar.k && j2 == cveVar.l && j3 == cveVar.m && i2 == cveVar.n && TextUtils.equals(str, cveVar.o) && ((double) Math.abs(f - cveVar.p)) < 0.001d) ? z2 : z;
            }
        }
        str = null;
        f = 0.0f;
        if (j1dVar.accent_color != cveVar.c) {
        }
    }

    public static dve e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            dve dveVar = new dve();
            dveVar.a = jSONObject.getString("name");
            dveVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                dveVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(jSONObject.getString("info")));
                    dveVar.J = i1d.a(serializedData, serializedData.readInt32(true), true);
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
            if (jSONObject.has("loaded")) {
                dveVar.K = jSONObject.getBoolean("loaded");
            }
            return dveVar;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public static dve f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        dve dveVar = new dve();
        dveVar.a = split[0];
        dveVar.b = split[1];
        return dveVar;
    }

    public static void g(cve cveVar, j1d j1dVar) {
        nbd nbdVar;
        cveVar.c = j1dVar.accent_color;
        cveVar.d = j1dVar.outbox_accent_color;
        cveVar.e = j1dVar.message_colors.size() > 0 ? j1dVar.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue = j1dVar.message_colors.size() > 1 ? j1dVar.message_colors.get(1).intValue() | (-16777216) : 0;
        cveVar.f = intValue;
        if (cveVar.e == intValue) {
            cveVar.f = 0;
        }
        cveVar.g = j1dVar.message_colors.size() > 2 ? j1dVar.message_colors.get(2).intValue() | (-16777216) : 0;
        cveVar.h = j1dVar.message_colors.size() > 3 ? j1dVar.message_colors.get(3).intValue() | (-16777216) : 0;
        cveVar.i = j1dVar.message_colors_animated;
        mbd mbdVar = j1dVar.wallpaper;
        if (mbdVar == null || (nbdVar = mbdVar.settings) == null) {
            return;
        }
        if (nbdVar.background_color == 0) {
            cveVar.j = 4294967296L;
        } else {
            cveVar.j = eve.a1(r0);
        }
        nbd nbdVar2 = j1dVar.wallpaper.settings;
        if ((nbdVar2.flags & 16) == 0 || nbdVar2.second_background_color != 0) {
            cveVar.k = eve.a1(nbdVar2.second_background_color);
        } else {
            cveVar.k = 4294967296L;
        }
        nbd nbdVar3 = j1dVar.wallpaper.settings;
        if ((nbdVar3.flags & 32) == 0 || nbdVar3.third_background_color != 0) {
            cveVar.l = eve.a1(nbdVar3.third_background_color);
        } else {
            cveVar.l = 4294967296L;
        }
        nbd nbdVar4 = j1dVar.wallpaper.settings;
        if ((nbdVar4.flags & 64) == 0 || nbdVar4.fourth_background_color != 0) {
            cveVar.m = eve.a1(nbdVar4.fourth_background_color);
        } else {
            cveVar.m = 4294967296L;
        }
        cveVar.n = pm.u1(j1dVar.wallpaper.settings.rotation, false);
        mbd mbdVar2 = j1dVar.wallpaper;
        if ((mbdVar2 instanceof rbd) || !mbdVar2.pattern) {
            return;
        }
        cveVar.o = mbdVar2.slug;
        nbd nbdVar5 = mbdVar2.settings;
        cveVar.p = nbdVar5.intensity / 100.0f;
        cveVar.q = nbdVar5.motion;
    }

    public final boolean b(File file, String str) {
        int X0;
        try {
            Bitmap h1 = pm.h1(pm.M(640.0f), pm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = gi7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = pm.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(pf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = pm.X0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(X0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.H / 100.0f) * 255.0f));
                canvas.drawBitmap(h1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                h1 = createBitmap;
            }
            if (this.h) {
                h1 = Utilities.e(h1);
            }
            return h4g.c(h1, this.w != 0 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, new File(str));
        } catch (Throwable th) {
            xc4.g(th, true);
            return false;
        }
    }

    public final cve c(long j, j1d j1dVar, i1d i1dVar, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            cve cveVar = (cve) longSparseArray.get(j);
            if (cveVar != null) {
                return cveVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            cve cveVar2 = new cve();
            g(cveVar2, j1dVar);
            cveVar2.b = this;
            cveVar2.a = i2;
            cveVar2.r = i1dVar;
            cveVar2.t = i;
            longSparseArray.put(i2, cveVar2);
            return cveVar2;
        }
        cve cveVar3 = (cve) this.g0.get(j);
        if (cveVar3 != null) {
            return cveVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        cve cveVar4 = new cve();
        g(cveVar4, j1dVar);
        cveVar4.b = this;
        cveVar4.a = i3;
        cveVar4.r = i1dVar;
        cveVar4.t = i;
        this.e0.put(i3, cveVar4);
        this.f0.add(0, cveVar4);
        eve.J1(this);
        this.g0.put(j, cveVar4);
        return cveVar4;
    }

    public final cve d(i1d i1dVar, int i, int i2) {
        if (i1dVar == null) {
            return null;
        }
        return c(i1dVar.id, i2 < i1dVar.settings.size() ? i1dVar.settings.get(i2) : null, i1dVar, i, false);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.a2;
        if (i == i3 || i == jq7.b2) {
            String str = (String) objArr[0];
            i1d i1dVar = this.J;
            if (i1dVar == null || i1dVar.document == null) {
                return;
            }
            if (str.equals(this.k0)) {
                this.k0 = null;
                Utilities.e.b(new l3b(this, (File) objArr[1], (byte) 27));
                return;
            }
            if (str.equals(sc4.t(null, this.J.document))) {
                s();
                if (i == i3) {
                    File file = new File(this.b);
                    i1d i1dVar2 = this.J;
                    dve j0 = eve.j0(file, i1dVar2.title, i1dVar2);
                    if (j0 == null || j0.c == null || new File(j0.c).exists()) {
                        r();
                        return;
                    }
                    this.r = j0.r;
                    this.s = j0.s;
                    this.w = j0.w;
                    this.x = j0.x;
                    this.y = j0.y;
                    this.h = j0.h;
                    this.H = j0.H;
                    this.l0 = j0.c;
                    ixd ixdVar = new ixd();
                    q6c q6cVar = new q6c();
                    q6cVar.slug = j0.e;
                    ixdVar.wallpaper = q6cVar;
                    ConnectionsManager.getInstance(j0.I).sendRequest(ixdVar, new fja(this, j0, (byte) 17));
                }
            }
        }
    }

    public final String h(cve cveVar, boolean z) {
        String k;
        if (cveVar == null) {
            cveVar = i(false);
        }
        if (cveVar == null) {
            String str = this.a;
            return (z ? vd4.r(str, "_wp_o") : vd4.r(str, "_wp")) + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("_");
            k = dja.k(sb, cveVar.a, "_wp_o");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            k = dja.k(sb2, cveVar.a, "_wp");
        }
        return k + Utilities.b.nextInt() + ".jpg";
    }

    public final cve i(boolean z) {
        cve cveVar;
        if (this.f0 == null || (cveVar = (cve) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (!z) {
            return cveVar;
        }
        int i = this.j0 + 1;
        this.j0 = i;
        cve cveVar2 = new cve();
        cveVar2.c = cveVar.c;
        cveVar2.d = cveVar.d;
        cveVar2.e = cveVar.e;
        cveVar2.f = cveVar.f;
        cveVar2.g = cveVar.g;
        cveVar2.h = cveVar.h;
        cveVar2.i = cveVar.i;
        cveVar2.j = cveVar.j;
        cveVar2.k = cveVar.k;
        cveVar2.l = cveVar.l;
        cveVar2.m = cveVar.m;
        cveVar2.n = cveVar.n;
        cveVar2.o = cveVar.o;
        cveVar2.p = cveVar.p;
        cveVar2.q = cveVar.q;
        cveVar2.b = this;
        zue zueVar = this.m0;
        if (zueVar != null) {
            zue zueVar2 = new zue();
            zueVar2.a = "";
            zueVar2.b = "";
            zueVar2.c = "";
            zueVar2.c = zueVar.c;
            zueVar2.d = zueVar.d;
            zueVar2.e = zueVar.e;
            zueVar2.f = zueVar.f;
            zueVar2.g = zueVar.g;
            zueVar2.h = zueVar.h;
            zueVar2.i = zueVar.i;
            zueVar2.j = zueVar.j;
            zueVar2.k = zueVar.k;
            zueVar2.p = this;
            zueVar2.q = cveVar2;
            if (TextUtils.isEmpty(zueVar.a)) {
                zueVar2.a = "";
            } else {
                try {
                    File e = h4g.e(zueVar.a);
                    String h = zueVar2.p.h(zueVar2.q, false);
                    zueVar2.a = h;
                    h4g.a(e, h4g.e(h));
                } catch (Exception e2) {
                    zueVar2.a = "";
                    xc4.g(e2, true);
                }
            }
            if (TextUtils.isEmpty(zueVar.b)) {
                zueVar2.b = "";
            } else if (zueVar.b.equals(zueVar.a)) {
                zueVar2.b = zueVar2.a;
            } else {
                try {
                    File e3 = h4g.e(zueVar.b);
                    String h2 = zueVar2.p.h(zueVar2.q, true);
                    zueVar2.b = h2;
                    h4g.a(e3, h4g.e(h2));
                } catch (Exception e4) {
                    zueVar2.b = "";
                    xc4.g(e4, true);
                }
            }
            cveVar2.y = zueVar2;
        }
        this.d0 = this.c0;
        cveVar2.a = i;
        this.c0 = i;
        this.m0 = cveVar2.y;
        this.e0.put(i, cveVar2);
        this.f0.add(0, cveVar2);
        eve.J1(this);
        return cveVar2;
    }

    public final int j(int i) {
        cve cveVar = (cve) this.e0.get(i);
        if (cveVar != null) {
            return cveVar.c;
        }
        return 0;
    }

    public final String k() {
        if (this.J == null) {
            return this.a;
        }
        return "remote" + this.J.id;
    }

    public final String l() {
        if ("Blue".equals(this.a)) {
            return md6.M0(2131743537, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return md6.M0(2131743534, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return md6.M0(2131743538, null);
        }
        if ("Day".equals(this.a)) {
            return md6.M0(2131743533, null);
        }
        if ("Night".equals(this.a)) {
            return md6.M0(2131743526, null);
        }
        i1d i1dVar = this.J;
        return i1dVar != null ? i1dVar.title : this.a;
    }

    public final int m() {
        if (this.W && this.c0 == eve.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == eve.n) {
            return -983328;
        }
        return this.V;
    }

    public final boolean o() {
        int i = this.n0;
        if (i != -1) {
            return i == 1;
        }
        if ("Dark Blue".equals(this.a) || "Night".equals(this.a)) {
            this.n0 = 1;
        } else if ("Blue".equals(this.a) || "Arctic Blue".equals(this.a) || "Day".equals(this.a)) {
            this.n0 = 0;
        }
        if (this.n0 == -1) {
            eve.D(eve.T0(new File(this.b), null, new String[1]), this);
        }
        return this.n0 == 1;
    }

    public final void p(SharedPreferences sharedPreferences, cve cveVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            zue zueVar = new zue();
            zueVar.a = jSONObject.getString("wall");
            zueVar.b = jSONObject.getString("owall");
            zueVar.d = jSONObject.getInt("pColor");
            zueVar.e = jSONObject.getInt("pGrColor");
            zueVar.f = jSONObject.optInt("pGrColor2");
            zueVar.g = jSONObject.optInt("pGrColor3");
            zueVar.h = jSONObject.getInt("pGrAngle");
            zueVar.c = jSONObject.getString("wallSlug");
            zueVar.i = jSONObject.getBoolean("wBlur");
            zueVar.j = jSONObject.getBoolean("wMotion");
            zueVar.k = (float) jSONObject.getDouble("pIntensity");
            zueVar.p = this;
            zueVar.q = cveVar;
            if (cveVar != null) {
                cveVar.y = zueVar;
            } else {
                this.m0 = zueVar;
            }
            if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                zueVar.c = "d";
            }
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList == null || arrayList.isEmpty()) {
            p(sharedPreferences, null, b50.k(new StringBuilder(), this.a, "_owp"));
            return;
        }
        int size = this.f0.size();
        for (int i = 0; i < size; i++) {
            cve cveVar = (cve) this.f0.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            p(sharedPreferences, cveVar, dja.k(sb, cveVar.a, "_owp"));
        }
    }

    public final void r() {
        this.K = true;
        this.X = false;
        eve.x1(true, false);
        if (this == eve.I && eve.M == null) {
            eve.K1(this, this == eve.J, -1, null);
        }
    }

    public final void s() {
        jq7.f(this.I).n(this, jq7.a2);
        jq7.f(this.I).n(this, jq7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            cve cveVar = new cve();
            cveVar.a = iArr8[i];
            if (eve.k1(cveVar)) {
                cveVar.z = true;
            }
            cveVar.c = iArr[i];
            cveVar.b = this;
            cveVar.e = iArr2[i];
            cveVar.f = iArr3[i];
            long j = iArr4[i];
            cveVar.j = j;
            boolean z = this.W;
            if (z && cveVar.a == eve.n) {
                cveVar.j = 4294967296L;
            } else {
                cveVar.j = j;
            }
            if (z && cveVar.a == eve.n) {
                cveVar.k = 4294967296L;
            } else {
                cveVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && cveVar.a == eve.n) {
                    cveVar.l = 4294967296L;
                } else {
                    cveVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && cveVar.a == eve.n) {
                    cveVar.m = 4294967296L;
                } else {
                    cveVar.m = iArr7[i];
                }
            }
            cveVar.p = iArr10[i] / 100.0f;
            cveVar.n = iArr9[i];
            cveVar.o = strArr[i];
            if ((eve.k1(cveVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                cveVar.e = -14316059;
                cveVar.f = -12422433;
                cveVar.g = -8304937;
                cveVar.h = -6340950;
                if (this.a.equals("Night")) {
                    cveVar.p = -0.57f;
                    cveVar.j = -9666650L;
                    cveVar.k = -13749173L;
                    cveVar.l = -8883033L;
                    cveVar.m = -13421992L;
                }
            }
            this.e0.put(cveVar.a, cveVar);
            this.f0.add(cveVar);
        }
        this.b0 = ((cve) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        cve i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(zue zueVar) {
        if (this.m0 != zueVar) {
            cve i = i(false);
            zue zueVar2 = this.m0;
            if (zueVar2 != null) {
                zueVar2.a();
            }
            if (zueVar != null) {
                zueVar.q = i;
                zueVar.p = this;
                zueVar.c();
            }
            this.m0 = zueVar;
            if (i != null) {
                i.y = zueVar;
            }
        }
    }

    public dve() {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
    }
}
