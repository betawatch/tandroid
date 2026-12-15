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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        int c = l1c.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{l1c.b, l1c.d, l1c.c, l1c.f}, new int[]{l1c.b(context, R.attr.colorButtonNormal), hp2.k(c, i), hp2.k(c, i), i});
    }

    public static a67 e(r94 r94Var, zu5 zu5Var, a67 a67Var, g2c g2cVar) {
        j2c y0 = r94Var.y0();
        int A = r94Var.A();
        Object l = y0.p() ? null : y0.l(A);
        int b = (r94Var.j() || y0.p()) ? -1 : y0.f(A, g2cVar, false).b(pmc.T(r94Var.n()) - g2cVar.e);
        for (int i = 0; i < zu5Var.size(); i++) {
            a67 a67Var2 = (a67) zu5Var.get(i);
            if (i(a67Var2, l, r94Var.j(), r94Var.k0(), r94Var.L(), b)) {
                return a67Var2;
            }
        }
        if (zu5Var.isEmpty() && a67Var != null && i(a67Var, l, r94Var.j(), r94Var.k0(), r94Var.L(), b)) {
            return a67Var;
        }
        return null;
    }

    public static LayerDrawable g(qm9 qm9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = qm9Var.g(context, R.drawable.abc_star_black_48dp);
        Drawable g2 = qm9Var.g(context, R.drawable.abc_star_half_black_48dp);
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

    public static boolean i(a67 a67Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = a67Var.a;
        int i4 = a67Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && a67Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && a67Var.e == i3;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = cu3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fq.b;
        }
        PorterDuff.Mode mode2 = fq.b;
        synchronized (fq.class) {
            h = qm9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, a67 a67Var, j2c j2cVar) {
        if (a67Var != null) {
            if (j2cVar.b(a67Var.a) != -1) {
                kqVar.w(a67Var, j2cVar);
                return;
            }
            j2c j2cVar2 = (j2c) ((oi9) this.c).get(a67Var);
            if (j2cVar2 != null) {
                kqVar.w(a67Var, j2cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ak6) this.c);
        ((LocationManager) this.b).removeUpdates((ak6) this.d);
        this.f = null;
        this.e = null;
    }

    public final ju6 f(ju6 ju6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (ju6Var == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ju6 ju6Var2 = (ju6) arrayList.get(i);
            if (ju6Var2 == ju6Var || (ju6Var2.a == ju6Var.a && ju6Var2.b == ju6Var.b)) {
                return ju6Var2;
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
                return d(context, l1c.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return d(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return d(context, l1c.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return td.e(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return l1c.d(context, R.attr.colorControlNormal);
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
        ColorStateList d = l1c.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = l1c.b;
            iArr2[0] = l1c.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = l1c.e;
            iArr2[1] = l1c.c(context, R.attr.colorControlActivated);
            iArr[2] = l1c.f;
            iArr2[2] = l1c.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = l1c.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = l1c.e;
            iArr2[1] = l1c.c(context, R.attr.colorControlActivated);
            iArr[2] = l1c.f;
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
        jm4 jm4Var = (jm4) this.a;
        jm4Var.a();
        bundle.putString("gmp_app_id", jm4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((km7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((km7) this.b).a());
        km7 km7Var = (km7) this.b;
        synchronized (km7Var) {
            if (((String) km7Var.e) == null) {
                km7Var.f();
            }
            str2 = (String) km7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        jm4 jm4Var2 = (jm4) this.a;
        jm4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(jm4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            jm4 jm4Var3 = (jm4) this.a;
            jm4Var3.a();
            bundle.putString("Goog-Api-Key", jm4Var3.c.a);
        }
        try {
            String str4 = ((ib0) Tasks.await(((rm4) ((sm4) this.f)).f())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((rm4) ((sm4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        cm5 cm5Var = (cm5) ((b69) this.e).get();
        ig3 ig3Var = (ig3) ((b69) this.d).get();
        if (cm5Var == null || ig3Var == null) {
            return;
        }
        int a = ((de3) cm5Var).a();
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ak6) this.c);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ak6) this.d);
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
        afa afaVar = (afa) this.e;
        if (afaVar != null) {
            bm.r(afaVar);
        }
        afa afaVar2 = new afa(this, (byte) 2);
        this.e = afaVar2;
        bm.g3(afaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        afa afaVar = (afa) this.e;
        if (afaVar != null) {
            bm.r(afaVar);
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
                ofFloat.addUpdateListener(new peb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new peb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new peb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(my4 my4Var, ey4 ey4Var) {
        if (my4Var == null || my4Var == ((my4) this.b)) {
            return false;
        }
        this.b = my4Var;
        ((pd3) this.a).P(my4Var, ey4Var);
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.d = t(my4Var.h, identityHashMap);
        this.e = t(my4Var.i, identityHashMap);
        this.c = identityHashMap;
        ix4 ix4Var = my4Var.e;
        this.f = ix4Var != null ? (ju6) identityHashMap.get(ix4Var) : null;
        ix4 ix4Var2 = my4Var.f;
        if (ix4Var2 != null) {
        }
        ix4 ix4Var3 = my4Var.g;
        if (ix4Var3 == null) {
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

    public final void s(j2c j2cVar) {
        zu5 zu5Var;
        kq kqVar = new kq(4);
        if (((zu5) this.b).isEmpty()) {
            a(kqVar, (a67) this.e, j2cVar);
            if (!Objects.equals((a67) this.f, (a67) this.e)) {
                a(kqVar, (a67) this.f, j2cVar);
            }
            if (!Objects.equals((a67) this.d, (a67) this.e) && !Objects.equals((a67) this.d, (a67) this.f)) {
                a(kqVar, (a67) this.d, j2cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((zu5) this.b).size();
                zu5Var = (zu5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (a67) zu5Var.get(i), j2cVar);
                i++;
            }
            if (!zu5Var.contains((a67) this.d)) {
                a(kqVar, (a67) this.d, j2cVar);
            }
        }
        this.c = kqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ix4 ix4Var = (ix4) list.get(i);
            ju6 ju6Var = (ju6) ((IdentityHashMap) this.c).get(ix4Var);
            if (ju6Var == null) {
                ju6Var = new ju6(ix4Var, (pd3) this.a);
            }
            identityHashMap.put(ix4Var, ju6Var);
            arrayList.add(ju6Var);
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

    public eq(gt6 gt6Var, MediaFormat mediaFormat, is4 is4Var, Surface surface, MediaCrypto mediaCrypto, ap6 ap6Var) {
        this.a = gt6Var;
        this.b = mediaFormat;
        this.c = is4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = ap6Var;
    }

    public eq(nga ngaVar) {
        byte b = 1;
        this.c = new ak6(this, b);
        this.d = new ak6(this, b);
        this.a = ngaVar;
    }
}
