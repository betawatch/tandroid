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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class dr implements zf4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dr(byte b) {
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
                this.a = new g35((byte) 0);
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
        int c = otd.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{otd.b, otd.d, otd.c, otd.f}, new int[]{otd.b(context, R.attr.colorButtonNormal), fr2.l(c, i), fr2.l(c, i), i});
    }

    public static jc7 e(sd4 sd4Var, r06 r06Var, jc7 jc7Var, kud kudVar) {
        nud y0 = sd4Var.y0();
        int A = sd4Var.A();
        Object l = y0.p() ? null : y0.l(A);
        int b = (sd4Var.m() || y0.p()) ? -1 : y0.f(A, kudVar, false).b(ufe.X(sd4Var.j()) - kudVar.e);
        for (int i = 0; i < r06Var.size(); i++) {
            jc7 jc7Var2 = (jc7) r06Var.get(i);
            if (i(jc7Var2, l, sd4Var.m(), sd4Var.k0(), sd4Var.L(), b)) {
                return jc7Var2;
            }
        }
        if (r06Var.isEmpty() && jc7Var != null && i(jc7Var, l, sd4Var.m(), sd4Var.k0(), sd4Var.L(), b)) {
            return jc7Var;
        }
        return null;
    }

    public static LayerDrawable g(du9 du9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = du9Var.g(context, R.drawable.abc_star_black_48dp);
        Drawable g2 = du9Var.g(context, R.drawable.abc_star_half_black_48dp);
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

    public static boolean i(jc7 jc7Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = jc7Var.a;
        int i4 = jc7Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && jc7Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && jc7Var.e == i3;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = sx3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = er.b;
        }
        PorterDuff.Mode mode2 = er.b;
        synchronized (er.class) {
            h = du9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        ((TextView) this.b).setAlpha(an.V1(0.5f, 1.0f, ((bp0) this.e).e));
        ((rx1) this.f).c(this);
    }

    public final void a(jr jrVar, jc7 jc7Var, nud nudVar) {
        if (jc7Var != null) {
            if (nudVar.b(jc7Var.a) != -1) {
                jrVar.x(jc7Var, nudVar);
                return;
            }
            nud nudVar2 = (nud) ((zp9) this.c).get(jc7Var);
            if (nudVar2 != null) {
                jrVar.x(jc7Var, nudVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((hq6) this.c);
        ((LocationManager) this.b).removeUpdates((hq6) this.d);
        this.f = null;
        this.e = null;
    }

    public final v07 f(v07 v07Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (v07Var == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            v07 v07Var2 = (v07) arrayList.get(i);
            if (v07Var2 == v07Var || (v07Var2.a == v07Var.a && v07Var2.b == v07Var.b)) {
                return v07Var2;
            }
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return te.g(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return te.g(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return d(context, otd.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return d(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return d(context, otd.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return te.g(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return otd.d(context, R.attr.colorControlNormal);
            }
            if (b((int[]) this.e, i)) {
                return te.g(context, R.color.abc_tint_default);
            }
            if (b((int[]) this.f, i)) {
                return te.g(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return te.g(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = otd.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = otd.b;
            iArr2[0] = otd.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = otd.e;
            iArr2[1] = otd.c(context, R.attr.colorControlActivated);
            iArr[2] = otd.f;
            iArr2[2] = otd.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = otd.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = otd.e;
            iArr2[1] = otd.c(context, R.attr.colorControlActivated);
            iArr[2] = otd.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = an.P;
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
        xq4 xq4Var = (xq4) this.a;
        xq4Var.a();
        bundle.putString("gmp_app_id", xq4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((xs7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((xs7) this.b).a());
        xs7 xs7Var = (xs7) this.b;
        synchronized (xs7Var) {
            if (((String) xs7Var.e) == null) {
                xs7Var.f();
            }
            str2 = (String) xs7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        xq4 xq4Var2 = (xq4) this.a;
        xq4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(xq4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            xq4 xq4Var3 = (xq4) this.a;
            xq4Var3.a();
            bundle.putString("Goog-Api-Key", xq4Var3.c.a);
        }
        try {
            String str4 = ((rc0) Tasks.await(((fr4) ((gr4) this.f)).f())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((fr4) ((gr4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        sr5 sr5Var = (sr5) ((kd9) this.e).get();
        bj3 bj3Var = (bj3) ((kd9) this.d).get();
        if (sr5Var == null || bj3Var == null) {
            return;
        }
        int a = ((tg3) sr5Var).a();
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
            bundle.putString("Firebase-Client", bj3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (hq6) this.c);
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (hq6) this.d);
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            lk4.g(e3, true);
        }
        xia xiaVar = (xia) this.e;
        if (xiaVar != null) {
            an.r(xiaVar);
        }
        xia xiaVar2 = new xia(this, (byte) 8);
        this.e = xiaVar2;
        an.i3(xiaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        xia xiaVar = (xia) this.e;
        if (xiaVar != null) {
            an.r(xiaVar);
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
                ofFloat.addUpdateListener(new bnb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new bnb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new bnb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(n35 n35Var, e35 e35Var) {
        if (n35Var == null || n35Var == ((n35) this.b)) {
            return false;
        }
        this.b = n35Var;
        ((g35) this.a).c(n35Var, e35Var);
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.d = t(n35Var.h, identityHashMap);
        this.e = t(n35Var.i, identityHashMap);
        this.c = identityHashMap;
        k25 k25Var = n35Var.e;
        this.f = k25Var != null ? (v07) identityHashMap.get(k25Var) : null;
        k25 k25Var2 = n35Var.f;
        if (k25Var2 != null) {
        }
        k25 k25Var3 = n35Var.g;
        if (k25Var3 == null) {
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

    public final void s(nud nudVar) {
        r06 r06Var;
        jr jrVar = new jr(4);
        if (((r06) this.b).isEmpty()) {
            a(jrVar, (jc7) this.e, nudVar);
            if (!Objects.equals((jc7) this.f, (jc7) this.e)) {
                a(jrVar, (jc7) this.f, nudVar);
            }
            if (!Objects.equals((jc7) this.d, (jc7) this.e) && !Objects.equals((jc7) this.d, (jc7) this.f)) {
                a(jrVar, (jc7) this.d, nudVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((r06) this.b).size();
                r06Var = (r06) this.b;
                if (i >= size) {
                    break;
                }
                a(jrVar, (jc7) r06Var.get(i), nudVar);
                i++;
            }
            if (!r06Var.contains((jc7) this.d)) {
                a(jrVar, (jc7) this.d, nudVar);
            }
        }
        this.c = jrVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            k25 k25Var = (k25) list.get(i);
            v07 v07Var = (v07) ((IdentityHashMap) this.c).get(k25Var);
            if (v07Var == null) {
                v07Var = new v07(k25Var, (g35) this.a);
            }
            identityHashMap.put(k25Var, v07Var);
            arrayList.add(v07Var);
        }
        return arrayList;
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    public dr(int i, int i2) {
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

    public dr(sz6 sz6Var, MediaFormat mediaFormat, bx4 bx4Var, Surface surface, MediaCrypto mediaCrypto, jv6 jv6Var) {
        this.a = sz6Var;
        this.b = mediaFormat;
        this.c = bx4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = jv6Var;
    }

    public dr(rx1 rx1Var) {
        this.f = rx1Var;
        c93 c93Var = c93.h;
        this.d = new bp0(0, this, c93Var, 320L, true);
        this.e = new bp0(1, this, c93Var, 320L, true);
    }

    public dr(toa toaVar) {
        byte b = 1;
        this.c = new hq6(this, b);
        this.d = new hq6(this, b);
        this.a = toaVar;
    }
}
