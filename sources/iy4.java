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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iy4 extends FrameLayout {
    public final RectF a;
    public final /* synthetic */ FragmentContextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy4(FragmentContextView fragmentContextView, Context context) {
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
            vg2 groupCall = fragmentContextView.n.getGroupCall();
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
        i22 i22Var;
        vg2 groupCall;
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
                    hy4 hy4Var = fragmentContextView.p0;
                    e eVar = fragmentContextView.h;
                    if (eVar != null && (i22Var = fragmentContextView.n) != null && (groupCall = i22Var.getGroupCall()) != null && groupCall.b != null) {
                        if (fragmentContextView.V0 != 0) {
                            eVar.getConnectionsManager().cancelRequest(fragmentContextView.V0, true);
                            fragmentContextView.V0 = 0;
                        }
                        rfd rfdVar = new rfd();
                        rfdVar.call = groupCall.h(groupCall.a);
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        boolean z = !fragmentContextView.l0;
                        fragmentContextView.l0 = z;
                        groupCall2.schedule_start_subscribed = z;
                        rfdVar.subscribed = z;
                        fragmentContextView.V0 = eVar.getConnectionsManager().sendRequest(rfdVar, null);
                        if (fragmentContextView.o0) {
                            an.r(hy4Var);
                            fragmentContextView.o0 = false;
                        }
                        hy4Var.run();
                        w51 b0 = w51.b0(eVar);
                        if (fragmentContextView.l0) {
                            i = R.raw.silent_unmute;
                            i2 = 2131748419;
                        } else {
                            i = R.raw.silent_mute;
                            i2 = 2131748420;
                        }
                        rw2.v(null, i2, b0, i, 36);
                    }
                }
                fragmentContextView.n0.c(false);
            } else if (motionEvent.getAction() == 3) {
                fragmentContextView.n0.c(false);
            }
        } else {
            o71 o71Var = fragmentContextView.n0;
            if (o71Var != null) {
                o71Var.c(false);
            }
        }
        o71 o71Var2 = fragmentContextView.n0;
        return (o71Var2 != null && o71Var2.i) || super.dispatchTouchEvent(motionEvent);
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
