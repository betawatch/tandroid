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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f3d extends FrameLayout implements evb {
    public final kc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ g3d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3d(g3d g3dVar, Context context) {
        super(context);
        this.s = g3dVar;
        setWillNotDraw(false);
        kc0 kc0Var = new kc0((byte) 11, context, this);
        this.a = kc0Var;
        addView(kc0Var, j0f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j0f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(lvb.L0(false));
        addView(view, j0f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(lvb.w0(null, lvb.i7, false), lvb.w0(null, lvb.k7, false));
        addView(checkBox, j0f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int V0;
        int V02;
        kc0 kc0Var;
        this.h = obj;
        kc0 kc0Var2 = this.a;
        kc0Var2.setVisibility(0);
        this.b.setVisibility(4);
        kc0Var2.setBackgroundDrawable(null);
        kc0Var2.getImageReceiver().p1 = null;
        kc0Var2.getImageReceiver().setAlpha(1.0f);
        kc0Var2.getImageReceiver().P(null);
        kc0Var2.getImageReceiver().W(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = ze4.x(tL_wallPaper.document.thumbs, pl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(tL_wallPaper.document.thumbs, pl.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    kc0Var2.h(1, j, lr5.c(photoSize, document), lr5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    kc0Var2.h(1, j, lr5.b(document), lr5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                yl7 yl7Var = new yl7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !lvb.I.o()) {
                    kc0Var2.setBackground(yl7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        kc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    kc0Var2.getImageReceiver().W(yl7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                V02 = yl7.f(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                kc0Var2.setBackgroundColor(lvb.Y0(wallPaperSettings.background_color));
                V02 = pl.V0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                kc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(pl.V0(V02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                lr5 c = lr5.c(photoSize, document2);
                lr5 c2 = lr5.c(x, tL_wallPaper.document);
                kc0Var = kc0Var2;
                kc0Var.h(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                lr5 c3 = lr5.c(x, document2);
                kc0Var = kc0Var2;
                kc0Var.h(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            kc0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof d4d)) {
            if (!(obj instanceof e4d)) {
                if (!(obj instanceof at6)) {
                    this.e = false;
                    return;
                }
                at6 at6Var = (at6) obj;
                TLRPC.Photo photo = at6Var.K;
                if (photo == null) {
                    kc0Var2.p(at6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = ze4.x(photo.sizes, pl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = ze4.x(at6Var.K.sizes, pl.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                kc0Var2.h(1, photoSize != null ? photoSize.size : 0, lr5.i(photoSize, at6Var.K), lr5.i(x3, at6Var.K), at6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            e4d e4dVar = (e4d) obj;
            File file = e4dVar.e;
            if (file != null) {
                kc0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = e4dVar.d;
            if (file2 != null) {
                kc0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(e4dVar.a)) {
                kc0Var2.setImageDrawable(lvb.X0(true));
                return;
            } else {
                kc0Var2.setImageResource(e4dVar.c);
                return;
            }
        }
        d4d d4dVar = (d4d) obj;
        int i = d4dVar.d;
        int i2 = d4dVar.c;
        int i3 = d4dVar.b;
        if (d4dVar.g == null && !"d".equals(d4dVar.a)) {
            kc0Var2.setImageBitmap(null);
            if (d4dVar.j) {
                kc0Var2.setBackground(new yl7(false, d4dVar.b, d4dVar.c, d4dVar.d, d4dVar.e));
                return;
            } else if (i2 != 0) {
                kc0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                kc0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            yl7 yl7Var2 = new yl7(false, d4dVar.b, d4dVar.c, d4dVar.d, d4dVar.e);
            if (d4dVar.h >= 0.0f) {
                kc0Var2.setBackground(new yl7(false, d4dVar.b, d4dVar.c, d4dVar.d, d4dVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    kc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                kc0Var2.getImageReceiver().W(yl7Var2.h);
            }
            V0 = yl7.f(i3, i2, i, d4dVar.e);
        } else {
            kc0Var2.setBackground(new yl7(false, d4dVar.b, d4dVar.c, 0, 0));
            V0 = pl.V0(i3, false);
        }
        int i4 = V0;
        if ("d".equals(d4dVar.a)) {
            Bitmap bitmap = d4dVar.l;
            if (bitmap == null) {
                bitmap = qnb.d(R.raw.default_pattern, 100, rt7.J2, -16777216);
                d4dVar.l = bitmap;
            }
            kc0Var2.setImageBitmap(bitmap);
            kc0Var2.getImageReceiver().setAlpha(Math.abs(d4dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = ze4.x(d4dVar.g.document.thumbs, 100, false, null, false);
        kc0Var2.h(1, x5 != null ? x5.size : d4dVar.g.document.size, lr5.c(x5, d4dVar.g.document), null, d4dVar.g, "180_180", null, "jpg");
        kc0Var2.getImageReceiver().setAlpha(Math.abs(d4dVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            kc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(pl.V0(i4, false), PorterDuff.Mode.SRC_IN);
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
        g3d g3dVar = this.s;
        if (!g3dVar.b || !this.c.y) {
            kc0 kc0Var = this.a;
            if (kc0Var.getImageReceiver().B() && kc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), g3dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // evb
    public final void updateColors() {
        try {
            int w0 = lvb.w0(null, lvb.i7, false);
            int w02 = lvb.w0(null, lvb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
