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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class elf extends nnf {
    private final Path s;
    public final RectF w;
    public gq x;
    public final /* synthetic */ jlf y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elf(Activity activity, boolean z, jlf jlfVar) {
        super(activity);
        this.y = jlfVar;
        this.c = new cp((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        nm.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jlf jlfVar = this.y;
        if (!jlfVar.H0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = jlfVar.g0.getScaleX() * jlfVar.g0.getWidth();
        float scaleY = jlfVar.g0.getScaleY() * jlfVar.g0.getHeight();
        float x = jlfVar.g0.getX() + ((jlfVar.g0.getWidth() - scaleX) / 2.0f);
        float y = jlfVar.g0.getY() + ((jlfVar.g0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = nm.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        jlf jlfVar = this.y;
        if (jlfVar.J0 || jlfVar.H0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            jlfVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || jlfVar.s0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.o(this, new vkf(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        gq gqVar;
        if (Build.VERSION.SDK_INT >= 33 && (gqVar = this.x) != null) {
            t4.r(this, gqVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
