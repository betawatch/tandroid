// default package

import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class d59 extends FrameLayout implements VoIPService.StateListener {
    public final boolean H;
    public boolean a;
    public final j5d b;
    public final w8 c;
    public final LinearLayout d;
    public final yj9 e;
    public final TextView[] f;
    public final r9d h;
    public byte n;
    public byte r;
    public boolean s;
    public boolean w;
    public float x;
    public int y;

    public d59(LaunchActivity launchActivity, boolean z) {
        super(launchActivity);
        boolean z2 = true;
        this.n = (byte) 1;
        this.r = (byte) 1;
        this.H = z;
        byte b = 2;
        byte b2 = 3;
        this.f = new TextView[z ? 3 : 2];
        j5d j5dVar = new j5d(launchActivity);
        this.b = j5dVar;
        cn.A3(j5dVar, 2130706432);
        j5dVar.setAdapter(new tn5(this, b2));
        j5dVar.setPageMargin(0);
        j5dVar.setOffscreenPageLimit(1);
        addView(j5dVar, mgf.c(-1.0f, -1));
        j5dVar.b(new b59(this));
        r9d r9dVar = new r9d(launchActivity, false, false);
        this.h = r9dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        p9d p9dVar = r9dVar.d;
        p9dVar.setScalingType(scalingType);
        r9dVar.e0 = (byte) 1;
        r9dVar.g0 = true;
        p9dVar.setAlpha(0.0f);
        p9dVar.setRotateTextureWithScreen(true);
        p9dVar.setUseCameraRotation(true);
        addView(r9dVar, mgf.c(-1.0f, -1));
        a aVar = new a(launchActivity, null);
        aVar.setBackButtonDrawable(new ag0(false));
        aVar.setBackgroundColor(0);
        n9c.l(aVar, 1, l8c.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new v49(this, b));
        addView(aVar);
        w8 w8Var = new w8(this, getContext());
        this.c = w8Var;
        w8Var.setMinWidth(cn.M(64.0f));
        w8Var.setTag(-1);
        w8Var.setTextSize(1, 14.0f);
        int i = l8c.Wg;
        n9c.X(w8Var, i, null);
        w8Var.setGravity(17);
        w8Var.setTypeface(cn.o());
        w8Var.setText(xo6.M0(2131742682, null));
        int M = cn.M(6.0f);
        int p = or2.p(l8c.v0(null, i, false), 76);
        w8Var.setForeground(l8c.h0(M, M, M, M, 0, p, p));
        w8Var.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
        w8Var.setOnClickListener(new h29(this, (byte) 7));
        addView(w8Var, mgf.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.d = linearLayout;
        addView(linearLayout, mgf.e(-2, 64, 80));
        int i2 = 0;
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                break;
            }
            textViewArr[i2] = new TextView(launchActivity);
            this.f[i2].setTextSize(1, 12.0f);
            this.f[i2].setTextColor(-1);
            this.f[i2].setTypeface(cn.o());
            this.f[i2].setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            this.f[i2].setGravity(16);
            this.f[i2].setSingleLine(true);
            this.d.addView(this.f[i2], mgf.o(-2, -1));
            if (i2 == 0) {
                if (this.H) {
                    this.f[i2].setText(xo6.M0(2131742701, null));
                }
                this.f[i2].setText(xo6.M0(2131742847, null));
            } else {
                if (i2 != 1 || !this.H) {
                    this.f[i2].setText(xo6.M0(2131742935, null));
                }
                this.f[i2].setText(xo6.M0(2131742847, null));
            }
            this.f[i2].setOnClickListener(new v0(this, i2, (byte) 19));
            i2++;
        }
        setAlpha(0.0f);
        setTranslationX(cn.M(32.0f));
        animate().alpha(1.0f).translationX(0.0f).setDuration(150L).start();
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.h.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.h.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new c59());
            sharedInstance.setLocalSink(this.h.d, false);
        }
        this.b.setCurrentItem(this.H ? 1 : 0);
        yj9 yj9Var = new yj9(launchActivity);
        this.e = yj9Var;
        yj9Var.setPadding(cn.M(9.0f), cn.M(9.0f), cn.M(9.0f), cn.M(9.0f));
        yj9Var.setBackground(l8c.I(cn.M(48.0f), or2.p(-16777216, 76)));
        vj9 vj9Var = new vj9(R.raw.voice_mini, cn.M(24.0f), cn.M(24.0f), true, null);
        yj9Var.setAnimation(vj9Var);
        yj9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            z2 = false;
        }
        this.w = z2;
        vj9Var.I(z2 ? 69 : 36);
        yj9Var.setOnClickListener(new r46(this, vj9Var, (byte) 29));
        addView(yj9Var, mgf.d(48, 48.0f, 83, 24.0f, 0.0f, 0.0f, 136.0f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        c();
        yl5 yl5Var = ((pk5) this).I;
        boolean z3 = yl5Var.s2.w;
        yl5Var.s2 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (z2) {
            if (sharedInstance != null) {
                sharedInstance.setupCaptureDevice(z, z3);
            }
            if (z && sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            yl5Var.H1(true, false);
            yl5Var.S2.B();
            yl5Var.z0(true);
            yl5Var.n1.requestLayout();
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        animate().alpha(0.0f).translationX(cn.M(32.0f)).setDuration(150L).setListener(new o58(this, (byte) 29));
        invalidate();
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.n == this.r || sharedInstance == null) {
            return;
        }
        boolean isFrontFaceCamera = sharedInstance.isFrontFaceCamera();
        byte b = this.n;
        if ((b == 1 && !isFrontFaceCamera) || (b == 2 && isFrontFaceCamera)) {
            c();
            this.s = false;
            VoIPService.getSharedInstance().switchCamera();
            this.h.setAlpha(0.0f);
        }
        this.r = this.n;
    }

    public final void c() {
        r9d r9dVar = this.h;
        if (this.s) {
            try {
                Bitmap bitmap = r9dVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), r9dVar.d.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(new File(org.telegram.messenger.a.h(), "cthumb" + ((int) this.r) + ".jpg")));
                        View findViewWithTag = this.b.findViewWithTag(Integer.valueOf(this.r - (!this.H ? 1 : 0)));
                        if (findViewWithTag instanceof ImageView) {
                            ((ImageView) findViewWithTag).setImageBitmap(createScaledBitmap);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void d() {
        int i = this.y;
        TextView[] textViewArr = this.f;
        TextView textView = textViewArr[i];
        TextView textView2 = i < textViewArr.length + (-1) ? textViewArr[i + 1] : null;
        getMeasuredWidth();
        float measuredWidth = (textView.getMeasuredWidth() / 2) + textView.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (textView2 != null) {
            measuredWidth2 -= (((textView2.getMeasuredWidth() / 2) + textView2.getLeft()) - measuredWidth) * this.x;
        }
        for (int i2 = 0; i2 < textViewArr.length; i2++) {
            int i3 = this.y;
            float f = 0.9f;
            float f2 = 0.7f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.x;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f2 = 1.0f - f4;
                    f = 1.0f - (f3 * 0.1f);
                } else {
                    f2 = 0.7f + f4;
                    f = 0.9f + (f3 * 0.1f);
                }
            }
            textViewArr[i2].setAlpha(f2);
            textViewArr[i2].setScaleX(f);
            textViewArr[i2].setScaleY(f);
        }
        this.d.setTranslationX(measuredWidth2);
        this.c.invalidate();
        boolean z = this.H;
        r9d r9dVar = this.h;
        if (z && this.y == 0 && this.x <= 0.0f) {
            r9dVar.setVisibility(4);
            return;
        }
        r9dVar.setVisibility(0);
        int i4 = this.y + (!z ? 1 : 0);
        byte b = this.n;
        float f5 = this.x;
        if (i4 == b) {
            r9dVar.setTranslationX((-f5) * getMeasuredWidth());
        } else {
            r9dVar.setTranslationX((1.0f - f5) * getMeasuredWidth());
        }
    }

    public int getBackgroundColor() {
        return or2.p(l8c.v0(null, l8c.Pg, false), (int) (getAlpha() * 1.0f * 255.0f));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
        if (this.s) {
            return;
        }
        this.s = true;
        this.h.animate().alpha(1.0f).setDuration(250L);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        if (z) {
            int M = cn.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = cn.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        yj9 yj9Var = this.e;
        if (yj9Var != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) yj9Var.getLayoutParams();
            if (z) {
                int M3 = cn.M(88.0f);
                marginLayoutParams2.leftMargin = M3;
                marginLayoutParams2.rightMargin = M3;
            } else {
                int M4 = cn.M(24.0f);
                marginLayoutParams2.leftMargin = M4;
                marginLayoutParams2.rightMargin = M4;
            }
        }
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), TLObject.FLAG_30), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = cn.M(64.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).bottomMargin = cn.M(136.0f) + i;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
