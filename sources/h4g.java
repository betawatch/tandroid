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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h4g extends FrameLayout implements tue {
    public final jd0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ i4g s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4g(i4g i4gVar, Context context) {
        super(context);
        this.s = i4gVar;
        setWillNotDraw(false);
        jd0 jd0Var = new jd0((byte) 12, context, this);
        this.a = jd0Var;
        addView(jd0Var, g2i.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ave.L0(false));
        addView(view, g2i.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(ave.v0(null, ave.c7, false), ave.v0(null, ave.e7, false));
        addView(checkBox, g2i.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int X0;
        int X02;
        jd0 jd0Var;
        this.h = obj;
        jd0 jd0Var2 = this.a;
        jd0Var2.setVisibility(0);
        this.b.setVisibility(4);
        jd0Var2.setBackgroundDrawable(null);
        jd0Var2.getImageReceiver().r1 = null;
        jd0Var2.getImageReceiver().setAlpha(1.0f);
        jd0Var2.getImageReceiver().O(null);
        jd0Var2.getImageReceiver().U(null);
        this.e = obj == obj2;
        if (obj instanceof mbd) {
            mbd mbdVar = (mbd) obj;
            TLRPC.PhotoSize y = le4.y(mbdVar.document.thumbs, pm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = le4.y(mbdVar.document.thumbs, pm.M(180.0f), false, null, false);
            photoSize = y2 != y ? y2 : null;
            long j = photoSize != null ? photoSize.size : mbdVar.document.size;
            if (!mbdVar.pattern) {
                TLRPC.Document document = mbdVar.document;
                if (photoSize != null) {
                    jd0Var2.h(1, j, tq5.d(photoSize, document), tq5.d(y, mbdVar.document), mbdVar, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    jd0Var2.h(1, j, tq5.c(document), tq5.d(y, mbdVar.document), mbdVar, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            jbd jbdVar = mbdVar.settings;
            if (jbdVar.third_background_color != 0) {
                jbd jbdVar2 = mbdVar.settings;
                vk7 vk7Var = new vk7(false, jbdVar2.background_color, jbdVar2.second_background_color, jbdVar2.third_background_color, jbdVar2.fourth_background_color);
                if (mbdVar.settings.intensity >= 0 || !ave.I.o()) {
                    jd0Var2.setBackground(vk7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        jd0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    jd0Var2.getImageReceiver().U(vk7Var.h);
                }
                jbd jbdVar3 = mbdVar.settings;
                X02 = vk7.g(jbdVar3.background_color, jbdVar3.second_background_color, jbdVar3.third_background_color, jbdVar3.fourth_background_color);
            } else {
                jd0Var2.setBackgroundColor(ave.a1(jbdVar.background_color));
                X02 = pm.X0(mbdVar.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || mbdVar.settings.third_background_color == 0) {
                jd0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(pm.X0(X02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = mbdVar.document;
            long j2 = j;
            if (photoSize != null) {
                tq5 d = tq5.d(photoSize, document2);
                tq5 d2 = tq5.d(y, mbdVar.document);
                jd0Var = jd0Var2;
                jd0Var.h(1, j2, d, d2, mbdVar, "180_180", null, "jpg");
            } else {
                tq5 d3 = tq5.d(y, document2);
                jd0Var = jd0Var2;
                jd0Var.h(1, j2, d3, null, mbdVar, "180_180", null, "jpg");
            }
            jd0Var.getImageReceiver().setAlpha(Math.abs(mbdVar.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof g5g)) {
            if (!(obj instanceof h5g)) {
                if (!(obj instanceof hs6)) {
                    this.e = false;
                    return;
                }
                hs6 hs6Var = (hs6) obj;
                TLRPC.Photo photo = hs6Var.K;
                if (photo == null) {
                    jd0Var2.p(hs6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize y3 = le4.y(photo.sizes, pm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y4 = le4.y(hs6Var.K.sizes, pm.M(180.0f), false, null, false);
                photoSize = y4 != y3 ? y4 : null;
                jd0Var2.h(1, photoSize != null ? photoSize.size : 0, tq5.j(photoSize, hs6Var.K), tq5.j(y3, hs6Var.K), hs6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            h5g h5gVar = (h5g) obj;
            File file = h5gVar.e;
            if (file != null) {
                jd0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = h5gVar.d;
            if (file2 != null) {
                jd0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(h5gVar.a)) {
                jd0Var2.setImageDrawable(ave.Z0(true));
                return;
            } else {
                jd0Var2.setImageResource(h5gVar.c);
                return;
            }
        }
        g5g g5gVar = (g5g) obj;
        int i = g5gVar.d;
        int i2 = g5gVar.c;
        int i3 = g5gVar.b;
        if (g5gVar.g == null && !"d".equals(g5gVar.a)) {
            jd0Var2.setImageBitmap(null);
            if (g5gVar.j) {
                jd0Var2.setBackground(new vk7(false, g5gVar.b, g5gVar.c, g5gVar.d, g5gVar.e));
                return;
            } else if (i2 != 0) {
                jd0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                jd0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            vk7 vk7Var2 = new vk7(false, g5gVar.b, g5gVar.c, g5gVar.d, g5gVar.e);
            if (g5gVar.h >= 0.0f) {
                jd0Var2.setBackground(new vk7(false, g5gVar.b, g5gVar.c, g5gVar.d, g5gVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    jd0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                jd0Var2.getImageReceiver().U(vk7Var2.h);
            }
            X0 = vk7.g(i3, i2, i, g5gVar.e);
        } else {
            jd0Var2.setBackground(new vk7(false, g5gVar.b, g5gVar.c, 0, 0));
            X0 = pm.X0(i3, false);
        }
        int i4 = X0;
        if ("d".equals(g5gVar.a)) {
            Bitmap bitmap = g5gVar.l;
            if (bitmap == null) {
                bitmap = jjb.d(R.raw.default_pattern, 100, ws7.J2, -16777216);
                g5gVar.l = bitmap;
            }
            jd0Var2.setImageBitmap(bitmap);
            jd0Var2.getImageReceiver().setAlpha(Math.abs(g5gVar.h));
            return;
        }
        TLRPC.PhotoSize y5 = le4.y(g5gVar.g.document.thumbs, 100, false, null, false);
        jd0Var2.h(1, y5 != null ? y5.size : g5gVar.g.document.size, tq5.d(y5, g5gVar.g.document), null, g5gVar.g, "180_180", null, "jpg");
        jd0Var2.getImageReceiver().setAlpha(Math.abs(g5gVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            jd0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(pm.X0(i4, false), PorterDuff.Mode.SRC_IN);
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
        i4g i4gVar = this.s;
        if (!i4gVar.b || !this.c.y) {
            jd0 jd0Var = this.a;
            if (jd0Var.getImageReceiver().A() && jd0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), i4gVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // tue
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.c7, false);
            int v02 = ave.v0(null, ave.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
