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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class osc extends yuc {
    private final Path s;
    public final RectF w;
    public tp x;
    public final /* synthetic */ vsc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osc(Activity activity, boolean z, vsc vscVar) {
        super(activity);
        this.y = vscVar;
        this.c = new po((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        am.h2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vsc vscVar = this.y;
        if (!vscVar.E0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = vscVar.d0.getScaleX() * vscVar.d0.getWidth();
        float scaleY = vscVar.d0.getScaleY() * vscVar.d0.getHeight();
        float x = vscVar.d0.getX() + ((vscVar.d0.getWidth() - scaleX) / 2.0f);
        float y = vscVar.d0.getY() + ((vscVar.d0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = am.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        vsc vscVar = this.y;
        if (vscVar.G0 || vscVar.E0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            vscVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || vscVar.p0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.k(this, new gsc(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        tp tpVar;
        if (Build.VERSION.SDK_INT >= 33 && (tpVar = this.x) != null) {
            t4.m(this, tpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
