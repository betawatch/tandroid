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
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class btb implements jr7 {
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
    public xsb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public btb(btb btbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = btbVar.a;
        this.b = btbVar.b;
        this.c = btbVar.c;
        this.d = btbVar.d;
        this.e = btbVar.e;
        this.f = btbVar.f;
        this.h = btbVar.h;
        this.n = btbVar.n;
        this.r = btbVar.r;
        this.s = btbVar.s;
        this.w = btbVar.w;
        this.x = btbVar.x;
        this.y = btbVar.y;
        this.E = btbVar.E;
        this.F = btbVar.F;
        this.G = btbVar.G;
        this.H = btbVar.H;
        this.I = btbVar.I;
        this.J = btbVar.J;
        this.K = btbVar.K;
        this.L = btbVar.L;
        this.M = btbVar.M;
        this.N = btbVar.N;
        this.O = btbVar.O;
        this.P = btbVar.P;
        this.Q = btbVar.Q;
        this.R = btbVar.R;
        this.S = btbVar.S;
        this.T = btbVar.T;
        this.U = btbVar.U;
        this.V = btbVar.V;
        this.W = btbVar.W;
        this.X = btbVar.X;
        this.Y = btbVar.Y;
        this.Z = btbVar.Z;
        this.a0 = btbVar.a0;
        this.b0 = btbVar.b0;
        this.c0 = btbVar.c0;
        this.d0 = btbVar.d0;
        this.g0 = btbVar.g0;
        this.h0 = btbVar.h0;
        this.i0 = btbVar.i0;
        this.j0 = btbVar.j0;
    }

    public static boolean a(atb atbVar, TLRPC.ThemeSettings themeSettings) {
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
            i = ctb.Y0(wallPaperSettings.background_color);
            j = themeSettings.wallpaper.settings.second_background_color == 0 ? 4294967296L : ctb.Y0(r11);
            j2 = themeSettings.wallpaper.settings.third_background_color == 0 ? 4294967296L : ctb.Y0(r11);
            j3 = themeSettings.wallpaper.settings.fourth_background_color != 0 ? ctb.Y0(r11) : 4294967296L;
            i2 = gl.r1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                return (themeSettings.accent_color != atbVar.c && themeSettings.outbox_accent_color == atbVar.d && intValue == atbVar.e && intValue2 == atbVar.f && intValue3 == atbVar.g && intValue4 == atbVar.h && themeSettings.message_colors_animated == atbVar.i && ((long) i) == atbVar.j && j == atbVar.k && j2 == atbVar.l && j3 == atbVar.m && i2 == atbVar.n && TextUtils.equals(str, atbVar.o) && ((double) Math.abs(f - atbVar.p)) < 0.001d) ? z2 : z;
            }
        }
        str = null;
        f = 0.0f;
        if (themeSettings.accent_color != atbVar.c) {
        }
    }

    public static btb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            btb btbVar = new btb();
            btbVar.a = jSONObject.getString("name");
            btbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                btbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                    btbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                } catch (Throwable th) {
                    ae4.g(th, true);
                }
            }
            if (jSONObject.has("loaded")) {
                btbVar.H = jSONObject.getBoolean("loaded");
            }
            return btbVar;
        } catch (Exception e) {
            ae4.g(e, true);
            return null;
        }
    }

    public static btb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        btb btbVar = new btb();
        btbVar.a = split[0];
        btbVar.b = split[1];
        return btbVar;
    }

    public static void g(atb atbVar, TLRPC.ThemeSettings themeSettings) {
        TLRPC.WallPaperSettings wallPaperSettings;
        atbVar.c = themeSettings.accent_color;
        atbVar.d = themeSettings.outbox_accent_color;
        atbVar.e = themeSettings.message_colors.size() > 0 ? themeSettings.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue = themeSettings.message_colors.size() > 1 ? themeSettings.message_colors.get(1).intValue() | (-16777216) : 0;
        atbVar.f = intValue;
        if (atbVar.e == intValue) {
            atbVar.f = 0;
        }
        atbVar.g = themeSettings.message_colors.size() > 2 ? themeSettings.message_colors.get(2).intValue() | (-16777216) : 0;
        atbVar.h = themeSettings.message_colors.size() > 3 ? themeSettings.message_colors.get(3).intValue() | (-16777216) : 0;
        atbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null) {
            return;
        }
        if (wallPaperSettings.background_color == 0) {
            atbVar.j = 4294967296L;
        } else {
            atbVar.j = ctb.Y0(r0);
        }
        TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings2.flags & 16) == 0 || wallPaperSettings2.second_background_color != 0) {
            atbVar.k = ctb.Y0(wallPaperSettings2.second_background_color);
        } else {
            atbVar.k = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings3.flags & 32) == 0 || wallPaperSettings3.third_background_color != 0) {
            atbVar.l = ctb.Y0(wallPaperSettings3.third_background_color);
        } else {
            atbVar.l = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings4.flags & 64) == 0 || wallPaperSettings4.fourth_background_color != 0) {
            atbVar.m = ctb.Y0(wallPaperSettings4.fourth_background_color);
        } else {
            atbVar.m = 4294967296L;
        }
        atbVar.n = gl.r1(themeSettings.wallpaper.settings.rotation, false);
        TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
        if ((wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) || !wallPaper2.pattern) {
            return;
        }
        atbVar.o = wallPaper2.slug;
        TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
        atbVar.p = wallPaperSettings5.intensity / 100.0f;
        atbVar.q = wallPaperSettings5.motion;
    }

    public final boolean b(File file, String str) {
        int V0;
        try {
            Bitmap e1 = gl.e1(gl.M(640.0f), gl.M(360.0f), file.getAbsolutePath(), null, 0);
            if (e1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(e1.getWidth(), e1.getHeight(), e1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = tk7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = gl.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(ie0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = gl.V0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(V0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(e1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                e1 = createBitmap;
            }
            if (this.h) {
                e1 = Utilities.e(e1);
            }
            return w0d.c(e1, this.w != 0 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, new File(str));
        } catch (Throwable th) {
            ae4.g(th, true);
            return false;
        }
    }

    public final atb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            atb atbVar = (atb) longSparseArray.get(j);
            if (atbVar != null) {
                return atbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            atb atbVar2 = new atb();
            g(atbVar2, themeSettings);
            atbVar2.b = this;
            atbVar2.a = i2;
            atbVar2.r = tL_theme;
            atbVar2.t = i;
            longSparseArray.put(i2, atbVar2);
            return atbVar2;
        }
        atb atbVar3 = (atb) this.d0.get(j);
        if (atbVar3 != null) {
            return atbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        atb atbVar4 = new atb();
        g(atbVar4, themeSettings);
        atbVar4.b = this;
        atbVar4.a = i3;
        atbVar4.r = tL_theme;
        atbVar4.t = i;
        this.b0.put(i3, atbVar4);
        this.c0.add(0, atbVar4);
        ctb.H1(this);
        this.d0.put(j, atbVar4);
        return atbVar4;
    }

    public final atb d(TLRPC.TL_theme tL_theme, int i, int i2) {
        if (tL_theme == null) {
            return null;
        }
        return c(tL_theme.id, i2 < tL_theme.settings.size() ? tL_theme.settings.get(i2) : null, tL_theme, i, false);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.Y1;
        if (i == i3 || i == nr7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme == null || tL_theme.document == null) {
                return;
            }
            if (str.equals(this.h0)) {
                this.h0 = null;
                Utilities.e.c(new sdb((Object) this, objArr[1], (byte) 9));
                return;
            }
            if (str.equals(vd4.s(null, this.G.document))) {
                s();
                if (i == i3) {
                    File file = new File(this.b);
                    TLRPC.TL_theme tL_theme2 = this.G;
                    btb k0 = ctb.k0(file, tL_theme2.title, tL_theme2);
                    if (k0 == null || k0.c == null || new File(k0.c).exists()) {
                        r();
                        return;
                    }
                    this.r = k0.r;
                    this.s = k0.s;
                    this.w = k0.w;
                    this.x = k0.x;
                    this.y = k0.y;
                    this.h = k0.h;
                    this.E = k0.E;
                    this.i0 = k0.c;
                    TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                    TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                    tL_inputWallPaperSlug.slug = k0.e;
                    getwallpaper.wallpaper = tL_inputWallPaperSlug;
                    ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new fxa(this, k0, (byte) 13));
                }
            }
        }
    }

    public final String h(atb atbVar, boolean z) {
        String k;
        if (atbVar == null) {
            atbVar = i(false);
        }
        if (atbVar == null) {
            String str = this.a;
            return (z ? of4.p(str, "_wp_o") : of4.p(str, "_wp")) + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("_");
            k = mm9.k(sb, atbVar.a, "_wp_o");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            k = mm9.k(sb2, atbVar.a, "_wp");
        }
        return k + Utilities.b.nextInt() + ".jpg";
    }

    public final atb i(boolean z) {
        atb atbVar;
        if (this.c0 == null || (atbVar = (atb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (!z) {
            return atbVar;
        }
        int i = this.g0 + 1;
        this.g0 = i;
        atb atbVar2 = new atb();
        atbVar2.c = atbVar.c;
        atbVar2.d = atbVar.d;
        atbVar2.e = atbVar.e;
        atbVar2.f = atbVar.f;
        atbVar2.g = atbVar.g;
        atbVar2.h = atbVar.h;
        atbVar2.i = atbVar.i;
        atbVar2.j = atbVar.j;
        atbVar2.k = atbVar.k;
        atbVar2.l = atbVar.l;
        atbVar2.m = atbVar.m;
        atbVar2.n = atbVar.n;
        atbVar2.o = atbVar.o;
        atbVar2.p = atbVar.p;
        atbVar2.q = atbVar.q;
        atbVar2.b = this;
        xsb xsbVar = this.j0;
        if (xsbVar != null) {
            xsb xsbVar2 = new xsb();
            xsbVar2.a = "";
            xsbVar2.b = "";
            xsbVar2.c = "";
            xsbVar2.c = xsbVar.c;
            xsbVar2.d = xsbVar.d;
            xsbVar2.e = xsbVar.e;
            xsbVar2.f = xsbVar.f;
            xsbVar2.g = xsbVar.g;
            xsbVar2.h = xsbVar.h;
            xsbVar2.i = xsbVar.i;
            xsbVar2.j = xsbVar.j;
            xsbVar2.k = xsbVar.k;
            xsbVar2.p = this;
            xsbVar2.q = atbVar2;
            if (TextUtils.isEmpty(xsbVar.a)) {
                xsbVar2.a = "";
            } else {
                try {
                    File e = w0d.e(xsbVar.a);
                    String h = xsbVar2.p.h(xsbVar2.q, false);
                    xsbVar2.a = h;
                    w0d.a(e, w0d.e(h));
                } catch (Exception e2) {
                    xsbVar2.a = "";
                    ae4.g(e2, true);
                }
            }
            if (TextUtils.isEmpty(xsbVar.b)) {
                xsbVar2.b = "";
            } else if (xsbVar.b.equals(xsbVar.a)) {
                xsbVar2.b = xsbVar2.a;
            } else {
                try {
                    File e3 = w0d.e(xsbVar.b);
                    String h2 = xsbVar2.p.h(xsbVar2.q, true);
                    xsbVar2.b = h2;
                    w0d.a(e3, w0d.e(h2));
                } catch (Exception e4) {
                    xsbVar2.b = "";
                    ae4.g(e4, true);
                }
            }
            atbVar2.y = xsbVar2;
        }
        this.a0 = this.Z;
        atbVar2.a = i;
        this.Z = i;
        this.j0 = atbVar2.y;
        this.b0.put(i, atbVar2);
        this.c0.add(0, atbVar2);
        ctb.H1(this);
        return atbVar2;
    }

    public final int j(int i) {
        atb atbVar = (atb) this.b0.get(i);
        if (atbVar != null) {
            return atbVar.c;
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
            return ve6.M0(2131743831, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ve6.M0(2131743828, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ve6.M0(2131743832, null);
        }
        if ("Day".equals(this.a)) {
            return ve6.M0(2131743827, null);
        }
        if ("Night".equals(this.a)) {
            return ve6.M0(2131743820, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        return tL_theme != null ? tL_theme.title : this.a;
    }

    public final int m() {
        if (this.T && this.Z == ctb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == ctb.n) {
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
            ctb.G(ctb.R0(new File(this.b), null, new String[1]), this);
        }
        return this.k0 == 1;
    }

    public final void p(SharedPreferences sharedPreferences, atb atbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            xsb xsbVar = new xsb();
            xsbVar.a = jSONObject.getString("wall");
            xsbVar.b = jSONObject.getString("owall");
            xsbVar.d = jSONObject.getInt("pColor");
            xsbVar.e = jSONObject.getInt("pGrColor");
            xsbVar.f = jSONObject.optInt("pGrColor2");
            xsbVar.g = jSONObject.optInt("pGrColor3");
            xsbVar.h = jSONObject.getInt("pGrAngle");
            xsbVar.c = jSONObject.getString("wallSlug");
            xsbVar.i = jSONObject.getBoolean("wBlur");
            xsbVar.j = jSONObject.getBoolean("wMotion");
            xsbVar.k = (float) jSONObject.getDouble("pIntensity");
            xsbVar.p = this;
            xsbVar.q = atbVar;
            if (atbVar != null) {
                atbVar.y = xsbVar;
            } else {
                this.j0 = xsbVar;
            }
            if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                xsbVar.c = "d";
            }
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList == null || arrayList.isEmpty()) {
            p(sharedPreferences, null, m00.k(new StringBuilder(), this.a, "_owp"));
            return;
        }
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            atb atbVar = (atb) this.c0.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            p(sharedPreferences, atbVar, mm9.k(sb, atbVar.a, "_owp"));
        }
    }

    public final void r() {
        this.H = true;
        this.U = false;
        ctb.w1(true, false);
        if (this == ctb.I && ctb.M == null) {
            ctb.I1(this, this == ctb.J, -1, null);
        }
    }

    public final void s() {
        nr7.f(this.F).n(this, nr7.Y1);
        nr7.f(this.F).n(this, nr7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            atb atbVar = new atb();
            atbVar.a = iArr8[i];
            if (ctb.j1(atbVar)) {
                atbVar.z = true;
            }
            atbVar.c = iArr[i];
            atbVar.b = this;
            atbVar.e = iArr2[i];
            atbVar.f = iArr3[i];
            long j = iArr4[i];
            atbVar.j = j;
            boolean z = this.T;
            if (z && atbVar.a == ctb.n) {
                atbVar.j = 4294967296L;
            } else {
                atbVar.j = j;
            }
            if (z && atbVar.a == ctb.n) {
                atbVar.k = 4294967296L;
            } else {
                atbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && atbVar.a == ctb.n) {
                    atbVar.l = 4294967296L;
                } else {
                    atbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && atbVar.a == ctb.n) {
                    atbVar.m = 4294967296L;
                } else {
                    atbVar.m = iArr7[i];
                }
            }
            atbVar.p = iArr10[i] / 100.0f;
            atbVar.n = iArr9[i];
            atbVar.o = strArr[i];
            if ((ctb.j1(atbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                atbVar.e = -14316059;
                atbVar.f = -12422433;
                atbVar.g = -8304937;
                atbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    atbVar.p = -0.57f;
                    atbVar.j = -9666650L;
                    atbVar.k = -13749173L;
                    atbVar.l = -8883033L;
                    atbVar.m = -13421992L;
                }
            }
            this.b0.put(atbVar.a, atbVar);
            this.c0.add(atbVar);
        }
        this.Y = ((atb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        atb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(xsb xsbVar) {
        if (this.j0 != xsbVar) {
            atb i = i(false);
            xsb xsbVar2 = this.j0;
            if (xsbVar2 != null) {
                xsbVar2.a();
            }
            if (xsbVar != null) {
                xsbVar.q = i;
                xsbVar.p = this;
                xsbVar.c();
            }
            this.j0 = xsbVar;
            if (i != null) {
                i.y = xsbVar;
            }
        }
    }

    public btb() {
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
