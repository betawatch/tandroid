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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uoa extends FrameLayout {
    public final af0 a;
    public final TextView b;
    public final zc8 c;
    public final View d;
    public final di2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public s87 n;
    public final /* synthetic */ yoa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uoa(yoa yoaVar, Context context) {
        super(context);
        this.r = yoaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, sye.c(-1.0f, -1));
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.getImageReceiver().G0 = true;
        af0Var.getImageReceiver().H0 = true;
        frameLayout.addView(af0Var, sye.c(-1.0f, -1));
        zc8 zc8Var = new zc8(context, (byte) 1);
        zc8Var.b = new RectF();
        this.c = zc8Var;
        zc8Var.setWillNotDraw(false);
        zc8Var.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        frameLayout.addView(zc8Var, sye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.play_mini_video);
        zc8Var.addView(imageView, sye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        zc8Var.addView(textView, sye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(wtb.L0(false));
        addView(view, sye.c(-1.0f, -1));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        di2Var.setVisibility(4);
        di2Var.b(-1, wtb.Ci, wtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(1);
        addView(di2Var, sye.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            af0 af0Var = this.a;
            if (af0Var.getImageReceiver().B() && af0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.D3()) {
            accessibilityNodeInfo.setText(of6.M0(2131753947, null));
        } else if (s87.K4(this.n.k)) {
            accessibilityNodeInfo.setText(of6.M0(2131753918, null) + ", " + of6.z((int) this.n.L0()));
        } else {
            accessibilityNodeInfo.setText(of6.M0(2131753933, null));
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

    public void setMessageObject(s87 s87Var) {
        TLRPC.PhotoSize photoSize;
        this.n = s87Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(s87Var), false);
        if (!TextUtils.isEmpty(yg7.s1(this.r.s).E1(s87Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        if (s87.K4(s87Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(ol.h0((int) s87Var.L0(), false, false));
            TLRPC.Document F0 = s87Var.F0();
            TLRPC.PhotoSize x = pe4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = pe4.x(F0.thumbs, ds7.q5, false, null, false);
            photoSize = x != x2 ? x2 : null;
            if (x == null) {
                this.a.setImageResource(R.drawable.photo_placeholder_in);
                return;
            }
            BitmapDrawable bitmapDrawable = s87Var.I1;
            af0 af0Var = this.a;
            if (bitmapDrawable != null) {
                af0Var.o(cr5.c(photoSize, F0), "100_100", null, s87Var.I1, s87Var);
                return;
            } else {
                af0Var.l(cr5.c(photoSize, F0), "100_100", cr5.c(x, F0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, s87Var);
                return;
            }
        }
        TLRPC.MessageMedia messageMedia = s87Var.k.media;
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto) || messageMedia.photo == null || s87Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        this.c.setVisibility(4);
        TLRPC.PhotoSize x3 = pe4.x(s87Var.p0, 50, false, null, false);
        TLRPC.PhotoSize x4 = pe4.x(s87Var.p0, ds7.q5, false, x3, false);
        if (!s87Var.z0 && !ms3.q(this.r.s).d(s87Var)) {
            BitmapDrawable bitmapDrawable2 = s87Var.I1;
            af0 af0Var2 = this.a;
            if (bitmapDrawable2 != null) {
                af0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, s87Var);
                return;
            } else {
                af0Var2.l(null, null, cr5.f(x3, s87Var.n0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, s87Var);
                return;
            }
        }
        photoSize = x4 != x3 ? x3 : null;
        BitmapDrawable bitmapDrawable3 = s87Var.I1;
        af0 af0Var3 = this.a;
        if (bitmapDrawable3 != null) {
            ImageReceiver imageReceiver = af0Var3.getImageReceiver();
            cr5 f = cr5.f(x4, s87Var.n0);
            long j = 0;
            BitmapDrawable bitmapDrawable4 = s87Var.I1;
            if (x4 != null) {
                j = x4.size;
            }
            imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, s87Var, s87.R5(s87Var.k) ? 2 : 1);
            return;
        }
        long j2 = 0;
        ImageReceiver imageReceiver2 = af0Var3.getImageReceiver();
        cr5 f2 = cr5.f(x4, s87Var.n0);
        cr5 f3 = cr5.f(photoSize, s87Var.n0);
        if (x4 != null) {
            j2 = x4.size;
        }
        imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, s87Var, s87.R5(s87Var.k) ? 2 : 1);
    }
}
