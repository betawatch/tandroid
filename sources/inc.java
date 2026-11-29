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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class inc extends tpc {
    private final Path s;
    public final RectF w;
    public up x;
    public final /* synthetic */ pnc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public inc(Activity activity, boolean z, pnc pncVar) {
        super(activity);
        this.y = pncVar;
        this.c = new qo((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        hm.e2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pnc pncVar = this.y;
        if (!pncVar.E0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = pncVar.d0.getScaleX() * pncVar.d0.getWidth();
        float scaleY = pncVar.d0.getScaleY() * pncVar.d0.getHeight();
        float x = pncVar.d0.getX() + ((pncVar.d0.getWidth() - scaleX) / 2.0f);
        float y = pncVar.d0.getY() + ((pncVar.d0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float L = hm.L(4.0f);
        this.s.addRoundRect(rectF, L, L, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        pnc pncVar = this.y;
        if (pncVar.G0 || pncVar.E0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            pncVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || pncVar.p0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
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
        this.x = t4.j(this, new anc(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        up upVar;
        if (Build.VERSION.SDK_INT >= 33 && (upVar = this.x) != null) {
            t4.l(this, upVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
