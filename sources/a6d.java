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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a6d extends o8d {
    private final Path s;
    public final RectF w;
    public vq x;
    public final /* synthetic */ h6d y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6d(Activity activity, boolean z, h6d h6dVar) {
        super(activity);
        this.y = h6dVar;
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
        h6d h6dVar = this.y;
        if (!h6dVar.H0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = h6dVar.g0.getScaleX() * h6dVar.g0.getWidth();
        float scaleY = h6dVar.g0.getScaleY() * h6dVar.g0.getHeight();
        float x = h6dVar.g0.getX() + ((h6dVar.g0.getWidth() - scaleX) / 2.0f);
        float y = h6dVar.g0.getY() + ((h6dVar.g0.getHeight() - scaleY) / 2.0f);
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
        h6d h6dVar = this.y;
        if (h6dVar.J0 || h6dVar.H0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            h6dVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || h6dVar.s0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.j(this, new r5d(this.y, (byte) 14));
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
