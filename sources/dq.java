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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                this.a = new tm4((byte) 3);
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
        int c = qzb.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{qzb.b, qzb.d, qzb.c, qzb.f}, new int[]{qzb.b(context, R.attr.colorButtonNormal), vo2.k(c, i), vo2.k(c, i), i});
    }

    public static n57 e(b94 b94Var, cu5 cu5Var, n57 n57Var, l0c l0cVar) {
        o0c y0 = b94Var.y0();
        int A = b94Var.A();
        Object l = y0.p() ? null : y0.l(A);
        int b = (b94Var.m() || y0.p()) ? -1 : y0.f(A, l0cVar, false).b(wkc.T(b94Var.k()) - l0cVar.e);
        for (int i = 0; i < cu5Var.size(); i++) {
            n57 n57Var2 = (n57) cu5Var.get(i);
            if (i(n57Var2, l, b94Var.m(), b94Var.k0(), b94Var.L(), b)) {
                return n57Var2;
            }
        }
        if (cu5Var.isEmpty() && n57Var != null && i(n57Var, l, b94Var.m(), b94Var.k0(), b94Var.L(), b)) {
            return n57Var;
        }
        return null;
    }

    public static LayerDrawable g(rl9 rl9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = rl9Var.g(context, R.drawable.abc_star_black_48dp);
        Drawable g2 = rl9Var.g(context, R.drawable.abc_star_half_black_48dp);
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

    public static boolean i(n57 n57Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = n57Var.a;
        int i4 = n57Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && n57Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && n57Var.e == i3;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = nt3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = eq.b;
        }
        PorterDuff.Mode mode2 = eq.b;
        synchronized (eq.class) {
            h = rl9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(jq jqVar, n57 n57Var, o0c o0cVar) {
        if (n57Var != null) {
            if (o0cVar.b(n57Var.a) != -1) {
                jqVar.x(n57Var, o0cVar);
                return;
            }
            o0c o0cVar2 = (o0c) ((rh9) this.c).get(n57Var);
            if (o0cVar2 != null) {
                jqVar.x(n57Var, o0cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((cj6) this.c);
        ((LocationManager) this.b).removeUpdates((cj6) this.d);
        this.f = null;
        this.e = null;
    }

    public final xt6 f(xt6 xt6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (xt6Var == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            xt6 xt6Var2 = (xt6) arrayList.get(i);
            if (xt6Var2 == xt6Var || (xt6Var2.a == xt6Var.a && xt6Var2.b == xt6Var.b)) {
                return xt6Var2;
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
                return d(context, qzb.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return d(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return d(context, qzb.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return td.e(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return qzb.d(context, R.attr.colorControlNormal);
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
        ColorStateList d = qzb.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = qzb.b;
            iArr2[0] = qzb.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = qzb.e;
            iArr2[1] = qzb.c(context, R.attr.colorControlActivated);
            iArr[2] = qzb.f;
            iArr2[2] = qzb.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = qzb.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = qzb.e;
            iArr2[1] = qzb.c(context, R.attr.colorControlActivated);
            iArr[2] = qzb.f;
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
        sl4 sl4Var = (sl4) this.a;
        sl4Var.a();
        bundle.putString("gmp_app_id", sl4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((wl7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((wl7) this.b).a());
        wl7 wl7Var = (wl7) this.b;
        synchronized (wl7Var) {
            if (((String) wl7Var.e) == null) {
                wl7Var.f();
            }
            str2 = (String) wl7Var.e;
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
        fl5 fl5Var = (fl5) ((g59) this.e).get();
        wf3 wf3Var = (wf3) ((g59) this.d).get();
        if (fl5Var == null || wf3Var == null) {
            return;
        }
        int a = ((rd3) fl5Var).a();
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
            bundle.putString("Firebase-Client", wf3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (cj6) this.c);
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (cj6) this.d);
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            mf4.g(e3, true);
        }
        jea jeaVar = (jea) this.e;
        if (jeaVar != null) {
            bm.r(jeaVar);
        }
        jea jeaVar2 = new jea(this, b);
        this.e = jeaVar2;
        bm.g3(jeaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        jea jeaVar = (jea) this.e;
        if (jeaVar != null) {
            bm.r(jeaVar);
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
                ofFloat.addUpdateListener(new edb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new edb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new edb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(xx4 xx4Var, px4 px4Var) {
        if (xx4Var == null || xx4Var == ((xx4) this.b)) {
            return false;
        }
        this.b = xx4Var;
        ((tm4) this.a).d0(xx4Var, px4Var);
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.d = t(xx4Var.h, identityHashMap);
        this.e = t(xx4Var.i, identityHashMap);
        this.c = identityHashMap;
        uw4 uw4Var = xx4Var.e;
        this.f = uw4Var != null ? (xt6) identityHashMap.get(uw4Var) : null;
        uw4 uw4Var2 = xx4Var.f;
        if (uw4Var2 != null) {
        }
        uw4 uw4Var3 = xx4Var.g;
        if (uw4Var3 == null) {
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

    public final void s(o0c o0cVar) {
        cu5 cu5Var;
        jq jqVar = new jq(4);
        if (((cu5) this.b).isEmpty()) {
            a(jqVar, (n57) this.e, o0cVar);
            if (!Objects.equals((n57) this.f, (n57) this.e)) {
                a(jqVar, (n57) this.f, o0cVar);
            }
            if (!Objects.equals((n57) this.d, (n57) this.e) && !Objects.equals((n57) this.d, (n57) this.f)) {
                a(jqVar, (n57) this.d, o0cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((cu5) this.b).size();
                cu5Var = (cu5) this.b;
                if (i >= size) {
                    break;
                }
                a(jqVar, (n57) cu5Var.get(i), o0cVar);
                i++;
            }
            if (!cu5Var.contains((n57) this.d)) {
                a(jqVar, (n57) this.d, o0cVar);
            }
        }
        this.c = jqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            uw4 uw4Var = (uw4) list.get(i);
            xt6 xt6Var = (xt6) ((IdentityHashMap) this.c).get(uw4Var);
            if (xt6Var == null) {
                xt6Var = new xt6(uw4Var, (tm4) this.a);
            }
            identityHashMap.put(uw4Var, xt6Var);
            arrayList.add(xt6Var);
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

    public dq(js6 js6Var, MediaFormat mediaFormat, ur4 ur4Var, Surface surface, MediaCrypto mediaCrypto, co6 co6Var) {
        this.a = js6Var;
        this.b = mediaFormat;
        this.c = ur4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = co6Var;
    }

    public dq(mfa mfaVar) {
        byte b = 1;
        this.c = new cj6(this, b);
        this.d = new cj6(this, b);
        this.a = mfaVar;
    }
}
