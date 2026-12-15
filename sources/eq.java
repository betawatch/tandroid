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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class eq {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public eq(byte b) {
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
                this.a = new pd3((byte) 9);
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
        int c = j1c.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{j1c.b, j1c.d, j1c.c, j1c.f}, new int[]{j1c.b(context, R.attr.colorButtonNormal), hp2.k(c, i), hp2.k(c, i), i});
    }

    public static z57 e(q94 q94Var, yu5 yu5Var, z57 z57Var, e2c e2cVar) {
        h2c y0 = q94Var.y0();
        int A = q94Var.A();
        Object l = y0.p() ? null : y0.l(A);
        int b = (q94Var.j() || y0.p()) ? -1 : y0.f(A, e2cVar, false).b(nmc.T(q94Var.n()) - e2cVar.e);
        for (int i = 0; i < yu5Var.size(); i++) {
            z57 z57Var2 = (z57) yu5Var.get(i);
            if (i(z57Var2, l, q94Var.j(), q94Var.k0(), q94Var.L(), b)) {
                return z57Var2;
            }
        }
        if (yu5Var.isEmpty() && z57Var != null && i(z57Var, l, q94Var.j(), q94Var.k0(), q94Var.L(), b)) {
            return z57Var;
        }
        return null;
    }

    public static LayerDrawable g(pm9 pm9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = pm9Var.g(context, R.drawable.abc_star_black_48dp);
        Drawable g2 = pm9Var.g(context, R.drawable.abc_star_half_black_48dp);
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

    public static boolean i(z57 z57Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = z57Var.a;
        int i4 = z57Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && z57Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && z57Var.e == i3;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = bu3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fq.b;
        }
        PorterDuff.Mode mode2 = fq.b;
        synchronized (fq.class) {
            h = pm9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, z57 z57Var, h2c h2cVar) {
        if (z57Var != null) {
            if (h2cVar.b(z57Var.a) != -1) {
                kqVar.w(z57Var, h2cVar);
                return;
            }
            h2c h2cVar2 = (h2c) ((ni9) this.c).get(z57Var);
            if (h2cVar2 != null) {
                kqVar.w(z57Var, h2cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((zj6) this.c);
        ((LocationManager) this.b).removeUpdates((zj6) this.d);
        this.f = null;
        this.e = null;
    }

    public final iu6 f(iu6 iu6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (iu6Var == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            iu6 iu6Var2 = (iu6) arrayList.get(i);
            if (iu6Var2 == iu6Var || (iu6Var2.a == iu6Var.a && iu6Var2.b == iu6Var.b)) {
                return iu6Var2;
            }
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return td.e(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return td.e(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return d(context, j1c.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return d(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return d(context, j1c.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return td.e(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return j1c.d(context, R.attr.colorControlNormal);
            }
            if (b((int[]) this.e, i)) {
                return td.e(context, R.color.abc_tint_default);
            }
            if (b((int[]) this.f, i)) {
                return td.e(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return td.e(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = j1c.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = j1c.b;
            iArr2[0] = j1c.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = j1c.e;
            iArr2[1] = j1c.c(context, R.attr.colorControlActivated);
            iArr[2] = j1c.f;
            iArr2[2] = j1c.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = j1c.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = j1c.e;
            iArr2[1] = j1c.c(context, R.attr.colorControlActivated);
            iArr[2] = j1c.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = bm.P;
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
        im4 im4Var = (im4) this.a;
        im4Var.a();
        bundle.putString("gmp_app_id", im4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((jm7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((jm7) this.b).a());
        jm7 jm7Var = (jm7) this.b;
        synchronized (jm7Var) {
            if (((String) jm7Var.e) == null) {
                jm7Var.f();
            }
            str2 = (String) jm7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        im4 im4Var2 = (im4) this.a;
        im4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(im4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            im4 im4Var3 = (im4) this.a;
            im4Var3.a();
            bundle.putString("Goog-Api-Key", im4Var3.c.a);
        }
        try {
            String str4 = ((ib0) Tasks.await(((qm4) ((rm4) this.f)).f())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((qm4) ((rm4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        bm5 bm5Var = (bm5) ((a69) this.e).get();
        ig3 ig3Var = (ig3) ((a69) this.d).get();
        if (bm5Var == null || ig3Var == null) {
            return;
        }
        int a = ((de3) bm5Var).a();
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
            bundle.putString("Firebase-Client", ig3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (zj6) this.c);
        } catch (Exception e) {
            bg4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (zj6) this.d);
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            bg4.g(e3, true);
        }
        zea zeaVar = (zea) this.e;
        if (zeaVar != null) {
            bm.r(zeaVar);
        }
        zea zeaVar2 = new zea(this, (byte) 2);
        this.e = zeaVar2;
        bm.g3(zeaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        zea zeaVar = (zea) this.e;
        if (zeaVar != null) {
            bm.r(zeaVar);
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
                ofFloat.addUpdateListener(new oeb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new oeb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new oeb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(ly4 ly4Var, dy4 dy4Var) {
        if (ly4Var == null || ly4Var == ((ly4) this.b)) {
            return false;
        }
        this.b = ly4Var;
        ((pd3) this.a).P(ly4Var, dy4Var);
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.d = t(ly4Var.h, identityHashMap);
        this.e = t(ly4Var.i, identityHashMap);
        this.c = identityHashMap;
        hx4 hx4Var = ly4Var.e;
        this.f = hx4Var != null ? (iu6) identityHashMap.get(hx4Var) : null;
        hx4 hx4Var2 = ly4Var.f;
        if (hx4Var2 != null) {
        }
        hx4 hx4Var3 = ly4Var.g;
        if (hx4Var3 == null) {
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

    public final void s(h2c h2cVar) {
        yu5 yu5Var;
        kq kqVar = new kq(4);
        if (((yu5) this.b).isEmpty()) {
            a(kqVar, (z57) this.e, h2cVar);
            if (!Objects.equals((z57) this.f, (z57) this.e)) {
                a(kqVar, (z57) this.f, h2cVar);
            }
            if (!Objects.equals((z57) this.d, (z57) this.e) && !Objects.equals((z57) this.d, (z57) this.f)) {
                a(kqVar, (z57) this.d, h2cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((yu5) this.b).size();
                yu5Var = (yu5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (z57) yu5Var.get(i), h2cVar);
                i++;
            }
            if (!yu5Var.contains((z57) this.d)) {
                a(kqVar, (z57) this.d, h2cVar);
            }
        }
        this.c = kqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            hx4 hx4Var = (hx4) list.get(i);
            iu6 iu6Var = (iu6) ((IdentityHashMap) this.c).get(hx4Var);
            if (iu6Var == null) {
                iu6Var = new iu6(hx4Var, (pd3) this.a);
            }
            identityHashMap.put(hx4Var, iu6Var);
            arrayList.add(iu6Var);
        }
        return arrayList;
    }

    public eq(int i, int i2) {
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

    public eq(ft6 ft6Var, MediaFormat mediaFormat, hs4 hs4Var, Surface surface, MediaCrypto mediaCrypto, zo6 zo6Var) {
        this.a = ft6Var;
        this.b = mediaFormat;
        this.c = hs4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = zo6Var;
    }

    public eq(mga mgaVar) {
        byte b = 1;
        this.c = new zj6(this, b);
        this.d = new zj6(this, b);
        this.a = mgaVar;
    }
}
