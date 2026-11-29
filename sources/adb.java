// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class adb extends qbb {
    public final l79 J;
    public final zcb K;
    public final f69 L;
    public final ImageReceiver M;
    public final mn N;
    public final io O;
    public boolean P;

    public adb(Context context, sbb sbbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, yw3 yw3Var) {
        super(context, sbbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        zcb zcbVar = new zcb(this);
        this.K = zcbVar;
        f69 f69Var = new f69(this);
        this.L = f69Var;
        this.M = new ImageReceiver(this);
        this.N = new mn(this);
        this.O = new io(false, false, false);
        l79 d = l79.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            zcbVar.b(true, false);
        }
        zcbVar.c(getScaleX());
        f69Var.e(d);
        yw3Var.getClass();
        String str = d.f;
        str = str == null ? s67.U(wm.e(yw3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) yw3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                yw3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(aec.t0).r.get(this.J.f)) != null) {
            this.M.d0(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        io ioVar = this.O;
        ioVar.b = 17;
        ioVar.x(hm.n1("fonts/rcondensedbold.ttf"));
        this.O.w(hm.L(18.0f));
        this.O.N = hm.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // qbb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        zcb zcbVar = this.K;
        zcbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        zcbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = zcbVar.getBounds().centerX() - measuredWidth2;
        float centerY = zcbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = zcbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = zcbVar.getBounds().centerY() + measuredWidth2;
        float height = (zcbVar.getBounds().height() * 0.427f) + zcbVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = hm.Q;
        rect.set((int) centerX, (int) hm.R1(centerY, f, e), (int) centerX2, (int) hm.R1(centerY2, f2, e));
        int i = zcbVar.a == 1 ? -1 : -16777216;
        f69 f69Var = this.L;
        f69Var.d(i);
        f69Var.c(rect);
        f69Var.a(canvas);
        float height2 = (zcbVar.getBounds().height() * 0.839f) + zcbVar.getBounds().top;
        io ioVar = this.O;
        ioVar.setBounds(zcbVar.getBounds().left, (int) (height2 - hm.L(10.0f)), zcbVar.getBounds().right, (int) (hm.L(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, zcbVar.getBounds().centerX(), height2);
        ioVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        mn mnVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (o79.c(storyViews.reactions.get(i).reaction, this.J)) {
                    boolean z2 = z && this.P;
                    this.P = storyViews.reactions.get(i).count > 0;
                    this.O.t(hm.o0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    mnVar.e(true, this.P ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (z) {
            return;
        }
        mnVar.e(true, this.P ? 1.0f : 0.0f);
    }

    public wm getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(hm.L(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
