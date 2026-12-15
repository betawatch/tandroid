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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a6d extends FrameLayout implements vxb {
    public final vc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ b6d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6d(b6d b6dVar, Context context) {
        super(context);
        this.s = b6dVar;
        setWillNotDraw(false);
        vc0 vc0Var = new vc0((byte) 11, context, this);
        this.a = vc0Var;
        addView(vc0Var, h3f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, h3f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(cyb.K0(false));
        addView(view, h3f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(cyb.v0(null, cyb.c7, false), cyb.v0(null, cyb.e7, false));
        addView(checkBox, h3f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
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
            TLRPC.PhotoSize x = wf4.x(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = wf4.x(tL_wallPaper.document.thumbs, bm.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    vc0Var2.h(1, j, st5.c(photoSize, document), st5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    vc0Var2.h(1, j, st5.b(document), st5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                xn7 xn7Var = new xn7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !cyb.I.o()) {
                    vc0Var2.setBackground(xn7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        vc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    vc0Var2.getImageReceiver().W(xn7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                W02 = xn7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                vc0Var2.setBackgroundColor(cyb.Y0(wallPaperSettings.background_color));
                W02 = bm.W0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                vc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(W02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                st5 c = st5.c(photoSize, document2);
                st5 c2 = st5.c(x, tL_wallPaper.document);
                vc0Var = vc0Var2;
                vc0Var.h(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                st5 c3 = st5.c(x, document2);
                vc0Var = vc0Var2;
                vc0Var.h(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            vc0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof z6d)) {
            if (!(obj instanceof a7d)) {
                if (!(obj instanceof xu6)) {
                    this.e = false;
                    return;
                }
                xu6 xu6Var = (xu6) obj;
                TLRPC.Photo photo = xu6Var.K;
                if (photo == null) {
                    vc0Var2.p(xu6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = wf4.x(photo.sizes, bm.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = wf4.x(xu6Var.K.sizes, bm.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                vc0Var2.h(1, photoSize != null ? photoSize.size : 0, st5.i(photoSize, xu6Var.K), st5.i(x3, xu6Var.K), xu6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            a7d a7dVar = (a7d) obj;
            File file = a7dVar.e;
            if (file != null) {
                vc0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = a7dVar.d;
            if (file2 != null) {
                vc0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(a7dVar.a)) {
                vc0Var2.setImageDrawable(cyb.X0(true));
                return;
            } else {
                vc0Var2.setImageResource(a7dVar.c);
                return;
            }
        }
        z6d z6dVar = (z6d) obj;
        int i = z6dVar.d;
        int i2 = z6dVar.c;
        int i3 = z6dVar.b;
        if (z6dVar.g == null && !"d".equals(z6dVar.a)) {
            vc0Var2.setImageBitmap(null);
            if (z6dVar.j) {
                vc0Var2.setBackground(new xn7(false, z6dVar.b, z6dVar.c, z6dVar.d, z6dVar.e));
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
            xn7 xn7Var2 = new xn7(false, z6dVar.b, z6dVar.c, z6dVar.d, z6dVar.e);
            if (z6dVar.h >= 0.0f) {
                vc0Var2.setBackground(new xn7(false, z6dVar.b, z6dVar.c, z6dVar.d, z6dVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    vc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                vc0Var2.getImageReceiver().W(xn7Var2.h);
            }
            W0 = xn7.g(i3, i2, i, z6dVar.e);
        } else {
            vc0Var2.setBackground(new xn7(false, z6dVar.b, z6dVar.c, 0, 0));
            W0 = bm.W0(i3, false);
        }
        int i4 = W0;
        if ("d".equals(z6dVar.a)) {
            Bitmap bitmap = z6dVar.l;
            if (bitmap == null) {
                bitmap = iqb.d(R.raw.default_pattern, 100, rv7.J2, -16777216);
                z6dVar.l = bitmap;
            }
            vc0Var2.setImageBitmap(bitmap);
            vc0Var2.getImageReceiver().setAlpha(Math.abs(z6dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = wf4.x(z6dVar.g.document.thumbs, 100, false, null, false);
        vc0Var2.h(1, x5 != null ? x5.size : z6dVar.g.document.size, st5.c(x5, z6dVar.g.document), null, z6dVar.g, "180_180", null, "jpg");
        vc0Var2.getImageReceiver().setAlpha(Math.abs(z6dVar.h));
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
        b6d b6dVar = this.s;
        if (!b6dVar.b || !this.c.y) {
            vc0 vc0Var = this.a;
            if (vc0Var.getImageReceiver().B() && vc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), b6dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            int v0 = cyb.v0(null, cyb.c7, false);
            int v02 = cyb.v0(null, cyb.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
