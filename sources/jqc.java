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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jqc extends tsc {
    private final Path s;
    public final RectF w;
    public hp x;
    public final /* synthetic */ qqc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqc(Activity activity, boolean z, qqc qqcVar) {
        super(activity);
        this.y = qqcVar;
        this.c = new co((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        pl.g2(activity);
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
        float M = pl.M(4.0f);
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
        hp hpVar;
        if (Build.VERSION.SDK_INT >= 33 && (hpVar = this.x) != null) {
            t4.l(this, hpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
