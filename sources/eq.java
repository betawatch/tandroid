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
import android.widget.TextView;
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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class eq implements nb4 {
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
            case 5:
                this.a = new en4((byte) 2);
                this.c = new IdentityHashMap();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 9:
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
        int c = x3c.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{x3c.b, x3c.d, x3c.c, x3c.f}, new int[]{x3c.b(context, R.attr.colorButtonNormal), fp2.l(c, i), fp2.l(c, i), i});
    }

    public static f77 e(o94 o94Var, lv5 lv5Var, f77 f77Var, v4c v4cVar) {
        y4c y0 = o94Var.y0();
        int A = o94Var.A();
        Object l = y0.p() ? null : y0.l(A);
        int b = (o94Var.m() || y0.p()) ? -1 : y0.f(A, v4cVar, false).b(spc.T(o94Var.k()) - v4cVar.e);
        for (int i = 0; i < lv5Var.size(); i++) {
            f77 f77Var2 = (f77) lv5Var.get(i);
            if (i(f77Var2, l, o94Var.m(), o94Var.k0(), o94Var.L(), b)) {
                return f77Var2;
            }
        }
        if (lv5Var.isEmpty() && f77Var != null && i(f77Var, l, o94Var.m(), o94Var.k0(), o94Var.L(), b)) {
            return f77Var;
        }
        return null;
    }

    public static LayerDrawable g(po9 po9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = po9Var.g(context, R.drawable.abc_star_black_48dp);
        Drawable g2 = po9Var.g(context, R.drawable.abc_star_half_black_48dp);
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

    public static boolean i(f77 f77Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = f77Var.a;
        int i4 = f77Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && f77Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && f77Var.e == i3;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = fu3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fq.b;
        }
        PorterDuff.Mode mode2 = fq.b;
        synchronized (fq.class) {
            h = po9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, f77 f77Var, y4c y4cVar) {
        if (f77Var != null) {
            if (y4cVar.b(f77Var.a) != -1) {
                kqVar.x(f77Var, y4cVar);
                return;
            }
            y4c y4cVar2 = (y4c) ((lk9) this.c).get(f77Var);
            if (y4cVar2 != null) {
                kqVar.x(f77Var, y4cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ok6) this.c);
        ((LocationManager) this.b).removeUpdates((ok6) this.d);
        this.f = null;
        this.e = null;
    }

    public final mv6 f(mv6 mv6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (mv6Var == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            mv6 mv6Var2 = (mv6) arrayList.get(i);
            if (mv6Var2 == mv6Var || (mv6Var2.a == mv6Var.a && mv6Var2.b == mv6Var.b)) {
                return mv6Var2;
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
                return d(context, x3c.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return d(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return d(context, x3c.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return td.e(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return x3c.d(context, R.attr.colorControlNormal);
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
        ColorStateList d = x3c.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = x3c.b;
            iArr2[0] = x3c.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = x3c.e;
            iArr2[1] = x3c.c(context, R.attr.colorControlActivated);
            iArr[2] = x3c.f;
            iArr2[2] = x3c.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = x3c.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = x3c.e;
            iArr2[1] = x3c.c(context, R.attr.colorControlActivated);
            iArr[2] = x3c.f;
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
        dm4 dm4Var = (dm4) this.a;
        dm4Var.a();
        bundle.putString("gmp_app_id", dm4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((on7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((on7) this.b).a());
        on7 on7Var = (on7) this.b;
        synchronized (on7Var) {
            if (((String) on7Var.e) == null) {
                on7Var.f();
            }
            str2 = (String) on7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        dm4 dm4Var2 = (dm4) this.a;
        dm4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(dm4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            dm4 dm4Var3 = (dm4) this.a;
            dm4Var3.a();
            bundle.putString("Goog-Api-Key", dm4Var3.c.a);
        }
        try {
            String str4 = ((ib0) Tasks.await(((km4) ((lm4) this.f)).f())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((km4) ((lm4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        pm5 pm5Var = (pm5) ((x79) this.e).get();
        fg3 fg3Var = (fg3) ((x79) this.d).get();
        if (pm5Var == null || fg3Var == null) {
            return;
        }
        int a = ((xd3) pm5Var).a();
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
            bundle.putString("Firebase-Client", fg3Var.a());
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
        byte b = 1;
        try {
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ok6) this.c);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ok6) this.d);
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
        jha jhaVar = (jha) this.e;
        if (jhaVar != null) {
            bm.r(jhaVar);
        }
        jha jhaVar2 = new jha(this, b);
        this.e = jhaVar2;
        bm.h3(jhaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        jha jhaVar = (jha) this.e;
        if (jhaVar != null) {
            bm.r(jhaVar);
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
                ofFloat.addUpdateListener(new mgb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new mgb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new mgb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(sy4 sy4Var, ky4 ky4Var) {
        if (sy4Var == null || sy4Var == ((sy4) this.b)) {
            return false;
        }
        this.b = sy4Var;
        ((en4) this.a).Y(sy4Var, ky4Var);
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.d = t(sy4Var.h, identityHashMap);
        this.e = t(sy4Var.i, identityHashMap);
        this.c = identityHashMap;
        px4 px4Var = sy4Var.e;
        this.f = px4Var != null ? (mv6) identityHashMap.get(px4Var) : null;
        px4 px4Var2 = sy4Var.f;
        if (px4Var2 != null) {
        }
        px4 px4Var3 = sy4Var.g;
        if (px4Var3 == null) {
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

    public final void s(y4c y4cVar) {
        lv5 lv5Var;
        kq kqVar = new kq(4);
        if (((lv5) this.b).isEmpty()) {
            a(kqVar, (f77) this.e, y4cVar);
            if (!Objects.equals((f77) this.f, (f77) this.e)) {
                a(kqVar, (f77) this.f, y4cVar);
            }
            if (!Objects.equals((f77) this.d, (f77) this.e) && !Objects.equals((f77) this.d, (f77) this.f)) {
                a(kqVar, (f77) this.d, y4cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((lv5) this.b).size();
                lv5Var = (lv5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (f77) lv5Var.get(i), y4cVar);
                i++;
            }
            if (!lv5Var.contains((f77) this.d)) {
                a(kqVar, (f77) this.d, y4cVar);
            }
        }
        this.c = kqVar.d(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            px4 px4Var = (px4) list.get(i);
            mv6 mv6Var = (mv6) ((IdentityHashMap) this.c).get(px4Var);
            if (mv6Var == null) {
                mv6Var = new mv6(px4Var, (en4) this.a);
            }
            identityHashMap.put(px4Var, mv6Var);
            arrayList.add(mv6Var);
        }
        return arrayList;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        ((TextView) this.b).setAlpha(bm.V1(0.5f, 1.0f, ((mn0) this.e).e));
        ((aw1) this.f).c(this);
    }

    @Override // nb4
    public final void o0(float f, int i) {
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

    public eq(ku6 ku6Var, MediaFormat mediaFormat, is4 is4Var, Surface surface, MediaCrypto mediaCrypto, qp6 qp6Var) {
        this.a = ku6Var;
        this.b = mediaFormat;
        this.c = is4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = qp6Var;
    }

    public eq(aw1 aw1Var) {
        this.f = aw1Var;
        a73 a73Var = a73.h;
        this.d = new mn0(0, this, a73Var, 320L, true);
        this.e = new mn0(1, this, a73Var, 320L, true);
    }

    public eq(lia liaVar) {
        byte b = 1;
        this.c = new ok6(this, b);
        this.d = new ok6(this, b);
        this.a = liaVar;
    }
}
