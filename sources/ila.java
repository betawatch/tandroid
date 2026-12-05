// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ila extends FrameLayout implements nt7 {
    public final hvb E;
    public final um F;
    public boolean G;
    public final um H;
    public long I;
    public pr8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public asb N;
    public final bf0 a;
    public final v79 b;
    public final gta c;
    public final di2 d;
    public final gla e;
    public hla f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ila(int i, hvb hvbVar, Context context) {
        super(context);
        this.y = nic.t0;
        j63 j63Var = j63.h;
        this.F = new um(this, 0L, 350L, j63Var);
        this.H = new um(this, 0L, 350L, j63Var);
        this.L = new Paint();
        this.E = hvbVar;
        this.e = new gla(this, hvbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(bf0Var, j0f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(bf0Var, j0f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        v79 v79Var = new v79(context, b);
        this.b = v79Var;
        rt7.i(v79Var);
        jwb.X(v79Var, this.G ? lvb.C6 : lvb.j5, hvbVar);
        v79Var.setTextSize(1, 12.0f);
        v79Var.setMaxLines(2);
        v79Var.setGravity(49);
        v79Var.setLines(2);
        v79Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(v79Var, j0f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        jwb.W(gtaVar, lvb.j5, hvbVar);
        gtaVar.setTextSize(12);
        gtaVar.setMaxLines(2);
        gtaVar.setGravity(49);
        gtaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(gtaVar, j0f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        di2 di2Var = new di2(21, hvbVar, context);
        this.d = di2Var;
        di2Var.b(lvb.B5, lvb.h5, lvb.C5);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(4);
        di2Var.setProgressDelegate(new pl9(this, (byte) 27));
        addView(di2Var, j0f.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = lvb.i6;
        Drawable Y = lvb.Y(lvb.v0(i2, hvbVar), pl.M(2.0f), pl.M(2.0f));
        fwb M = jwb.M(i2);
        setBackground(Y);
        jwb.j(this, Y, null, M, hvbVar);
    }

    public String a() {
        return ag6.M0(2131750441, null);
    }

    public final void b(boolean z, boolean z2) {
        this.d.a(z, z2);
        if (z) {
            return;
        }
        d(null, false, true);
    }

    public final void c(long j, boolean z, CharSequence charSequence) {
        String str = charSequence;
        gla glaVar = this.e;
        glaVar.p = 1.0f;
        v79 v79Var = this.b;
        bf0 bf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            v79Var.setText(a());
            hla hlaVar = this.f;
            if (hlaVar == null) {
                hla hlaVar2 = new hla(getContext(), bf0Var, true, R.drawable.large_repost_story, this.E);
                this.f = hlaVar2;
                hlaVar = hlaVar2;
            }
            bf0Var.n(null, null, hlaVar, null);
        } else {
            boolean D = uh3.D(j);
            um umVar = this.H;
            um umVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = kh7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = kh7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = uh3.j(P2);
                int i2 = this.G ? lvb.C6 : lvb.j5;
                hvb hvbVar = this.E;
                jwb.X(v79Var, i2, hvbVar);
                umVar2.a(this.G);
                umVar.a(this.I > 0);
                invalidate();
                glaVar.q(this.h);
                if (this.n != 2) {
                    if (bjc.B(this.h)) {
                        v79Var.setText(ag6.M0(2131745938, null));
                        glaVar.f(12);
                        bf0Var.n(null, null, glaVar, this.h);
                    } else if (bjc.D(this.h)) {
                        v79Var.setText(ag6.M0(2131745573, null));
                        glaVar.f(1);
                        bf0Var.n(null, null, glaVar, this.h);
                    }
                    bf0Var.setRoundRadius(pl.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? ix2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && kh7.s1(i).r2(j)) {
                    p0a p0aVar = new p0a(2);
                    p0aVar.b(lvb.v0(lvb.j9, hvbVar));
                    no2 no2Var = new no2(2, p0aVar);
                    no2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                v79Var.setText(str);
                bf0Var.g(this.h, glaVar);
                bf0Var.setRoundRadius(pl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                umVar2.e(true, 0.0f);
                this.I = kh7.s1(i).M1(j);
                umVar.getClass();
                umVar.e(true, 0.0f);
                TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    v79Var.setText(str);
                } else if (M0 == null) {
                    v79Var.setText("");
                } else if (M0.monoforum) {
                    v79Var.setText(tr4.j(i, M0, false));
                } else {
                    v79Var.setText(M0.title);
                }
                if (ne2.p0(M0)) {
                    tr4.o(i, M0, glaVar, bf0Var);
                } else {
                    glaVar.p(M0);
                    bf0Var.g(M0, glaVar);
                }
                bf0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? pl.M(28.0f) : pl.M(16.0f));
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2) {
        boolean z3 = this.x;
        boolean z4 = tL_forumTopic != null;
        if (z3 == z4 && z2) {
            return;
        }
        gta gtaVar = this.c;
        axa axaVar = (axa) gtaVar.getTag(R.id.spring_tag);
        if (axaVar != null) {
            axaVar.d();
        }
        if (z4) {
            if (z) {
                gtaVar.l(kh7.s1(this.y).A1(uh3.n(tL_forumTopic.from_id), false), false);
            } else {
                gtaVar.l(tr4.k(tL_forumTopic, gtaVar.getTextPaint(), null), false);
            }
            gtaVar.requestLayout();
        }
        if (z2) {
            axa axaVar2 = new axa(new zn4(z4 ? 0.0f : 1000.0f));
            bxa bxaVar = new bxa(z4 ? 1000.0f : 0.0f);
            bxaVar.b(1500.0f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            axaVar2.b(new g20(this, (byte) 16));
            axaVar2.a(new gx0(this, (byte) 13));
            gtaVar.setTag(R.id.spring_tag, axaVar2);
            axaVar2.h();
        } else {
            v79 v79Var = this.b;
            if (z4) {
                gtaVar.setAlpha(1.0f);
                v79Var.setAlpha(0.0f);
                gtaVar.setTranslationX(0.0f);
                v79Var.setTranslationX(pl.M(10.0f));
            } else {
                gtaVar.setAlpha(0.0f);
                v79Var.setAlpha(1.0f);
                gtaVar.setTranslationX(-pl.M(10.0f));
                v79Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.l3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? kh7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? kh7.s1(i3).M1(this.w) : uh3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            jwb.X(this.b, z ? lvb.C6 : lvb.j5, this.E);
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TLRPC.User user;
        hvb hvbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        pr8 pr8Var;
        float f4;
        asb asbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        bf0 bf0Var = this.a;
        if (view == bf0Var && this.n != 2 && (user = this.h) != null && !kh7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            hvb hvbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (bf0Var.getMeasuredWidth() / 2.0f) + bf0Var.getLeft() + pl.M(18.0f);
                float measuredHeight = ((bf0Var.getMeasuredHeight() / 2.0f) + bf0Var.getTop()) - pl.M(20.83f);
                asb asbVar2 = this.N;
                if (asbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = asbVar2.c + pl.M(10.0f);
                        float M2 = pl.M(14.33f);
                        RectF rectF = pl.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-pl.M(1.33f), pl.M(-1.33f));
                        int v0 = lvb.v0(lvb.h5, hvbVar2);
                        Paint paint = this.L;
                        paint.setColor(v0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(pl.M(1.33f), pl.M(1.33f));
                        paint.setColor(lvb.v0(lvb.B5, hvbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        asbVar = this.N;
                        if (asbVar == null) {
                            hvbVar = hvbVar2;
                            asbVar.c(pl.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            hvbVar = hvbVar2;
                        }
                    }
                } else {
                    f4 = measuredWidth;
                    f = 0.0f;
                    f3 = 5.0f;
                }
                StringBuilder sb = new StringBuilder("⭐️");
                long j6 = this.I;
                this.M = j6;
                sb.append(pl.p0((int) j6, 0));
                f2 = 9.33f;
                asbVar2 = new asb(t6b.U0(sb.toString(), 0.65f, null), 9.33f, pl.o());
                this.N = asbVar2;
                float M3 = asbVar2.c + pl.M(10.0f);
                float M22 = pl.M(14.33f);
                RectF rectF2 = pl.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-pl.M(1.33f), pl.M(-1.33f));
                int v02 = lvb.v0(lvb.h5, hvbVar2);
                Paint paint2 = this.L;
                paint2.setColor(v02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(pl.M(1.33f), pl.M(1.33f));
                paint2.setColor(lvb.v0(lvb.B5, hvbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                asbVar = this.N;
                if (asbVar == null) {
                }
            } else {
                hvbVar = hvbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = bf0Var.getBottom() - pl.M(9.0f);
                int right = bf0Var.getRight() - pl.M(f2);
                canvas.save();
                lvb.s0.setColor(lvb.v0(lvb.d6, hvbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, pl.M(12.0f) * d2, lvb.s0);
                pr8 pr8Var2 = this.J;
                if (pr8Var2 == null) {
                    pr8Var = new pr8(lvb.Ck, lvb.Dk, -1, -1, this.E);
                    this.J = pr8Var;
                } else {
                    pr8Var = pr8Var2;
                }
                pr8Var.d(right - pl.M(10.0f), 0.0f, bottom - pl.M(10.0f), pl.M(10.0f) + right, 0.0f, pl.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, pl.M(10.0f) * d2, this.J.f);
                if (this.K == null) {
                    Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                    this.K = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.K.setBounds((int) (f8 - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * d2)), (int) (f9 - (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f) * d2)), (int) (((this.K.getIntrinsicWidth() / 2.0f) * 0.875f * d2) + f8), (int) (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f * d2) + f9));
                this.K.setAlpha((int) (255.0f * d2));
                this.K.draw(canvas);
                canvas.restore();
            }
            if (!this.G) {
                TLRPC.User user2 = this.h;
                if (!user2.self && !user2.bot) {
                    TLRPC.UserStatus userStatus = user2.status;
                    int i = this.y;
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || kh7.s1(i).c0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = bf0Var.getBottom() - pl.M(6.0f);
                            int right2 = bf0Var.getRight() - pl.M(10.0f);
                            lvb.s0.setColor(lvb.v0(lvb.d6, hvbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, pl.M(7.0f) * this.r * f12 * f13, lvb.s0);
                            lvb.s0.setColor(lvb.v0(lvb.T8, hvbVar));
                            canvas.drawCircle(f10, f11, wub.C(pl.M(f3), this.r, f12, f13), lvb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    bf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                bf0Var.invalidate();
                                invalidate();
                                return drawChild;
                            }
                        }
                    }
                }
            }
            z = false;
            if (!z) {
            }
            int bottom22 = bf0Var.getBottom() - pl.M(6.0f);
            int right22 = bf0Var.getRight() - pl.M(10.0f);
            lvb.s0.setColor(lvb.v0(lvb.d6, hvbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, pl.M(7.0f) * this.r * f122 * f132, lvb.s0);
            lvb.s0.setColor(lvb.v0(lvb.T8, hvbVar));
            canvas.drawCircle(f102, f112, wub.C(pl.M(f3), this.r, f122, f132), lvb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public bf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.y).b(this, rt7.l3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.y).n(this, rt7.l3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        bf0 bf0Var = this.a;
        int measuredWidth = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
        int measuredHeight = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
        lvb.n0.setColor(lvb.v0(lvb.B5, this.E));
        lvb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = pl.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = pl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, bf0Var.getRoundRadius()[0], bf0Var.getRoundRadius()[0], lvb.n0);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
