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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e4g extends FrameLayout implements xue {
    public final id0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ f4g s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4g(f4g f4gVar, Context context) {
        super(context);
        this.s = f4gVar;
        setWillNotDraw(false);
        id0 id0Var = new id0((byte) 11, context, this);
        this.a = id0Var;
        addView(id0Var, f2i.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, f2i.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(eve.L0(false));
        addView(view, f2i.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(eve.v0(null, eve.c7, false), eve.v0(null, eve.e7, false));
        addView(checkBox, f2i.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        qnc qncVar;
        int X0;
        int X02;
        id0 id0Var;
        this.h = obj;
        id0 id0Var2 = this.a;
        id0Var2.setVisibility(0);
        this.b.setVisibility(4);
        id0Var2.setBackgroundDrawable(null);
        id0Var2.getImageReceiver().r1 = null;
        id0Var2.getImageReceiver().setAlpha(1.0f);
        id0Var2.getImageReceiver().O(null);
        id0Var2.getImageReceiver().U(null);
        this.e = obj == obj2;
        if (obj instanceof qbd) {
            qbd qbdVar = (qbd) obj;
            qnc y = sc4.y(qbdVar.document.thumbs, pm.M(100.0f), false, null, false);
            qnc y2 = sc4.y(qbdVar.document.thumbs, pm.M(180.0f), false, null, false);
            qncVar = y2 != y ? y2 : null;
            long j = qncVar != null ? qncVar.size : qbdVar.document.size;
            if (!qbdVar.pattern) {
                dsb dsbVar = qbdVar.document;
                if (qncVar != null) {
                    id0Var2.i(1, j, vo5.c(qncVar, dsbVar), vo5.c(y, qbdVar.document), qbdVar, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    id0Var2.i(1, j, vo5.b(dsbVar), vo5.c(y, qbdVar.document), qbdVar, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            nbd nbdVar = qbdVar.settings;
            if (nbdVar.third_background_color != 0) {
                nbd nbdVar2 = qbdVar.settings;
                gi7 gi7Var = new gi7(false, nbdVar2.background_color, nbdVar2.second_background_color, nbdVar2.third_background_color, nbdVar2.fourth_background_color);
                if (qbdVar.settings.intensity >= 0 || !eve.I.o()) {
                    id0Var2.setBackground(gi7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        id0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    id0Var2.getImageReceiver().U(gi7Var.h);
                }
                nbd nbdVar3 = qbdVar.settings;
                X02 = gi7.g(nbdVar3.background_color, nbdVar3.second_background_color, nbdVar3.third_background_color, nbdVar3.fourth_background_color);
            } else {
                id0Var2.setBackgroundColor(eve.a1(nbdVar.background_color));
                X02 = pm.X0(qbdVar.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || qbdVar.settings.third_background_color == 0) {
                id0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(pm.X0(X02, false), PorterDuff.Mode.SRC_IN);
            }
            dsb dsbVar2 = qbdVar.document;
            long j2 = j;
            if (qncVar != null) {
                vo5 c = vo5.c(qncVar, dsbVar2);
                vo5 c2 = vo5.c(y, qbdVar.document);
                id0Var = id0Var2;
                id0Var.i(1, j2, c, c2, qbdVar, "180_180", null, "jpg");
            } else {
                vo5 c3 = vo5.c(y, dsbVar2);
                id0Var = id0Var2;
                id0Var.i(1, j2, c3, null, qbdVar, "180_180", null, "jpg");
            }
            id0Var.getImageReceiver().setAlpha(Math.abs(qbdVar.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof b5g)) {
            if (!(obj instanceof c5g)) {
                if (!(obj instanceof zp6)) {
                    this.e = false;
                    return;
                }
                zp6 zp6Var = (zp6) obj;
                TLRPC.Photo photo = zp6Var.K;
                if (photo == null) {
                    id0Var2.p(zp6Var.D, "180_180", null);
                    return;
                }
                qnc y3 = sc4.y(photo.sizes, pm.M(100.0f), false, null, false);
                qnc y4 = sc4.y(zp6Var.K.sizes, pm.M(180.0f), false, null, false);
                qncVar = y4 != y3 ? y4 : null;
                id0Var2.i(1, qncVar != null ? qncVar.size : 0, vo5.h(qncVar, zp6Var.K), vo5.h(y3, zp6Var.K), zp6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            c5g c5gVar = (c5g) obj;
            File file = c5gVar.e;
            if (file != null) {
                id0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = c5gVar.d;
            if (file2 != null) {
                id0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(c5gVar.a)) {
                id0Var2.setImageDrawable(eve.Z0(true));
                return;
            } else {
                id0Var2.setImageResource(c5gVar.c);
                return;
            }
        }
        b5g b5gVar = (b5g) obj;
        int i = b5gVar.d;
        int i2 = b5gVar.c;
        int i3 = b5gVar.b;
        if (b5gVar.g == null && !"d".equals(b5gVar.a)) {
            id0Var2.setImageBitmap(null);
            if (b5gVar.j) {
                id0Var2.setBackground(new gi7(false, b5gVar.b, b5gVar.c, b5gVar.d, b5gVar.e));
                return;
            } else if (i2 != 0) {
                id0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                id0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            gi7 gi7Var2 = new gi7(false, b5gVar.b, b5gVar.c, b5gVar.d, b5gVar.e);
            if (b5gVar.h >= 0.0f) {
                id0Var2.setBackground(new gi7(false, b5gVar.b, b5gVar.c, b5gVar.d, b5gVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    id0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                id0Var2.getImageReceiver().U(gi7Var2.h);
            }
            X0 = gi7.g(i3, i2, i, b5gVar.e);
        } else {
            id0Var2.setBackground(new gi7(false, b5gVar.b, b5gVar.c, 0, 0));
            X0 = pm.X0(i3, false);
        }
        int i4 = X0;
        if ("d".equals(b5gVar.a)) {
            Bitmap bitmap = b5gVar.l;
            if (bitmap == null) {
                bitmap = beb.d(R.raw.default_pattern, 100, jq7.J2, -16777216);
                b5gVar.l = bitmap;
            }
            id0Var2.setImageBitmap(bitmap);
            id0Var2.getImageReceiver().setAlpha(Math.abs(b5gVar.h));
            return;
        }
        qnc y5 = sc4.y(b5gVar.g.document.thumbs, 100, false, null, false);
        id0Var2.i(1, y5 != null ? y5.size : b5gVar.g.document.size, vo5.c(y5, b5gVar.g.document), null, b5gVar.g, "180_180", null, "jpg");
        id0Var2.getImageReceiver().setAlpha(Math.abs(b5gVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            id0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(pm.X0(i4, false), PorterDuff.Mode.SRC_IN);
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
        f4g f4gVar = this.s;
        if (!f4gVar.b || !this.c.y) {
            id0 id0Var = this.a;
            if (id0Var.getImageReceiver().A() && id0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), f4gVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = eve.v0(null, eve.c7, false);
            int v02 = eve.v0(null, eve.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
