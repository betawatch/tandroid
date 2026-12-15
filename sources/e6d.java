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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e6d extends FrameLayout implements zxb {
    public final vc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ f6d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6d(f6d f6dVar, Context context) {
        super(context);
        this.s = f6dVar;
        setWillNotDraw(false);
        vc0 vc0Var = new vc0((byte) 11, context, this);
        this.a = vc0Var;
        addView(vc0Var, l3f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, l3f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(gyb.K0(false));
        addView(view, l3f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(gyb.v0(null, gyb.c7, false), gyb.v0(null, gyb.e7, false));
        addView(checkBox, l3f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int W0;
        int W02;
        vc0 vc0Var;
        this.h = obj;
        vc0 vc0Var2 = this.a;
        vc0Var2.setVisibility(0);
        this.b.setVisibility(4);
        vc0Var2.setBackgroundDrawable(null);
        vc0Var2.getImageReceiver().p1 = null;
        vc0Var2.getImageReceiver().setAlpha(1.0f);
        vc0Var2.getImageReceiver().P(null);
        vc0Var2.getImageReceiver().W(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = xf4.x(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(tL_wallPaper.document.thumbs, bm.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    vc0Var2.h(1, j, vt5.c(photoSize, document), vt5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    vc0Var2.h(1, j, vt5.b(document), vt5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                ao7 ao7Var = new ao7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !gyb.I.o()) {
                    vc0Var2.setBackground(ao7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        vc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    vc0Var2.getImageReceiver().W(ao7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                W02 = ao7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                vc0Var2.setBackgroundColor(gyb.Y0(wallPaperSettings.background_color));
                W02 = bm.W0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                vc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(W02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                vt5 c = vt5.c(photoSize, document2);
                vt5 c2 = vt5.c(x, tL_wallPaper.document);
                vc0Var = vc0Var2;
                vc0Var.h(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                vt5 c3 = vt5.c(x, document2);
                vc0Var = vc0Var2;
                vc0Var.h(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            vc0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof d7d)) {
            if (!(obj instanceof e7d)) {
                if (!(obj instanceof av6)) {
                    this.e = false;
                    return;
                }
                av6 av6Var = (av6) obj;
                TLRPC.Photo photo = av6Var.K;
                if (photo == null) {
                    vc0Var2.p(av6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = xf4.x(photo.sizes, bm.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = xf4.x(av6Var.K.sizes, bm.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                vc0Var2.h(1, photoSize != null ? photoSize.size : 0, vt5.i(photoSize, av6Var.K), vt5.i(x3, av6Var.K), av6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            e7d e7dVar = (e7d) obj;
            File file = e7dVar.e;
            if (file != null) {
                vc0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = e7dVar.d;
            if (file2 != null) {
                vc0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(e7dVar.a)) {
                vc0Var2.setImageDrawable(gyb.X0(true));
                return;
            } else {
                vc0Var2.setImageResource(e7dVar.c);
                return;
            }
        }
        d7d d7dVar = (d7d) obj;
        int i = d7dVar.d;
        int i2 = d7dVar.c;
        int i3 = d7dVar.b;
        if (d7dVar.g == null && !"d".equals(d7dVar.a)) {
            vc0Var2.setImageBitmap(null);
            if (d7dVar.j) {
                vc0Var2.setBackground(new ao7(false, d7dVar.b, d7dVar.c, d7dVar.d, d7dVar.e));
                return;
            } else if (i2 != 0) {
                vc0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                vc0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            ao7 ao7Var2 = new ao7(false, d7dVar.b, d7dVar.c, d7dVar.d, d7dVar.e);
            if (d7dVar.h >= 0.0f) {
                vc0Var2.setBackground(new ao7(false, d7dVar.b, d7dVar.c, d7dVar.d, d7dVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    vc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                vc0Var2.getImageReceiver().W(ao7Var2.h);
            }
            W0 = ao7.g(i3, i2, i, d7dVar.e);
        } else {
            vc0Var2.setBackground(new ao7(false, d7dVar.b, d7dVar.c, 0, 0));
            W0 = bm.W0(i3, false);
        }
        int i4 = W0;
        if ("d".equals(d7dVar.a)) {
            Bitmap bitmap = d7dVar.l;
            if (bitmap == null) {
                bitmap = oqb.d(R.raw.default_pattern, 100, uv7.J2, -16777216);
                d7dVar.l = bitmap;
            }
            vc0Var2.setImageBitmap(bitmap);
            vc0Var2.getImageReceiver().setAlpha(Math.abs(d7dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = xf4.x(d7dVar.g.document.thumbs, 100, false, null, false);
        vc0Var2.h(1, x5 != null ? x5.size : d7dVar.g.document.size, vt5.c(x5, d7dVar.g.document), null, d7dVar.g, "180_180", null, "jpg");
        vc0Var2.getImageReceiver().setAlpha(Math.abs(d7dVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            vc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(i4, false), PorterDuff.Mode.SRC_IN);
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
        f6d f6dVar = this.s;
        if (!f6dVar.b || !this.c.y) {
            vc0 vc0Var = this.a;
            if (vc0Var.getImageReceiver().B() && vc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), f6dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            int v0 = gyb.v0(null, gyb.c7, false);
            int v02 = gyb.v0(null, gyb.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
