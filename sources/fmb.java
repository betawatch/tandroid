// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class fmb extends wkb {
    public final vf9 J;
    public final emb K;
    public final qe9 L;
    public final ImageReceiver M;
    public final gn N;
    public final io O;
    public boolean P;

    public fmb(Context context, ykb ykbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, wy3 wy3Var) {
        super(context, ykbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        emb embVar = new emb(this);
        this.K = embVar;
        qe9 qe9Var = new qe9(this);
        this.L = qe9Var;
        this.M = new ImageReceiver(this);
        this.N = new gn(this);
        this.O = new io(false, false, false);
        vf9 d = vf9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            embVar.b(true, false);
        }
        embVar.c(getScaleX());
        qe9Var.e(d);
        wy3Var.getClass();
        String str = d.f;
        str = str == null ? fc7.V(qm.e(wy3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) wy3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                wy3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(znc.t0).r.get(this.J.f)) != null) {
            this.M.b0(gu5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        io ioVar = this.O;
        ioVar.b = 17;
        ioVar.x(bm.r1("fonts/rcondensedbold.ttf"));
        this.O.w(bm.M(18.0f));
        this.O.N = bm.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // wkb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        emb embVar = this.K;
        embVar.setBounds(0, 0, measuredWidth, measuredHeight);
        embVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = embVar.getBounds().centerX() - measuredWidth2;
        float centerY = embVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = embVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = embVar.getBounds().centerY() + measuredWidth2;
        float height = (embVar.getBounds().height() * 0.427f) + embVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float f3 = this.N.f(false, this.P ? 1.0f : 0.0f);
        Rect rect = bm.Q;
        rect.set((int) centerX, (int) bm.V1(centerY, f, f3), (int) centerX2, (int) bm.V1(centerY2, f2, f3));
        int i = embVar.a == 1 ? -1 : -16777216;
        qe9 qe9Var = this.L;
        qe9Var.d(i);
        qe9Var.c(rect);
        qe9Var.a(canvas);
        float height2 = (embVar.getBounds().height() * 0.839f) + embVar.getBounds().top;
        io ioVar = this.O;
        ioVar.setBounds(embVar.getBounds().left, (int) (height2 - bm.M(10.0f)), embVar.getBounds().right, (int) (bm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f3, f3, embVar.getBounds().centerX(), height2);
        ioVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        gn gnVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (yf9.c(storyViews.reactions.get(i).reaction, this.J)) {
                    boolean z2 = z && this.P;
                    this.P = storyViews.reactions.get(i).count > 0;
                    this.O.t(bm.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    gnVar.f(true, this.P ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (z) {
            return;
        }
        gnVar.f(true, this.P ? 1.0f : 0.0f);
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
        this.M.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.b(false);
        this.M.J();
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
