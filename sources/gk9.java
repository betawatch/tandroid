// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gk9 extends FrameLayout implements ypd {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final vg0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public kl9 x;

    public gk9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = an.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, hyg.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(R.drawable.msg_reactions_filled).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, hyg.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        addView(vg0Var, hyg.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(fqd.v0(null, fqd.h8, false));
        textView.setTypeface(an.o());
        addView(textView, hyg.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(oo6.S(null, i2));
        kl9 d = kl9.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        vg0 vg0Var = this.e;
        if (str == null) {
            vg0Var.setAnimatedEmojiDrawable(new pn(0, i, this.x.g));
            vg0Var.setVisibility(0);
            imageView.setVisibility(8);
            return;
        }
        ArrayList arrayList = c57.e0(i).h;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
            if (tL_availableReaction.reaction.equals(this.x.f)) {
                vg0Var.o(mz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", aw3.f(tL_availableReaction.static_icon, fqd.U6, 1.0f, null), tL_availableReaction);
                vg0Var.setVisibility(0);
                imageView.setVisibility(8);
                return;
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.nk));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        float f = this.d;
        canvas.drawRoundRect(rectF, f, f, this.a);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        if (this.r > 0.5d) {
            accessibilityNodeInfo.setSelected(true);
        }
        kl9 kl9Var = this.x;
        int i = this.w;
        if (kl9Var != null) {
            accessibilityNodeInfo.setText(oo6.G(i, "AccDescrNumberOfPeopleReactions", kl9Var));
        } else {
            accessibilityNodeInfo.setText(oo6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(oo6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = fqd.lk;
        int v0 = fqd.v0(null, i, false);
        int p = fr2.p(fqd.v0(null, i, false), 16);
        int i2 = fqd.ok;
        int f2 = fr2.f(f, fqd.v0(null, fqd.nk, false), fqd.v0(null, i2, false));
        this.a.setColor(fr2.f(f, p, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        float f3 = this.d;
        View view = this.n;
        if (f == 1.0f) {
            int i3 = (int) f3;
            int p2 = fr2.p(fqd.v0(null, i2, false), 76);
            hrd.R(view, fqd.h0(i3, i3, i3, i3, 0, p2, p2), null, hrd.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i4 = (int) f3;
            int p3 = fr2.p(v0, 76);
            hrd.R(view, fqd.h0(i4, i4, i4, i4, 0, p3, p3), null, hrd.g(i, 76), null);
        }
        invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        TextView textView;
        Drawable drawable;
        Paint paint = this.a;
        if (paint == null || (textView = this.h) == null || (drawable = this.s) == null) {
            return;
        }
        try {
            int v0 = fqd.v0(null, fqd.lk, false);
            int p = fr2.p(v0, 16);
            int f = fr2.f(this.r, fqd.v0(null, fqd.nk, false), fqd.v0(null, fqd.ok, false));
            paint.setColor(fr2.f(this.r, p, v0));
            if (textView.getCurrentTextColor() != f) {
                textView.setTextColor(f);
                drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
