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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h4d extends FrameLayout implements fwb {
    public final uc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ i4d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4d(i4d i4dVar, Context context) {
        super(context);
        this.s = i4dVar;
        setWillNotDraw(false);
        uc0 uc0Var = new uc0((byte) 11, context, this);
        this.a = uc0Var;
        addView(uc0Var, k1f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(nwb.M0(false));
        addView(view, k1f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(nwb.x0(null, nwb.i7, false), nwb.x0(null, nwb.k7, false));
        addView(checkBox, k1f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int W0;
        int W02;
        uc0 uc0Var;
        this.h = obj;
        uc0 uc0Var2 = this.a;
        uc0Var2.setVisibility(0);
        this.b.setVisibility(4);
        uc0Var2.setBackgroundDrawable(null);
        uc0Var2.getImageReceiver().p1 = null;
        uc0Var2.getImageReceiver().setAlpha(1.0f);
        uc0Var2.getImageReceiver().P(null);
        uc0Var2.getImageReceiver().W(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = hf4.x(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(tL_wallPaper.document.thumbs, bm.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    uc0Var2.i(1, j, ws5.c(photoSize, document), ws5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    uc0Var2.i(1, j, ws5.b(document), ws5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                kn7 kn7Var = new kn7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !nwb.I.o()) {
                    uc0Var2.setBackground(kn7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        uc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    uc0Var2.getImageReceiver().W(kn7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                W02 = kn7.f(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                uc0Var2.setBackgroundColor(nwb.Z0(wallPaperSettings.background_color));
                W02 = bm.W0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                uc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(W02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                ws5 c = ws5.c(photoSize, document2);
                ws5 c2 = ws5.c(x, tL_wallPaper.document);
                uc0Var = uc0Var2;
                uc0Var.i(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                ws5 c3 = ws5.c(x, document2);
                uc0Var = uc0Var2;
                uc0Var.i(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            uc0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof g5d)) {
            if (!(obj instanceof h5d)) {
                if (!(obj instanceof lu6)) {
                    this.e = false;
                    return;
                }
                lu6 lu6Var = (lu6) obj;
                TLRPC.Photo photo = lu6Var.K;
                if (photo == null) {
                    uc0Var2.p(lu6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = hf4.x(photo.sizes, bm.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = hf4.x(lu6Var.K.sizes, bm.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                uc0Var2.i(1, photoSize != null ? photoSize.size : 0, ws5.i(photoSize, lu6Var.K), ws5.i(x3, lu6Var.K), lu6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            h5d h5dVar = (h5d) obj;
            File file = h5dVar.e;
            if (file != null) {
                uc0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = h5dVar.d;
            if (file2 != null) {
                uc0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(h5dVar.a)) {
                uc0Var2.setImageDrawable(nwb.Y0(true));
                return;
            } else {
                uc0Var2.setImageResource(h5dVar.c);
                return;
            }
        }
        g5d g5dVar = (g5d) obj;
        int i = g5dVar.d;
        int i2 = g5dVar.c;
        int i3 = g5dVar.b;
        if (g5dVar.g == null && !"d".equals(g5dVar.a)) {
            uc0Var2.setImageBitmap(null);
            if (g5dVar.j) {
                uc0Var2.setBackground(new kn7(false, g5dVar.b, g5dVar.c, g5dVar.d, g5dVar.e));
                return;
            } else if (i2 != 0) {
                uc0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                uc0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            kn7 kn7Var2 = new kn7(false, g5dVar.b, g5dVar.c, g5dVar.d, g5dVar.e);
            if (g5dVar.h >= 0.0f) {
                uc0Var2.setBackground(new kn7(false, g5dVar.b, g5dVar.c, g5dVar.d, g5dVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    uc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                uc0Var2.getImageReceiver().W(kn7Var2.h);
            }
            W0 = kn7.f(i3, i2, i, g5dVar.e);
        } else {
            uc0Var2.setBackground(new kn7(false, g5dVar.b, g5dVar.c, 0, 0));
            W0 = bm.W0(i3, false);
        }
        int i4 = W0;
        if ("d".equals(g5dVar.a)) {
            Bitmap bitmap = g5dVar.l;
            if (bitmap == null) {
                bitmap = uob.d(R.raw.default_pattern, 100, dv7.J2, -16777216);
                g5dVar.l = bitmap;
            }
            uc0Var2.setImageBitmap(bitmap);
            uc0Var2.getImageReceiver().setAlpha(Math.abs(g5dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = hf4.x(g5dVar.g.document.thumbs, 100, false, null, false);
        uc0Var2.i(1, x5 != null ? x5.size : g5dVar.g.document.size, ws5.c(x5, g5dVar.g.document), null, g5dVar.g, "180_180", null, "jpg");
        uc0Var2.getImageReceiver().setAlpha(Math.abs(g5dVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            uc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(i4, false), PorterDuff.Mode.SRC_IN);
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
        i4d i4dVar = this.s;
        if (!i4dVar.b || !this.c.y) {
            uc0 uc0Var = this.a;
            if (uc0Var.getImageReceiver().B() && uc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), i4dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // fwb
    public final void updateColors() {
        try {
            int x0 = nwb.x0(null, nwb.i7, false);
            int x02 = nwb.x0(null, nwb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (x0 != this.n || x02 != this.r)) {
                this.n = x0;
                this.r = x02;
                checkBox.c(x0, x02);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
