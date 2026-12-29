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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nwf extends FrameLayout implements rle {
    public final od0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ owf s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwf(owf owfVar, Context context) {
        super(context);
        this.s = owfVar;
        setWillNotDraw(false);
        od0 od0Var = new od0((byte) 11, context, this);
        this.a = od0Var;
        addView(od0Var, euh.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(yle.L0(false));
        addView(view, euh.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(yle.v0(null, yle.c7, false), yle.v0(null, yle.e7, false));
        addView(checkBox, euh.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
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
        if (obj instanceof q4d) {
            q4d q4dVar = (q4d) obj;
            TLRPC.PhotoSize y = pg4.y(q4dVar.document.thumbs, nm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(q4dVar.document.thumbs, nm.M(180.0f), false, null, false);
            photoSize = y2 != y ? y2 : null;
            long j = photoSize != null ? photoSize.size : q4dVar.document.size;
            if (!q4dVar.pattern) {
                TLRPC.Document document = q4dVar.document;
                if (photoSize != null) {
                    od0Var2.h(1, j, au5.c(photoSize, document), au5.c(y, q4dVar.document), q4dVar, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    od0Var2.h(1, j, au5.b(document), au5.c(y, q4dVar.document), q4dVar, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            n4d n4dVar = q4dVar.settings;
            if (n4dVar.third_background_color != 0) {
                n4d n4dVar2 = q4dVar.settings;
                bp7 bp7Var = new bp7(false, n4dVar2.background_color, n4dVar2.second_background_color, n4dVar2.third_background_color, n4dVar2.fourth_background_color);
                if (q4dVar.settings.intensity >= 0 || !yle.I.o()) {
                    od0Var2.setBackground(bp7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        od0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    od0Var2.getImageReceiver().U(bp7Var.h);
                }
                n4d n4dVar3 = q4dVar.settings;
                X02 = bp7.g(n4dVar3.background_color, n4dVar3.second_background_color, n4dVar3.third_background_color, n4dVar3.fourth_background_color);
            } else {
                od0Var2.setBackgroundColor(yle.a1(n4dVar.background_color));
                X02 = nm.X0(q4dVar.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || q4dVar.settings.third_background_color == 0) {
                od0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(nm.X0(X02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = q4dVar.document;
            long j2 = j;
            if (photoSize != null) {
                au5 c = au5.c(photoSize, document2);
                au5 c2 = au5.c(y, q4dVar.document);
                od0Var = od0Var2;
                od0Var.h(1, j2, c, c2, q4dVar, "180_180", null, "jpg");
            } else {
                au5 c3 = au5.c(y, document2);
                od0Var = od0Var2;
                od0Var.h(1, j2, c3, null, q4dVar, "180_180", null, "jpg");
            }
            od0Var.getImageReceiver().setAlpha(Math.abs(q4dVar.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof mxf)) {
            if (!(obj instanceof nxf)) {
                if (!(obj instanceof fw6)) {
                    this.e = false;
                    return;
                }
                fw6 fw6Var = (fw6) obj;
                TLRPC.Photo photo = fw6Var.K;
                if (photo == null) {
                    od0Var2.p(fw6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize y3 = pg4.y(photo.sizes, nm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y4 = pg4.y(fw6Var.K.sizes, nm.M(180.0f), false, null, false);
                photoSize = y4 != y3 ? y4 : null;
                od0Var2.h(1, photoSize != null ? photoSize.size : 0, au5.i(photoSize, fw6Var.K), au5.i(y3, fw6Var.K), fw6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            nxf nxfVar = (nxf) obj;
            File file = nxfVar.e;
            if (file != null) {
                od0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = nxfVar.d;
            if (file2 != null) {
                od0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(nxfVar.a)) {
                od0Var2.setImageDrawable(yle.Z0(true));
                return;
            } else {
                od0Var2.setImageResource(nxfVar.c);
                return;
            }
        }
        mxf mxfVar = (mxf) obj;
        int i = mxfVar.d;
        int i2 = mxfVar.c;
        int i3 = mxfVar.b;
        if (mxfVar.g == null && !"d".equals(mxfVar.a)) {
            od0Var2.setImageBitmap(null);
            if (mxfVar.j) {
                od0Var2.setBackground(new bp7(false, mxfVar.b, mxfVar.c, mxfVar.d, mxfVar.e));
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
            bp7 bp7Var2 = new bp7(false, mxfVar.b, mxfVar.c, mxfVar.d, mxfVar.e);
            if (mxfVar.h >= 0.0f) {
                od0Var2.setBackground(new bp7(false, mxfVar.b, mxfVar.c, mxfVar.d, mxfVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    od0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                }
            } else {
                od0Var2.getImageReceiver().U(bp7Var2.h);
            }
            X0 = bp7.g(i3, i2, i, mxfVar.e);
        } else {
            od0Var2.setBackground(new bp7(false, mxfVar.b, mxfVar.c, 0, 0));
            X0 = nm.X0(i3, false);
        }
        int i4 = X0;
        if ("d".equals(mxfVar.a)) {
            Bitmap bitmap = mxfVar.l;
            if (bitmap == null) {
                bitmap = uqb.d(R.raw.default_pattern, 100, ex7.J2, -16777216);
                mxfVar.l = bitmap;
            }
            od0Var2.setImageBitmap(bitmap);
            od0Var2.getImageReceiver().setAlpha(Math.abs(mxfVar.h));
            return;
        }
        TLRPC.PhotoSize y5 = pg4.y(mxfVar.g.document.thumbs, 100, false, null, false);
        od0Var2.h(1, y5 != null ? y5.size : mxfVar.g.document.size, au5.c(y5, mxfVar.g.document), null, mxfVar.g, "180_180", null, "jpg");
        od0Var2.getImageReceiver().setAlpha(Math.abs(mxfVar.h));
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
        owf owfVar = this.s;
        if (!owfVar.b || !this.c.y) {
            od0 od0Var = this.a;
            if (od0Var.getImageReceiver().A() && od0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), owfVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // rle
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.c7, false);
            int v02 = yle.v0(null, yle.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
