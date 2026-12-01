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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t0d extends FrameLayout implements vsb {
    public final wb0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ u0d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0d(u0d u0dVar, Context context) {
        super(context);
        this.s = u0dVar;
        setWillNotDraw(false);
        wb0 wb0Var = new wb0((byte) 11, context, this);
        this.a = wb0Var;
        addView(wb0Var, uxe.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, uxe.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ctb.L0(false));
        addView(view, uxe.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(ctb.w0(null, ctb.i7, false), ctb.w0(null, ctb.k7, false));
        addView(checkBox, uxe.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int V0;
        int V02;
        wb0 wb0Var;
        this.h = obj;
        wb0 wb0Var2 = this.a;
        wb0Var2.setVisibility(0);
        this.b.setVisibility(4);
        wb0Var2.setBackgroundDrawable(null);
        wb0Var2.getImageReceiver().p1 = null;
        wb0Var2.getImageReceiver().setAlpha(1.0f);
        wb0Var2.getImageReceiver().P(null);
        wb0Var2.getImageReceiver().W(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = vd4.x(tL_wallPaper.document.thumbs, gl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = vd4.x(tL_wallPaper.document.thumbs, gl.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    wb0Var2.i(1, j, jq5.c(photoSize, document), jq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    wb0Var2.i(1, j, jq5.b(document), jq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                tk7 tk7Var = new tk7(wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, true, false);
                if (tL_wallPaper.settings.intensity >= 0 || !ctb.I.o()) {
                    wb0Var2.setBackground(tk7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        wb0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    wb0Var2.getImageReceiver().W(tk7Var.k);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                V02 = tk7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                wb0Var2.setBackgroundColor(ctb.Y0(wallPaperSettings.background_color));
                V02 = gl.V0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                wb0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(V02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                jq5 c = jq5.c(photoSize, document2);
                jq5 c2 = jq5.c(x, tL_wallPaper.document);
                wb0Var = wb0Var2;
                wb0Var.i(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                jq5 c3 = jq5.c(x, document2);
                wb0Var = wb0Var2;
                wb0Var.i(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            wb0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof o1d)) {
            if (!(obj instanceof p1d)) {
                if (!(obj instanceof wr6)) {
                    this.e = false;
                    return;
                }
                wr6 wr6Var = (wr6) obj;
                TLRPC.Photo photo = wr6Var.K;
                if (photo == null) {
                    wb0Var2.p(wr6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = vd4.x(photo.sizes, gl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = vd4.x(wr6Var.K.sizes, gl.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                wb0Var2.i(1, photoSize != null ? photoSize.size : 0, jq5.i(photoSize, wr6Var.K), jq5.i(x3, wr6Var.K), wr6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            p1d p1dVar = (p1d) obj;
            File file = p1dVar.e;
            if (file != null) {
                wb0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = p1dVar.d;
            if (file2 != null) {
                wb0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(p1dVar.a)) {
                wb0Var2.setImageDrawable(ctb.X0(true));
                return;
            } else {
                wb0Var2.setImageResource(p1dVar.c);
                return;
            }
        }
        o1d o1dVar = (o1d) obj;
        int i = o1dVar.d;
        int i2 = o1dVar.c;
        int i3 = o1dVar.b;
        if (o1dVar.g == null && !"d".equals(o1dVar.a)) {
            wb0Var2.setImageBitmap(null);
            if (o1dVar.j) {
                wb0Var2.setBackground(new tk7(o1dVar.b, o1dVar.c, o1dVar.d, o1dVar.e, true, false));
                return;
            } else if (i2 != 0) {
                wb0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                wb0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            tk7 tk7Var2 = new tk7(o1dVar.b, o1dVar.c, o1dVar.d, o1dVar.e, true, false);
            if (o1dVar.h >= 0.0f) {
                wb0Var2.setBackground(new tk7(o1dVar.b, o1dVar.c, o1dVar.d, o1dVar.e, true, false));
                if (Build.VERSION.SDK_INT >= 29) {
                    wb0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                wb0Var2.getImageReceiver().W(tk7Var2.k);
            }
            V0 = tk7.g(i3, i2, i, o1dVar.e);
        } else {
            wb0Var2.setBackground(new tk7(o1dVar.b, o1dVar.c, 0, 0, true, false));
            V0 = gl.V0(i3, false);
        }
        int i4 = V0;
        if ("d".equals(o1dVar.a)) {
            Bitmap bitmap = o1dVar.l;
            if (bitmap == null) {
                bitmap = jlb.d(R.raw.default_pattern, 100, nr7.J2, -16777216);
                o1dVar.l = bitmap;
            }
            wb0Var2.setImageBitmap(bitmap);
            wb0Var2.getImageReceiver().setAlpha(Math.abs(o1dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = vd4.x(o1dVar.g.document.thumbs, 100, false, null, false);
        wb0Var2.i(1, x5 != null ? x5.size : o1dVar.g.document.size, jq5.c(x5, o1dVar.g.document), null, o1dVar.g, "180_180", null, "jpg");
        wb0Var2.getImageReceiver().setAlpha(Math.abs(o1dVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            wb0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(i4, false), PorterDuff.Mode.SRC_IN);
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
        u0d u0dVar = this.s;
        if (!u0dVar.b || !this.c.y) {
            wb0 wb0Var = this.a;
            if (wb0Var.getImageReceiver().B() && wb0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), u0dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            int w0 = ctb.w0(null, ctb.i7, false);
            int w02 = ctb.w0(null, ctb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
