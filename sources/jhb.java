// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jhb extends bgb {
    public final nb9 J;
    public final ihb K;
    public final ha9 L;
    public final ImageReceiver M;
    public final um N;
    public final un O;
    public boolean P;

    public jhb(Context context, dgb dgbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, yx3 yx3Var) {
        super(context, dgbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        ihb ihbVar = new ihb(this);
        this.K = ihbVar;
        ha9 ha9Var = new ha9(this);
        this.L = ha9Var;
        this.M = new ImageReceiver(this);
        this.N = new um(this);
        this.O = new un(false, false, false);
        nb9 d = nb9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ihbVar.b(true, false);
        }
        ihbVar.c(getScaleX());
        ha9Var.e(d);
        yx3Var.getClass();
        String str = d.f;
        str = str == null ? e97.U(em.e(yx3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) yx3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                yx3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(nic.t0).r.get(this.J.f)) != null) {
            this.M.d0(lr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        un unVar = this.O;
        unVar.b = 17;
        unVar.x(pl.p1("fonts/rcondensedbold.ttf"));
        this.O.w(pl.M(18.0f));
        this.O.N = pl.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // bgb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ihb ihbVar = this.K;
        ihbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        ihbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = ihbVar.getBounds().centerX() - measuredWidth2;
        float centerY = ihbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = ihbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = ihbVar.getBounds().centerY() + measuredWidth2;
        float height = (ihbVar.getBounds().height() * 0.427f) + ihbVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = pl.Q;
        rect.set((int) centerX, (int) pl.T1(centerY, f, e), (int) centerX2, (int) pl.T1(centerY2, f2, e));
        int i = ihbVar.a == 1 ? -1 : -16777216;
        ha9 ha9Var = this.L;
        ha9Var.d(i);
        ha9Var.c(rect);
        ha9Var.a(canvas);
        float height2 = (ihbVar.getBounds().height() * 0.839f) + ihbVar.getBounds().top;
        un unVar = this.O;
        unVar.setBounds(ihbVar.getBounds().left, (int) (height2 - pl.M(10.0f)), ihbVar.getBounds().right, (int) (pl.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, ihbVar.getBounds().centerX(), height2);
        unVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        um umVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (qb9.c(storyViews.reactions.get(i).reaction, this.J)) {
                    boolean z2 = z && this.P;
                    this.P = storyViews.reactions.get(i).count > 0;
                    this.O.t(pl.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    umVar.e(true, this.P ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (z) {
            return;
        }
        umVar.e(true, this.P ? 1.0f : 0.0f);
    }

    public em getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(pl.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
