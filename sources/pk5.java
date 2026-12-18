// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pk5 extends FrameLayout {
    public final RectF H;
    public int I;
    public int J;
    public float K;
    public long L;
    public final float[] M;
    public boolean N;
    public final /* synthetic */ rk5 O;
    public final ei9 a;
    public final TextView b;
    public final TLRPC.GroupCallParticipant c;
    public final bi9 d;
    public boolean e;
    public float f;
    public float h;
    public int n;
    public double r;
    public final Paint s;
    public final Paint w;
    private Path x;
    public final float[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk5(rk5 rk5Var, Context context, TLRPC.GroupCallParticipant groupCallParticipant) {
        super(context);
        this.O = rk5Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.H = new RectF();
        this.M = new float[3];
        setWillNotDraw(false);
        this.c = groupCallParticipant;
        this.r = dg2.H(groupCallParticipant) / 20000.0f;
        this.K = 1.0f;
        setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        bi9 bi9Var = new bi9(R.raw.speaker, cm.M(24.0f), cm.M(24.0f), true, null);
        this.d = bi9Var;
        ei9 ei9Var = new ei9(context);
        this.a = ei9Var;
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        ei9Var.setAnimation(bi9Var);
        ei9Var.setTag(this.r == 0.0d ? 1 : null);
        addView(ei9Var, zdf.d(-2, 40.0f, (on6.a0 ? 5 : 3) | 16, 0.0f, 0.0f, 0.0f, 0.0f));
        bi9Var.L(this.r == 0.0d ? 17 : 34);
        bi9Var.J(bi9Var.f - 1, false, true);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(textView, j6c.Qg, null);
        textView.setTextSize(1, 16.0f);
        double H = dg2.H(groupCallParticipant) / 100.0d;
        Locale locale = Locale.US;
        textView.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
        textView.setPadding(on6.a0 ? 0 : cm.M(43.0f), 0, on6.a0 ? cm.M(43.0f) : 0, 0);
        addView(textView, zdf.e(-2, -2, (on6.a0 ? 5 : 3) | 16));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(1.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        int H2 = (int) (dg2.H(groupCallParticipant) / 100.0d);
        int i = 0;
        while (true) {
            float[] fArr = this.M;
            if (i >= fArr.length) {
                return;
            }
            if (H2 > (i == 0 ? 0 : i == 1 ? 50 : v18.f2)) {
                fArr[i] = 1.0f;
            } else {
                fArr[i] = 0.0f;
            }
            i++;
        }
    }

    public final void a(double d, boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.r = d;
            TLRPC.GroupCallParticipant groupCallParticipant = this.c;
            groupCallParticipant.volume = (int) (d * 20000.0d);
            groupCallParticipant.volume_by_admin = false;
            groupCallParticipant.flags |= 128;
            double H = dg2.H(groupCallParticipant) / 100.0d;
            Locale locale = Locale.US;
            this.b.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
            VoIPService.getSharedInstance().setParticipantVolume(groupCallParticipant, groupCallParticipant.volume);
            if (z) {
                long C1 = ug7.C1(groupCallParticipant.peer);
                rk5 rk5Var = this.O;
                k5 k5Var = rk5Var.m1;
                TLObject X1 = C1 > 0 ? ep7.s1(k5Var.a).X1(Long.valueOf(C1)) : ep7.s1(k5Var.a).M0(Long.valueOf(-C1));
                if (groupCallParticipant.volume == 0) {
                    uj5 uj5Var = rk5Var.T4;
                    if (uj5Var != null) {
                        uj5Var.dismiss();
                        rk5Var.T4 = null;
                    }
                    rk5Var.O0(true);
                    rk5Var.m1(groupCallParticipant, C1, rk5Var.B0() ? 0 : 5);
                } else {
                    VoIPService.getSharedInstance().editCallMember(X1, null, null, Integer.valueOf(groupCallParticipant.volume), null, null);
                }
            }
            Integer num = this.r == 0.0d ? 1 : null;
            ei9 ei9Var = this.a;
            if ((ei9Var.getTag() != null || num == null) && (ei9Var.getTag() == null || num != null)) {
                return;
            }
            int i = this.r == 0.0d ? 17 : 34;
            bi9 bi9Var = this.d;
            bi9Var.L(i);
            bi9Var.I(this.r != 0.0d ? 17 : 0);
            bi9Var.start();
            ei9Var.setTag(num);
        }
    }

    public final boolean b(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = motionEvent.getX();
            this.h = motionEvent.getY();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.e = false;
            if (motionEvent.getAction() == 1) {
                if (Math.abs(motionEvent.getY() - this.h) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    int x = (int) motionEvent.getX();
                    this.n = x;
                    if (x < 0) {
                        this.n = 0;
                    } else if (x > getMeasuredWidth()) {
                        this.n = getMeasuredWidth();
                    }
                    this.N = true;
                }
            }
            if (this.N) {
                if (motionEvent.getAction() == 1) {
                    a(this.n / getMeasuredWidth(), true);
                }
                this.N = false;
                invalidate();
                return true;
            }
        } else if (motionEvent.getAction() == 2) {
            if (!this.e) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                if (Math.abs(motionEvent.getY() - this.h) <= viewConfiguration.getScaledTouchSlop() && Math.abs(motionEvent.getX() - this.f) > viewConfiguration.getScaledTouchSlop()) {
                    this.e = true;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                        int x2 = (int) motionEvent.getX();
                        this.n = x2;
                        if (x2 < 0) {
                            this.n = 0;
                        } else if (x2 > getMeasuredWidth()) {
                            this.n = getMeasuredWidth();
                        }
                        this.N = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (this.N) {
                int x3 = (int) motionEvent.getX();
                this.n = x3;
                if (x3 < 0) {
                    this.n = 0;
                } else if (x3 > getMeasuredWidth()) {
                    this.n = getMeasuredWidth();
                }
                a(this.n / getMeasuredWidth(), false);
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float M;
        int i2;
        int i3;
        pk5 pk5Var = this;
        int i4 = pk5Var.I;
        double d = pk5Var.r;
        if (d < 0.25d) {
            i = -3385513;
            pk5Var.I = -3385513;
        } else if (d > 0.25d && d < 0.5d) {
            i = -3562181;
            pk5Var.I = -3562181;
        } else if (d < 0.5d || d > 0.75d) {
            i = -11688225;
            pk5Var.I = -11688225;
        } else {
            i = -11027349;
            pk5Var.I = -11027349;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (i4 == 0) {
            pk5Var.K = 1.0f;
        } else {
            i = cm.T0(pk5Var.K, 1.0f, pk5Var.J, i4);
            if (i4 != pk5Var.I) {
                pk5Var.K = 0.0f;
                pk5Var.J = i;
            }
        }
        Paint paint = pk5Var.s;
        paint.setColor(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - pk5Var.L;
        if (j > 17) {
            j = 17;
        }
        pk5Var.L = elapsedRealtime;
        float f3 = pk5Var.K;
        if (f3 < 1.0f) {
            float f4 = (j / 200.0f) + f3;
            pk5Var.K = f4;
            if (f4 > 1.0f) {
                pk5Var.K = 1.0f;
            } else {
                pk5Var.invalidate();
            }
        }
        pk5Var.x.reset();
        float f5 = 6.0f;
        float M2 = cm.M(6.0f);
        float[] fArr = pk5Var.y;
        fArr[7] = M2;
        fArr[6] = M2;
        int i5 = 1;
        fArr[1] = M2;
        int i6 = 0;
        fArr[0] = M2;
        float M3 = cm.M(6.0f) * (pk5Var.n < cm.M(12.0f) ? Math.max(0.0f, (pk5Var.n - cm.M(6.0f)) / cm.M(6.0f)) : 1.0f);
        fArr[5] = M3;
        fArr[4] = M3;
        fArr[3] = M3;
        fArr[2] = M3;
        float f6 = pk5Var.n;
        float measuredHeight = pk5Var.getMeasuredHeight();
        RectF rectF = pk5Var.H;
        rectF.set(0.0f, 0.0f, f6, measuredHeight);
        pk5Var.x.addRoundRect(rectF, fArr, Path.Direction.CW);
        pk5Var.x.close();
        Canvas canvas2 = canvas;
        canvas2.drawPath(pk5Var.x, paint);
        int H = (int) (dg2.H(pk5Var.c) / 100.0d);
        ei9 ei9Var = pk5Var.a;
        int M4 = cm.M(5.0f) + (ei9Var.getMeasuredWidth() / 2) + ei9Var.getLeft();
        int measuredHeight2 = (ei9Var.getMeasuredHeight() / 2) + ei9Var.getTop();
        int i7 = 0;
        while (true) {
            float[] fArr2 = pk5Var.M;
            if (i7 >= fArr2.length) {
                return;
            }
            if (i7 == 0) {
                M = cm.M(f5);
                i3 = i6;
            } else {
                if (i7 == i5) {
                    M = cm.M(10.0f);
                    i2 = 50;
                } else {
                    M = cm.M(14.0f);
                    i2 = v18.f2;
                }
                i3 = i2;
            }
            float f7 = f;
            float M5 = cm.M(2.0f);
            float f8 = fArr2[i7];
            float f9 = (f2 - f8) * M5;
            float f10 = f2;
            Paint paint2 = pk5Var.w;
            paint2.setAlpha((int) (255.0f * f8));
            float f11 = M4;
            float f12 = measuredHeight2;
            rectF.set((f11 - M) + f9, (f12 - M) + f9, (f11 + M) - f9, (f12 + M) - f9);
            canvas2.drawArc(rectF, -50.0f, 100.0f, false, paint2);
            if (H > i3) {
                float f13 = fArr2[i7];
                if (f13 < f10) {
                    float f14 = (j / 180.0f) + f13;
                    fArr2[i7] = f14;
                    if (f14 > f10) {
                        fArr2[i7] = f10;
                    }
                    invalidate();
                }
            } else {
                float f15 = fArr2[i7];
                if (f15 > f7) {
                    float f16 = f15 - (j / 180.0f);
                    fArr2[i7] = f16;
                    if (f16 < f7) {
                        fArr2[i7] = f7;
                    }
                    invalidate();
                }
            }
            i7++;
            pk5Var = this;
            canvas2 = canvas;
            f = f7;
            f2 = f10;
            f5 = 6.0f;
            i5 = 1;
            i6 = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
        this.n = (int) (View.MeasureSpec.getSize(i) * this.r);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }
}
