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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u0b extends FrameLayout {
    public final vg0 a;
    public final TextView b;
    public final rn8 c;
    public final View d;
    public final vk2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public hh7 n;
    public final /* synthetic */ x0b r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0b(x0b x0bVar, Context context) {
        super(context);
        this.r = x0bVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, hyg.c(-1.0f, -1));
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.getImageReceiver().J0 = true;
        vg0Var.getImageReceiver().K0 = true;
        frameLayout.addView(vg0Var, hyg.c(-1.0f, -1));
        rn8 rn8Var = new rn8(context, (byte) 1);
        rn8Var.b = new RectF();
        this.c = rn8Var;
        rn8Var.setWillNotDraw(false);
        rn8Var.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        frameLayout.addView(rn8Var, hyg.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.play_mini_video);
        rn8Var.addView(imageView, hyg.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        rn8Var.addView(textView, hyg.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(fqd.L0(false));
        addView(view, hyg.c(-1.0f, -1));
        vk2 vk2Var = new vk2(21, null, context);
        this.e = vk2Var;
        vk2Var.setVisibility(4);
        vk2Var.b(-1, fqd.ui, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(1);
        addView(vk2Var, hyg.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            vg0 vg0Var = this.a;
            if (vg0Var.getImageReceiver().A() && vg0Var.getImageReceiver().l1 == 1.0f && !PhotoViewer.Q0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.P3()) {
            accessibilityNodeInfo.setText(oo6.M0(2131753915, null));
        } else if (hh7.X4(this.n.k)) {
            accessibilityNodeInfo.setText(oo6.M0(2131753886, null) + ", " + oo6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(oo6.M0(2131753901, null));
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

    public void setMessageObject(hh7 hh7Var) {
        TLRPC.PhotoSize photoSize;
        this.n = hh7Var;
        this.a.getImageReceiver().u0(!PhotoViewer.Q0(hh7Var), false);
        if (!TextUtils.isEmpty(wp7.w1(this.r.s).I1(hh7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        if (hh7.X4(hh7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(an.h0((int) hh7Var.P0(), false, false));
            TLRPC.Document I0 = hh7Var.I0();
            TLRPC.PhotoSize y = gk4.y(I0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize y2 = gk4.y(I0.thumbs, q28.q5, false, null, false);
            photoSize = y != y2 ? y2 : null;
            if (y == null) {
                this.a.setImageResource(R.drawable.photo_placeholder_in);
                return;
            }
            BitmapDrawable bitmapDrawable = hh7Var.I1;
            vg0 vg0Var = this.a;
            if (bitmapDrawable != null) {
                vg0Var.o(mz5.c(photoSize, I0), "100_100", null, hh7Var.I1, hh7Var);
                return;
            } else {
                vg0Var.l(mz5.c(photoSize, I0), "100_100", mz5.c(y, I0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, hh7Var);
                return;
            }
        }
        TLRPC.MessageMedia messageMedia = hh7Var.k.media;
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto) || messageMedia.photo == null || hh7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        this.c.setVisibility(4);
        TLRPC.PhotoSize y3 = gk4.y(hh7Var.p0, 50, false, null, false);
        TLRPC.PhotoSize y4 = gk4.y(hh7Var.p0, q28.q5, false, y3, false);
        if (!hh7Var.z0 && !bx3.q(this.r.s).d(hh7Var)) {
            BitmapDrawable bitmapDrawable2 = hh7Var.I1;
            vg0 vg0Var2 = this.a;
            if (bitmapDrawable2 != null) {
                vg0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, hh7Var);
                return;
            } else {
                vg0Var2.l(null, null, mz5.f(y3, hh7Var.n0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, hh7Var);
                return;
            }
        }
        photoSize = y4 != y3 ? y3 : null;
        BitmapDrawable bitmapDrawable3 = hh7Var.I1;
        vg0 vg0Var3 = this.a;
        if (bitmapDrawable3 != null) {
            ImageReceiver imageReceiver = vg0Var3.getImageReceiver();
            mz5 f = mz5.f(y4, hh7Var.n0);
            long j = 0;
            BitmapDrawable bitmapDrawable4 = hh7Var.I1;
            if (y4 != null) {
                j = y4.size;
            }
            imageReceiver.Y(f, "100_100", null, null, bitmapDrawable4, j, null, hh7Var, hh7.f6(hh7Var.k) ? 2 : 1);
            return;
        }
        long j2 = 0;
        ImageReceiver imageReceiver2 = vg0Var3.getImageReceiver();
        mz5 f2 = mz5.f(y4, hh7Var.n0);
        mz5 f3 = mz5.f(photoSize, hh7Var.n0);
        if (y4 != null) {
            j2 = y4.size;
        }
        imageReceiver2.Y(f2, "100_100", f3, "b", null, j2, null, hh7Var, hh7.f6(hh7Var.k) ? 2 : 1);
    }
}
