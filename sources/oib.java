// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class oib extends fhb {
    public final bd9 J;
    public final nib K;
    public final wb9 L;
    public final ImageReceiver M;
    public final gn N;
    public final ho O;
    public boolean P;

    public oib(Context context, hhb hhbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, hy3 hy3Var) {
        super(context, hhbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        nib nibVar = new nib(this);
        this.K = nibVar;
        wb9 wb9Var = new wb9(this);
        this.L = wb9Var;
        this.M = new ImageReceiver(this);
        this.N = new gn(this);
        this.O = new ho(false, false, false);
        bd9 d = bd9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            nibVar.b(true, false);
        }
        nibVar.c(getScaleX());
        wb9Var.e(d);
        hy3Var.getClass();
        String str = d.f;
        str = str == null ? pa7.U(qm.e(hy3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) hy3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                hy3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(njc.t0).r.get(this.J.f)) != null) {
            this.M.d0(ws5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        ho hoVar = this.O;
        hoVar.b = 17;
        hoVar.x(bm.q1("fonts/rcondensedbold.ttf"));
        this.O.w(bm.M(18.0f));
        this.O.N = bm.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // fhb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nib nibVar = this.K;
        nibVar.setBounds(0, 0, measuredWidth, measuredHeight);
        nibVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = nibVar.getBounds().centerX() - measuredWidth2;
        float centerY = nibVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = nibVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = nibVar.getBounds().centerY() + measuredWidth2;
        float height = (nibVar.getBounds().height() * 0.427f) + nibVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = bm.Q;
        rect.set((int) centerX, (int) bm.U1(centerY, f, e), (int) centerX2, (int) bm.U1(centerY2, f2, e));
        int i = nibVar.a == 1 ? -1 : -16777216;
        wb9 wb9Var = this.L;
        wb9Var.d(i);
        wb9Var.c(rect);
        wb9Var.a(canvas);
        float height2 = (nibVar.getBounds().height() * 0.839f) + nibVar.getBounds().top;
        ho hoVar = this.O;
        hoVar.setBounds(nibVar.getBounds().left, (int) (height2 - bm.M(10.0f)), nibVar.getBounds().right, (int) (bm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, nibVar.getBounds().centerX(), height2);
        hoVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        gn gnVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (ed9.c(storyViews.reactions.get(i).reaction, this.J)) {
                    boolean z2 = z && this.P;
                    this.P = storyViews.reactions.get(i).count > 0;
                    this.O.t(bm.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    gnVar.e(true, this.P ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (z) {
            return;
        }
        gnVar.e(true, this.P ? 1.0f : 0.0f);
    }

    public qm getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(bm.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
