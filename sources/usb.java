// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class usb extends mrb {
    public final kl9 M;
    public final tsb N;
    public final fk9 O;
    public final ImageReceiver P;
    public final go Q;
    public final hp R;
    public boolean S;

    public usb(Context context, orb orbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, s24 s24Var) {
        super(context, orbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        tsb tsbVar = new tsb(this);
        this.N = tsbVar;
        fk9 fk9Var = new fk9(this);
        this.O = fk9Var;
        this.P = new ImageReceiver(this);
        this.Q = new go(this);
        this.R = new hp(false, false, false);
        kl9 d = kl9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.M = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            tsbVar.b(true, false);
        }
        tsbVar.c(getScaleX());
        fk9Var.e(d);
        s24Var.getClass();
        String str = d.f;
        str = str == null ? hh7.V(pn.e(s24Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) s24Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                s24Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.M.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(aee.w0).r.get(this.M.f)) != null) {
            this.P.c0(mz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        hp hpVar = this.R;
        hpVar.b = 17;
        hpVar.x(an.r1("fonts/rcondensedbold.ttf"));
        this.R.w(an.M(18.0f));
        this.R.N = an.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.N.a();
            this.R.u(-1);
        }
    }

    @Override // mrb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        tsb tsbVar = this.N;
        tsbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        tsbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = tsbVar.getBounds().centerX() - measuredWidth2;
        float centerY = tsbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = tsbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = tsbVar.getBounds().centerY() + measuredWidth2;
        float height = (tsbVar.getBounds().height() * 0.427f) + tsbVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float f3 = this.Q.f(false, this.S ? 1.0f : 0.0f);
        Rect rect = an.Q;
        rect.set((int) centerX, (int) an.V1(centerY, f, f3), (int) centerX2, (int) an.V1(centerY2, f2, f3));
        int i = tsbVar.a == 1 ? -1 : -16777216;
        fk9 fk9Var = this.O;
        fk9Var.d(i);
        fk9Var.c(rect);
        fk9Var.a(canvas);
        float height2 = (tsbVar.getBounds().height() * 0.839f) + tsbVar.getBounds().top;
        hp hpVar = this.R;
        hpVar.setBounds(tsbVar.getBounds().left, (int) (height2 - an.M(10.0f)), tsbVar.getBounds().right, (int) (an.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f3, f3, tsbVar.getBounds().centerX(), height2);
        hpVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        go goVar = this.Q;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (nl9.c(storyViews.reactions.get(i).reaction, this.M)) {
                    boolean z2 = z && this.S;
                    this.S = storyViews.reactions.get(i).count > 0;
                    this.R.t(an.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    goVar.f(true, this.S ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.S = false;
        invalidate();
        if (z) {
            return;
        }
        goVar.f(true, this.S ? 1.0f : 0.0f);
    }

    public pn getAnimatedEmojiDrawable() {
        return this.O.b;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.b(true);
        this.P.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.b(false);
        this.P.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.R.w(Math.min(an.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.N.c(f);
            super.setScaleX(f);
        }
    }
}
