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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jqc extends tsc {
    private final Path s;
    public final RectF w;
    public gp x;
    public final /* synthetic */ qqc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqc(Activity activity, boolean z, qqc qqcVar) {
        super(activity);
        this.y = qqcVar;
        this.c = new bo((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        ol.f2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qqc qqcVar = this.y;
        if (!qqcVar.E0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = qqcVar.d0.getScaleX() * qqcVar.d0.getWidth();
        float scaleY = qqcVar.d0.getScaleY() * qqcVar.d0.getHeight();
        float x = qqcVar.d0.getX() + ((qqcVar.d0.getWidth() - scaleX) / 2.0f);
        float y = qqcVar.d0.getY() + ((qqcVar.d0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = ol.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        qqc qqcVar = this.y;
        if (qqcVar.G0 || qqcVar.E0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            qqcVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || qqcVar.p0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.j(this, new aqc(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        gp gpVar;
        if (Build.VERSION.SDK_INT >= 33 && (gpVar = this.x) != null) {
            t4.l(this, gpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
