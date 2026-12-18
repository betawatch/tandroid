// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBox;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mgd extends FrameLayout implements c6c {
    public final gd0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ ngd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgd(ngd ngdVar, Context context) {
        super(context);
        this.s = ngdVar;
        setWillNotDraw(false);
        gd0 gd0Var = new gd0((byte) 11, context, this);
        this.a = gd0Var;
        addView(gd0Var, zdf.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, zdf.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(j6c.K0(false));
        addView(view, zdf.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(j6c.v0(null, j6c.c7, false), j6c.v0(null, j6c.e7, false));
        addView(checkBox, zdf.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int W0;
        int W02;
        gd0 gd0Var;
        this.h = obj;
        gd0 gd0Var2 = this.a;
        gd0Var2.setVisibility(0);
        this.b.setVisibility(4);
        gd0Var2.setBackgroundDrawable(null);
        gd0Var2.getImageReceiver().r1 = null;
        gd0Var2.getImageReceiver().setAlpha(1.0f);
        gd0Var2.getImageReceiver().O(null);
        gd0Var2.getImageReceiver().V(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = kj4.x(tL_wallPaper.document.thumbs, cm.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(tL_wallPaper.document.thumbs, cm.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    gd0Var2.h(1, j, qy5.c(photoSize, document), qy5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    gd0Var2.h(1, j, qy5.b(document), qy5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                rt7 rt7Var = new rt7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !j6c.I.o()) {
                    gd0Var2.setBackground(rt7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        gd0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    gd0Var2.getImageReceiver().V(rt7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                W02 = rt7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                gd0Var2.setBackgroundColor(j6c.Y0(wallPaperSettings.background_color));
                W02 = cm.W0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                gd0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(cm.W0(W02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                qy5 c = qy5.c(photoSize, document2);
                qy5 c2 = qy5.c(x, tL_wallPaper.document);
                gd0Var = gd0Var2;
                gd0Var.h(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                qy5 c3 = qy5.c(x, document2);
                gd0Var = gd0Var2;
                gd0Var.h(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            gd0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof lhd)) {
            if (!(obj instanceof mhd)) {
                if (!(obj instanceof t07)) {
                    this.e = false;
                    return;
                }
                t07 t07Var = (t07) obj;
                TLRPC.Photo photo = t07Var.K;
                if (photo == null) {
                    gd0Var2.p(t07Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = kj4.x(photo.sizes, cm.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = kj4.x(t07Var.K.sizes, cm.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                gd0Var2.h(1, photoSize != null ? photoSize.size : 0, qy5.i(photoSize, t07Var.K), qy5.i(x3, t07Var.K), t07Var, "180_180", "100_100_b", "jpg");
                return;
            }
            mhd mhdVar = (mhd) obj;
            File file = mhdVar.e;
            if (file != null) {
                gd0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = mhdVar.d;
            if (file2 != null) {
                gd0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(mhdVar.a)) {
                gd0Var2.setImageDrawable(j6c.X0(true));
                return;
            } else {
                gd0Var2.setImageResource(mhdVar.c);
                return;
            }
        }
        lhd lhdVar = (lhd) obj;
        int i = lhdVar.d;
        int i2 = lhdVar.c;
        int i3 = lhdVar.b;
        if (lhdVar.g == null && !"d".equals(lhdVar.a)) {
            gd0Var2.setImageBitmap(null);
            if (lhdVar.j) {
                gd0Var2.setBackground(new rt7(false, lhdVar.b, lhdVar.c, lhdVar.d, lhdVar.e));
                return;
            } else if (i2 != 0) {
                gd0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                gd0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            rt7 rt7Var2 = new rt7(false, lhdVar.b, lhdVar.c, lhdVar.d, lhdVar.e);
            if (lhdVar.h >= 0.0f) {
                gd0Var2.setBackground(new rt7(false, lhdVar.b, lhdVar.c, lhdVar.d, lhdVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    gd0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                gd0Var2.getImageReceiver().V(rt7Var2.h);
            }
            W0 = rt7.g(i3, i2, i, lhdVar.e);
        } else {
            gd0Var2.setBackground(new rt7(false, lhdVar.b, lhdVar.c, 0, 0));
            W0 = cm.W0(i3, false);
        }
        int i4 = W0;
        if ("d".equals(lhdVar.a)) {
            Bitmap bitmap = lhdVar.l;
            if (bitmap == null) {
                bitmap = pyb.d(R.raw.default_pattern, 100, v18.J2, -16777216);
                lhdVar.l = bitmap;
            }
            gd0Var2.setImageBitmap(bitmap);
            gd0Var2.getImageReceiver().setAlpha(Math.abs(lhdVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = kj4.x(lhdVar.g.document.thumbs, 100, false, null, false);
        gd0Var2.h(1, x5 != null ? x5.size : lhdVar.g.document.size, qy5.c(x5, lhdVar.g.document), null, lhdVar.g, "180_180", null, "jpg");
        gd0Var2.getImageReceiver().setAlpha(Math.abs(lhdVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            gd0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(cm.W0(i4, false), PorterDuff.Mode.SRC_IN);
        }
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f = null;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ngd ngdVar = this.s;
        if (!ngdVar.b || !this.c.y) {
            gd0 gd0Var = this.a;
            if (gd0Var.getImageReceiver().A() && gd0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ngdVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            int v0 = j6c.v0(null, j6c.c7, false);
            int v02 = j6c.v0(null, j6c.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
