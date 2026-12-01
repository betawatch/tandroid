// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class dfb extends udb {
    public final o99 J;
    public final cfb K;
    public final h89 L;
    public final ImageReceiver M;
    public final lm N;
    public final gn O;
    public boolean P;

    public dfb(Context context, wdb wdbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, dx3 dx3Var) {
        super(context, wdbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        cfb cfbVar = new cfb(this);
        this.K = cfbVar;
        h89 h89Var = new h89(this);
        this.L = h89Var;
        this.M = new ImageReceiver(this);
        this.N = new lm(this);
        this.O = new gn(false, false, false);
        o99 d = o99.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            cfbVar.b(true, false);
        }
        cfbVar.c(getScaleX());
        h89Var.e(d);
        dx3Var.getClass();
        String str = d.f;
        str = str == null ? z77.U(vl.e(dx3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) dx3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                dx3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(dgc.t0).r.get(this.J.f)) != null) {
            this.M.d0(iq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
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

    @Override // udb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        cfb cfbVar = this.K;
        cfbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        cfbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = cfbVar.getBounds().centerX() - measuredWidth2;
        float centerY = cfbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = cfbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = cfbVar.getBounds().centerY() + measuredWidth2;
        float height = (cfbVar.getBounds().height() * 0.427f) + cfbVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = gl.Q;
        rect.set((int) centerX, (int) gl.S1(centerY, f, e), (int) centerX2, (int) gl.S1(centerY2, f2, e));
        int i = cfbVar.a == 1 ? -1 : -16777216;
        h89 h89Var = this.L;
        h89Var.d(i);
        h89Var.c(rect);
        h89Var.a(canvas);
        float height2 = (cfbVar.getBounds().height() * 0.839f) + cfbVar.getBounds().top;
        gn gnVar = this.O;
        gnVar.setBounds(cfbVar.getBounds().left, (int) (height2 - gl.M(10.0f)), cfbVar.getBounds().right, (int) (gl.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, cfbVar.getBounds().centerX(), height2);
        gnVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        lm lmVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (r99.c(storyViews.reactions.get(i).reaction, this.J)) {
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
