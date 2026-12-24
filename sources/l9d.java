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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class l9d extends FrameLayout implements h0c {
    public final vc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ m9d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9d(m9d m9dVar, Context context) {
        super(context);
        this.s = m9dVar;
        setWillNotDraw(false);
        vc0 vc0Var = new vc0((byte) 11, context, this);
        this.a = vc0Var;
        addView(vc0Var, n6f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n6f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(p0c.L0(false));
        addView(view, n6f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(p0c.v0(null, p0c.c7, false), p0c.v0(null, p0c.e7, false));
        addView(checkBox, n6f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int X0;
        int X02;
        vc0 vc0Var;
        this.h = obj;
        vc0 vc0Var2 = this.a;
        vc0Var2.setVisibility(0);
        this.b.setVisibility(4);
        vc0Var2.setBackgroundDrawable(null);
        vc0Var2.getImageReceiver().o1 = null;
        vc0Var2.getImageReceiver().setAlpha(1.0f);
        vc0Var2.getImageReceiver().O(null);
        vc0Var2.getImageReceiver().U(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize y = uf4.y(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(tL_wallPaper.document.thumbs, bm.M(180.0f), false, null, false);
            photoSize = y2 != y ? y2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    vc0Var2.i(1, j, gu5.c(photoSize, document), gu5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    vc0Var2.i(1, j, gu5.b(document), gu5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                cp7 cp7Var = new cp7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !p0c.I.o()) {
                    vc0Var2.setBackground(cp7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        vc0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    vc0Var2.getImageReceiver().U(cp7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                X02 = cp7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                vc0Var2.setBackgroundColor(p0c.Z0(wallPaperSettings.background_color));
                X02 = bm.X0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                vc0Var2.getImageReceiver().o1 = new PorterDuffColorFilter(bm.X0(X02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                gu5 c = gu5.c(photoSize, document2);
                gu5 c2 = gu5.c(y, tL_wallPaper.document);
                vc0Var = vc0Var2;
                vc0Var.i(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                gu5 c3 = gu5.c(y, document2);
                vc0Var = vc0Var2;
                vc0Var.i(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            vc0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof kad)) {
            if (!(obj instanceof lad)) {
                if (!(obj instanceof bw6)) {
                    this.e = false;
                    return;
                }
                bw6 bw6Var = (bw6) obj;
                TLRPC.Photo photo = bw6Var.K;
                if (photo == null) {
                    vc0Var2.p(bw6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize y3 = uf4.y(photo.sizes, bm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y4 = uf4.y(bw6Var.K.sizes, bm.M(180.0f), false, null, false);
                photoSize = y4 != y3 ? y4 : null;
                vc0Var2.i(1, photoSize != null ? photoSize.size : 0, gu5.i(photoSize, bw6Var.K), gu5.i(y3, bw6Var.K), bw6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            lad ladVar = (lad) obj;
            File file = ladVar.e;
            if (file != null) {
                vc0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = ladVar.d;
            if (file2 != null) {
                vc0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(ladVar.a)) {
                vc0Var2.setImageDrawable(p0c.Y0(true));
                return;
            } else {
                vc0Var2.setImageResource(ladVar.c);
                return;
            }
        }
        kad kadVar = (kad) obj;
        int i = kadVar.d;
        int i2 = kadVar.c;
        int i3 = kadVar.b;
        if (kadVar.g == null && !"d".equals(kadVar.a)) {
            vc0Var2.setImageBitmap(null);
            if (kadVar.j) {
                vc0Var2.setBackground(new cp7(false, kadVar.b, kadVar.c, kadVar.d, kadVar.e));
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
            cp7 cp7Var2 = new cp7(false, kadVar.b, kadVar.c, kadVar.d, kadVar.e);
            if (kadVar.h >= 0.0f) {
                vc0Var2.setBackground(new cp7(false, kadVar.b, kadVar.c, kadVar.d, kadVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    vc0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                vc0Var2.getImageReceiver().U(cp7Var2.h);
            }
            X0 = cp7.g(i3, i2, i, kadVar.e);
        } else {
            vc0Var2.setBackground(new cp7(false, kadVar.b, kadVar.c, 0, 0));
            X0 = bm.X0(i3, false);
        }
        int i4 = X0;
        if ("d".equals(kadVar.a)) {
            Bitmap bitmap = kadVar.l;
            if (bitmap == null) {
                bitmap = usb.d(R.raw.default_pattern, 100, xw7.J2, -16777216);
                kadVar.l = bitmap;
            }
            vc0Var2.setImageBitmap(bitmap);
            vc0Var2.getImageReceiver().setAlpha(Math.abs(kadVar.h));
            return;
        }
        TLRPC.PhotoSize y5 = uf4.y(kadVar.g.document.thumbs, 100, false, null, false);
        vc0Var2.i(1, y5 != null ? y5.size : kadVar.g.document.size, gu5.c(y5, kadVar.g.document), null, kadVar.g, "180_180", null, "jpg");
        vc0Var2.getImageReceiver().setAlpha(Math.abs(kadVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            vc0Var2.getImageReceiver().o1 = new PorterDuffColorFilter(bm.X0(i4, false), PorterDuff.Mode.SRC_IN);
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
        m9d m9dVar = this.s;
        if (!m9dVar.b || !this.c.y) {
            vc0 vc0Var = this.a;
            if (vc0Var.getImageReceiver().A() && vc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), m9dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            int v0 = p0c.v0(null, p0c.c7, false);
            int v02 = p0c.v0(null, p0c.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
