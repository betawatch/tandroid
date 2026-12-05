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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cqa extends FrameLayout {
    public final bf0 a;
    public final TextView b;
    public final ie8 c;
    public final View d;
    public final di2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public e97 n;
    public final /* synthetic */ gqa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqa(gqa gqaVar, Context context) {
        super(context);
        this.r = gqaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, j0f.c(-1.0f, -1));
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.getImageReceiver().G0 = true;
        bf0Var.getImageReceiver().H0 = true;
        frameLayout.addView(bf0Var, j0f.c(-1.0f, -1));
        ie8 ie8Var = new ie8(context, (byte) 1);
        ie8Var.b = new RectF();
        this.c = ie8Var;
        ie8Var.setWillNotDraw(false);
        ie8Var.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        frameLayout.addView(ie8Var, j0f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.play_mini_video);
        ie8Var.addView(imageView, j0f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ie8Var.addView(textView, j0f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(lvb.L0(false));
        addView(view, j0f.c(-1.0f, -1));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        di2Var.setVisibility(4);
        di2Var.b(-1, lvb.Ci, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(1);
        addView(di2Var, j0f.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            bf0 bf0Var = this.a;
            if (bf0Var.getImageReceiver().B() && bf0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.E3()) {
            accessibilityNodeInfo.setText(ag6.M0(2131753947, null));
        } else if (e97.L4(this.n.k)) {
            accessibilityNodeInfo.setText(ag6.M0(2131753918, null) + ", " + ag6.z((int) this.n.M0()));
        } else {
            accessibilityNodeInfo.setText(ag6.M0(2131753933, null));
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

    public void setMessageObject(e97 e97Var) {
        TLRPC.PhotoSize photoSize;
        this.n = e97Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(e97Var), false);
        if (!TextUtils.isEmpty(kh7.s1(this.r.s).E1(e97Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        if (e97.L4(e97Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(pl.h0((int) e97Var.M0(), false, false));
            TLRPC.Document F0 = e97Var.F0();
            TLRPC.PhotoSize x = ze4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(F0.thumbs, rt7.q5, false, null, false);
            photoSize = x != x2 ? x2 : null;
            if (x == null) {
                this.a.setImageResource(R.drawable.photo_placeholder_in);
                return;
            }
            BitmapDrawable bitmapDrawable = e97Var.I1;
            bf0 bf0Var = this.a;
            if (bitmapDrawable != null) {
                bf0Var.o(lr5.c(photoSize, F0), "100_100", null, e97Var.I1, e97Var);
                return;
            } else {
                bf0Var.l(lr5.c(photoSize, F0), "100_100", lr5.c(x, F0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, e97Var);
                return;
            }
        }
        TLRPC.MessageMedia messageMedia = e97Var.k.media;
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto) || messageMedia.photo == null || e97Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        this.c.setVisibility(4);
        TLRPC.PhotoSize x3 = ze4.x(e97Var.p0, 50, false, null, false);
        TLRPC.PhotoSize x4 = ze4.x(e97Var.p0, rt7.q5, false, x3, false);
        if (!e97Var.z0 && !os3.q(this.r.s).d(e97Var)) {
            BitmapDrawable bitmapDrawable2 = e97Var.I1;
            bf0 bf0Var2 = this.a;
            if (bitmapDrawable2 != null) {
                bf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, e97Var);
                return;
            } else {
                bf0Var2.l(null, null, lr5.f(x3, e97Var.n0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, e97Var);
                return;
            }
        }
        photoSize = x4 != x3 ? x3 : null;
        BitmapDrawable bitmapDrawable3 = e97Var.I1;
        bf0 bf0Var3 = this.a;
        if (bitmapDrawable3 != null) {
            ImageReceiver imageReceiver = bf0Var3.getImageReceiver();
            lr5 f = lr5.f(x4, e97Var.n0);
            long j = 0;
            BitmapDrawable bitmapDrawable4 = e97Var.I1;
            if (x4 != null) {
                j = x4.size;
            }
            imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, e97Var, e97.S5(e97Var.k) ? 2 : 1);
            return;
        }
        long j2 = 0;
        ImageReceiver imageReceiver2 = bf0Var3.getImageReceiver();
        lr5 f2 = lr5.f(x4, e97Var.n0);
        lr5 f3 = lr5.f(photoSize, e97Var.n0);
        if (x4 != null) {
            j2 = x4.size;
        }
        imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, e97Var, e97.S5(e97Var.k) ? 2 : 1);
    }
}
