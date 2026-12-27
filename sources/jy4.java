// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jy4 extends FrameLayout {
    public final RectF a;
    public final /* synthetic */ FragmentContextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.b = fragmentContextView;
        this.a = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        super.dispatchDraw(canvas);
        FragmentContextView fragmentContextView = this.b;
        e eVar = fragmentContextView.h;
        hp hpVar = fragmentContextView.m0;
        if (fragmentContextView.a0 == 4 && fragmentContextView.k0) {
            int M = an.M(24.0f) + ((int) Math.ceil(hpVar.c()));
            if (M != fragmentContextView.i0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{-10121218, -6983683}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                fragmentContextView.g0 = linearGradient;
                fragmentContextView.f0.setShader(linearGradient);
                fragmentContextView.i0 = M;
            }
            wg2 groupCall = fragmentContextView.n.getGroupCall();
            if (eVar == null || groupCall == null || !groupCall.k()) {
                f = 0.0f;
            } else {
                long currentTimeMillis = (groupCall.b.schedule_date * 1000) - eVar.getConnectionsManager().getCurrentTimeMillis();
                f = currentTimeMillis >= 0 ? currentTimeMillis < 5000 ? 1.0f - (currentTimeMillis / 5000.0f) : 0.0f : 1.0f;
                if (currentTimeMillis < 6000) {
                    invalidate();
                }
            }
            fragmentContextView.h0.reset();
            fragmentContextView.h0.postTranslate((-fragmentContextView.i0) * 0.7f * f, 0.0f);
            fragmentContextView.g0.setLocalMatrix(fragmentContextView.h0);
            int measuredWidth = (getMeasuredWidth() - M) - an.M(10.0f);
            int M2 = an.M(10.0f);
            float f2 = measuredWidth;
            float f3 = M2;
            float M3 = an.M(28.0f) + M2;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth + M, M3);
            canvas.save();
            float a = fragmentContextView.n0.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.translate(f2, f3);
            RectF rectF2 = an.P;
            rectF2.set(0.0f, 0.0f, M, an.M(28.0f));
            canvas.drawRoundRect(rectF2, an.M(16.0f), an.M(16.0f), fragmentContextView.f0);
            canvas.translate(an.M(12.0f), an.M(6.0f));
            hpVar.setBounds(0, 0, an.q.x, an.M(16.0f));
            hpVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j22 j22Var;
        wg2 groupCall;
        int i;
        int i2;
        FragmentContextView fragmentContextView = this.b;
        if (fragmentContextView.a0 == 4 && fragmentContextView.k0 && fragmentContextView.n0 != null) {
            boolean contains = this.a.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                fragmentContextView.n0.c(contains);
            } else if (motionEvent.getAction() == 2) {
                if (!contains) {
                    fragmentContextView.n0.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (contains) {
                    iy4 iy4Var = fragmentContextView.p0;
                    e eVar = fragmentContextView.h;
                    if (eVar != null && (j22Var = fragmentContextView.n) != null && (groupCall = j22Var.getGroupCall()) != null && groupCall.b != null) {
                        if (fragmentContextView.V0 != 0) {
                            eVar.getConnectionsManager().cancelRequest(fragmentContextView.V0, true);
                            fragmentContextView.V0 = 0;
                        }
                        bhd bhdVar = new bhd();
                        bhdVar.call = groupCall.h(groupCall.a);
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        boolean z = !fragmentContextView.l0;
                        fragmentContextView.l0 = z;
                        groupCall2.schedule_start_subscribed = z;
                        bhdVar.subscribed = z;
                        fragmentContextView.V0 = eVar.getConnectionsManager().sendRequest(bhdVar, null);
                        if (fragmentContextView.o0) {
                            an.r(iy4Var);
                            fragmentContextView.o0 = false;
                        }
                        iy4Var.run();
                        x51 b0 = x51.b0(eVar);
                        if (fragmentContextView.l0) {
                            i = R.raw.silent_unmute;
                            i2 = 2131748419;
                        } else {
                            i = R.raw.silent_mute;
                            i2 = 2131748420;
                        }
                        sw2.v(null, i2, b0, i, 36);
                    }
                }
                fragmentContextView.n0.c(false);
            } else if (motionEvent.getAction() == 3) {
                fragmentContextView.n0.c(false);
            }
        } else {
            p71 p71Var = fragmentContextView.n0;
            if (p71Var != null) {
                p71Var.c(false);
            }
        }
        p71 p71Var2 = fragmentContextView.n0;
        return (p71Var2 != null && p71Var2.i) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        FragmentContextView fragmentContextView = this.b;
        bf0 bf0Var = fragmentContextView.e0;
        if (bf0Var == null || bf0Var.getVisibility() != 0) {
            return;
        }
        fragmentContextView.e0.invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b.m0 || super.verifyDrawable(drawable);
    }
}
