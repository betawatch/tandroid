// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class osa extends FrameLayout {
    public final mf0 a;
    public final TextView b;
    public final ng8 c;
    public final View d;
    public final yi2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public xa7 n;
    public final /* synthetic */ rsa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osa(rsa rsaVar, Context context) {
        super(context);
        this.r = rsaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, x2f.c(-1.0f, -1));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.getImageReceiver().G0 = true;
        mf0Var.getImageReceiver().H0 = true;
        frameLayout.addView(mf0Var, x2f.c(-1.0f, -1));
        ng8 ng8Var = new ng8(context, (byte) 1);
        ng8Var.b = new RectF();
        this.c = ng8Var;
        ng8Var.setWillNotDraw(false);
        ng8Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        frameLayout.addView(ng8Var, x2f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.play_mini_video);
        ng8Var.addView(imageView, x2f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ng8Var.addView(textView, x2f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(vxb.K0(false));
        addView(view, x2f.c(-1.0f, -1));
        yi2 yi2Var = new yi2(21, null, context);
        this.e = yi2Var;
        yi2Var.setVisibility(4);
        yi2Var.b(-1, vxb.ui, vxb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(1);
        addView(yi2Var, x2f.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.e.a.q) {
            mf0 mf0Var = this.a;
            if (mf0Var.getImageReceiver().B() && mf0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.F3()) {
            accessibilityNodeInfo.setText(fi6.M0(2131753947, null));
        } else if (xa7.N4(this.n.k)) {
            accessibilityNodeInfo.setText(fi6.M0(2131753918, null) + ", " + fi6.z((int) this.n.M0()));
        } else {
            accessibilityNodeInfo.setText(fi6.M0(2131753933, null));
        }
        if (this.e.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    public void setMessageObject(xa7 xa7Var) {
        TLRPC.PhotoSize photoSize;
        this.n = xa7Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(xa7Var), false);
        if (!TextUtils.isEmpty(ij7.s1(this.r.s).E1(xa7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        if (xa7.N4(xa7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(bm.h0((int) xa7Var.M0(), false, false));
            TLRPC.Document F0 = xa7Var.F0();
            TLRPC.PhotoSize x = uf4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = uf4.x(F0.thumbs, ov7.q5, false, null, false);
            photoSize = x != x2 ? x2 : null;
            if (x == null) {
                this.a.setImageResource(R.drawable.photo_placeholder_in);
                return;
            }
            BitmapDrawable bitmapDrawable = xa7Var.I1;
            mf0 mf0Var = this.a;
            if (bitmapDrawable != null) {
                mf0Var.o(qt5.c(photoSize, F0), "100_100", null, xa7Var.I1, xa7Var);
                return;
            } else {
                mf0Var.l(qt5.c(photoSize, F0), "100_100", qt5.c(x, F0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, xa7Var);
                return;
            }
        }
        TLRPC.MessageMedia messageMedia = xa7Var.k.media;
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto) || messageMedia.photo == null || xa7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        this.c.setVisibility(4);
        TLRPC.PhotoSize x3 = uf4.x(xa7Var.p0, 50, false, null, false);
        TLRPC.PhotoSize x4 = uf4.x(xa7Var.p0, ov7.q5, false, x3, false);
        if (!xa7Var.z0 && !it3.q(this.r.s).d(xa7Var)) {
            BitmapDrawable bitmapDrawable2 = xa7Var.I1;
            mf0 mf0Var2 = this.a;
            if (bitmapDrawable2 != null) {
                mf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, xa7Var);
                return;
            } else {
                mf0Var2.l(null, null, qt5.f(x3, xa7Var.n0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, xa7Var);
                return;
            }
        }
        photoSize = x4 != x3 ? x3 : null;
        BitmapDrawable bitmapDrawable3 = xa7Var.I1;
        mf0 mf0Var3 = this.a;
        if (bitmapDrawable3 != null) {
            ImageReceiver imageReceiver = mf0Var3.getImageReceiver();
            qt5 f = qt5.f(x4, xa7Var.n0);
            long j = 0;
            BitmapDrawable bitmapDrawable4 = xa7Var.I1;
            if (x4 != null) {
                j = x4.size;
            }
            imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, xa7Var, xa7.V5(xa7Var.k) ? 2 : 1);
            return;
        }
        long j2 = 0;
        ImageReceiver imageReceiver2 = mf0Var3.getImageReceiver();
        qt5 f2 = qt5.f(x4, xa7Var.n0);
        qt5 f3 = qt5.f(photoSize, xa7Var.n0);
        if (x4 != null) {
            j2 = x4.size;
        }
        imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, xa7Var, xa7.V5(xa7Var.k) ? 2 : 1);
    }
}
