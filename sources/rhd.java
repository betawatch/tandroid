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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rhd extends FrameLayout implements w6c {
    public final ge0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ shd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhd(shd shdVar, Context context) {
        super(context);
        this.s = shdVar;
        setWillNotDraw(false);
        ge0 ge0Var = new ge0((byte) 11, context, this);
        this.a = ge0Var;
        addView(ge0Var, eff.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(d7c.L0(false));
        addView(view, eff.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(d7c.v0(null, d7c.c7, false), d7c.v0(null, d7c.e7, false));
        addView(checkBox, eff.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int X0;
        int X02;
        ge0 ge0Var;
        this.h = obj;
        ge0 ge0Var2 = this.a;
        ge0Var2.setVisibility(0);
        this.b.setVisibility(4);
        ge0Var2.setBackgroundDrawable(null);
        ge0Var2.getImageReceiver().r1 = null;
        ge0Var2.getImageReceiver().setAlpha(1.0f);
        ge0Var2.getImageReceiver().O(null);
        ge0Var2.getImageReceiver().V(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize y = mk4.y(tL_wallPaper.document.thumbs, cn.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(tL_wallPaper.document.thumbs, cn.M(180.0f), false, null, false);
            photoSize = y2 != y ? y2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    ge0Var2.h(1, j, tz5.c(photoSize, document), tz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    ge0Var2.h(1, j, tz5.b(document), tz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                pu7 pu7Var = new pu7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !d7c.I.o()) {
                    ge0Var2.setBackground(pu7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        ge0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    ge0Var2.getImageReceiver().V(pu7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                X02 = pu7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                ge0Var2.setBackgroundColor(d7c.a1(wallPaperSettings.background_color));
                X02 = cn.X0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                ge0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(cn.X0(X02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                tz5 c = tz5.c(photoSize, document2);
                tz5 c2 = tz5.c(y, tL_wallPaper.document);
                ge0Var = ge0Var2;
                ge0Var.h(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                tz5 c3 = tz5.c(y, document2);
                ge0Var = ge0Var2;
                ge0Var.h(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            ge0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof qid)) {
            if (!(obj instanceof rid)) {
                if (!(obj instanceof p17)) {
                    this.e = false;
                    return;
                }
                p17 p17Var = (p17) obj;
                TLRPC.Photo photo = p17Var.K;
                if (photo == null) {
                    ge0Var2.p(p17Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize y3 = mk4.y(photo.sizes, cn.M(100.0f), false, null, false);
                TLRPC.PhotoSize y4 = mk4.y(p17Var.K.sizes, cn.M(180.0f), false, null, false);
                photoSize = y4 != y3 ? y4 : null;
                ge0Var2.h(1, photoSize != null ? photoSize.size : 0, tz5.i(photoSize, p17Var.K), tz5.i(y3, p17Var.K), p17Var, "180_180", "100_100_b", "jpg");
                return;
            }
            rid ridVar = (rid) obj;
            File file = ridVar.e;
            if (file != null) {
                ge0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = ridVar.d;
            if (file2 != null) {
                ge0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(ridVar.a)) {
                ge0Var2.setImageDrawable(d7c.Z0(true));
                return;
            } else {
                ge0Var2.setImageResource(ridVar.c);
                return;
            }
        }
        qid qidVar = (qid) obj;
        int i = qidVar.d;
        int i2 = qidVar.c;
        int i3 = qidVar.b;
        if (qidVar.g == null && !"d".equals(qidVar.a)) {
            ge0Var2.setImageBitmap(null);
            if (qidVar.j) {
                ge0Var2.setBackground(new pu7(false, qidVar.b, qidVar.c, qidVar.d, qidVar.e));
                return;
            } else if (i2 != 0) {
                ge0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                ge0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            pu7 pu7Var2 = new pu7(false, qidVar.b, qidVar.c, qidVar.d, qidVar.e);
            if (qidVar.h >= 0.0f) {
                ge0Var2.setBackground(new pu7(false, qidVar.b, qidVar.c, qidVar.d, qidVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    ge0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                ge0Var2.getImageReceiver().V(pu7Var2.h);
            }
            X0 = pu7.g(i3, i2, i, qidVar.e);
        } else {
            ge0Var2.setBackground(new pu7(false, qidVar.b, qidVar.c, 0, 0));
            X0 = cn.X0(i3, false);
        }
        int i4 = X0;
        if ("d".equals(qidVar.a)) {
            Bitmap bitmap = qidVar.l;
            if (bitmap == null) {
                bitmap = kzb.d(R.raw.default_pattern, 100, v28.J2, -16777216);
                qidVar.l = bitmap;
            }
            ge0Var2.setImageBitmap(bitmap);
            ge0Var2.getImageReceiver().setAlpha(Math.abs(qidVar.h));
            return;
        }
        TLRPC.PhotoSize y5 = mk4.y(qidVar.g.document.thumbs, 100, false, null, false);
        ge0Var2.h(1, y5 != null ? y5.size : qidVar.g.document.size, tz5.c(y5, qidVar.g.document), null, qidVar.g, "180_180", null, "jpg");
        ge0Var2.getImageReceiver().setAlpha(Math.abs(qidVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            ge0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(cn.X0(i4, false), PorterDuff.Mode.SRC_IN);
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
        shd shdVar = this.s;
        if (!shdVar.b || !this.c.y) {
            ge0 ge0Var = this.a;
            if (ge0Var.getImageReceiver().A() && ge0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), shdVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            int v0 = d7c.v0(null, d7c.c7, false);
            int v02 = d7c.v0(null, d7c.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
