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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u0d extends FrameLayout implements xsb {
    public final wb0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ v0d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0d(v0d v0dVar, Context context) {
        super(context);
        this.s = v0dVar;
        setWillNotDraw(false);
        wb0 wb0Var = new wb0((byte) 11, context, this);
        this.a = wb0Var;
        addView(wb0Var, vxe.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(etb.L0(false));
        addView(view, vxe.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(etb.w0(null, etb.i7, false), etb.w0(null, etb.k7, false));
        addView(checkBox, vxe.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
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
            TLRPC.PhotoSize x = ud4.x(tL_wallPaper.document.thumbs, gl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(tL_wallPaper.document.thumbs, gl.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    wb0Var2.i(1, j, iq5.c(photoSize, document), iq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    wb0Var2.i(1, j, iq5.b(document), iq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                tk7 tk7Var = new tk7(wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, true, false);
                if (tL_wallPaper.settings.intensity >= 0 || !etb.I.o()) {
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
                wb0Var2.setBackgroundColor(etb.Y0(wallPaperSettings.background_color));
                V02 = gl.V0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                wb0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(V02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                iq5 c = iq5.c(photoSize, document2);
                iq5 c2 = iq5.c(x, tL_wallPaper.document);
                wb0Var = wb0Var2;
                wb0Var.i(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                iq5 c3 = iq5.c(x, document2);
                wb0Var = wb0Var2;
                wb0Var.i(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            wb0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof p1d)) {
            if (!(obj instanceof q1d)) {
                if (!(obj instanceof vr6)) {
                    this.e = false;
                    return;
                }
                vr6 vr6Var = (vr6) obj;
                TLRPC.Photo photo = vr6Var.K;
                if (photo == null) {
                    wb0Var2.p(vr6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = ud4.x(photo.sizes, gl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = ud4.x(vr6Var.K.sizes, gl.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                wb0Var2.i(1, photoSize != null ? photoSize.size : 0, iq5.i(photoSize, vr6Var.K), iq5.i(x3, vr6Var.K), vr6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            q1d q1dVar = (q1d) obj;
            File file = q1dVar.e;
            if (file != null) {
                wb0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = q1dVar.d;
            if (file2 != null) {
                wb0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(q1dVar.a)) {
                wb0Var2.setImageDrawable(etb.X0(true));
                return;
            } else {
                wb0Var2.setImageResource(q1dVar.c);
                return;
            }
        }
        p1d p1dVar = (p1d) obj;
        int i = p1dVar.d;
        int i2 = p1dVar.c;
        int i3 = p1dVar.b;
        if (p1dVar.g == null && !"d".equals(p1dVar.a)) {
            wb0Var2.setImageBitmap(null);
            if (p1dVar.j) {
                wb0Var2.setBackground(new tk7(p1dVar.b, p1dVar.c, p1dVar.d, p1dVar.e, true, false));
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
            tk7 tk7Var2 = new tk7(p1dVar.b, p1dVar.c, p1dVar.d, p1dVar.e, true, false);
            if (p1dVar.h >= 0.0f) {
                wb0Var2.setBackground(new tk7(p1dVar.b, p1dVar.c, p1dVar.d, p1dVar.e, true, false));
                if (Build.VERSION.SDK_INT >= 29) {
                    wb0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                wb0Var2.getImageReceiver().W(tk7Var2.k);
            }
            V0 = tk7.g(i3, i2, i, p1dVar.e);
        } else {
            wb0Var2.setBackground(new tk7(p1dVar.b, p1dVar.c, 0, 0, true, false));
            V0 = gl.V0(i3, false);
        }
        int i4 = V0;
        if ("d".equals(p1dVar.a)) {
            Bitmap bitmap = p1dVar.l;
            if (bitmap == null) {
                bitmap = klb.d(R.raw.default_pattern, 100, or7.J2, -16777216);
                p1dVar.l = bitmap;
            }
            wb0Var2.setImageBitmap(bitmap);
            wb0Var2.getImageReceiver().setAlpha(Math.abs(p1dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = ud4.x(p1dVar.g.document.thumbs, 100, false, null, false);
        wb0Var2.i(1, x5 != null ? x5.size : p1dVar.g.document.size, iq5.c(x5, p1dVar.g.document), null, p1dVar.g, "180_180", null, "jpg");
        wb0Var2.getImageReceiver().setAlpha(Math.abs(p1dVar.h));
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
        v0d v0dVar = this.s;
        if (!v0dVar.b || !this.c.y) {
            wb0 wb0Var = this.a;
            if (wb0Var.getImageReceiver().B() && wb0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v0dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            int w0 = etb.w0(null, etb.i7, false);
            int w02 = etb.w0(null, etb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
