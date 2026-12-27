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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cpe extends rre {
    private final Path s;
    public final RectF w;
    public tq x;
    public final /* synthetic */ jpe y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpe(Activity activity, boolean z, jpe jpeVar) {
        super(activity);
        this.y = jpeVar;
        this.c = new pp((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        an.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jpe jpeVar = this.y;
        if (!jpeVar.H0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = jpeVar.g0.getScaleX() * jpeVar.g0.getWidth();
        float scaleY = jpeVar.g0.getScaleY() * jpeVar.g0.getHeight();
        float x = jpeVar.g0.getX() + ((jpeVar.g0.getWidth() - scaleX) / 2.0f);
        float y = jpeVar.g0.getY() + ((jpeVar.g0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = an.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        jpe jpeVar = this.y;
        if (jpeVar.J0 || jpeVar.H0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            jpeVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || jpeVar.s0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.j(this, new uoe(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        tq tqVar;
        if (Build.VERSION.SDK_INT >= 33 && (tqVar = this.x) != null) {
            t4.l(this, tqVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
