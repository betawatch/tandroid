// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class dq {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dq(byte b) {
        switch (b) {
            case 1:
                Paint paint = new Paint(1);
                this.a = paint;
                this.d = new RectF();
                this.f = new Matrix();
                Bitmap createBitmap = Bitmap.createBitmap(30, 40, Bitmap.Config.ARGB_8888);
                this.c = createBitmap;
                this.b = new Canvas(createBitmap);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
                r();
                break;
            case 2:
                this.a = new RectF();
                this.b = new RectF();
                this.c = new RectF();
                this.d = new RectF();
                break;
            case 4:
                this.a = new w64((byte) 6);
                this.c = new IdentityHashMap();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 8:
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new ArrayList();
                break;
            default:
                this.a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
                this.b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
                this.d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
                this.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList d(Context context, int i) {
        int c = lzb.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{lzb.b, lzb.d, lzb.c, lzb.f}, new int[]{lzb.b(context, R.attr.colorButtonNormal), vo2.k(c, i), vo2.k(c, i), i});
    }

    public static b57 e(a94 a94Var, bu5 bu5Var, b57 b57Var, g0c g0cVar) {
        j0c y0 = a94Var.y0();
        int A = a94Var.A();
        Object l = y0.p() ? null : y0.l(A);
        int b = (a94Var.m() || y0.p()) ? -1 : y0.f(A, g0cVar, false).b(nkc.T(a94Var.k()) - g0cVar.e);
        for (int i = 0; i < bu5Var.size(); i++) {
            b57 b57Var2 = (b57) bu5Var.get(i);
            if (i(b57Var2, l, a94Var.m(), a94Var.k0(), a94Var.L(), b)) {
                return b57Var2;
            }
        }
        if (bu5Var.isEmpty() && b57Var != null && i(b57Var, l, a94Var.m(), a94Var.k0(), a94Var.L(), b)) {
            return b57Var;
        }
        return null;
    }

    public static LayerDrawable g(jl9 jl9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = jl9Var.g(context, R.drawable.abc_star_black_48dp);
        Drawable g2 = jl9Var.g(context, R.drawable.abc_star_half_black_48dp);
        if ((g instanceof BitmapDrawable) && g.getIntrinsicWidth() == dimensionPixelSize && g.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) g;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            g.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((g2 instanceof BitmapDrawable) && g2.getIntrinsicWidth() == dimensionPixelSize && g2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) g2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            g2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean i(b57 b57Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = b57Var.a;
        int i4 = b57Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && b57Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && b57Var.e == i3;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = lt3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = eq.b;
        }
        PorterDuff.Mode mode2 = eq.b;
        synchronized (eq.class) {
            h = jl9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(jq jqVar, b57 b57Var, j0c j0cVar) {
        if (b57Var != null) {
            if (j0cVar.b(b57Var.a) != -1) {
                jqVar.w(b57Var, j0cVar);
                return;
            }
            j0c j0cVar2 = (j0c) ((ih9) this.c).get(b57Var);
            if (j0cVar2 != null) {
                jqVar.w(b57Var, j0cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((bj6) this.c);
        ((LocationManager) this.b).removeUpdates((bj6) this.d);
        this.f = null;
        this.e = null;
    }

    public final lt6 f(lt6 lt6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (lt6Var == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            lt6 lt6Var2 = (lt6) arrayList.get(i);
            if (lt6Var2 == lt6Var || (lt6Var2.a == lt6Var.a && lt6Var2.b == lt6Var.b)) {
                return lt6Var2;
            }
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return sd.e(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return sd.e(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return d(context, lzb.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return d(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return d(context, lzb.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return sd.e(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return lzb.d(context, R.attr.colorControlNormal);
            }
            if (b((int[]) this.e, i)) {
                return sd.e(context, R.color.abc_tint_default);
            }
            if (b((int[]) this.f, i)) {
                return sd.e(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return sd.e(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = lzb.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = lzb.b;
            iArr2[0] = lzb.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = lzb.e;
            iArr2[1] = lzb.c(context, R.attr.colorControlActivated);
            iArr[2] = lzb.f;
            iArr2[2] = lzb.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = lzb.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = lzb.e;
            iArr2[1] = lzb.c(context, R.attr.colorControlActivated);
            iArr[2] = lzb.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = am.P;
        rectF.set(f, f2, f3, f4);
        RectF rectF2 = (RectF) this.d;
        if (rectF2.top == rectF.top && rectF2.bottom == rectF.bottom && rectF2.left == rectF.left && rectF2.right == rectF.right) {
            return;
        }
        rectF2.set(rectF);
        r();
    }

    public final void k(String str, Bundle bundle, boolean z) {
        String str2;
        String str3;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        sl4 sl4Var = (sl4) this.a;
        sl4Var.a();
        bundle.putString("gmp_app_id", sl4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((jl7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((jl7) this.b).a());
        jl7 jl7Var = (jl7) this.b;
        synchronized (jl7Var) {
            if (((String) jl7Var.e) == null) {
                jl7Var.f();
            }
            str2 = (String) jl7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        sl4 sl4Var2 = (sl4) this.a;
        sl4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(sl4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            sl4 sl4Var3 = (sl4) this.a;
            sl4Var3.a();
            bundle.putString("Goog-Api-Key", sl4Var3.c.a);
        }
        try {
            String str4 = ((hb0) Tasks.await(((am4) ((bm4) this.f)).f())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((am4) ((bm4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        el5 el5Var = (el5) ((v49) this.e).get();
        vf3 vf3Var = (vf3) ((v49) this.d).get();
        if (el5Var == null || vf3Var == null) {
            return;
        }
        int a = ((pd3) el5Var).a();
        int i = 1;
        if (a != 1) {
            if (a == 1) {
                i = 0;
            } else if (a != 2) {
                i = 3;
                if (a == 3) {
                    i = 2;
                } else if (a != 4) {
                    throw null;
                }
            }
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(i));
            bundle.putString("Firebase-Client", vf3Var.a());
        }
    }

    public final void l(float f, float f2, float f3, float f4) {
        Matrix matrix = (Matrix) this.f;
        matrix.reset();
        Bitmap bitmap = (Bitmap) this.c;
        matrix.postRotate(f4, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postScale(f3, f3);
        matrix.postTranslate(f, f2);
        ((BitmapShader) this.e).setLocalMatrix(matrix);
    }

    public final void n() {
        LocationManager locationManager = (LocationManager) this.b;
        if (locationManager == null) {
            locationManager = (LocationManager) a.b.getSystemService("location");
            this.b = locationManager;
        }
        try {
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (bj6) this.c);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (bj6) this.d);
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            lf4.g(e3, true);
        }
        mw9 mw9Var = (mw9) this.e;
        if (mw9Var != null) {
            am.r(mw9Var);
        }
        mw9 mw9Var2 = new mw9(this, (byte) 29);
        this.e = mw9Var2;
        am.g3(mw9Var2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        mw9 mw9Var = (mw9) this.e;
        if (mw9Var != null) {
            am.r(mw9Var);
        }
        c();
    }

    public final void p(boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        ArrayList arrayList3 = (ArrayList) this.a;
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ValueAnimator) arrayList3.get(i)).cancel();
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) ((ArrayList) this.d).get(i)).floatValue(), 0.0f);
                ofFloat.addUpdateListener(new zcb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new zcb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new zcb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(vx4 vx4Var, nx4 nx4Var) {
        if (vx4Var == null || vx4Var == ((vx4) this.b)) {
            return false;
        }
        this.b = vx4Var;
        ((w64) this.a).W(vx4Var, nx4Var);
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.d = t(vx4Var.h, identityHashMap);
        this.e = t(vx4Var.i, identityHashMap);
        this.c = identityHashMap;
        sw4 sw4Var = vx4Var.e;
        this.f = sw4Var != null ? (lt6) identityHashMap.get(sw4Var) : null;
        sw4 sw4Var2 = vx4Var.f;
        if (sw4Var2 != null) {
        }
        sw4 sw4Var3 = vx4Var.g;
        if (sw4Var3 == null) {
            return true;
        }
        return true;
    }

    public final void r() {
        Bitmap bitmap = (Bitmap) this.c;
        RectF rectF = (RectF) this.d;
        Matrix matrix = (Matrix) this.f;
        BitmapShader bitmapShader = (BitmapShader) this.e;
        if (bitmapShader == null) {
            return;
        }
        float width = rectF.width() / bitmap.getWidth();
        float height = rectF.height() / bitmap.getHeight();
        matrix.reset();
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.preScale(width, height);
        bitmapShader.setLocalMatrix(matrix);
    }

    public final void s(j0c j0cVar) {
        bu5 bu5Var;
        jq jqVar = new jq(4);
        if (((bu5) this.b).isEmpty()) {
            a(jqVar, (b57) this.e, j0cVar);
            if (!Objects.equals((b57) this.f, (b57) this.e)) {
                a(jqVar, (b57) this.f, j0cVar);
            }
            if (!Objects.equals((b57) this.d, (b57) this.e) && !Objects.equals((b57) this.d, (b57) this.f)) {
                a(jqVar, (b57) this.d, j0cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((bu5) this.b).size();
                bu5Var = (bu5) this.b;
                if (i >= size) {
                    break;
                }
                a(jqVar, (b57) bu5Var.get(i), j0cVar);
                i++;
            }
            if (!bu5Var.contains((b57) this.d)) {
                a(jqVar, (b57) this.d, j0cVar);
            }
        }
        this.c = jqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            sw4 sw4Var = (sw4) list.get(i);
            lt6 lt6Var = (lt6) ((IdentityHashMap) this.c).get(sw4Var);
            if (lt6Var == null) {
                lt6Var = new lt6(sw4Var, (w64) this.a);
            }
            identityHashMap.put(sw4Var, lt6Var);
            arrayList.add(lt6Var);
        }
        return arrayList;
    }

    public dq(int i, int i2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = new RectF();
        this.f = new Matrix();
        Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, i), Math.max(1, i2), Bitmap.Config.ARGB_8888);
        this.c = createBitmap;
        this.b = new Canvas(createBitmap);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
        this.e = bitmapShader;
        paint.setShader(bitmapShader);
        r();
    }

    public dq(is6 is6Var, MediaFormat mediaFormat, sr4 sr4Var, Surface surface, MediaCrypto mediaCrypto, bo6 bo6Var) {
        this.a = is6Var;
        this.b = mediaFormat;
        this.c = sr4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = bo6Var;
    }

    public dq(efa efaVar) {
        byte b = 1;
        this.c = new bj6(this, b);
        this.d = new bj6(this, b);
        this.a = efaVar;
    }
}
