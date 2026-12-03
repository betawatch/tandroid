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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class iqc extends ssc {
    private final Path s;
    public final RectF w;
    public gp x;
    public final /* synthetic */ pqc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqc(Activity activity, boolean z, pqc pqcVar) {
        super(activity);
        this.y = pqcVar;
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
        pqc pqcVar = this.y;
        if (!pqcVar.E0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = pqcVar.d0.getScaleX() * pqcVar.d0.getWidth();
        float scaleY = pqcVar.d0.getScaleY() * pqcVar.d0.getHeight();
        float x = pqcVar.d0.getX() + ((pqcVar.d0.getWidth() - scaleX) / 2.0f);
        float y = pqcVar.d0.getY() + ((pqcVar.d0.getHeight() - scaleY) / 2.0f);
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
        pqc pqcVar = this.y;
        if (pqcVar.G0 || pqcVar.E0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            pqcVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || pqcVar.p0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.j(this, new zpc(this.y, (byte) 14));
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
