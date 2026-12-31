// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.KeyEvent;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class htf extends qvf {
    private final Path s;
    public final RectF w;
    public iq x;
    public final /* synthetic */ mtf y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public htf(Activity activity, boolean z, mtf mtfVar) {
        super(activity);
        this.y = mtfVar;
        this.c = new ep((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        pm.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mtf mtfVar = this.y;
        if (!mtfVar.H0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = mtfVar.g0.getScaleX() * mtfVar.g0.getWidth();
        float scaleY = mtfVar.g0.getScaleY() * mtfVar.g0.getHeight();
        float x = mtfVar.g0.getX() + ((mtfVar.g0.getWidth() - scaleX) / 2.0f);
        float y = mtfVar.g0.getY() + ((mtfVar.g0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = pm.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        mtf mtfVar = this.y;
        if (mtfVar.J0 || mtfVar.H0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            mtfVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || mtfVar.s0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        sharedState.stopRinging();
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.y.o1) {
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT < 33 || this.x != null) {
            return;
        }
        this.x = v4.o(this, new zsf(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        iq iqVar;
        if (Build.VERSION.SDK_INT >= 33 && (iqVar = this.x) != null) {
            v4.r(this, iqVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
