// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bi5 extends ViewGroup {
    public static final /* synthetic */ int c0 = 0;
    public final long H;
    public boolean I;
    public long J;
    public boolean K;
    public float L;
    public long M;
    public float N;
    public float O;
    public boolean P;
    public final float[] Q;
    public final float[] R;
    public final float[] S;
    public float T;
    public float U;
    public int V;
    public int W;
    public final String a;
    public final eb1 a0;
    public pe2 b;
    public final /* synthetic */ ix0 b0;
    public final enf c;
    public final cb1 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public u3c n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi5(ix0 ix0Var, Context context, String str, pe2 pe2Var) {
        super(context);
        Context context2;
        this.b0 = ix0Var;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        this.H = SystemClock.elapsedRealtime();
        this.I = false;
        this.N = 0.0f;
        this.O = 0.0f;
        this.Q = new float[4];
        this.R = new float[4];
        this.S = new float[4];
        this.a0 = new eb1(this, (byte) 1);
        this.a = str;
        this.b = pe2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new hk((byte) 4));
        setClipToOutline(true);
        if (pe2Var != null) {
            context2 = context;
            enf enfVar = new enf(context2, false, false, false, false);
            this.c = enfVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            dnf dnfVar = enfVar.d;
            dnfVar.setScalingType(scalingType);
            dnfVar.setEnableHardwareScaler(true);
            enfVar.e0 = (byte) 1;
            dnfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ai5(this));
            View view = enfVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(enfVar);
        } else {
            context2 = context;
            this.c = null;
        }
        cb1 cb1Var = new cb1(context2);
        this.d = cb1Var;
        addView(cb1Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(nm.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(yle.v0(null, yle.Zg, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        u3c u3cVar = this.n;
        if (u3cVar != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(u3cVar, this.r, this.a0);
        }
        this.n = null;
        enf enfVar = this.c;
        if (enfVar != null) {
            enfVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        pe2 pe2Var = this.b;
        if (pe2Var == null || this.c == null || this.n != null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(pe2Var.a, pe2Var.b, this.a0)) {
            return;
        }
        pe2 pe2Var2 = this.b;
        this.n = pe2Var2.a;
        this.r = pe2Var2.b;
    }

    public final void c(boolean z) {
        pe2 pe2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.N = i3 / i4;
            return;
        }
        enf enfVar = this.c;
        if (enfVar != null) {
            dnf dnfVar = enfVar.d;
            if (dnfVar.c.S && (i = dnfVar.e) > 0 && (i2 = dnfVar.f) > 0) {
                this.N = i / i2;
                return;
            }
        }
        if (!z || this.N > 0.0f || (pe2Var = this.b) == null) {
            return;
        }
        float f = pe2Var.c;
        if (f > 0.0f) {
            this.N = f;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.M;
        long min = j == 0 ? 16L : Math.min(48L, uptimeMillis - j);
        this.M = uptimeMillis;
        float f = (this.K && this.I) ? 1.0f : 0.0f;
        float f2 = this.L;
        float min2 = (Math.min(1.0f, min / 150.0f) * (f - f2)) + f2;
        this.L = min2;
        if (min2 > 0.01f) {
            Paint paint = this.f;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            RectF rectF = this.h;
            rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
            paint.setAlpha((int) (this.L * 255.0f));
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        }
        if (Math.abs(f - this.L) > 0.01f) {
            invalidate();
        } else {
            this.L = f;
            this.M = 0L;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.d.layout(0, 0, i5, i6);
        enf enfVar = this.c;
        if (enfVar != null) {
            int measuredWidth = enfVar.getMeasuredWidth();
            int measuredHeight = enfVar.getMeasuredHeight();
            int i7 = (i5 - measuredWidth) / 2;
            int i8 = (i6 - measuredHeight) / 2;
            enfVar.layout(i7, i8, i7 + measuredWidth, i8 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            enfVar.setScaleX(max);
            enfVar.setScaleY(max);
        }
        int i9 = i5 >= nm.M(72.0f) && i6 >= nm.M(48.0f) ? 0 : 8;
        TextView textView = this.e;
        textView.setVisibility(i9);
        int M = (i6 - nm.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(nm.M(6.0f), M, textView.getMeasuredWidth() + nm.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - nm.M(12.0f)), TLObject.FLAG_30), 0);
        enf enfVar = this.c;
        if (enfVar != null) {
            int i3 = this.V;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.W;
            if (i4 > 0) {
                size2 = i4;
            }
            if (enfVar.getMeasuredWidth() == size && enfVar.getMeasuredHeight() == size2 && !enfVar.isLayoutRequested()) {
                return;
            }
            enfVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
    }
}
