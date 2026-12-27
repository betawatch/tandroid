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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t0f extends FrameLayout implements ypd {
    public final ee0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ u0f s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0f(u0f u0fVar, Context context) {
        super(context);
        this.s = u0fVar;
        setWillNotDraw(false);
        ee0 ee0Var = new ee0((byte) 11, context, this);
        this.a = ee0Var;
        addView(ee0Var, hyg.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, hyg.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(fqd.L0(false));
        addView(view, hyg.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(fqd.v0(null, fqd.c7, false), fqd.v0(null, fqd.e7, false));
        addView(checkBox, hyg.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int X0;
        int X02;
        ee0 ee0Var;
        this.h = obj;
        ee0 ee0Var2 = this.a;
        ee0Var2.setVisibility(0);
        this.b.setVisibility(4);
        ee0Var2.setBackgroundDrawable(null);
        ee0Var2.getImageReceiver().r1 = null;
        ee0Var2.getImageReceiver().setAlpha(1.0f);
        ee0Var2.getImageReceiver().O(null);
        ee0Var2.getImageReceiver().V(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize y = gk4.y(tL_wallPaper.document.thumbs, an.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = gk4.y(tL_wallPaper.document.thumbs, an.M(180.0f), false, null, false);
            photoSize = y2 != y ? y2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    ee0Var2.h(1, j, mz5.c(photoSize, document), mz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    ee0Var2.h(1, j, mz5.b(document), mz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                lu7 lu7Var = new lu7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !fqd.I.o()) {
                    ee0Var2.setBackground(lu7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        ee0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    ee0Var2.getImageReceiver().V(lu7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                X02 = lu7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                ee0Var2.setBackgroundColor(fqd.a1(wallPaperSettings.background_color));
                X02 = an.X0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                ee0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(an.X0(X02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                mz5 c = mz5.c(photoSize, document2);
                mz5 c2 = mz5.c(y, tL_wallPaper.document);
                ee0Var = ee0Var2;
                ee0Var.h(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                mz5 c3 = mz5.c(y, document2);
                ee0Var = ee0Var2;
                ee0Var.h(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            ee0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof r1f)) {
            if (!(obj instanceof s1f)) {
                if (!(obj instanceof j17)) {
                    this.e = false;
                    return;
                }
                j17 j17Var = (j17) obj;
                TLRPC.Photo photo = j17Var.K;
                if (photo == null) {
                    ee0Var2.p(j17Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize y3 = gk4.y(photo.sizes, an.M(100.0f), false, null, false);
                TLRPC.PhotoSize y4 = gk4.y(j17Var.K.sizes, an.M(180.0f), false, null, false);
                photoSize = y4 != y3 ? y4 : null;
                ee0Var2.h(1, photoSize != null ? photoSize.size : 0, mz5.i(photoSize, j17Var.K), mz5.i(y3, j17Var.K), j17Var, "180_180", "100_100_b", "jpg");
                return;
            }
            s1f s1fVar = (s1f) obj;
            File file = s1fVar.e;
            if (file != null) {
                ee0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = s1fVar.d;
            if (file2 != null) {
                ee0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(s1fVar.a)) {
                ee0Var2.setImageDrawable(fqd.Z0(true));
                return;
            } else {
                ee0Var2.setImageResource(s1fVar.c);
                return;
            }
        }
        r1f r1fVar = (r1f) obj;
        int i = r1fVar.d;
        int i2 = r1fVar.c;
        int i3 = r1fVar.b;
        if (r1fVar.g == null && !"d".equals(r1fVar.a)) {
            ee0Var2.setImageBitmap(null);
            if (r1fVar.j) {
                ee0Var2.setBackground(new lu7(false, r1fVar.b, r1fVar.c, r1fVar.d, r1fVar.e));
                return;
            } else if (i2 != 0) {
                ee0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                ee0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            lu7 lu7Var2 = new lu7(false, r1fVar.b, r1fVar.c, r1fVar.d, r1fVar.e);
            if (r1fVar.h >= 0.0f) {
                ee0Var2.setBackground(new lu7(false, r1fVar.b, r1fVar.c, r1fVar.d, r1fVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    ee0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                ee0Var2.getImageReceiver().V(lu7Var2.h);
            }
            X0 = lu7.g(i3, i2, i, r1fVar.e);
        } else {
            ee0Var2.setBackground(new lu7(false, r1fVar.b, r1fVar.c, 0, 0));
            X0 = an.X0(i3, false);
        }
        int i4 = X0;
        if ("d".equals(r1fVar.a)) {
            Bitmap bitmap = r1fVar.l;
            if (bitmap == null) {
                bitmap = dzb.d(R.raw.default_pattern, 100, q28.J2, -16777216);
                r1fVar.l = bitmap;
            }
            ee0Var2.setImageBitmap(bitmap);
            ee0Var2.getImageReceiver().setAlpha(Math.abs(r1fVar.h));
            return;
        }
        TLRPC.PhotoSize y5 = gk4.y(r1fVar.g.document.thumbs, 100, false, null, false);
        ee0Var2.h(1, y5 != null ? y5.size : r1fVar.g.document.size, mz5.c(y5, r1fVar.g.document), null, r1fVar.g, "180_180", null, "jpg");
        ee0Var2.getImageReceiver().setAlpha(Math.abs(r1fVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            ee0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(an.X0(i4, false), PorterDuff.Mode.SRC_IN);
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
        u0f u0fVar = this.s;
        if (!u0fVar.b || !this.c.y) {
            ee0 ee0Var = this.a;
            if (ee0Var.getImageReceiver().A() && ee0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), u0fVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int v0 = fqd.v0(null, fqd.c7, false);
            int v02 = fqd.v0(null, fqd.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
