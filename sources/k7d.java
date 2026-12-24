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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k7d extends aad {
    private final Path s;
    public final RectF w;
    public vq x;
    public final /* synthetic */ r7d y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7d(Activity activity, boolean z, r7d r7dVar) {
        super(activity);
        this.y = r7dVar;
        this.c = new rp((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        cn.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        r7d r7dVar = this.y;
        if (!r7dVar.H0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = r7dVar.g0.getScaleX() * r7dVar.g0.getWidth();
        float scaleY = r7dVar.g0.getScaleY() * r7dVar.g0.getHeight();
        float x = r7dVar.g0.getX() + ((r7dVar.g0.getWidth() - scaleX) / 2.0f);
        float y = r7dVar.g0.getY() + ((r7dVar.g0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = cn.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        r7d r7dVar = this.y;
        if (r7dVar.J0 || r7dVar.H0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            r7dVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || r7dVar.s0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.j(this, new c7d(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        vq vqVar;
        if (Build.VERSION.SDK_INT >= 33 && (vqVar = this.x) != null) {
            t4.l(this, vqVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
