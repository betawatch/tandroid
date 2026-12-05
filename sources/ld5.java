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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ld5 extends FrameLayout {
    public final RectF E;
    public int F;
    public int G;
    public float H;
    public long I;
    public final float[] J;
    public boolean K;
    public final /* synthetic */ nd5 L;
    public final x89 a;
    public final TextView b;
    public final TLRPC.GroupCallParticipant c;
    public final u89 d;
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
    public ld5(nd5 nd5Var, Context context, TLRPC.GroupCallParticipant groupCallParticipant) {
        super(context);
        this.L = nd5Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.E = new RectF();
        this.J = new float[3];
        setWillNotDraw(false);
        this.c = groupCallParticipant;
        this.r = ne2.H(groupCallParticipant) / 20000.0f;
        this.H = 1.0f;
        setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        u89 u89Var = new u89(R.raw.speaker, pl.M(24.0f), pl.M(24.0f), true, null);
        this.d = u89Var;
        x89 x89Var = new x89(context);
        this.a = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        x89Var.setAnimation(u89Var);
        x89Var.setTag(this.r == 0.0d ? 1 : null);
        addView(x89Var, j0f.d(-2, 40.0f, (ag6.a0 ? 5 : 3) | 16, 0.0f, 0.0f, 0.0f, 0.0f));
        u89Var.L(this.r == 0.0d ? 17 : 34);
        u89Var.J(u89Var.f - 1, false, true);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        jwb.X(textView, lvb.Yg, null);
        textView.setTextSize(1, 16.0f);
        double H = ne2.H(groupCallParticipant) / 100.0d;
        Locale locale = Locale.US;
        textView.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
        textView.setPadding(ag6.a0 ? 0 : pl.M(43.0f), 0, ag6.a0 ? pl.M(43.0f) : 0, 0);
        addView(textView, j0f.e(-2, -2, (ag6.a0 ? 5 : 3) | 16));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(1.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        int H2 = (int) (ne2.H(groupCallParticipant) / 100.0d);
        int i = 0;
        while (true) {
            float[] fArr = this.J;
            if (i >= fArr.length) {
                return;
            }
            if (H2 > (i == 0 ? 0 : i == 1 ? 50 : rt7.f2)) {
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
            double H = ne2.H(groupCallParticipant) / 100.0d;
            Locale locale = Locale.US;
            this.b.setText(((int) (H > 0.0d ? Math.max(H, 1.0d) : 0.0d)) + "%");
            VoIPService.getSharedInstance().setParticipantVolume(groupCallParticipant, groupCallParticipant.volume);
            if (z) {
                long C1 = e97.C1(groupCallParticipant.peer);
                nd5 nd5Var = this.L;
                k5 k5Var = nd5Var.j1;
                TLObject X1 = C1 > 0 ? kh7.s1(k5Var.a).X1(Long.valueOf(C1)) : kh7.s1(k5Var.a).M0(Long.valueOf(-C1));
                if (groupCallParticipant.volume == 0) {
                    qc5 qc5Var = nd5Var.Q4;
                    if (qc5Var != null) {
                        qc5Var.dismiss();
                        nd5Var.Q4 = null;
                    }
                    nd5Var.O0(true);
                    nd5Var.m1(groupCallParticipant, C1, nd5Var.B0() ? 0 : 5);
                } else {
                    VoIPService.getSharedInstance().editCallMember(X1, null, null, Integer.valueOf(groupCallParticipant.volume), null, null);
                }
            }
            Integer num = this.r == 0.0d ? 1 : null;
            x89 x89Var = this.a;
            if ((x89Var.getTag() != null || num == null) && (x89Var.getTag() == null || num != null)) {
                return;
            }
            int i = this.r == 0.0d ? 17 : 34;
            u89 u89Var = this.d;
            u89Var.L(i);
            u89Var.I(this.r != 0.0d ? 17 : 0);
            u89Var.start();
            x89Var.setTag(num);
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
                    this.K = true;
                }
            }
            if (this.K) {
                if (motionEvent.getAction() == 1) {
                    a(this.n / getMeasuredWidth(), true);
                }
                this.K = false;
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
                        this.K = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (this.K) {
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
        ld5 ld5Var = this;
        int i4 = ld5Var.F;
        double d = ld5Var.r;
        if (d < 0.25d) {
            i = -3385513;
            ld5Var.F = -3385513;
        } else if (d > 0.25d && d < 0.5d) {
            i = -3562181;
            ld5Var.F = -3562181;
        } else if (d < 0.5d || d > 0.75d) {
            i = -11688225;
            ld5Var.F = -11688225;
        } else {
            i = -11027349;
            ld5Var.F = -11027349;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (i4 == 0) {
            ld5Var.H = 1.0f;
        } else {
            i = pl.S0(ld5Var.H, 1.0f, ld5Var.G, i4);
            if (i4 != ld5Var.F) {
                ld5Var.H = 0.0f;
                ld5Var.G = i;
            }
        }
        Paint paint = ld5Var.s;
        paint.setColor(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - ld5Var.I;
        if (j > 17) {
            j = 17;
        }
        ld5Var.I = elapsedRealtime;
        float f3 = ld5Var.H;
        if (f3 < 1.0f) {
            float f4 = (j / 200.0f) + f3;
            ld5Var.H = f4;
            if (f4 > 1.0f) {
                ld5Var.H = 1.0f;
            } else {
                ld5Var.invalidate();
            }
        }
        ld5Var.x.reset();
        float f5 = 6.0f;
        float M2 = pl.M(6.0f);
        float[] fArr = ld5Var.y;
        fArr[7] = M2;
        fArr[6] = M2;
        int i5 = 1;
        fArr[1] = M2;
        int i6 = 0;
        fArr[0] = M2;
        float M3 = pl.M(6.0f) * (ld5Var.n < pl.M(12.0f) ? Math.max(0.0f, (ld5Var.n - pl.M(6.0f)) / pl.M(6.0f)) : 1.0f);
        fArr[5] = M3;
        fArr[4] = M3;
        fArr[3] = M3;
        fArr[2] = M3;
        float f6 = ld5Var.n;
        float measuredHeight = ld5Var.getMeasuredHeight();
        RectF rectF = ld5Var.E;
        rectF.set(0.0f, 0.0f, f6, measuredHeight);
        ld5Var.x.addRoundRect(rectF, fArr, Path.Direction.CW);
        ld5Var.x.close();
        Canvas canvas2 = canvas;
        canvas2.drawPath(ld5Var.x, paint);
        int H = (int) (ne2.H(ld5Var.c) / 100.0d);
        x89 x89Var = ld5Var.a;
        int M4 = pl.M(5.0f) + (x89Var.getMeasuredWidth() / 2) + x89Var.getLeft();
        int measuredHeight2 = (x89Var.getMeasuredHeight() / 2) + x89Var.getTop();
        int i7 = 0;
        while (true) {
            float[] fArr2 = ld5Var.J;
            if (i7 >= fArr2.length) {
                return;
            }
            if (i7 == 0) {
                M = pl.M(f5);
                i3 = i6;
            } else {
                if (i7 == i5) {
                    M = pl.M(10.0f);
                    i2 = 50;
                } else {
                    M = pl.M(14.0f);
                    i2 = rt7.f2;
                }
                i3 = i2;
            }
            float f7 = f;
            float M5 = pl.M(2.0f);
            float f8 = fArr2[i7];
            float f9 = (f2 - f8) * M5;
            float f10 = f2;
            Paint paint2 = ld5Var.w;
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
            ld5Var = this;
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
        this.n = (int) (View.MeasureSpec.getSize(i) * this.r);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }
}
