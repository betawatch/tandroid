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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qzc extends FrameLayout implements qrb {
    public final mb0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ rzc s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qzc(rzc rzcVar, Context context) {
        super(context);
        this.s = rzcVar;
        setWillNotDraw(false);
        mb0 mb0Var = new mb0((byte) 11, context, this);
        this.a = mb0Var;
        addView(mb0Var, rwe.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rwe.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(xrb.L0(false));
        addView(view, rwe.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(xrb.w0(null, xrb.i7, false), xrb.w0(null, xrb.k7, false));
        addView(checkBox, rwe.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int V0;
        int V02;
        mb0 mb0Var;
        this.h = obj;
        mb0 mb0Var2 = this.a;
        mb0Var2.setVisibility(0);
        this.b.setVisibility(4);
        mb0Var2.setBackgroundDrawable(null);
        mb0Var2.getImageReceiver().p1 = null;
        mb0Var2.getImageReceiver().setAlpha(1.0f);
        mb0Var2.getImageReceiver().P(null);
        mb0Var2.getImageReceiver().W(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = zc4.x(tL_wallPaper.document.thumbs, hl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(tL_wallPaper.document.thumbs, hl.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    mb0Var2.i(1, j, mp5.c(photoSize, document), mp5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    mb0Var2.i(1, j, mp5.b(document), mp5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                sj7 sj7Var = new sj7(wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, true, false);
                if (tL_wallPaper.settings.intensity >= 0 || !xrb.I.o()) {
                    mb0Var2.setBackground(sj7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        mb0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    mb0Var2.getImageReceiver().W(sj7Var.k);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                V02 = sj7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                mb0Var2.setBackgroundColor(xrb.Y0(wallPaperSettings.background_color));
                V02 = hl.V0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                mb0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(hl.V0(V02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                mp5 c = mp5.c(photoSize, document2);
                mp5 c2 = mp5.c(x, tL_wallPaper.document);
                mb0Var = mb0Var2;
                mb0Var.i(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                mp5 c3 = mp5.c(x, document2);
                mb0Var = mb0Var2;
                mb0Var.i(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            mb0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof l0d)) {
            if (!(obj instanceof m0d)) {
                if (!(obj instanceof yq6)) {
                    this.e = false;
                    return;
                }
                yq6 yq6Var = (yq6) obj;
                TLRPC.Photo photo = yq6Var.K;
                if (photo == null) {
                    mb0Var2.p(yq6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = zc4.x(photo.sizes, hl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = zc4.x(yq6Var.K.sizes, hl.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                mb0Var2.i(1, photoSize != null ? photoSize.size : 0, mp5.i(photoSize, yq6Var.K), mp5.i(x3, yq6Var.K), yq6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            m0d m0dVar = (m0d) obj;
            File file = m0dVar.e;
            if (file != null) {
                mb0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = m0dVar.d;
            if (file2 != null) {
                mb0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(m0dVar.a)) {
                mb0Var2.setImageDrawable(xrb.X0(true));
                return;
            } else {
                mb0Var2.setImageResource(m0dVar.c);
                return;
            }
        }
        l0d l0dVar = (l0d) obj;
        int i = l0dVar.d;
        int i2 = l0dVar.c;
        int i3 = l0dVar.b;
        if (l0dVar.g == null && !"d".equals(l0dVar.a)) {
            mb0Var2.setImageBitmap(null);
            if (l0dVar.j) {
                mb0Var2.setBackground(new sj7(l0dVar.b, l0dVar.c, l0dVar.d, l0dVar.e, true, false));
                return;
            } else if (i2 != 0) {
                mb0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                mb0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            sj7 sj7Var2 = new sj7(l0dVar.b, l0dVar.c, l0dVar.d, l0dVar.e, true, false);
            if (l0dVar.h >= 0.0f) {
                mb0Var2.setBackground(new sj7(l0dVar.b, l0dVar.c, l0dVar.d, l0dVar.e, true, false));
                if (Build.VERSION.SDK_INT >= 29) {
                    mb0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                mb0Var2.getImageReceiver().W(sj7Var2.k);
            }
            V0 = sj7.g(i3, i2, i, l0dVar.e);
        } else {
            mb0Var2.setBackground(new sj7(l0dVar.b, l0dVar.c, 0, 0, true, false));
            V0 = hl.V0(i3, false);
        }
        int i4 = V0;
        if ("d".equals(l0dVar.a)) {
            Bitmap bitmap = l0dVar.l;
            if (bitmap == null) {
                bitmap = ekb.d(R.raw.default_pattern, 100, lq7.J2, -16777216);
                l0dVar.l = bitmap;
            }
            mb0Var2.setImageBitmap(bitmap);
            mb0Var2.getImageReceiver().setAlpha(Math.abs(l0dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = zc4.x(l0dVar.g.document.thumbs, 100, false, null, false);
        mb0Var2.i(1, x5 != null ? x5.size : l0dVar.g.document.size, mp5.c(x5, l0dVar.g.document), null, l0dVar.g, "180_180", null, "jpg");
        mb0Var2.getImageReceiver().setAlpha(Math.abs(l0dVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            mb0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(hl.V0(i4, false), PorterDuff.Mode.SRC_IN);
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
        rzc rzcVar = this.s;
        if (!rzcVar.b || !this.c.y) {
            mb0 mb0Var = this.a;
            if (mb0Var.getImageReceiver().B() && mb0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rzcVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int w0 = xrb.w0(null, xrb.i7, false);
            int w02 = xrb.w0(null, xrb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
