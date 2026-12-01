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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lpc extends wrc {
    private final Path s;
    public final RectF w;
    public to x;
    public final /* synthetic */ spc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpc(Activity activity, boolean z, spc spcVar) {
        super(activity);
        this.y = spcVar;
        this.c = new on((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        gl.f2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        spc spcVar = this.y;
        if (!spcVar.E0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = spcVar.d0.getScaleX() * spcVar.d0.getWidth();
        float scaleY = spcVar.d0.getScaleY() * spcVar.d0.getHeight();
        float x = spcVar.d0.getX() + ((spcVar.d0.getWidth() - scaleX) / 2.0f);
        float y = spcVar.d0.getY() + ((spcVar.d0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = gl.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        spc spcVar = this.y;
        if (spcVar.G0 || spcVar.E0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            spcVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || spcVar.p0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        sharedState.stopRinging();
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.y.l1) {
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
        this.x = t4.j(this, new cpc(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        to toVar;
        if (Build.VERSION.SDK_INT >= 33 && (toVar = this.x) != null) {
            t4.l(this, toVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
