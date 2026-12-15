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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fyb implements qv7 {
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
    public byb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public fyb(fyb fybVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = fybVar.a;
        this.b = fybVar.b;
        this.c = fybVar.c;
        this.d = fybVar.d;
        this.e = fybVar.e;
        this.f = fybVar.f;
        this.h = fybVar.h;
        this.n = fybVar.n;
        this.r = fybVar.r;
        this.s = fybVar.s;
        this.w = fybVar.w;
        this.x = fybVar.x;
        this.y = fybVar.y;
        this.E = fybVar.E;
        this.F = fybVar.F;
        this.G = fybVar.G;
        this.H = fybVar.H;
        this.I = fybVar.I;
        this.J = fybVar.J;
        this.K = fybVar.K;
        this.L = fybVar.L;
        this.M = fybVar.M;
        this.N = fybVar.N;
        this.O = fybVar.O;
        this.P = fybVar.P;
        this.Q = fybVar.Q;
        this.R = fybVar.R;
        this.S = fybVar.S;
        this.T = fybVar.T;
        this.U = fybVar.U;
        this.V = fybVar.V;
        this.W = fybVar.W;
        this.X = fybVar.X;
        this.Y = fybVar.Y;
        this.Z = fybVar.Z;
        this.a0 = fybVar.a0;
        this.b0 = fybVar.b0;
        this.c0 = fybVar.c0;
        this.d0 = fybVar.d0;
        this.g0 = fybVar.g0;
        this.h0 = fybVar.h0;
        this.i0 = fybVar.i0;
        this.j0 = fybVar.j0;
    }

    public static boolean a(eyb eybVar, TLRPC.ThemeSettings themeSettings) {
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
            i = gyb.Y0(wallPaperSettings.background_color);
            j = themeSettings.wallpaper.settings.second_background_color == 0 ? 4294967296L : gyb.Y0(r11);
            j2 = themeSettings.wallpaper.settings.third_background_color == 0 ? 4294967296L : gyb.Y0(r11);
            j3 = themeSettings.wallpaper.settings.fourth_background_color != 0 ? gyb.Y0(r11) : 4294967296L;
            i2 = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                return (themeSettings.accent_color != eybVar.c && themeSettings.outbox_accent_color == eybVar.d && intValue == eybVar.e && intValue2 == eybVar.f && intValue3 == eybVar.g && intValue4 == eybVar.h && themeSettings.message_colors_animated == eybVar.i && ((long) i) == eybVar.j && j == eybVar.k && j2 == eybVar.l && j3 == eybVar.m && i2 == eybVar.n && TextUtils.equals(str, eybVar.o) && ((double) Math.abs(f - eybVar.p)) < 0.001d) ? z2 : z;
            }
        }
        str = null;
        f = 0.0f;
        if (themeSettings.accent_color != eybVar.c) {
        }
    }

    public static fyb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            fyb fybVar = new fyb();
            fybVar.a = jSONObject.getString("name");
            fybVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                fybVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                    fybVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
            }
            if (jSONObject.has("loaded")) {
                fybVar.H = jSONObject.getBoolean("loaded");
            }
            return fybVar;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    public static fyb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        fyb fybVar = new fyb();
        fybVar.a = split[0];
        fybVar.b = split[1];
        return fybVar;
    }

    public static void g(eyb eybVar, TLRPC.ThemeSettings themeSettings) {
        TLRPC.WallPaperSettings wallPaperSettings;
        eybVar.c = themeSettings.accent_color;
        eybVar.d = themeSettings.outbox_accent_color;
        eybVar.e = themeSettings.message_colors.size() > 0 ? themeSettings.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue = themeSettings.message_colors.size() > 1 ? themeSettings.message_colors.get(1).intValue() | (-16777216) : 0;
        eybVar.f = intValue;
        if (eybVar.e == intValue) {
            eybVar.f = 0;
        }
        eybVar.g = themeSettings.message_colors.size() > 2 ? themeSettings.message_colors.get(2).intValue() | (-16777216) : 0;
        eybVar.h = themeSettings.message_colors.size() > 3 ? themeSettings.message_colors.get(3).intValue() | (-16777216) : 0;
        eybVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null) {
            return;
        }
        if (wallPaperSettings.background_color == 0) {
            eybVar.j = 4294967296L;
        } else {
            eybVar.j = gyb.Y0(r0);
        }
        TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings2.flags & 16) == 0 || wallPaperSettings2.second_background_color != 0) {
            eybVar.k = gyb.Y0(wallPaperSettings2.second_background_color);
        } else {
            eybVar.k = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings3.flags & 32) == 0 || wallPaperSettings3.third_background_color != 0) {
            eybVar.l = gyb.Y0(wallPaperSettings3.third_background_color);
        } else {
            eybVar.l = 4294967296L;
        }
        TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
        if ((wallPaperSettings4.flags & 64) == 0 || wallPaperSettings4.fourth_background_color != 0) {
            eybVar.m = gyb.Y0(wallPaperSettings4.fourth_background_color);
        } else {
            eybVar.m = 4294967296L;
        }
        eybVar.n = bm.t1(themeSettings.wallpaper.settings.rotation, false);
        TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
        if ((wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) || !wallPaper2.pattern) {
            return;
        }
        eybVar.o = wallPaper2.slug;
        TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
        eybVar.p = wallPaperSettings5.intensity / 100.0f;
        eybVar.q = wallPaperSettings5.motion;
    }

    public final boolean b(File file, String str) {
        int W0;
        try {
            Bitmap g1 = bm.g1(bm.M(640.0f), bm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (g1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(g1.getWidth(), g1.getHeight(), g1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    W0 = ao7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        W0 = bm.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(hf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        W0 = bm.W0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(W0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(g1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                g1 = createBitmap;
            }
            if (this.h) {
                g1 = Utilities.e(g1);
            }
            return h6d.c(g1, this.w != 0 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, new File(str));
        } catch (Throwable th) {
            cg4.g(th, true);
            return false;
        }
    }

    public final eyb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            eyb eybVar = (eyb) longSparseArray.get(j);
            if (eybVar != null) {
                return eybVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            eyb eybVar2 = new eyb();
            g(eybVar2, themeSettings);
            eybVar2.b = this;
            eybVar2.a = i2;
            eybVar2.r = tL_theme;
            eybVar2.t = i;
            longSparseArray.put(i2, eybVar2);
            return eybVar2;
        }
        eyb eybVar3 = (eyb) this.d0.get(j);
        if (eybVar3 != null) {
            return eybVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        eyb eybVar4 = new eyb();
        g(eybVar4, themeSettings);
        eybVar4.b = this;
        eybVar4.a = i3;
        eybVar4.r = tL_theme;
        eybVar4.t = i;
        this.b0.put(i3, eybVar4);
        this.c0.add(0, eybVar4);
        gyb.I1(this);
        this.d0.put(j, eybVar4);
        return eybVar4;
    }

    public final eyb d(TLRPC.TL_theme tL_theme, int i, int i2) {
        if (tL_theme == null) {
            return null;
        }
        return c(tL_theme.id, i2 < tL_theme.settings.size() ? tL_theme.settings.get(i2) : null, tL_theme, i, false);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.a2;
        if (i == i3 || i == uv7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme == null || tL_theme.document == null) {
                return;
            }
            if (str.equals(this.h0)) {
                this.h0 = null;
                Utilities.e.b(new cpb((Object) this, objArr[1], (byte) 2));
                return;
            }
            if (str.equals(xf4.s(null, this.G.document))) {
                s();
                if (i == i3) {
                    File file = new File(this.b);
                    TLRPC.TL_theme tL_theme2 = this.G;
                    fyb i0 = gyb.i0(file, tL_theme2.title, tL_theme2);
                    if (i0 == null || i0.c == null || new File(i0.c).exists()) {
                        r();
                        return;
                    }
                    this.r = i0.r;
                    this.s = i0.s;
                    this.w = i0.w;
                    this.x = i0.x;
                    this.y = i0.y;
                    this.h = i0.h;
                    this.E = i0.E;
                    this.i0 = i0.c;
                    TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                    TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                    tL_inputWallPaperSlug.slug = i0.e;
                    getwallpaper.wallpaper = tL_inputWallPaperSlug;
                    ConnectionsManager.getInstance(i0.F).sendRequest(getwallpaper, new w2b(this, i0, (byte) 12));
                }
            }
        }
    }

    public final String h(eyb eybVar, boolean z) {
        String k;
        if (eybVar == null) {
            eybVar = i(false);
        }
        if (eybVar == null) {
            String str = this.a;
            return (z ? jo4.o(str, "_wp_o") : jo4.o(str, "_wp")) + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("_");
            k = ss9.k(sb, eybVar.a, "_wp_o");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            k = ss9.k(sb2, eybVar.a, "_wp");
        }
        return k + Utilities.b.nextInt() + ".jpg";
    }

    public final eyb i(boolean z) {
        eyb eybVar;
        if (this.c0 == null || (eybVar = (eyb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (!z) {
            return eybVar;
        }
        int i = this.g0 + 1;
        this.g0 = i;
        eyb eybVar2 = new eyb();
        eybVar2.c = eybVar.c;
        eybVar2.d = eybVar.d;
        eybVar2.e = eybVar.e;
        eybVar2.f = eybVar.f;
        eybVar2.g = eybVar.g;
        eybVar2.h = eybVar.h;
        eybVar2.i = eybVar.i;
        eybVar2.j = eybVar.j;
        eybVar2.k = eybVar.k;
        eybVar2.l = eybVar.l;
        eybVar2.m = eybVar.m;
        eybVar2.n = eybVar.n;
        eybVar2.o = eybVar.o;
        eybVar2.p = eybVar.p;
        eybVar2.q = eybVar.q;
        eybVar2.b = this;
        byb bybVar = this.j0;
        if (bybVar != null) {
            byb bybVar2 = new byb();
            bybVar2.a = "";
            bybVar2.b = "";
            bybVar2.c = "";
            bybVar2.c = bybVar.c;
            bybVar2.d = bybVar.d;
            bybVar2.e = bybVar.e;
            bybVar2.f = bybVar.f;
            bybVar2.g = bybVar.g;
            bybVar2.h = bybVar.h;
            bybVar2.i = bybVar.i;
            bybVar2.j = bybVar.j;
            bybVar2.k = bybVar.k;
            bybVar2.p = this;
            bybVar2.q = eybVar2;
            if (TextUtils.isEmpty(bybVar.a)) {
                bybVar2.a = "";
            } else {
                try {
                    File e = h6d.e(bybVar.a);
                    String h = bybVar2.p.h(bybVar2.q, false);
                    bybVar2.a = h;
                    h6d.a(e, h6d.e(h));
                } catch (Exception e2) {
                    bybVar2.a = "";
                    cg4.g(e2, true);
                }
            }
            if (TextUtils.isEmpty(bybVar.b)) {
                bybVar2.b = "";
            } else if (bybVar.b.equals(bybVar.a)) {
                bybVar2.b = bybVar2.a;
            } else {
                try {
                    File e3 = h6d.e(bybVar.b);
                    String h2 = bybVar2.p.h(bybVar2.q, true);
                    bybVar2.b = h2;
                    h6d.a(e3, h6d.e(h2));
                } catch (Exception e4) {
                    bybVar2.b = "";
                    cg4.g(e4, true);
                }
            }
            eybVar2.y = bybVar2;
        }
        this.a0 = this.Z;
        eybVar2.a = i;
        this.Z = i;
        this.j0 = eybVar2.y;
        this.b0.put(i, eybVar2);
        this.c0.add(0, eybVar2);
        gyb.I1(this);
        return eybVar2;
    }

    public final int j(int i) {
        eyb eybVar = (eyb) this.b0.get(i);
        if (eybVar != null) {
            return eybVar.c;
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
            return ki6.M0(2131743742, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ki6.M0(2131743739, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ki6.M0(2131743743, null);
        }
        if ("Day".equals(this.a)) {
            return ki6.M0(2131743738, null);
        }
        if ("Night".equals(this.a)) {
            return ki6.M0(2131743731, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        return tL_theme != null ? tL_theme.title : this.a;
    }

    public final int m() {
        if (this.T && this.Z == gyb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == gyb.n) {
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
            gyb.D(gyb.R0(new File(this.b), null, new String[1]), this);
        }
        return this.k0 == 1;
    }

    public final void p(SharedPreferences sharedPreferences, eyb eybVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            byb bybVar = new byb();
            bybVar.a = jSONObject.getString("wall");
            bybVar.b = jSONObject.getString("owall");
            bybVar.d = jSONObject.getInt("pColor");
            bybVar.e = jSONObject.getInt("pGrColor");
            bybVar.f = jSONObject.optInt("pGrColor2");
            bybVar.g = jSONObject.optInt("pGrColor3");
            bybVar.h = jSONObject.getInt("pGrAngle");
            bybVar.c = jSONObject.getString("wallSlug");
            bybVar.i = jSONObject.getBoolean("wBlur");
            bybVar.j = jSONObject.getBoolean("wMotion");
            bybVar.k = (float) jSONObject.getDouble("pIntensity");
            bybVar.p = this;
            bybVar.q = eybVar;
            if (eybVar != null) {
                eybVar.y = bybVar;
            } else {
                this.j0 = bybVar;
            }
            if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                bybVar.c = "d";
            }
        } catch (Throwable th) {
            cg4.g(th, true);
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
            eyb eybVar = (eyb) this.c0.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            p(sharedPreferences, eybVar, ss9.k(sb, eybVar.a, "_owp"));
        }
    }

    public final void r() {
        this.H = true;
        this.U = false;
        gyb.w1(true, false);
        if (this == gyb.I && gyb.M == null) {
            gyb.J1(this, this == gyb.J, -1, null);
        }
    }

    public final void s() {
        uv7.f(this.F).n(this, uv7.a2);
        uv7.f(this.F).n(this, uv7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            eyb eybVar = new eyb();
            eybVar.a = iArr8[i];
            if (gyb.j1(eybVar)) {
                eybVar.z = true;
            }
            eybVar.c = iArr[i];
            eybVar.b = this;
            eybVar.e = iArr2[i];
            eybVar.f = iArr3[i];
            long j = iArr4[i];
            eybVar.j = j;
            boolean z = this.T;
            if (z && eybVar.a == gyb.n) {
                eybVar.j = 4294967296L;
            } else {
                eybVar.j = j;
            }
            if (z && eybVar.a == gyb.n) {
                eybVar.k = 4294967296L;
            } else {
                eybVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && eybVar.a == gyb.n) {
                    eybVar.l = 4294967296L;
                } else {
                    eybVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && eybVar.a == gyb.n) {
                    eybVar.m = 4294967296L;
                } else {
                    eybVar.m = iArr7[i];
                }
            }
            eybVar.p = iArr10[i] / 100.0f;
            eybVar.n = iArr9[i];
            eybVar.o = strArr[i];
            if ((gyb.j1(eybVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                eybVar.e = -14316059;
                eybVar.f = -12422433;
                eybVar.g = -8304937;
                eybVar.h = -6340950;
                if (this.a.equals("Night")) {
                    eybVar.p = -0.57f;
                    eybVar.j = -9666650L;
                    eybVar.k = -13749173L;
                    eybVar.l = -8883033L;
                    eybVar.m = -13421992L;
                }
            }
            this.b0.put(eybVar.a, eybVar);
            this.c0.add(eybVar);
        }
        this.Y = ((eyb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        eyb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(byb bybVar) {
        if (this.j0 != bybVar) {
            eyb i = i(false);
            byb bybVar2 = this.j0;
            if (bybVar2 != null) {
                bybVar2.a();
            }
            if (bybVar != null) {
                bybVar.q = i;
                bybVar.p = this;
                bybVar.c();
            }
            this.j0 = bybVar;
            if (i != null) {
                i.y = bybVar;
            }
        }
    }

    public fyb() {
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
