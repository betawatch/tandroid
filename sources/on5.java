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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class on5 extends ViewGroup {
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
    public final rc1 a0;
    public gh2 b;
    public final /* synthetic */ pn5 b0;
    public final r9d c;
    public final pc1 d;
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
    public on5(pn5 pn5Var, Context context, String str, gh2 gh2Var) {
        super(context);
        Context context2;
        this.b0 = pn5Var;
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
        this.a0 = new rc1(this, (byte) 1);
        this.a = str;
        this.b = gh2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new tk((byte) 4));
        setClipToOutline(true);
        if (gh2Var != null) {
            context2 = context;
            r9d r9dVar = new r9d(context2, false, false, false, false);
            this.c = r9dVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            p9d p9dVar = r9dVar.d;
            p9dVar.setScalingType(scalingType);
            p9dVar.setEnableHardwareScaler(true);
            r9dVar.e0 = (byte) 1;
            p9dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new nn5(this));
            View view = r9dVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(r9dVar);
        } else {
            context2 = context;
            this.c = null;
        }
        pc1 pc1Var = new pc1(context2);
        this.d = pc1Var;
        addView(pc1Var);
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
        paint.setColor(l8c.v0(null, l8c.Zg, false));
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
        r9d r9dVar = this.c;
        if (r9dVar != null) {
            r9dVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        gh2 gh2Var = this.b;
        if (gh2Var == null || this.c == null || this.n != null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(gh2Var.a, gh2Var.b, this.a0)) {
            return;
        }
        gh2 gh2Var2 = this.b;
        this.n = gh2Var2.a;
        this.r = gh2Var2.b;
    }

    public final void c(boolean z) {
        gh2 gh2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.N = i3 / i4;
            return;
        }
        r9d r9dVar = this.c;
        if (r9dVar != null) {
            p9d p9dVar = r9dVar.d;
            if (p9dVar.c.S && (i = p9dVar.e) > 0 && (i2 = p9dVar.f) > 0) {
                this.N = i / i2;
                return;
            }
        }
        if (!z || this.N > 0.0f || (gh2Var = this.b) == null) {
            return;
        }
        float f = gh2Var.c;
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
        r9d r9dVar = this.c;
        if (r9dVar != null) {
            int measuredWidth = r9dVar.getMeasuredWidth();
            int measuredHeight = r9dVar.getMeasuredHeight();
            int i7 = (i5 - measuredWidth) / 2;
            int i8 = (i6 - measuredHeight) / 2;
            r9dVar.layout(i7, i8, i7 + measuredWidth, i8 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            r9dVar.setScaleX(max);
            r9dVar.setScaleY(max);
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
        r9d r9dVar = this.c;
        if (r9dVar != null) {
            int i3 = this.V;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.W;
            if (i4 > 0) {
                size2 = i4;
            }
            if (r9dVar.getMeasuredWidth() == size && r9dVar.getMeasuredHeight() == size2 && !r9dVar.isLayoutRequested()) {
                return;
            }
            r9dVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
    }
}
