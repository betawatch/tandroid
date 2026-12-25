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
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kn5 extends ViewGroup {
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
    public final pc1 a0;
    public eh2 b;
    public final /* synthetic */ ln5 b0;
    public final f8d c;
    public final nc1 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public TLRPC.GroupCallParticipant n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn5(ln5 ln5Var, Context context, String str, eh2 eh2Var) {
        super(context);
        Context context2;
        this.b0 = ln5Var;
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
        this.a0 = new pc1(this, (byte) 1);
        this.a = str;
        this.b = eh2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new tk((byte) 4));
        setClipToOutline(true);
        if (eh2Var != null) {
            context2 = context;
            f8d f8dVar = new f8d(context2, false, false, false, false);
            this.c = f8dVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            d8d d8dVar = f8dVar.d;
            d8dVar.setScalingType(scalingType);
            d8dVar.setEnableHardwareScaler(true);
            f8dVar.e0 = (byte) 1;
            d8dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new jn5(this));
            View view = f8dVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(f8dVar);
        } else {
            context2 = context;
            this.c = null;
        }
        nc1 nc1Var = new nc1(context2);
        this.d = nc1Var;
        addView(nc1Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(cn.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setColor(d7c.v0(null, d7c.Zg, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        TLRPC.GroupCallParticipant groupCallParticipant = this.n;
        if (groupCallParticipant != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(groupCallParticipant, this.r, this.a0);
        }
        this.n = null;
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            f8dVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        eh2 eh2Var = this.b;
        if (eh2Var == null || this.c == null || this.n != null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(eh2Var.a, eh2Var.b, this.a0)) {
            return;
        }
        eh2 eh2Var2 = this.b;
        this.n = eh2Var2.a;
        this.r = eh2Var2.b;
    }

    public final void c(boolean z) {
        eh2 eh2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.N = i3 / i4;
            return;
        }
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            d8d d8dVar = f8dVar.d;
            if (d8dVar.c.S && (i = d8dVar.e) > 0 && (i2 = d8dVar.f) > 0) {
                this.N = i / i2;
                return;
            }
        }
        if (!z || this.N > 0.0f || (eh2Var = this.b) == null) {
            return;
        }
        float f = eh2Var.c;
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
            canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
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
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            int measuredWidth = f8dVar.getMeasuredWidth();
            int measuredHeight = f8dVar.getMeasuredHeight();
            int i7 = (i5 - measuredWidth) / 2;
            int i8 = (i6 - measuredHeight) / 2;
            f8dVar.layout(i7, i8, i7 + measuredWidth, i8 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            f8dVar.setScaleX(max);
            f8dVar.setScaleY(max);
        }
        int i9 = i5 >= cn.M(72.0f) && i6 >= cn.M(48.0f) ? 0 : 8;
        TextView textView = this.e;
        textView.setVisibility(i9);
        int M = (i6 - cn.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(cn.M(6.0f), M, textView.getMeasuredWidth() + cn.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cn.M(12.0f)), TLObject.FLAG_30), 0);
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            int i3 = this.V;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.W;
            if (i4 > 0) {
                size2 = i4;
            }
            if (f8dVar.getMeasuredWidth() == size && f8dVar.getMeasuredHeight() == size2 && !f8dVar.isLayoutRequested()) {
                return;
            }
            f8dVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
    }
}
