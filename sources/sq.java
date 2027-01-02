// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.StaticLayout;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class sq implements s84 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sq(byte b) {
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
                u();
                break;
            case 2:
                this.a = new RectF();
                this.b = new RectF();
                this.c = new RectF();
                this.d = new RectF();
                break;
            case 6:
                this.a = new kg4((byte) 3);
                this.c = new IdentityHashMap();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 10:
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

    public static ColorStateList e(Context context, int i) {
        int c = bye.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{bye.b, bye.d, bye.c, bye.f}, new int[]{bye.b(context, R.attr.colorButtonNormal), im2.l(c, i), im2.l(c, i), i});
    }

    public static c17 h(m64 m64Var, xp5 xp5Var, c17 c17Var, aze azeVar) {
        dze y0 = m64Var.y0();
        int A = m64Var.A();
        Object l = y0.p() ? null : y0.l(A);
        int b = (m64Var.m() || y0.p()) ? -1 : y0.f(A, azeVar, false).b(ojf.X(m64Var.l()) - azeVar.e);
        for (int i = 0; i < xp5Var.size(); i++) {
            c17 c17Var2 = (c17) xp5Var.get(i);
            if (l(c17Var2, l, m64Var.m(), m64Var.k0(), m64Var.L(), b)) {
                return c17Var2;
            }
        }
        if (xp5Var.isEmpty() && c17Var != null && l(c17Var, l, m64Var.m(), m64Var.k0(), m64Var.L(), b)) {
            return c17Var;
        }
        return null;
    }

    public static LayerDrawable j(he9 he9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = he9Var.g(context, R.drawable.abc_star_black_48dp);
        Drawable g2 = he9Var.g(context, R.drawable.abc_star_half_black_48dp);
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

    public static boolean l(c17 c17Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = c17Var.a;
        int i4 = c17Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && c17Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && c17Var.e == i3;
    }

    public static void p(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = tr3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = tq.b;
        }
        PorterDuff.Mode mode2 = tq.b;
        synchronized (tq.class) {
            h = he9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        ((TextView) this.b).setAlpha(pm.V1(0.5f, 1.0f, ((wn0) this.e).e));
        ((lu1) this.f).c(this);
    }

    public final void a(yq yqVar, c17 c17Var, dze dzeVar) {
        if (c17Var != null) {
            if (dzeVar.b(c17Var.a) != -1) {
                yqVar.N(c17Var, dzeVar);
                return;
            }
            dze dzeVar2 = (dze) ((ia9) this.c).get(c17Var);
            if (dzeVar2 != null) {
                yqVar.N(c17Var, dzeVar2);
            }
        }
    }

    public final void c(et1 et1Var, int i, int i2, long j) {
        i0d i0dVar;
        fec fecVar;
        final sq sqVar = this;
        ArrayList arrayList = (ArrayList) sqVar.f;
        ArrayList arrayList2 = (ArrayList) sqVar.d;
        ArrayList arrayList3 = (ArrayList) sqVar.c;
        ArrayList arrayList4 = (ArrayList) sqVar.b;
        ArrayList G = et1Var.G();
        ku1 ku1Var = (ku1) sqVar.a;
        if (ku1Var.f8() || i < 0 || i2 < 0) {
            return;
        }
        int i3 = et1Var.N;
        int i4 = (i2 - i3) - 10;
        int i5 = (i - i3) + 10;
        int i6 = 0;
        if (i4 < 0) {
            i4 = 0;
        }
        if (i5 > G.size()) {
            i5 = G.size();
        }
        arrayList4.clear();
        arrayList3.clear();
        arrayList2.clear();
        while (i4 < i5) {
            n57 n57Var = (n57) G.get(i4);
            if (ku1Var.q4 != n57Var && n57Var.j1() > 0 && ((n57Var.k.action == null || n57Var.z()) && j - n57Var.E > 15000)) {
                n57Var.E = j;
                arrayList4.add(n57Var);
            }
            if (ku1Var.q4 != n57Var && n57Var.j1() > 0 && ((n57Var.B2() || ((fecVar = n57Var.k.media) != null && (fecVar instanceof yec) && !fecVar.extended_media.isEmpty() && (n57Var.k.media.extended_media.get(i6) instanceof bec))) && j - n57Var.F > 30000)) {
                n57Var.F = j;
                arrayList3.add(n57Var);
            }
            int i7 = n57Var.D;
            if (i7 == 23 || i7 == 24 || n57Var.k.replyStory != null) {
                i0d i0dVar2 = (i7 == 23 || i7 == 24) ? n57Var.k.media.storyItem : n57Var.k.replyStory;
                if (i0dVar2 != null && !(i0dVar2 instanceof l0d) && j - i0dVar2.lastUpdateTime > 300000) {
                    i0dVar2.lastUpdateTime = j;
                    arrayList2.add(n57Var);
                }
            }
            i4++;
            i6 = 0;
        }
        long a = ku1Var.a();
        ArrayList arrayList5 = (ArrayList) sqVar.e;
        if (!arrayList4.isEmpty()) {
            fbe fbeVar = new fbe();
            fbeVar.id = new ArrayList<>();
            fbeVar.peer = ku1Var.getMessagesController().n1(a);
            for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                fbeVar.id.add(Integer.valueOf(((n57) arrayList4.get(i8)).j1()));
            }
            final byte b = 1;
            arrayList5.add(Integer.valueOf(ku1Var.getConnectionsManager().sendRequest(fbeVar, new RequestDelegate(sqVar) { // from class: vb2
                public final /* synthetic */ sq b;

                {
                    this.b = sqVar;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    byte b2 = b;
                    sq sqVar2 = this.b;
                    switch (b2) {
                        case 0:
                            if (bvbVar == null) {
                                ((ku1) sqVar2.a).getMessagesController().d4((k8d) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (bvbVar == null) {
                                k8d k8dVar = (k8d) tLObject;
                                for (int i9 = 0; i9 < k8dVar.updates.size(); i9++) {
                                    if (k8dVar.updates.get(i9) instanceof c5d) {
                                        ((c5d) k8dVar.updates.get(i9)).updateUnreadState = false;
                                    }
                                }
                                ((ku1) sqVar2.a).getMessagesController().d4(k8dVar, false);
                                break;
                            }
                            break;
                    }
                }
            })));
            if (arrayList5.size() > 5) {
                ku1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), true);
            }
        }
        long a2 = ku1Var.a();
        if (!arrayList3.isEmpty()) {
            nae naeVar = new nae();
            naeVar.peer = ku1Var.getMessagesController().n1(a2);
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                naeVar.id.add(Integer.valueOf(((n57) arrayList3.get(i9)).j1()));
            }
            final byte b2 = 0;
            arrayList.add(Integer.valueOf(ku1Var.getConnectionsManager().sendRequest(naeVar, new RequestDelegate(sqVar) { // from class: vb2
                public final /* synthetic */ sq b;

                {
                    this.b = sqVar;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    byte b22 = b2;
                    sq sqVar2 = this.b;
                    switch (b22) {
                        case 0:
                            if (bvbVar == null) {
                                ((ku1) sqVar2.a).getMessagesController().d4((k8d) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (bvbVar == null) {
                                k8d k8dVar = (k8d) tLObject;
                                for (int i92 = 0; i92 < k8dVar.updates.size(); i92++) {
                                    if (k8dVar.updates.get(i92) instanceof c5d) {
                                        ((c5d) k8dVar.updates.get(i92)).updateUnreadState = false;
                                    }
                                }
                                ((ku1) sqVar2.a).getMessagesController().d4(k8dVar, false);
                                break;
                            }
                            break;
                    }
                }
            })));
            if (arrayList.size() > 10) {
                ku1Var.getConnectionsManager().cancelRequest(((Integer) arrayList.remove(0)).intValue(), false);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            tme tmeVar = new tme();
            n57 n57Var2 = (n57) arrayList2.get(i10);
            new k0d();
            int i11 = n57Var2.D;
            if (i11 == 23 || i11 == 24) {
                fec fecVar2 = n57Var2.k.media;
                i0d i0dVar3 = fecVar2.storyItem;
                i0dVar3.dialogId = fecVar2.user_id;
                i0dVar = i0dVar3;
            } else {
                a9c a9cVar = n57Var2.k;
                agc agcVar = a9cVar.reply_to;
                if (agcVar != null) {
                    i0dVar = a9cVar.replyStory;
                    i0dVar.dialogId = pth.n(agcVar.peer);
                } else {
                    i10++;
                    sqVar = this;
                }
            }
            long j2 = i0dVar.dialogId;
            tmeVar.peer = ku1Var.getMessagesController().n1(j2);
            tmeVar.id.add(Integer.valueOf(i0dVar.id));
            arrayList.add(Integer.valueOf(ku1Var.getConnectionsManager().sendRequest(tmeVar, new bi((Object) sqVar, i0dVar.id, (Object) n57Var2, j2, (byte) 2))));
            i10++;
            sqVar = this;
        }
        if (arrayList.size() > 10) {
            ku1Var.getConnectionsManager().cancelRequest(((Integer) arrayList.remove(0)).intValue(), false);
        }
    }

    public final void d() {
        ((LocationManager) this.b).removeUpdates((bf6) this.c);
        ((LocationManager) this.b).removeUpdates((bf6) this.d);
        this.f = null;
        this.e = null;
    }

    public final void f(Canvas canvas, float f) {
        float f2;
        float f3;
        StaticLayout noThemeStaticLayout;
        float f4;
        float f5;
        byte b;
        Paint paint = (Paint) this.b;
        Paint paint2 = (Paint) this.c;
        Paint paint3 = (Paint) this.a;
        zxe zxeVar = (zxe) this.f;
        ImageReceiver imageReceiver = zxeVar.T;
        float f6 = zxeVar.e;
        q47 q47Var = zxeVar.W;
        q47 q47Var2 = zxeVar.V;
        float f7 = zxeVar.d;
        float f8 = zxeVar.c;
        byte b2 = zxeVar.O;
        RectF rectF = zxeVar.w;
        if (zxeVar.d0 || zxeVar.H != null) {
            ae2 ae2Var = zxeVar.K;
            paint3.setColor(zxeVar.K.a.m() ? eve.u0(eve.xi, zxeVar.y) : ((nz3) ae2Var.a.f.get(ae2Var.c)).j);
            paint3.setAlpha((int) (zxeVar.Q * f * 255.0f));
            f2 = f6;
            f3 = f7;
            float A = vd4.A(1.0f, zxeVar.Q, pm.M(4.0f), paint3.getStrokeWidth() * 0.5f);
            rectF.set(A, A, zxeVar.getWidth() - A, zxeVar.getHeight() - A);
            float f9 = zxeVar.a;
            canvas.drawRoundRect(rectF, f9, f9, paint3);
        } else {
            f2 = f6;
            f3 = f7;
        }
        int i = (int) (f * 255.0f);
        paint.setAlpha(i);
        paint2.setAlpha(i);
        rectF.set(f8, f8, zxeVar.getWidth() - f8, zxeVar.getHeight() - f8);
        oz3 oz3Var = zxeVar.K.a;
        if (oz3Var != null) {
            if (!oz3Var.m()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        zxeVar.K.getClass();
                        return;
                    }
                    float M = pm.M(8.0f) + f8;
                    float M2 = pm.M(b2 == 3 ? 5.0f : 22.0f) + f8;
                    if (b2 == 0 || b2 == 3) {
                        f4 = 5.0f;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f2) + M2, M + f3);
                    } else {
                        M = 0.12f * zxeVar.getMeasuredHeight();
                        f4 = 5.0f;
                        rectF.set(zxeVar.getMeasuredWidth() - (zxeVar.getMeasuredWidth() * 0.65f), M, zxeVar.getMeasuredWidth() - (zxeVar.getMeasuredWidth() * 0.1f), zxeVar.getMeasuredHeight() * 0.32f);
                    }
                    if (b2 == 3) {
                        paint = paint2;
                    }
                    if (b2 == 0 || b2 == 3) {
                        f5 = 2.0f;
                        canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint);
                    } else {
                        f5 = 2.0f;
                        q47Var2.setBounds((int) rectF.left, ((int) rectF.top) - pm.M(2.0f), pm.M(4.0f) + ((int) rectF.right), pm.M(2.0f) + ((int) rectF.bottom));
                        q47Var2.Q = (int) (rectF.height() * 0.5f);
                        q47Var2.c(canvas, paint);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f8 + pm.M(f4);
                        float M4 = f3 + pm.M(4.0f) + M;
                        b = 3;
                        rectF.set(M3, M4, (f2 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f3);
                    } else {
                        rectF.set(zxeVar.getMeasuredWidth() * 0.1f, zxeVar.getMeasuredHeight() * 0.35f, zxeVar.getMeasuredWidth() * 0.65f, zxeVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        q47Var.setBounds(((int) rectF.left) - pm.M(4.0f), ((int) rectF.top) - pm.M(f5), (int) rectF.right, pm.M(f5) + ((int) rectF.bottom));
                        q47Var.Q = (int) (rectF.height() * 0.5f);
                        q47Var.c(canvas, paint2);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint2);
                    if (zxeVar.b0 != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f5) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f5);
                        rectF.set(height - pm.M(8.0f), centerY - pm.M(8.0f), height + pm.M(8.0f), pm.M(8.0f) + centerY);
                        imageReceiver.i0(rectF);
                        imageReceiver.g(canvas);
                        Drawable drawable = (Drawable) this.e;
                        if (drawable == null) {
                            drawable = zxeVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - pm.M(8.0f), i3 - pm.M(8.0f), pm.M(8.0f) + i2, pm.M(8.0f) + i3);
                        ((Drawable) this.e).draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            zxeVar.K.a.getClass();
        }
        if (zxeVar.a0 == null) {
            float f10 = zxeVar.b;
            canvas.drawRoundRect(rectF, f10, f10, zxeVar.s);
            canvas.save();
            noThemeStaticLayout = zxeVar.getNoThemeStaticLayout();
            canvas.translate((zxeVar.getWidth() - noThemeStaticLayout.getWidth()) * 0.5f, pm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void g(Canvas canvas, float f) {
        oz3 oz3Var;
        Path path;
        int[] iArr;
        int i;
        zxe zxeVar = (zxe) this.f;
        float f2 = zxeVar.b;
        Paint paint = zxeVar.r;
        if (((Drawable) this.d) == null) {
            ae2 ae2Var = zxeVar.K;
            if (ae2Var == null || (oz3Var = ae2Var.a) == null || !oz3Var.m() || zxeVar.R == null) {
                canvas.drawRoundRect(zxeVar.w, f2, f2, zxeVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = zxeVar.x;
        canvas.clipPath(path);
        Drawable drawable = (Drawable) this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = ((Drawable) this.d).getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > zxeVar.getWidth() / zxeVar.getHeight()) {
                int width = (int) ((zxeVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - zxeVar.getWidth()) / 2;
                ((Drawable) this.d).setBounds(width2, 0, width + width2, zxeVar.getHeight());
            } else {
                int height = (int) ((zxeVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (zxeVar.getHeight() - height) / 2;
                ((Drawable) this.d).setBounds(0, height2, zxeVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, zxeVar.getWidth(), zxeVar.getHeight());
        }
        ((Drawable) this.d).setAlpha((int) (255.0f * f));
        ((Drawable) this.d).draw(canvas);
        Drawable drawable2 = (Drawable) this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof gi7) && (i = (iArr = ((gi7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = zxeVar.c;
            RectF rectF = pm.P;
            rectF.set(f3, f3, zxeVar.getWidth() - f3, zxeVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }

    public final mp6 i(mp6 mp6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (mp6Var == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            mp6 mp6Var2 = (mp6) arrayList.get(i);
            if (mp6Var2 == mp6Var || (mp6Var2.a == mp6Var.a && mp6Var2.b == mp6Var.b)) {
                return mp6Var2;
            }
        }
        return null;
    }

    public final ColorStateList k(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return re.g(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return re.g(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return e(context, bye.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return e(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return e(context, bye.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return re.g(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return bye.d(context, R.attr.colorControlNormal);
            }
            if (b((int[]) this.e, i)) {
                return re.g(context, R.color.abc_tint_default);
            }
            if (b((int[]) this.f, i)) {
                return re.g(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return re.g(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = bye.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = bye.b;
            iArr2[0] = bye.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = bye.e;
            iArr2[1] = bye.c(context, R.attr.colorControlActivated);
            iArr[2] = bye.f;
            iArr2[2] = bye.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = bye.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = bye.e;
            iArr2[1] = bye.c(context, R.attr.colorControlActivated);
            iArr[2] = bye.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void m(float f, float f2, float f3, float f4) {
        RectF rectF = pm.P;
        rectF.set(f, f2, f3, f4);
        RectF rectF2 = (RectF) this.d;
        if (rectF2.top == rectF.top && rectF2.bottom == rectF.bottom && rectF2.left == rectF.left && rectF2.right == rectF.right) {
            return;
        }
        rectF2.set(rectF);
        u();
    }

    public final void n(String str, Bundle bundle, boolean z) {
        String str2;
        String str3;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        xi4 xi4Var = (xi4) this.a;
        xi4Var.a();
        bundle.putString("gmp_app_id", xi4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((sg7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((sg7) this.b).a());
        sg7 sg7Var = (sg7) this.b;
        synchronized (sg7Var) {
            if (((String) sg7Var.e) == null) {
                sg7Var.f();
            }
            str2 = (String) sg7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        xi4 xi4Var2 = (xi4) this.a;
        xi4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(xi4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            xi4 xi4Var3 = (xi4) this.a;
            xi4Var3.a();
            bundle.putString("Goog-Api-Key", xi4Var3.c.a);
        }
        try {
            String str4 = ((vb0) Tasks.await(((fj4) ((gj4) this.f)).f())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((fj4) ((gj4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        hh5 hh5Var = (hh5) ((oy8) this.e).get();
        nd3 nd3Var = (nd3) ((oy8) this.d).get();
        if (hh5Var == null || nd3Var == null) {
            return;
        }
        int a = ((fb3) hh5Var).a();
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
            bundle.putString("Firebase-Client", nd3Var.a());
        }
    }

    public final void o(float f, float f2, float f3, float f4) {
        Matrix matrix = (Matrix) this.f;
        matrix.reset();
        Bitmap bitmap = (Bitmap) this.c;
        matrix.postRotate(f4, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postScale(f3, f3);
        matrix.postTranslate(f, f2);
        ((BitmapShader) this.e).setLocalMatrix(matrix);
    }

    public final void q() {
        LocationManager locationManager = (LocationManager) this.b;
        if (locationManager == null) {
            locationManager = (LocationManager) a.b.getSystemService("location");
            this.b = locationManager;
        }
        try {
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (bf6) this.c);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (bf6) this.d);
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            xc4.g(e3, true);
        }
        j1a j1aVar = (j1a) this.e;
        if (j1aVar != null) {
            pm.r(j1aVar);
        }
        j1a j1aVar2 = new j1a(this, (byte) 9);
        this.e = j1aVar2;
        pm.i3(j1aVar2, 5000L);
    }

    public void r() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        j1a j1aVar = (j1a) this.e;
        if (j1aVar != null) {
            pm.r(j1aVar);
        }
        d();
    }

    public final void s(boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        ArrayList arrayList3 = (ArrayList) this.a;
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ValueAnimator) arrayList3.get(i)).cancel();
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) ((ArrayList) this.d).get(i)).floatValue(), 0.0f);
                ofFloat.addUpdateListener(new h2b(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new h2b(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new h2b(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean t(ev4 ev4Var, wu4 wu4Var) {
        if (ev4Var == null || ev4Var == ((ev4) this.b)) {
            return false;
        }
        this.b = ev4Var;
        ((kg4) this.a).o0(ev4Var, wu4Var);
        IdentityHashMap identityHashMap = new IdentityHashMap();
        this.d = w(ev4Var.h, identityHashMap);
        this.e = w(ev4Var.i, identityHashMap);
        this.c = identityHashMap;
        cu4 cu4Var = ev4Var.e;
        this.f = cu4Var != null ? (mp6) identityHashMap.get(cu4Var) : null;
        cu4 cu4Var2 = ev4Var.f;
        if (cu4Var2 != null) {
        }
        cu4 cu4Var3 = ev4Var.g;
        if (cu4Var3 == null) {
            return true;
        }
        return true;
    }

    public final void u() {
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

    public final void v(dze dzeVar) {
        xp5 xp5Var;
        yq yqVar = new yq(4, (byte) 6);
        if (((xp5) this.b).isEmpty()) {
            a(yqVar, (c17) this.e, dzeVar);
            if (!Objects.equals((c17) this.f, (c17) this.e)) {
                a(yqVar, (c17) this.f, dzeVar);
            }
            if (!Objects.equals((c17) this.d, (c17) this.e) && !Objects.equals((c17) this.d, (c17) this.f)) {
                a(yqVar, (c17) this.d, dzeVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((xp5) this.b).size();
                xp5Var = (xp5) this.b;
                if (i >= size) {
                    break;
                }
                a(yqVar, (c17) xp5Var.get(i), dzeVar);
                i++;
            }
            if (!xp5Var.contains((c17) this.d)) {
                a(yqVar, (c17) this.d, dzeVar);
            }
        }
        this.c = yqVar.g(true);
    }

    public final ArrayList w(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            cu4 cu4Var = (cu4) list.get(i);
            mp6 mp6Var = (mp6) ((IdentityHashMap) this.c).get(cu4Var);
            if (mp6Var == null) {
                mp6Var = new mp6(cu4Var, (kg4) this.a);
            }
            identityHashMap.put(cu4Var, mp6Var);
            arrayList.add(mp6Var);
        }
        return arrayList;
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    public sq(int i, int i2) {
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
        u();
    }

    public sq(mo6 mo6Var, MediaFormat mediaFormat, wo4 wo4Var, Surface surface, MediaCrypto mediaCrypto, dk6 dk6Var) {
        this.a = mo6Var;
        this.b = mediaFormat;
        this.c = wo4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = dk6Var;
    }

    public sq(lu1 lu1Var) {
        this.f = lu1Var;
        q33 q33Var = q33.h;
        this.d = new wn0(0, this, q33Var, 320L, true);
        this.e = new wn0(1, this, q33Var, 320L, true);
    }

    public sq(zxe zxeVar) {
        this.f = zxeVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    public sq(q6a q6aVar) {
        byte b = 1;
        this.c = new bf6(this, b);
        this.d = new bf6(this, b);
        this.a = q6aVar;
    }
}
