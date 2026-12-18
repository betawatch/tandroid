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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rj9 extends FrameLayout implements c6c {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final xf0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public vk9 x;

    public rj9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = cm.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, zdf.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(R.drawable.msg_reactions_filled).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, zdf.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        addView(xf0Var, zdf.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(j6c.v0(null, j6c.h8, false));
        textView.setTypeface(cm.o());
        addView(textView, zdf.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(on6.S(null, i2));
        vk9 d = vk9.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        xf0 xf0Var = this.e;
        if (str == null) {
            xf0Var.setAnimatedEmojiDrawable(new rm(0, i, this.x.g));
            xf0Var.setVisibility(0);
            imageView.setVisibility(8);
            return;
        }
        ArrayList arrayList = l47.d0(i).h;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
            if (tL_availableReaction.reaction.equals(this.x.f)) {
                xf0Var.o(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", av3.f(tL_availableReaction.static_icon, j6c.U6, 1.0f, null), tL_availableReaction);
                xf0Var.setVisibility(0);
                imageView.setVisibility(8);
                return;
            }
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.nk));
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
        vk9 vk9Var = this.x;
        int i = this.w;
        if (vk9Var != null) {
            accessibilityNodeInfo.setText(on6.G(i, "AccDescrNumberOfPeopleReactions", vk9Var));
        } else {
            accessibilityNodeInfo.setText(on6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(on6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = j6c.lk;
        int v0 = j6c.v0(null, i, false);
        int o = lq2.o(j6c.v0(null, i, false), 16);
        int i2 = j6c.ok;
        int f2 = lq2.f(f, j6c.v0(null, j6c.nk, false), j6c.v0(null, i2, false));
        this.a.setColor(lq2.f(f, o, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        float f3 = this.d;
        View view = this.n;
        if (f == 1.0f) {
            int i3 = (int) f3;
            int o2 = lq2.o(j6c.v0(null, i2, false), 76);
            m7c.R(view, j6c.g0(i3, i3, i3, i3, 0, o2, o2), null, m7c.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i4 = (int) f3;
            int o3 = lq2.o(v0, 76);
            m7c.R(view, j6c.g0(i4, i4, i4, i4, 0, o3, o3), null, m7c.g(i, 76), null);
        }
        invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        TextView textView;
        Drawable drawable;
        Paint paint = this.a;
        if (paint == null || (textView = this.h) == null || (drawable = this.s) == null) {
            return;
        }
        try {
            int v0 = j6c.v0(null, j6c.lk, false);
            int o = lq2.o(v0, 16);
            int f = lq2.f(this.r, j6c.v0(null, j6c.nk, false), j6c.v0(null, j6c.ok, false));
            paint.setColor(lq2.f(this.r, o, v0));
            if (textView.getCurrentTextColor() != f) {
                textView.setTextColor(f);
                drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
