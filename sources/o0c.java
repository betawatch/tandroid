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
import org.telegram.tlgen.TLMethod_account_getWallPaper;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o0c implements tw7 {
    public int E;
    public int F;
    public TLRPC.TL_theme G;
    public boolean H;
    public String I;
    public String J;
    public TLRPC.InputFile K;
    public TLRPC.InputFile L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public byte W;
    public int X;
    public int Y;
    public int Z;
    public String a;
    public int a0;
    public String b;
    public SparseArray b0;
    public String c;
    public ArrayList c0;
    public String d;
    public LongSparseArray d0;
    public String e;
    public final LongSparseArray e0;
    public boolean f;
    public int f0;
    public int g0;
    public boolean h;
    public String h0;
    public String i0;
    public j0c j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public o0c(o0c o0cVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = o0cVar.a;
        this.b = o0cVar.b;
        this.c = o0cVar.c;
        this.d = o0cVar.d;
        this.e = o0cVar.e;
        this.f = o0cVar.f;
        this.h = o0cVar.h;
        this.n = o0cVar.n;
        this.r = o0cVar.r;
        this.s = o0cVar.s;
        this.w = o0cVar.w;
        this.x = o0cVar.x;
        this.y = o0cVar.y;
        this.E = o0cVar.E;
        this.F = o0cVar.F;
        this.G = o0cVar.G;
        this.H = o0cVar.H;
        this.I = o0cVar.I;
        this.J = o0cVar.J;
        this.K = o0cVar.K;
        this.L = o0cVar.L;
        this.M = o0cVar.M;
        this.N = o0cVar.N;
        this.O = o0cVar.O;
        this.P = o0cVar.P;
        this.Q = o0cVar.Q;
        this.R = o0cVar.R;
        this.S = o0cVar.S;
        this.T = o0cVar.T;
        this.U = o0cVar.U;
        this.V = o0cVar.V;
        this.W = o0cVar.W;
        this.X = o0cVar.X;
        this.Y = o0cVar.Y;
        this.Z = o0cVar.Z;
        this.a0 = o0cVar.a0;
        this.b0 = o0cVar.b0;
        this.c0 = o0cVar.c0;
        this.d0 = o0cVar.d0;
        this.g0 = o0cVar.g0;
        this.h0 = o0cVar.h0;
        this.i0 = o0cVar.i0;
        this.j0 = o0cVar.j0;
    }

    public static boolean a(n0c n0cVar, TLRPC.ThemeSettings themeSettings) {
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
            i = p0c.Z0(wallPaperSettings.background_color);
            j = themeSettings.wallpaper.settings.second_background_color == 0 ? 4294967296L : p0c.Z0(r11);
            j2 = themeSettings.wallpaper.settings.third_background_color == 0 ? 4294967296L : p0c.Z0(r11);
            j3 = themeSettings.wallpaper.settings.fourth_background_color != 0 ? p0c.Z0(r11) : 4294967296L;
            i2 = bm.u1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                return (themeSettings.accent_color != n0cVar.c && themeSettings.outbox_accent_color == n0cVar.d && intValue == n0cVar.e && intValue2 == n0cVar.f && intValue3 == n0cVar.g && intValue4 == n0cVar.h && themeSettings.message_colors_animated == n0cVar.i && ((long) i) == n0cVar.j && j == n0cVar.k && j2 == n0cVar.l && j3 == n0cVar.m && i2 == n0cVar.n && TextUtils.equals(str, n0cVar.o) && ((double) Math.abs(f - n0cVar.p)) < 0.001d) ? z2 : z;
            }
        }
        str = null;
        f = 0.0f;
        if (themeSettings.accent_color != n0cVar.c) {
        }
    }

    public static o0c e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            o0c o0cVar = new o0c();
            o0cVar.a = jSONObject.getString("name");
            o0cVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                o0cVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                    o0cVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
            }
            if (jSONObject.has("loaded")) {
                o0cVar.H = jSONObject.getBoolean("loaded");
            }
            return o0cVar;
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    public static o0c f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        o0c o0cVar = new o0c();
        o0cVar.a = split[0];
        o0cVar.b = split[1];
        return o0cVar;
    }

    public static void g(n0c n0cVar, TLRPC.ThemeSettings themeSettings) {
        TLRPC.WallPaperSettings wallPaperSettings;
        n0cVar.c = themeSettings.accent_color;
        n0cVar.d = themeSettings.outbox_accent_color;
        n0cVar.e = themeSettings.message_colors.size() > 0 ? themeSettings.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue = themeSettings.message_colors.size() > 1 ? themeSettings.message_colors.get(1).intValue() | (-16777216) : 0;
        n0cVar.f = intValue;
        if (n0cVar.e == intValue) {
            n0cVar.f = 0;
        }
        n0cVar.g = themeSettings.message_colors.size() > 2 ? themeSettings.message_colors.get(2).intValue() | (-16777216) : 0;
        n0cVar.h = themeSettings.message_colors.size() > 3 ? themeSettings.message_colors.get(3).intValue() | (-16777216) : 0;
        n0cVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null) {
            return;
        }
        if (wallPaperSettings.background_color == 0) {
            n0cVar.j = 4294967296L;
        } else {
            n0cVar.j = p0c.Z0(r0);
        }
        TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings2.flags & 16) == 0 || wallPaperSettings2.second_background_color != 0) {
            n0cVar.k = p0c.Z0(wallPaperSettings2.second_background_color);
        } else {
            n0cVar.k = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings3.flags & 32) == 0 || wallPaperSettings3.third_background_color != 0) {
            n0cVar.l = p0c.Z0(wallPaperSettings3.third_background_color);
        } else {
            n0cVar.l = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings4.flags & 64) == 0 || wallPaperSettings4.fourth_background_color != 0) {
            n0cVar.m = p0c.Z0(wallPaperSettings4.fourth_background_color);
        } else {
            n0cVar.m = 4294967296L;
        }
        n0cVar.n = bm.u1(themeSettings.wallpaper.settings.rotation, false);
        TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
        if ((wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) || !wallPaper2.pattern) {
            return;
        }
        n0cVar.o = wallPaper2.slug;
        TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
        n0cVar.p = wallPaperSettings5.intensity / 100.0f;
        n0cVar.q = wallPaperSettings5.motion;
    }

    public final boolean b(File file, String str) {
        int X0;
        try {
            Bitmap h1 = bm.h1(bm.M(640.0f), bm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = cp7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = bm.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(hf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = bm.X0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(X0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(h1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                h1 = createBitmap;
            }
            if (this.h) {
                h1 = Utilities.e(h1);
            }
            return o9d.c(h1, this.w != 0 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, new File(str));
        } catch (Throwable th) {
            zf4.g(th, true);
            return false;
        }
    }

    public final n0c c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            n0c n0cVar = (n0c) longSparseArray.get(j);
            if (n0cVar != null) {
                return n0cVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            n0c n0cVar2 = new n0c();
            g(n0cVar2, themeSettings);
            n0cVar2.b = this;
            n0cVar2.a = i2;
            n0cVar2.r = tL_theme;
            n0cVar2.t = i;
            longSparseArray.put(i2, n0cVar2);
            return n0cVar2;
        }
        n0c n0cVar3 = (n0c) this.d0.get(j);
        if (n0cVar3 != null) {
            return n0cVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        n0c n0cVar4 = new n0c();
        g(n0cVar4, themeSettings);
        n0cVar4.b = this;
        n0cVar4.a = i3;
        n0cVar4.r = tL_theme;
        n0cVar4.t = i;
        this.b0.put(i3, n0cVar4);
        this.c0.add(0, n0cVar4);
        p0c.I1(this);
        this.d0.put(j, n0cVar4);
        return n0cVar4;
    }

    public final n0c d(TLRPC.TL_theme tL_theme, int i, int i2) {
        if (tL_theme == null) {
            return null;
        }
        return c(tL_theme.id, i2 < tL_theme.settings.size() ? tL_theme.settings.get(i2) : null, tL_theme, i, false);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.a2;
        if (i == i3 || i == xw7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme == null || tL_theme.document == null) {
                return;
            }
            if (str.equals(this.h0)) {
                this.h0 = null;
                Utilities.e.b(new ijb((Object) this, objArr[1], (byte) 13));
                return;
            }
            if (str.equals(uf4.t(null, this.G.document))) {
                s();
                if (i == i3) {
                    File file = new File(this.b);
                    TLRPC.TL_theme tL_theme2 = this.G;
                    o0c j0 = p0c.j0(file, tL_theme2.title, tL_theme2);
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
                    this.E = j0.E;
                    this.i0 = j0.c;
                    TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                    TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                    tL_inputWallPaperSlug.slug = j0.e;
                    tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                    ConnectionsManager.getInstance(j0.F).sendRequest(tLMethod_account_getWallPaper, new nwa(this, j0, (byte) 17));
                }
            }
        }
    }

    public final String h(n0c n0cVar, boolean z) {
        String l;
        if (n0cVar == null) {
            n0cVar = i(false);
        }
        if (n0cVar == null) {
            String str = this.a;
            return (z ? ho4.o(str, "_wp_o") : ho4.o(str, "_wp")) + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("_");
            l = nu9.l(sb, n0cVar.a, "_wp_o");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            l = nu9.l(sb2, n0cVar.a, "_wp");
        }
        return l + Utilities.b.nextInt() + ".jpg";
    }

    public final n0c i(boolean z) {
        n0c n0cVar;
        if (this.c0 == null || (n0cVar = (n0c) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (!z) {
            return n0cVar;
        }
        int i = this.g0 + 1;
        this.g0 = i;
        n0c n0cVar2 = new n0c();
        n0cVar2.c = n0cVar.c;
        n0cVar2.d = n0cVar.d;
        n0cVar2.e = n0cVar.e;
        n0cVar2.f = n0cVar.f;
        n0cVar2.g = n0cVar.g;
        n0cVar2.h = n0cVar.h;
        n0cVar2.i = n0cVar.i;
        n0cVar2.j = n0cVar.j;
        n0cVar2.k = n0cVar.k;
        n0cVar2.l = n0cVar.l;
        n0cVar2.m = n0cVar.m;
        n0cVar2.n = n0cVar.n;
        n0cVar2.o = n0cVar.o;
        n0cVar2.p = n0cVar.p;
        n0cVar2.q = n0cVar.q;
        n0cVar2.b = this;
        j0c j0cVar = this.j0;
        if (j0cVar != null) {
            j0c j0cVar2 = new j0c();
            j0cVar2.a = "";
            j0cVar2.b = "";
            j0cVar2.c = "";
            j0cVar2.c = j0cVar.c;
            j0cVar2.d = j0cVar.d;
            j0cVar2.e = j0cVar.e;
            j0cVar2.f = j0cVar.f;
            j0cVar2.g = j0cVar.g;
            j0cVar2.h = j0cVar.h;
            j0cVar2.i = j0cVar.i;
            j0cVar2.j = j0cVar.j;
            j0cVar2.k = j0cVar.k;
            j0cVar2.p = this;
            j0cVar2.q = n0cVar2;
            if (TextUtils.isEmpty(j0cVar.a)) {
                j0cVar2.a = "";
            } else {
                try {
                    File e = o9d.e(j0cVar.a);
                    String h = j0cVar2.p.h(j0cVar2.q, false);
                    j0cVar2.a = h;
                    o9d.a(e, o9d.e(h));
                } catch (Exception e2) {
                    j0cVar2.a = "";
                    zf4.g(e2, true);
                }
            }
            if (TextUtils.isEmpty(j0cVar.b)) {
                j0cVar2.b = "";
            } else if (j0cVar.b.equals(j0cVar.a)) {
                j0cVar2.b = j0cVar2.a;
            } else {
                try {
                    File e3 = o9d.e(j0cVar.b);
                    String h2 = j0cVar2.p.h(j0cVar2.q, true);
                    j0cVar2.b = h2;
                    o9d.a(e3, o9d.e(h2));
                } catch (Exception e4) {
                    j0cVar2.b = "";
                    zf4.g(e4, true);
                }
            }
            n0cVar2.y = j0cVar2;
        }
        this.a0 = this.Z;
        n0cVar2.a = i;
        this.Z = i;
        this.j0 = n0cVar2.y;
        this.b0.put(i, n0cVar2);
        this.c0.add(0, n0cVar2);
        p0c.I1(this);
        return n0cVar2;
    }

    public final int j(int i) {
        n0c n0cVar = (n0c) this.b0.get(i);
        if (n0cVar != null) {
            return n0cVar.c;
        }
        return 0;
    }

    public final String k() {
        if (this.G == null) {
            return this.a;
        }
        return "remote" + this.G.id;
    }

    public final String l() {
        if ("Blue".equals(this.a)) {
            return wi6.M0(2131743663, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return wi6.M0(2131743660, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return wi6.M0(2131743664, null);
        }
        if ("Day".equals(this.a)) {
            return wi6.M0(2131743659, null);
        }
        if ("Night".equals(this.a)) {
            return wi6.M0(2131743652, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        return tL_theme != null ? tL_theme.title : this.a;
    }

    public final int m() {
        if (this.T && this.Z == p0c.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == p0c.n) {
            return -983328;
        }
        return this.S;
    }

    public final boolean o() {
        int i = this.k0;
        if (i != -1) {
            return i == 1;
        }
        if ("Dark Blue".equals(this.a) || "Night".equals(this.a)) {
            this.k0 = 1;
        } else if ("Blue".equals(this.a) || "Arctic Blue".equals(this.a) || "Day".equals(this.a)) {
            this.k0 = 0;
        }
        if (this.k0 == -1) {
            p0c.D(p0c.S0(new File(this.b), null, new String[1]), this);
        }
        return this.k0 == 1;
    }

    public final void p(SharedPreferences sharedPreferences, n0c n0cVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            j0c j0cVar = new j0c();
            j0cVar.a = jSONObject.getString("wall");
            j0cVar.b = jSONObject.getString("owall");
            j0cVar.d = jSONObject.getInt("pColor");
            j0cVar.e = jSONObject.getInt("pGrColor");
            j0cVar.f = jSONObject.optInt("pGrColor2");
            j0cVar.g = jSONObject.optInt("pGrColor3");
            j0cVar.h = jSONObject.getInt("pGrAngle");
            j0cVar.c = jSONObject.getString("wallSlug");
            j0cVar.i = jSONObject.getBoolean("wBlur");
            j0cVar.j = jSONObject.getBoolean("wMotion");
            j0cVar.k = (float) jSONObject.getDouble("pIntensity");
            j0cVar.p = this;
            j0cVar.q = n0cVar;
            if (n0cVar != null) {
                n0cVar.y = j0cVar;
            } else {
                this.j0 = j0cVar;
            }
            if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                j0cVar.c = "d";
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList == null || arrayList.isEmpty()) {
            p(sharedPreferences, null, o40.l(new StringBuilder(), this.a, "_owp"));
            return;
        }
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            n0c n0cVar = (n0c) this.c0.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            p(sharedPreferences, n0cVar, nu9.l(sb, n0cVar.a, "_owp"));
        }
    }

    public final void r() {
        this.H = true;
        this.U = false;
        p0c.w1(true, false);
        if (this == p0c.I && p0c.M == null) {
            p0c.J1(this, this == p0c.J, -1, null);
        }
    }

    public final void s() {
        xw7.f(this.F).n(this, xw7.a2);
        xw7.f(this.F).n(this, xw7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            n0c n0cVar = new n0c();
            n0cVar.a = iArr8[i];
            if (p0c.j1(n0cVar)) {
                n0cVar.z = true;
            }
            n0cVar.c = iArr[i];
            n0cVar.b = this;
            n0cVar.e = iArr2[i];
            n0cVar.f = iArr3[i];
            long j = iArr4[i];
            n0cVar.j = j;
            boolean z = this.T;
            if (z && n0cVar.a == p0c.n) {
                n0cVar.j = 4294967296L;
            } else {
                n0cVar.j = j;
            }
            if (z && n0cVar.a == p0c.n) {
                n0cVar.k = 4294967296L;
            } else {
                n0cVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && n0cVar.a == p0c.n) {
                    n0cVar.l = 4294967296L;
                } else {
                    n0cVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && n0cVar.a == p0c.n) {
                    n0cVar.m = 4294967296L;
                } else {
                    n0cVar.m = iArr7[i];
                }
            }
            n0cVar.p = iArr10[i] / 100.0f;
            n0cVar.n = iArr9[i];
            n0cVar.o = strArr[i];
            if ((p0c.j1(n0cVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                n0cVar.e = -14316059;
                n0cVar.f = -12422433;
                n0cVar.g = -8304937;
                n0cVar.h = -6340950;
                if (this.a.equals("Night")) {
                    n0cVar.p = -0.57f;
                    n0cVar.j = -9666650L;
                    n0cVar.k = -13749173L;
                    n0cVar.l = -8883033L;
                    n0cVar.m = -13421992L;
                }
            }
            this.b0.put(n0cVar.a, n0cVar);
            this.c0.add(n0cVar);
        }
        this.Y = ((n0c) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        n0c i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(j0c j0cVar) {
        if (this.j0 != j0cVar) {
            n0c i = i(false);
            j0c j0cVar2 = this.j0;
            if (j0cVar2 != null) {
                j0cVar2.a();
            }
            if (j0cVar != null) {
                j0cVar.q = i;
                j0cVar.p = this;
                j0cVar.c();
            }
            this.j0 = j0cVar;
            if (i != null) {
                i.y = j0cVar;
            }
        }
    }

    public o0c() {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
    }
}
