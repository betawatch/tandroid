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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m3d extends FrameLayout implements kvb {
    public final pc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ n3d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3d(n3d n3dVar, Context context) {
        super(context);
        this.s = n3dVar;
        setWillNotDraw(false);
        pc0 pc0Var = new pc0((byte) 11, context, this);
        this.a = pc0Var;
        addView(pc0Var, n0f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(svb.M0(false));
        addView(view, n0f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(svb.x0(null, svb.i7, false), svb.x0(null, svb.k7, false));
        addView(checkBox, n0f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int V0;
        int V02;
        pc0 pc0Var;
        this.h = obj;
        pc0 pc0Var2 = this.a;
        pc0Var2.setVisibility(0);
        this.b.setVisibility(4);
        pc0Var2.setBackgroundDrawable(null);
        pc0Var2.getImageReceiver().p1 = null;
        pc0Var2.getImageReceiver().setAlpha(1.0f);
        pc0Var2.getImageReceiver().P(null);
        pc0Var2.getImageReceiver().W(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = df4.x(tL_wallPaper.document.thumbs, ul.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = df4.x(tL_wallPaper.document.thumbs, ul.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    pc0Var2.i(1, j, sr5.c(photoSize, document), sr5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    pc0Var2.i(1, j, sr5.b(document), sr5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                em7 em7Var = new em7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !svb.I.o()) {
                    pc0Var2.setBackground(em7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        pc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    pc0Var2.getImageReceiver().W(em7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                V02 = em7.f(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                pc0Var2.setBackgroundColor(svb.Z0(wallPaperSettings.background_color));
                V02 = ul.V0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                pc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(ul.V0(V02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                sr5 c = sr5.c(photoSize, document2);
                sr5 c2 = sr5.c(x, tL_wallPaper.document);
                pc0Var = pc0Var2;
                pc0Var.i(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                sr5 c3 = sr5.c(x, document2);
                pc0Var = pc0Var2;
                pc0Var.i(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            pc0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof k4d)) {
            if (!(obj instanceof l4d)) {
                if (!(obj instanceof gt6)) {
                    this.e = false;
                    return;
                }
                gt6 gt6Var = (gt6) obj;
                TLRPC.Photo photo = gt6Var.K;
                if (photo == null) {
                    pc0Var2.p(gt6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = df4.x(photo.sizes, ul.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = df4.x(gt6Var.K.sizes, ul.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                pc0Var2.i(1, photoSize != null ? photoSize.size : 0, sr5.i(photoSize, gt6Var.K), sr5.i(x3, gt6Var.K), gt6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            l4d l4dVar = (l4d) obj;
            File file = l4dVar.e;
            if (file != null) {
                pc0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = l4dVar.d;
            if (file2 != null) {
                pc0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(l4dVar.a)) {
                pc0Var2.setImageDrawable(svb.Y0(true));
                return;
            } else {
                pc0Var2.setImageResource(l4dVar.c);
                return;
            }
        }
        k4d k4dVar = (k4d) obj;
        int i = k4dVar.d;
        int i2 = k4dVar.c;
        int i3 = k4dVar.b;
        if (k4dVar.g == null && !"d".equals(k4dVar.a)) {
            pc0Var2.setImageBitmap(null);
            if (k4dVar.j) {
                pc0Var2.setBackground(new em7(false, k4dVar.b, k4dVar.c, k4dVar.d, k4dVar.e));
                return;
            } else if (i2 != 0) {
                pc0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                pc0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            em7 em7Var2 = new em7(false, k4dVar.b, k4dVar.c, k4dVar.d, k4dVar.e);
            if (k4dVar.h >= 0.0f) {
                pc0Var2.setBackground(new em7(false, k4dVar.b, k4dVar.c, k4dVar.d, k4dVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    pc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                pc0Var2.getImageReceiver().W(em7Var2.h);
            }
            V0 = em7.f(i3, i2, i, k4dVar.e);
        } else {
            pc0Var2.setBackground(new em7(false, k4dVar.b, k4dVar.c, 0, 0));
            V0 = ul.V0(i3, false);
        }
        int i4 = V0;
        if ("d".equals(k4dVar.a)) {
            Bitmap bitmap = k4dVar.l;
            if (bitmap == null) {
                bitmap = ynb.d(R.raw.default_pattern, 100, yt7.J2, -16777216);
                k4dVar.l = bitmap;
            }
            pc0Var2.setImageBitmap(bitmap);
            pc0Var2.getImageReceiver().setAlpha(Math.abs(k4dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = df4.x(k4dVar.g.document.thumbs, 100, false, null, false);
        pc0Var2.i(1, x5 != null ? x5.size : k4dVar.g.document.size, sr5.c(x5, k4dVar.g.document), null, k4dVar.g, "180_180", null, "jpg");
        pc0Var2.getImageReceiver().setAlpha(Math.abs(k4dVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            pc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(ul.V0(i4, false), PorterDuff.Mode.SRC_IN);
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
        n3d n3dVar = this.s;
        if (!n3dVar.b || !this.c.y) {
            pc0 pc0Var = this.a;
            if (pc0Var.getImageReceiver().B() && pc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), n3dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            int x0 = svb.x0(null, svb.i7, false);
            int x02 = svb.x0(null, svb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (x0 != this.n || x02 != this.r)) {
                this.n = x0;
                this.r = x02;
                checkBox.c(x0, x02);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
