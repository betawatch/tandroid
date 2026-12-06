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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rvb implements ut7 {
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
    public mvb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public rvb(rvb rvbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = rvbVar.a;
        this.b = rvbVar.b;
        this.c = rvbVar.c;
        this.d = rvbVar.d;
        this.e = rvbVar.e;
        this.f = rvbVar.f;
        this.h = rvbVar.h;
        this.n = rvbVar.n;
        this.r = rvbVar.r;
        this.s = rvbVar.s;
        this.w = rvbVar.w;
        this.x = rvbVar.x;
        this.y = rvbVar.y;
        this.E = rvbVar.E;
        this.F = rvbVar.F;
        this.G = rvbVar.G;
        this.H = rvbVar.H;
        this.I = rvbVar.I;
        this.J = rvbVar.J;
        this.K = rvbVar.K;
        this.L = rvbVar.L;
        this.M = rvbVar.M;
        this.N = rvbVar.N;
        this.O = rvbVar.O;
        this.P = rvbVar.P;
        this.Q = rvbVar.Q;
        this.R = rvbVar.R;
        this.S = rvbVar.S;
        this.T = rvbVar.T;
        this.U = rvbVar.U;
        this.V = rvbVar.V;
        this.W = rvbVar.W;
        this.X = rvbVar.X;
        this.Y = rvbVar.Y;
        this.Z = rvbVar.Z;
        this.a0 = rvbVar.a0;
        this.b0 = rvbVar.b0;
        this.c0 = rvbVar.c0;
        this.d0 = rvbVar.d0;
        this.g0 = rvbVar.g0;
        this.h0 = rvbVar.h0;
        this.i0 = rvbVar.i0;
        this.j0 = rvbVar.j0;
    }

    public static boolean a(qvb qvbVar, TLRPC.ThemeSettings themeSettings) {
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
            i = svb.Z0(wallPaperSettings.background_color);
            j = themeSettings.wallpaper.settings.second_background_color == 0 ? 4294967296L : svb.Z0(r11);
            j2 = themeSettings.wallpaper.settings.third_background_color == 0 ? 4294967296L : svb.Z0(r11);
            j3 = themeSettings.wallpaper.settings.fourth_background_color != 0 ? svb.Z0(r11) : 4294967296L;
            i2 = ul.s1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                return (themeSettings.accent_color != qvbVar.c && themeSettings.outbox_accent_color == qvbVar.d && intValue == qvbVar.e && intValue2 == qvbVar.f && intValue3 == qvbVar.g && intValue4 == qvbVar.h && themeSettings.message_colors_animated == qvbVar.i && ((long) i) == qvbVar.j && j == qvbVar.k && j2 == qvbVar.l && j3 == qvbVar.m && i2 == qvbVar.n && TextUtils.equals(str, qvbVar.o) && ((double) Math.abs(f - qvbVar.p)) < 0.001d) ? z2 : z;
            }
        }
        str = null;
        f = 0.0f;
        if (themeSettings.accent_color != qvbVar.c) {
        }
    }

    public static rvb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            rvb rvbVar = new rvb();
            rvbVar.a = jSONObject.getString("name");
            rvbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                rvbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                    rvbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                } catch (Throwable th) {
                    if4.g(th, true);
                }
            }
            if (jSONObject.has("loaded")) {
                rvbVar.H = jSONObject.getBoolean("loaded");
            }
            return rvbVar;
        } catch (Exception e) {
            if4.g(e, true);
            return null;
        }
    }

    public static rvb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        rvb rvbVar = new rvb();
        rvbVar.a = split[0];
        rvbVar.b = split[1];
        return rvbVar;
    }

    public static void g(qvb qvbVar, TLRPC.ThemeSettings themeSettings) {
        TLRPC.WallPaperSettings wallPaperSettings;
        qvbVar.c = themeSettings.accent_color;
        qvbVar.d = themeSettings.outbox_accent_color;
        qvbVar.e = themeSettings.message_colors.size() > 0 ? themeSettings.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue = themeSettings.message_colors.size() > 1 ? themeSettings.message_colors.get(1).intValue() | (-16777216) : 0;
        qvbVar.f = intValue;
        if (qvbVar.e == intValue) {
            qvbVar.f = 0;
        }
        qvbVar.g = themeSettings.message_colors.size() > 2 ? themeSettings.message_colors.get(2).intValue() | (-16777216) : 0;
        qvbVar.h = themeSettings.message_colors.size() > 3 ? themeSettings.message_colors.get(3).intValue() | (-16777216) : 0;
        qvbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null) {
            return;
        }
        if (wallPaperSettings.background_color == 0) {
            qvbVar.j = 4294967296L;
        } else {
            qvbVar.j = svb.Z0(r0);
        }
        TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings2.flags & 16) == 0 || wallPaperSettings2.second_background_color != 0) {
            qvbVar.k = svb.Z0(wallPaperSettings2.second_background_color);
        } else {
            qvbVar.k = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings3.flags & 32) == 0 || wallPaperSettings3.third_background_color != 0) {
            qvbVar.l = svb.Z0(wallPaperSettings3.third_background_color);
        } else {
            qvbVar.l = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings4.flags & 64) == 0 || wallPaperSettings4.fourth_background_color != 0) {
            qvbVar.m = svb.Z0(wallPaperSettings4.fourth_background_color);
        } else {
            qvbVar.m = 4294967296L;
        }
        qvbVar.n = ul.s1(themeSettings.wallpaper.settings.rotation, false);
        TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
        if ((wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) || !wallPaper2.pattern) {
            return;
        }
        qvbVar.o = wallPaper2.slug;
        TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
        qvbVar.p = wallPaperSettings5.intensity / 100.0f;
        qvbVar.q = wallPaperSettings5.motion;
    }

    public final boolean b(File file, String str) {
        int V0;
        try {
            Bitmap f1 = ul.f1(ul.M(640.0f), ul.M(360.0f), file.getAbsolutePath(), null, 0);
            if (f1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(f1.getWidth(), f1.getHeight(), f1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = em7.f(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = ul.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(bf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = ul.V0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(V0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(f1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                f1 = createBitmap;
            }
            if (this.h) {
                f1 = Utilities.e(f1);
            }
            return p3d.c(f1, this.w != 0 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, new File(str));
        } catch (Throwable th) {
            if4.g(th, true);
            return false;
        }
    }

    public final qvb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            qvb qvbVar = (qvb) longSparseArray.get(j);
            if (qvbVar != null) {
                return qvbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            qvb qvbVar2 = new qvb();
            g(qvbVar2, themeSettings);
            qvbVar2.b = this;
            qvbVar2.a = i2;
            qvbVar2.r = tL_theme;
            qvbVar2.t = i;
            longSparseArray.put(i2, qvbVar2);
            return qvbVar2;
        }
        qvb qvbVar3 = (qvb) this.d0.get(j);
        if (qvbVar3 != null) {
            return qvbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        qvb qvbVar4 = new qvb();
        g(qvbVar4, themeSettings);
        qvbVar4.b = this;
        qvbVar4.a = i3;
        qvbVar4.r = tL_theme;
        qvbVar4.t = i;
        this.b0.put(i3, qvbVar4);
        this.c0.add(0, qvbVar4);
        svb.J1(this);
        this.d0.put(j, qvbVar4);
        return qvbVar4;
    }

    public final qvb d(TLRPC.TL_theme tL_theme, int i, int i2) {
        if (tL_theme == null) {
            return null;
        }
        return c(tL_theme.id, i2 < tL_theme.settings.size() ? tL_theme.settings.get(i2) : null, tL_theme, i, false);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.a2;
        if (i == i3 || i == yt7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme == null || tL_theme.document == null) {
                return;
            }
            if (str.equals(this.h0)) {
                this.h0 = null;
                Utilities.e.b(new geb(this, (File) objArr[1], (byte) 21));
                return;
            }
            if (str.equals(df4.s(null, this.G.document))) {
                s();
                if (i == i3) {
                    File file = new File(this.b);
                    TLRPC.TL_theme tL_theme2 = this.G;
                    rvb k0 = svb.k0(file, tL_theme2.title, tL_theme2);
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
                    ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new xza(this, k0, (byte) 13));
                }
            }
        }
    }

    public final String h(qvb qvbVar, boolean z) {
        String l;
        if (qvbVar == null) {
            qvbVar = i(false);
        }
        if (qvbVar == null) {
            String str = this.a;
            return (z ? xg4.o(str, "_wp_o") : xg4.o(str, "_wp")) + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("_");
            l = to9.l(sb, qvbVar.a, "_wp_o");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            l = to9.l(sb2, qvbVar.a, "_wp");
        }
        return l + Utilities.b.nextInt() + ".jpg";
    }

    public final qvb i(boolean z) {
        qvb qvbVar;
        if (this.c0 == null || (qvbVar = (qvb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (!z) {
            return qvbVar;
        }
        int i = this.g0 + 1;
        this.g0 = i;
        qvb qvbVar2 = new qvb();
        qvbVar2.c = qvbVar.c;
        qvbVar2.d = qvbVar.d;
        qvbVar2.e = qvbVar.e;
        qvbVar2.f = qvbVar.f;
        qvbVar2.g = qvbVar.g;
        qvbVar2.h = qvbVar.h;
        qvbVar2.i = qvbVar.i;
        qvbVar2.j = qvbVar.j;
        qvbVar2.k = qvbVar.k;
        qvbVar2.l = qvbVar.l;
        qvbVar2.m = qvbVar.m;
        qvbVar2.n = qvbVar.n;
        qvbVar2.o = qvbVar.o;
        qvbVar2.p = qvbVar.p;
        qvbVar2.q = qvbVar.q;
        qvbVar2.b = this;
        mvb mvbVar = this.j0;
        if (mvbVar != null) {
            mvb mvbVar2 = new mvb();
            mvbVar2.a = "";
            mvbVar2.b = "";
            mvbVar2.c = "";
            mvbVar2.c = mvbVar.c;
            mvbVar2.d = mvbVar.d;
            mvbVar2.e = mvbVar.e;
            mvbVar2.f = mvbVar.f;
            mvbVar2.g = mvbVar.g;
            mvbVar2.h = mvbVar.h;
            mvbVar2.i = mvbVar.i;
            mvbVar2.j = mvbVar.j;
            mvbVar2.k = mvbVar.k;
            mvbVar2.p = this;
            mvbVar2.q = qvbVar2;
            if (TextUtils.isEmpty(mvbVar.a)) {
                mvbVar2.a = "";
            } else {
                try {
                    File e = p3d.e(mvbVar.a);
                    String h = mvbVar2.p.h(mvbVar2.q, false);
                    mvbVar2.a = h;
                    p3d.a(e, p3d.e(h));
                } catch (Exception e2) {
                    mvbVar2.a = "";
                    if4.g(e2, true);
                }
            }
            if (TextUtils.isEmpty(mvbVar.b)) {
                mvbVar2.b = "";
            } else if (mvbVar.b.equals(mvbVar.a)) {
                mvbVar2.b = mvbVar2.a;
            } else {
                try {
                    File e3 = p3d.e(mvbVar.b);
                    String h2 = mvbVar2.p.h(mvbVar2.q, true);
                    mvbVar2.b = h2;
                    p3d.a(e3, p3d.e(h2));
                } catch (Exception e4) {
                    mvbVar2.b = "";
                    if4.g(e4, true);
                }
            }
            qvbVar2.y = mvbVar2;
        }
        this.a0 = this.Z;
        qvbVar2.a = i;
        this.Z = i;
        this.j0 = qvbVar2.y;
        this.b0.put(i, qvbVar2);
        this.c0.add(0, qvbVar2);
        svb.J1(this);
        return qvbVar2;
    }

    public final int j(int i) {
        qvb qvbVar = (qvb) this.b0.get(i);
        if (qvbVar != null) {
            return qvbVar.c;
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
            return fg6.M0(2131743781, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return fg6.M0(2131743778, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return fg6.M0(2131743782, null);
        }
        if ("Day".equals(this.a)) {
            return fg6.M0(2131743777, null);
        }
        if ("Night".equals(this.a)) {
            return fg6.M0(2131743770, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        return tL_theme != null ? tL_theme.title : this.a;
    }

    public final int m() {
        if (this.T && this.Z == svb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == svb.n) {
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
            svb.G(svb.S0(new File(this.b), null, new String[1]), this);
        }
        return this.k0 == 1;
    }

    public final void p(SharedPreferences sharedPreferences, qvb qvbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            mvb mvbVar = new mvb();
            mvbVar.a = jSONObject.getString("wall");
            mvbVar.b = jSONObject.getString("owall");
            mvbVar.d = jSONObject.getInt("pColor");
            mvbVar.e = jSONObject.getInt("pGrColor");
            mvbVar.f = jSONObject.optInt("pGrColor2");
            mvbVar.g = jSONObject.optInt("pGrColor3");
            mvbVar.h = jSONObject.getInt("pGrAngle");
            mvbVar.c = jSONObject.getString("wallSlug");
            mvbVar.i = jSONObject.getBoolean("wBlur");
            mvbVar.j = jSONObject.getBoolean("wMotion");
            mvbVar.k = (float) jSONObject.getDouble("pIntensity");
            mvbVar.p = this;
            mvbVar.q = qvbVar;
            if (qvbVar != null) {
                qvbVar.y = mvbVar;
            } else {
                this.j0 = mvbVar;
            }
            if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                mvbVar.c = "d";
            }
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList == null || arrayList.isEmpty()) {
            p(sharedPreferences, null, f10.k(new StringBuilder(), this.a, "_owp"));
            return;
        }
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            qvb qvbVar = (qvb) this.c0.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            p(sharedPreferences, qvbVar, to9.l(sb, qvbVar.a, "_owp"));
        }
    }

    public final void r() {
        this.H = true;
        this.U = false;
        svb.y1(true, false);
        if (this == svb.I && svb.M == null) {
            svb.K1(this, this == svb.J, -1, null);
        }
    }

    public final void s() {
        yt7.f(this.F).n(this, yt7.a2);
        yt7.f(this.F).n(this, yt7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            qvb qvbVar = new qvb();
            qvbVar.a = iArr8[i];
            if (svb.l1(qvbVar)) {
                qvbVar.z = true;
            }
            qvbVar.c = iArr[i];
            qvbVar.b = this;
            qvbVar.e = iArr2[i];
            qvbVar.f = iArr3[i];
            long j = iArr4[i];
            qvbVar.j = j;
            boolean z = this.T;
            if (z && qvbVar.a == svb.n) {
                qvbVar.j = 4294967296L;
            } else {
                qvbVar.j = j;
            }
            if (z && qvbVar.a == svb.n) {
                qvbVar.k = 4294967296L;
            } else {
                qvbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && qvbVar.a == svb.n) {
                    qvbVar.l = 4294967296L;
                } else {
                    qvbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && qvbVar.a == svb.n) {
                    qvbVar.m = 4294967296L;
                } else {
                    qvbVar.m = iArr7[i];
                }
            }
            qvbVar.p = iArr10[i] / 100.0f;
            qvbVar.n = iArr9[i];
            qvbVar.o = strArr[i];
            if ((svb.l1(qvbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                qvbVar.e = -14316059;
                qvbVar.f = -12422433;
                qvbVar.g = -8304937;
                qvbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    qvbVar.p = -0.57f;
                    qvbVar.j = -9666650L;
                    qvbVar.k = -13749173L;
                    qvbVar.l = -8883033L;
                    qvbVar.m = -13421992L;
                }
            }
            this.b0.put(qvbVar.a, qvbVar);
            this.c0.add(qvbVar);
        }
        this.Y = ((qvb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        qvb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(mvb mvbVar) {
        if (this.j0 != mvbVar) {
            qvb i = i(false);
            mvb mvbVar2 = this.j0;
            if (mvbVar2 != null) {
                mvbVar2.a();
            }
            if (mvbVar != null) {
                mvbVar.q = i;
                mvbVar.p = this;
                mvbVar.c();
            }
            this.j0 = mvbVar;
            if (i != null) {
                i.y = mvbVar;
            }
        }
    }

    public rvb() {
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
