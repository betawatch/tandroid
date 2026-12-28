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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tsf extends FrameLayout implements tie {
    public final od0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ usf s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsf(usf usfVar, Context context) {
        super(context);
        this.s = usfVar;
        setWillNotDraw(false);
        od0 od0Var = new od0((byte) 11, context, this);
        this.a = od0Var;
        addView(od0Var, nqh.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(aje.L0(false));
        addView(view, nqh.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(aje.v0(null, aje.c7, false), aje.v0(null, aje.e7, false));
        addView(checkBox, nqh.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int X0;
        int X02;
        od0 od0Var;
        this.h = obj;
        od0 od0Var2 = this.a;
        od0Var2.setVisibility(0);
        this.b.setVisibility(4);
        od0Var2.setBackgroundDrawable(null);
        od0Var2.getImageReceiver().r1 = null;
        od0Var2.getImageReceiver().setAlpha(1.0f);
        od0Var2.getImageReceiver().O(null);
        od0Var2.getImageReceiver().U(null);
        this.e = obj == obj2;
        if (obj instanceof w1d) {
            w1d w1dVar = (w1d) obj;
            TLRPC.PhotoSize y = og4.y(w1dVar.document.thumbs, nm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = og4.y(w1dVar.document.thumbs, nm.M(180.0f), false, null, false);
            photoSize = y2 != y ? y2 : null;
            long j = photoSize != null ? photoSize.size : w1dVar.document.size;
            if (!w1dVar.pattern) {
                TLRPC.Document document = w1dVar.document;
                if (photoSize != null) {
                    od0Var2.h(1, j, yt5.c(photoSize, document), yt5.c(y, w1dVar.document), w1dVar, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    od0Var2.h(1, j, yt5.b(document), yt5.c(y, w1dVar.document), w1dVar, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            t1d t1dVar = w1dVar.settings;
            if (t1dVar.third_background_color != 0) {
                t1d t1dVar2 = w1dVar.settings;
                wn7 wn7Var = new wn7(false, t1dVar2.background_color, t1dVar2.second_background_color, t1dVar2.third_background_color, t1dVar2.fourth_background_color);
                if (w1dVar.settings.intensity >= 0 || !aje.I.o()) {
                    od0Var2.setBackground(wn7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        od0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    od0Var2.getImageReceiver().U(wn7Var.h);
                }
                t1d t1dVar3 = w1dVar.settings;
                X02 = wn7.g(t1dVar3.background_color, t1dVar3.second_background_color, t1dVar3.third_background_color, t1dVar3.fourth_background_color);
            } else {
                od0Var2.setBackgroundColor(aje.a1(t1dVar.background_color));
                X02 = nm.X0(w1dVar.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || w1dVar.settings.third_background_color == 0) {
                od0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(nm.X0(X02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = w1dVar.document;
            long j2 = j;
            if (photoSize != null) {
                yt5 c = yt5.c(photoSize, document2);
                yt5 c2 = yt5.c(y, w1dVar.document);
                od0Var = od0Var2;
                od0Var.h(1, j2, c, c2, w1dVar, "180_180", null, "jpg");
            } else {
                yt5 c3 = yt5.c(y, document2);
                od0Var = od0Var2;
                od0Var.h(1, j2, c3, null, w1dVar, "180_180", null, "jpg");
            }
            od0Var.getImageReceiver().setAlpha(Math.abs(w1dVar.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof qtf)) {
            if (!(obj instanceof rtf)) {
                if (!(obj instanceof yu6)) {
                    this.e = false;
                    return;
                }
                yu6 yu6Var = (yu6) obj;
                TLRPC.Photo photo = yu6Var.K;
                if (photo == null) {
                    od0Var2.p(yu6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize y3 = og4.y(photo.sizes, nm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y4 = og4.y(yu6Var.K.sizes, nm.M(180.0f), false, null, false);
                photoSize = y4 != y3 ? y4 : null;
                od0Var2.h(1, photoSize != null ? photoSize.size : 0, yt5.i(photoSize, yu6Var.K), yt5.i(y3, yu6Var.K), yu6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            rtf rtfVar = (rtf) obj;
            File file = rtfVar.e;
            if (file != null) {
                od0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = rtfVar.d;
            if (file2 != null) {
                od0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(rtfVar.a)) {
                od0Var2.setImageDrawable(aje.Z0(true));
                return;
            } else {
                od0Var2.setImageResource(rtfVar.c);
                return;
            }
        }
        qtf qtfVar = (qtf) obj;
        int i = qtfVar.d;
        int i2 = qtfVar.c;
        int i3 = qtfVar.b;
        if (qtfVar.g == null && !"d".equals(qtfVar.a)) {
            od0Var2.setImageBitmap(null);
            if (qtfVar.j) {
                od0Var2.setBackground(new wn7(false, qtfVar.b, qtfVar.c, qtfVar.d, qtfVar.e));
                return;
            } else if (i2 != 0) {
                od0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                od0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            wn7 wn7Var2 = new wn7(false, qtfVar.b, qtfVar.c, qtfVar.d, qtfVar.e);
            if (qtfVar.h >= 0.0f) {
                od0Var2.setBackground(new wn7(false, qtfVar.b, qtfVar.c, qtfVar.d, qtfVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    od0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                od0Var2.getImageReceiver().U(wn7Var2.h);
            }
            X0 = wn7.g(i3, i2, i, qtfVar.e);
        } else {
            od0Var2.setBackground(new wn7(false, qtfVar.b, qtfVar.c, 0, 0));
            X0 = nm.X0(i3, false);
        }
        int i4 = X0;
        if ("d".equals(qtfVar.a)) {
            Bitmap bitmap = qtfVar.l;
            if (bitmap == null) {
                bitmap = mob.d(R.raw.default_pattern, 100, yv7.J2, -16777216);
                qtfVar.l = bitmap;
            }
            od0Var2.setImageBitmap(bitmap);
            od0Var2.getImageReceiver().setAlpha(Math.abs(qtfVar.h));
            return;
        }
        TLRPC.PhotoSize y5 = og4.y(qtfVar.g.document.thumbs, 100, false, null, false);
        od0Var2.h(1, y5 != null ? y5.size : qtfVar.g.document.size, yt5.c(y5, qtfVar.g.document), null, qtfVar.g, "180_180", null, "jpg");
        od0Var2.getImageReceiver().setAlpha(Math.abs(qtfVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            od0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(nm.X0(i4, false), PorterDuff.Mode.SRC_IN);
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
        usf usfVar = this.s;
        if (!usfVar.b || !this.c.y) {
            od0 od0Var = this.a;
            if (od0Var.getImageReceiver().A() && od0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), usfVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // tie
    public final void updateColors() {
        try {
            int v0 = aje.v0(null, aje.c7, false);
            int v02 = aje.v0(null, aje.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
