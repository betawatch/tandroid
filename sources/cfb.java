// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cfb extends tdb {
    public final m99 J;
    public final bfb K;
    public final g89 L;
    public final ImageReceiver M;
    public final lm N;
    public final gn O;
    public boolean P;

    public cfb(Context context, vdb vdbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, dx3 dx3Var) {
        super(context, vdbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        bfb bfbVar = new bfb(this);
        this.K = bfbVar;
        g89 g89Var = new g89(this);
        this.L = g89Var;
        this.M = new ImageReceiver(this);
        this.N = new lm(this);
        this.O = new gn(false, false, false);
        m99 d = m99.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            bfbVar.b(true, false);
        }
        bfbVar.c(getScaleX());
        g89Var.e(d);
        dx3Var.getClass();
        String str = d.f;
        str = str == null ? a87.U(vl.e(dx3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) dx3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                dx3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(bgc.t0).r.get(this.J.f)) != null) {
            this.M.d0(jq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        gn gnVar = this.O;
        gnVar.b = 17;
        gnVar.x(gl.o1("fonts/rcondensedbold.ttf"));
        this.O.w(gl.M(18.0f));
        this.O.N = gl.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // tdb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bfb bfbVar = this.K;
        bfbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        bfbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = bfbVar.getBounds().centerX() - measuredWidth2;
        float centerY = bfbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = bfbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = bfbVar.getBounds().centerY() + measuredWidth2;
        float height = (bfbVar.getBounds().height() * 0.427f) + bfbVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = gl.Q;
        rect.set((int) centerX, (int) gl.S1(centerY, f, e), (int) centerX2, (int) gl.S1(centerY2, f2, e));
        int i = bfbVar.a == 1 ? -1 : -16777216;
        g89 g89Var = this.L;
        g89Var.d(i);
        g89Var.c(rect);
        g89Var.a(canvas);
        float height2 = (bfbVar.getBounds().height() * 0.839f) + bfbVar.getBounds().top;
        gn gnVar = this.O;
        gnVar.setBounds(bfbVar.getBounds().left, (int) (height2 - gl.M(10.0f)), bfbVar.getBounds().right, (int) (gl.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, bfbVar.getBounds().centerX(), height2);
        gnVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        lm lmVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (p99.c(storyViews.reactions.get(i).reaction, this.J)) {
                    boolean z2 = z && this.P;
                    this.P = storyViews.reactions.get(i).count > 0;
                    this.O.t(gl.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    lmVar.e(true, this.P ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (z) {
            return;
        }
        lmVar.e(true, this.P ? 1.0f : 0.0f);
    }

    public vl getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(gl.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
