// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class fkb extends wib {
    public final yd9 J;
    public final ekb K;
    public final sc9 L;
    public final ImageReceiver M;
    public final gn N;
    public final io O;
    public boolean P;

    public fkb(Context context, yib yibVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, vy3 vy3Var) {
        super(context, yibVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        ekb ekbVar = new ekb(this);
        this.K = ekbVar;
        sc9 sc9Var = new sc9(this);
        this.L = sc9Var;
        this.M = new ImageReceiver(this);
        this.N = new gn(this);
        this.O = new io(false, false, false);
        yd9 d = yd9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ekbVar.b(true, false);
        }
        ekbVar.c(getScaleX());
        sc9Var.e(d);
        vy3Var.getClass();
        String str = d.f;
        str = str == null ? bb7.U(qm.e(vy3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) vy3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                vy3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(glc.t0).r.get(this.J.f)) != null) {
            this.M.d0(tt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        io ioVar = this.O;
        ioVar.b = 17;
        ioVar.x(bm.q1("fonts/rcondensedbold.ttf"));
        this.O.w(bm.M(18.0f));
        this.O.N = bm.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // wib
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ekb ekbVar = this.K;
        ekbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        ekbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = ekbVar.getBounds().centerX() - measuredWidth2;
        float centerY = ekbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = ekbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = ekbVar.getBounds().centerY() + measuredWidth2;
        float height = (ekbVar.getBounds().height() * 0.427f) + ekbVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = bm.Q;
        rect.set((int) centerX, (int) bm.U1(centerY, f, e), (int) centerX2, (int) bm.U1(centerY2, f2, e));
        int i = ekbVar.a == 1 ? -1 : -16777216;
        sc9 sc9Var = this.L;
        sc9Var.d(i);
        sc9Var.c(rect);
        sc9Var.a(canvas);
        float height2 = (ekbVar.getBounds().height() * 0.839f) + ekbVar.getBounds().top;
        io ioVar = this.O;
        ioVar.setBounds(ekbVar.getBounds().left, (int) (height2 - bm.M(10.0f)), ekbVar.getBounds().right, (int) (bm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, ekbVar.getBounds().centerX(), height2);
        ioVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        gn gnVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (be9.c(storyViews.reactions.get(i).reaction, this.J)) {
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
