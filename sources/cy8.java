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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class cy8 extends FrameLayout implements VoIPService.StateListener {
    public final boolean H;
    public boolean a;
    public final ajf b;
    public final u8 c;
    public final LinearLayout d;
    public final lc9 e;
    public final TextView[] f;
    public final enf h;
    public byte n;
    public byte r;
    public boolean s;
    public boolean w;
    public float x;
    public int y;

    public cy8(LaunchActivity launchActivity, boolean z) {
        super(launchActivity);
        boolean z2 = true;
        this.n = (byte) 1;
        this.r = (byte) 1;
        this.H = z;
        byte b = 3;
        this.f = new TextView[z ? 3 : 2];
        ajf ajfVar = new ajf(launchActivity);
        this.b = ajfVar;
        nm.B3(ajfVar, 2130706432);
        ajfVar.setAdapter(new ci5(this, b));
        ajfVar.setPageMargin(0);
        ajfVar.setOffscreenPageLimit(1);
        addView(ajfVar, euh.c(-1.0f, -1));
        ajfVar.b(new zx8(this));
        enf enfVar = new enf(launchActivity, false, false);
        this.h = enfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        dnf dnfVar = enfVar.d;
        dnfVar.setScalingType(scalingType);
        enfVar.e0 = (byte) 1;
        enfVar.g0 = true;
        dnfVar.setAlpha(0.0f);
        dnfVar.setRotateTextureWithScreen(true);
        dnfVar.setUseCameraRotation(true);
        addView(enfVar, euh.c(-1.0f, -1));
        a aVar = new a(launchActivity, null);
        aVar.setBackButtonDrawable(new ff0(false));
        aVar.setBackgroundColor(0);
        ane.l(aVar, 1, yle.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new sv8(this, (byte) 4));
        addView(aVar);
        u8 u8Var = new u8(this, getContext());
        this.c = u8Var;
        u8Var.setMinWidth(nm.M(64.0f));
        u8Var.setTag(-1);
        u8Var.setTextSize(1, 14.0f);
        int i = yle.Wg;
        ane.X(u8Var, i, null);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        u8Var.setText(fj6.M0(2131742650, null));
        int M = nm.M(6.0f);
        int p = so2.p(yle.v0(null, i, false), 76);
        u8Var.setForeground(yle.h0(M, M, M, M, 0, p, p));
        u8Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
        u8Var.setOnClickListener(new xs8(this, (byte) 8));
        addView(u8Var, euh.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.d = linearLayout;
        addView(linearLayout, euh.e(-2, 64, 80));
        int i2 = 0;
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                break;
            }
            textViewArr[i2] = new TextView(launchActivity);
            this.f[i2].setTextSize(1, 12.0f);
            this.f[i2].setTextColor(-1);
            this.f[i2].setTypeface(nm.o());
            this.f[i2].setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            this.f[i2].setGravity(16);
            this.f[i2].setSingleLine(true);
            this.d.addView(this.f[i2], euh.o(-2, -1));
            if (i2 == 0) {
                if (this.H) {
                    this.f[i2].setText(fj6.M0(2131742669, null));
                }
                this.f[i2].setText(fj6.M0(2131742815, null));
            } else {
                if (i2 != 1 || !this.H) {
                    this.f[i2].setText(fj6.M0(2131742903, null));
                }
                this.f[i2].setText(fj6.M0(2131742815, null));
            }
            this.f[i2].setOnClickListener(new v0(this, i2, (byte) 19));
            i2++;
        }
        setAlpha(0.0f);
        setTranslationX(nm.M(32.0f));
        animate().alpha(1.0f).translationX(0.0f).setDuration(150L).start();
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.h.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.h.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ay8());
            sharedInstance.setLocalSink(this.h.d, false);
        }
        this.b.setCurrentItem(this.H ? 1 : 0);
        lc9 lc9Var = new lc9(launchActivity);
        this.e = lc9Var;
        lc9Var.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        lc9Var.setBackground(yle.I(nm.M(48.0f), so2.p(-16777216, 76)));
        ic9 ic9Var = new ic9(R.raw.voice_mini, nm.M(24.0f), nm.M(24.0f), true, null);
        lc9Var.setAnimation(ic9Var);
        lc9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            z2 = false;
        }
        this.w = z2;
        ic9Var.I(z2 ? 69 : 36);
        lc9Var.setOnClickListener(new wy5(this, ic9Var, (byte) 29));
        addView(lc9Var, euh.d(48, 48.0f, 83, 24.0f, 0.0f, 0.0f, 136.0f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        c();
        og5 og5Var = ((lf5) this).I;
        boolean z3 = og5Var.s2.w;
        og5Var.s2 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        byte b = 0;
        if (z2) {
            if (sharedInstance != null) {
                sharedInstance.setupCaptureDevice(z, z3);
            }
            if (z && sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            og5Var.H1(true, false);
            og5Var.S2.B();
            og5Var.z0(true);
            og5Var.n1.requestLayout();
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        animate().alpha(0.0f).translationX(nm.M(32.0f)).setDuration(150L).setListener(new by8(this, b));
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
        enf enfVar = this.h;
        if (this.s) {
            try {
                Bitmap bitmap = enfVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), enfVar.d.getMatrix(), true);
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
        enf enfVar = this.h;
        if (z && this.y == 0 && this.x <= 0.0f) {
            enfVar.setVisibility(4);
            return;
        }
        enfVar.setVisibility(0);
        int i4 = this.y + (!z ? 1 : 0);
        byte b = this.n;
        float f5 = this.x;
        if (i4 == b) {
            enfVar.setTranslationX((-f5) * getMeasuredWidth());
        } else {
            enfVar.setTranslationX((1.0f - f5) * getMeasuredWidth());
        }
    }

    public int getBackgroundColor() {
        return so2.p(yle.v0(null, yle.Pg, false), (int) (getAlpha() * 1.0f * 255.0f));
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
            int M = nm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = nm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        lc9 lc9Var = this.e;
        if (lc9Var != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) lc9Var.getLayoutParams();
            if (z) {
                int M3 = nm.M(88.0f);
                marginLayoutParams2.leftMargin = M3;
                marginLayoutParams2.rightMargin = M3;
            } else {
                int M4 = nm.M(24.0f);
                marginLayoutParams2.leftMargin = M4;
                marginLayoutParams2.rightMargin = M4;
            }
        }
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(nm.M(64.0f), TLObject.FLAG_30), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = nm.M(64.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).bottomMargin = nm.M(136.0f) + i;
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
