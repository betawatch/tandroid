// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class iib extends ahb {
    public final sc9 J;
    public final hib K;
    public final nb9 L;
    public final ImageReceiver M;
    public final fn N;
    public final ho O;
    public boolean P;

    public iib(Context context, chb chbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, ey3 ey3Var) {
        super(context, chbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        hib hibVar = new hib(this);
        this.K = hibVar;
        nb9 nb9Var = new nb9(this);
        this.L = nb9Var;
        this.M = new ImageReceiver(this);
        this.N = new fn(this);
        this.O = new ho(false, false, false);
        sc9 d = sc9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            hibVar.b(true, false);
        }
        hibVar.c(getScaleX());
        nb9Var.e(d);
        ey3Var.getClass();
        String str = d.f;
        str = str == null ? ca7.U(pm.e(ey3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) ey3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                ey3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(djc.t0).r.get(this.J.f)) != null) {
            this.M.d0(vs5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        ho hoVar = this.O;
        hoVar.b = 17;
        hoVar.x(am.q1("fonts/rcondensedbold.ttf"));
        this.O.w(am.M(18.0f));
        this.O.N = am.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // ahb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        hib hibVar = this.K;
        hibVar.setBounds(0, 0, measuredWidth, measuredHeight);
        hibVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = hibVar.getBounds().centerX() - measuredWidth2;
        float centerY = hibVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = hibVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = hibVar.getBounds().centerY() + measuredWidth2;
        float height = (hibVar.getBounds().height() * 0.427f) + hibVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = am.Q;
        rect.set((int) centerX, (int) am.U1(centerY, f, e), (int) centerX2, (int) am.U1(centerY2, f2, e));
        int i = hibVar.a == 1 ? -1 : -16777216;
        nb9 nb9Var = this.L;
        nb9Var.d(i);
        nb9Var.c(rect);
        nb9Var.a(canvas);
        float height2 = (hibVar.getBounds().height() * 0.839f) + hibVar.getBounds().top;
        ho hoVar = this.O;
        hoVar.setBounds(hibVar.getBounds().left, (int) (height2 - am.M(10.0f)), hibVar.getBounds().right, (int) (am.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, hibVar.getBounds().centerX(), height2);
        hoVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        fn fnVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (vc9.c(storyViews.reactions.get(i).reaction, this.J)) {
                    boolean z2 = z && this.P;
                    this.P = storyViews.reactions.get(i).count > 0;
                    this.O.t(am.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    fnVar.e(true, this.P ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (z) {
            return;
        }
        fnVar.e(true, this.P ? 1.0f : 0.0f);
    }

    public pm getAnimatedEmojiDrawable() {
        return this.L.b;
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
        this.L.b(true);
        this.M.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.b(false);
        this.M.K();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.O.w(Math.min(am.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
