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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eqd implements m28 {
    public int H;
    public int I;
    public TLRPC.TL_theme J;
    public boolean K;
    public String L;
    public String M;
    public TLRPC.InputFile N;
    public TLRPC.InputFile O;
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
    public aqd m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public eqd(eqd eqdVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = eqdVar.a;
        this.b = eqdVar.b;
        this.c = eqdVar.c;
        this.d = eqdVar.d;
        this.e = eqdVar.e;
        this.f = eqdVar.f;
        this.h = eqdVar.h;
        this.n = eqdVar.n;
        this.r = eqdVar.r;
        this.s = eqdVar.s;
        this.w = eqdVar.w;
        this.x = eqdVar.x;
        this.y = eqdVar.y;
        this.H = eqdVar.H;
        this.I = eqdVar.I;
        this.J = eqdVar.J;
        this.K = eqdVar.K;
        this.L = eqdVar.L;
        this.M = eqdVar.M;
        this.N = eqdVar.N;
        this.O = eqdVar.O;
        this.P = eqdVar.P;
        this.Q = eqdVar.Q;
        this.R = eqdVar.R;
        this.S = eqdVar.S;
        this.T = eqdVar.T;
        this.U = eqdVar.U;
        this.V = eqdVar.V;
        this.W = eqdVar.W;
        this.X = eqdVar.X;
        this.Y = eqdVar.Y;
        this.Z = eqdVar.Z;
        this.a0 = eqdVar.a0;
        this.b0 = eqdVar.b0;
        this.c0 = eqdVar.c0;
        this.d0 = eqdVar.d0;
        this.e0 = eqdVar.e0;
        this.f0 = eqdVar.f0;
        this.g0 = eqdVar.g0;
        this.j0 = eqdVar.j0;
        this.k0 = eqdVar.k0;
        this.l0 = eqdVar.l0;
        this.m0 = eqdVar.m0;
    }

    public static boolean a(dqd dqdVar, TLRPC.ThemeSettings themeSettings) {
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        String str;
        float f;
        TLRPC.WallPaperSettings wallPaperSettings;
        int intValue = themeSettings.message_colors.size() > 0 ? themeSettings.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue2 = themeSettings.message_colors.size() > 1 ? themeSettings.message_colors.get(1).intValue() | (-16777216) : 0;
        if (intValue == intValue2) {
            intValue2 = 0;
        }
        int intValue3 = themeSettings.message_colors.size() > 2 ? themeSettings.message_colors.get(2).intValue() | (-16777216) : 0;
        int intValue4 = themeSettings.message_colors.size() > 3 ? themeSettings.message_colors.get(3).intValue() | (-16777216) : 0;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null) {
            z = false;
            z2 = true;
            j = 0;
            j2 = 0;
            j3 = 0;
            i = 0;
            i2 = 0;
        } else {
            i = fqd.a1(wallPaperSettings.background_color);
            j = themeSettings.wallpaper.settings.second_background_color == 0 ? 4294967296L : fqd.a1(r11);
            j2 = themeSettings.wallpaper.settings.third_background_color == 0 ? 4294967296L : fqd.a1(r11);
            j3 = themeSettings.wallpaper.settings.fourth_background_color != 0 ? fqd.a1(r11) : 4294967296L;
            i2 = an.u1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                return (themeSettings.accent_color != dqdVar.c && themeSettings.outbox_accent_color == dqdVar.d && intValue == dqdVar.e && intValue2 == dqdVar.f && intValue3 == dqdVar.g && intValue4 == dqdVar.h && themeSettings.message_colors_animated == dqdVar.i && ((long) i) == dqdVar.j && j == dqdVar.k && j2 == dqdVar.l && j3 == dqdVar.m && i2 == dqdVar.n && TextUtils.equals(str, dqdVar.o) && ((double) Math.abs(f - dqdVar.p)) < 0.001d) ? z2 : z;
            }
        }
        str = null;
        f = 0.0f;
        if (themeSettings.accent_color != dqdVar.c) {
        }
    }

    public static eqd e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            eqd eqdVar = new eqd();
            eqdVar.a = jSONObject.getString("name");
            eqdVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                eqdVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                    eqdVar.J = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
            }
            if (jSONObject.has("loaded")) {
                eqdVar.K = jSONObject.getBoolean("loaded");
            }
            return eqdVar;
        } catch (Exception e) {
            lk4.g(e, true);
            return null;
        }
    }

    public static eqd f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        eqd eqdVar = new eqd();
        eqdVar.a = split[0];
        eqdVar.b = split[1];
        return eqdVar;
    }

    public static void g(dqd dqdVar, TLRPC.ThemeSettings themeSettings) {
        TLRPC.WallPaperSettings wallPaperSettings;
        dqdVar.c = themeSettings.accent_color;
        dqdVar.d = themeSettings.outbox_accent_color;
        dqdVar.e = themeSettings.message_colors.size() > 0 ? themeSettings.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue = themeSettings.message_colors.size() > 1 ? themeSettings.message_colors.get(1).intValue() | (-16777216) : 0;
        dqdVar.f = intValue;
        if (dqdVar.e == intValue) {
            dqdVar.f = 0;
        }
        dqdVar.g = themeSettings.message_colors.size() > 2 ? themeSettings.message_colors.get(2).intValue() | (-16777216) : 0;
        dqdVar.h = themeSettings.message_colors.size() > 3 ? themeSettings.message_colors.get(3).intValue() | (-16777216) : 0;
        dqdVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null) {
            return;
        }
        if (wallPaperSettings.background_color == 0) {
            dqdVar.j = 4294967296L;
        } else {
            dqdVar.j = fqd.a1(r0);
        }
        TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings2.flags & 16) == 0 || wallPaperSettings2.second_background_color != 0) {
            dqdVar.k = fqd.a1(wallPaperSettings2.second_background_color);
        } else {
            dqdVar.k = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings3.flags & 32) == 0 || wallPaperSettings3.third_background_color != 0) {
            dqdVar.l = fqd.a1(wallPaperSettings3.third_background_color);
        } else {
            dqdVar.l = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings4.flags & 64) == 0 || wallPaperSettings4.fourth_background_color != 0) {
            dqdVar.m = fqd.a1(wallPaperSettings4.fourth_background_color);
        } else {
            dqdVar.m = 4294967296L;
        }
        dqdVar.n = an.u1(themeSettings.wallpaper.settings.rotation, false);
        TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
        if ((wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) || !wallPaper2.pattern) {
            return;
        }
        dqdVar.o = wallPaper2.slug;
        TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
        dqdVar.p = wallPaperSettings5.intensity / 100.0f;
        dqdVar.q = wallPaperSettings5.motion;
    }

    public final boolean b(File file, String str) {
        int X0;
        try {
            Bitmap h1 = an.h1(an.M(640.0f), an.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = lu7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = an.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(pg0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = an.X0(i3, false);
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
            return w0f.c(h1, this.w != 0 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, new File(str));
        } catch (Throwable th) {
            lk4.g(th, true);
            return false;
        }
    }

    public final dqd c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            dqd dqdVar = (dqd) longSparseArray.get(j);
            if (dqdVar != null) {
                return dqdVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            dqd dqdVar2 = new dqd();
            g(dqdVar2, themeSettings);
            dqdVar2.b = this;
            dqdVar2.a = i2;
            dqdVar2.r = tL_theme;
            dqdVar2.t = i;
            longSparseArray.put(i2, dqdVar2);
            return dqdVar2;
        }
        dqd dqdVar3 = (dqd) this.g0.get(j);
        if (dqdVar3 != null) {
            return dqdVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        dqd dqdVar4 = new dqd();
        g(dqdVar4, themeSettings);
        dqdVar4.b = this;
        dqdVar4.a = i3;
        dqdVar4.r = tL_theme;
        dqdVar4.t = i;
        this.e0.put(i3, dqdVar4);
        this.f0.add(0, dqdVar4);
        fqd.J1(this);
        this.g0.put(j, dqdVar4);
        return dqdVar4;
    }

    public final dqd d(TLRPC.TL_theme tL_theme, int i, int i2) {
        if (tL_theme == null) {
            return null;
        }
        return c(tL_theme.id, i2 < tL_theme.settings.size() ? tL_theme.settings.get(i2) : null, tL_theme, i, false);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.a2;
        if (i == i3 || i == q28.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.J;
            if (tL_theme == null || tL_theme.document == null) {
                return;
            }
            if (str.equals(this.k0)) {
                this.k0 = null;
                Utilities.e.b(new yob(this, (File) objArr[1], (byte) 22));
                return;
            }
            if (str.equals(gk4.t(null, this.J.document))) {
                s();
                if (i == i3) {
                    File file = new File(this.b);
                    TLRPC.TL_theme tL_theme2 = this.J;
                    eqd j0 = fqd.j0(file, tL_theme2.title, tL_theme2);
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
                    trc trcVar = new trc();
                    TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                    tL_inputWallPaperSlug.slug = j0.e;
                    trcVar.wallpaper = tL_inputWallPaperSlug;
                    ConnectionsManager.getInstance(j0.I).sendRequest(trcVar, new z2b(this, j0, (byte) 16));
                }
            }
        }
    }

    public final String h(dqd dqdVar, boolean z) {
        String j;
        if (dqdVar == null) {
            dqdVar = i(false);
        }
        if (dqdVar == null) {
            String str = this.a;
            return (z ? jl4.q(str, "_wp_o") : jl4.q(str, "_wp")) + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("_");
            j = uwb.j(sb, dqdVar.a, "_wp_o");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            j = uwb.j(sb2, dqdVar.a, "_wp");
        }
        return j + Utilities.b.nextInt() + ".jpg";
    }

    public final dqd i(boolean z) {
        dqd dqdVar;
        if (this.f0 == null || (dqdVar = (dqd) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (!z) {
            return dqdVar;
        }
        int i = this.j0 + 1;
        this.j0 = i;
        dqd dqdVar2 = new dqd();
        dqdVar2.c = dqdVar.c;
        dqdVar2.d = dqdVar.d;
        dqdVar2.e = dqdVar.e;
        dqdVar2.f = dqdVar.f;
        dqdVar2.g = dqdVar.g;
        dqdVar2.h = dqdVar.h;
        dqdVar2.i = dqdVar.i;
        dqdVar2.j = dqdVar.j;
        dqdVar2.k = dqdVar.k;
        dqdVar2.l = dqdVar.l;
        dqdVar2.m = dqdVar.m;
        dqdVar2.n = dqdVar.n;
        dqdVar2.o = dqdVar.o;
        dqdVar2.p = dqdVar.p;
        dqdVar2.q = dqdVar.q;
        dqdVar2.b = this;
        aqd aqdVar = this.m0;
        if (aqdVar != null) {
            aqd aqdVar2 = new aqd();
            aqdVar2.a = "";
            aqdVar2.b = "";
            aqdVar2.c = "";
            aqdVar2.c = aqdVar.c;
            aqdVar2.d = aqdVar.d;
            aqdVar2.e = aqdVar.e;
            aqdVar2.f = aqdVar.f;
            aqdVar2.g = aqdVar.g;
            aqdVar2.h = aqdVar.h;
            aqdVar2.i = aqdVar.i;
            aqdVar2.j = aqdVar.j;
            aqdVar2.k = aqdVar.k;
            aqdVar2.p = this;
            aqdVar2.q = dqdVar2;
            if (TextUtils.isEmpty(aqdVar.a)) {
                aqdVar2.a = "";
            } else {
                try {
                    File e = w0f.e(aqdVar.a);
                    String h = aqdVar2.p.h(aqdVar2.q, false);
                    aqdVar2.a = h;
                    w0f.a(e, w0f.e(h));
                } catch (Exception e2) {
                    aqdVar2.a = "";
                    lk4.g(e2, true);
                }
            }
            if (TextUtils.isEmpty(aqdVar.b)) {
                aqdVar2.b = "";
            } else if (aqdVar.b.equals(aqdVar.a)) {
                aqdVar2.b = aqdVar2.a;
            } else {
                try {
                    File e3 = w0f.e(aqdVar.b);
                    String h2 = aqdVar2.p.h(aqdVar2.q, true);
                    aqdVar2.b = h2;
                    w0f.a(e3, w0f.e(h2));
                } catch (Exception e4) {
                    aqdVar2.b = "";
                    lk4.g(e4, true);
                }
            }
            dqdVar2.y = aqdVar2;
        }
        this.d0 = this.c0;
        dqdVar2.a = i;
        this.c0 = i;
        this.m0 = dqdVar2.y;
        this.e0.put(i, dqdVar2);
        this.f0.add(0, dqdVar2);
        fqd.J1(this);
        return dqdVar2;
    }

    public final int j(int i) {
        dqd dqdVar = (dqd) this.e0.get(i);
        if (dqdVar != null) {
            return dqdVar.c;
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
            return oo6.M0(2131743635, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return oo6.M0(2131743632, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return oo6.M0(2131743636, null);
        }
        if ("Day".equals(this.a)) {
            return oo6.M0(2131743631, null);
        }
        if ("Night".equals(this.a)) {
            return oo6.M0(2131743624, null);
        }
        TLRPC.TL_theme tL_theme = this.J;
        return tL_theme != null ? tL_theme.title : this.a;
    }

    public final int m() {
        if (this.W && this.c0 == fqd.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == fqd.n) {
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
            fqd.D(fqd.T0(new File(this.b), null, new String[1]), this);
        }
        return this.n0 == 1;
    }

    public final void p(SharedPreferences sharedPreferences, dqd dqdVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            aqd aqdVar = new aqd();
            aqdVar.a = jSONObject.getString("wall");
            aqdVar.b = jSONObject.getString("owall");
            aqdVar.d = jSONObject.getInt("pColor");
            aqdVar.e = jSONObject.getInt("pGrColor");
            aqdVar.f = jSONObject.optInt("pGrColor2");
            aqdVar.g = jSONObject.optInt("pGrColor3");
            aqdVar.h = jSONObject.getInt("pGrAngle");
            aqdVar.c = jSONObject.getString("wallSlug");
            aqdVar.i = jSONObject.getBoolean("wBlur");
            aqdVar.j = jSONObject.getBoolean("wMotion");
            aqdVar.k = (float) jSONObject.getDouble("pIntensity");
            aqdVar.p = this;
            aqdVar.q = dqdVar;
            if (dqdVar != null) {
                dqdVar.y = aqdVar;
            } else {
                this.m0 = aqdVar;
            }
            if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                aqdVar.c = "d";
            }
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList == null || arrayList.isEmpty()) {
            p(sharedPreferences, null, w50.k(new StringBuilder(), this.a, "_owp"));
            return;
        }
        int size = this.f0.size();
        for (int i = 0; i < size; i++) {
            dqd dqdVar = (dqd) this.f0.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            p(sharedPreferences, dqdVar, uwb.j(sb, dqdVar.a, "_owp"));
        }
    }

    public final void r() {
        this.K = true;
        this.X = false;
        fqd.x1(true, false);
        if (this == fqd.I && fqd.M == null) {
            fqd.K1(this, this == fqd.J, -1, null);
        }
    }

    public final void s() {
        q28.f(this.I).n(this, q28.a2);
        q28.f(this.I).n(this, q28.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            dqd dqdVar = new dqd();
            dqdVar.a = iArr8[i];
            if (fqd.k1(dqdVar)) {
                dqdVar.z = true;
            }
            dqdVar.c = iArr[i];
            dqdVar.b = this;
            dqdVar.e = iArr2[i];
            dqdVar.f = iArr3[i];
            long j = iArr4[i];
            dqdVar.j = j;
            boolean z = this.W;
            if (z && dqdVar.a == fqd.n) {
                dqdVar.j = 4294967296L;
            } else {
                dqdVar.j = j;
            }
            if (z && dqdVar.a == fqd.n) {
                dqdVar.k = 4294967296L;
            } else {
                dqdVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && dqdVar.a == fqd.n) {
                    dqdVar.l = 4294967296L;
                } else {
                    dqdVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && dqdVar.a == fqd.n) {
                    dqdVar.m = 4294967296L;
                } else {
                    dqdVar.m = iArr7[i];
                }
            }
            dqdVar.p = iArr10[i] / 100.0f;
            dqdVar.n = iArr9[i];
            dqdVar.o = strArr[i];
            if ((fqd.k1(dqdVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                dqdVar.e = -14316059;
                dqdVar.f = -12422433;
                dqdVar.g = -8304937;
                dqdVar.h = -6340950;
                if (this.a.equals("Night")) {
                    dqdVar.p = -0.57f;
                    dqdVar.j = -9666650L;
                    dqdVar.k = -13749173L;
                    dqdVar.l = -8883033L;
                    dqdVar.m = -13421992L;
                }
            }
            this.e0.put(dqdVar.a, dqdVar);
            this.f0.add(dqdVar);
        }
        this.b0 = ((dqd) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        dqd i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(aqd aqdVar) {
        if (this.m0 != aqdVar) {
            dqd i = i(false);
            aqd aqdVar2 = this.m0;
            if (aqdVar2 != null) {
                aqdVar2.a();
            }
            if (aqdVar != null) {
                aqdVar.q = i;
                aqdVar.p = this;
                aqdVar.c();
            }
            this.m0 = aqdVar;
            if (i != null) {
                i.y = aqdVar;
            }
        }
    }

    public eqd() {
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
