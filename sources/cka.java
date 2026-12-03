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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class cka extends FrameLayout implements as7 {
    public final stb E;
    public final tm F;
    public boolean G;
    public final tm H;
    public long I;
    public gq8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public nqb N;
    public final af0 a;
    public final m69 b;
    public final ura c;
    public final di2 d;
    public final aka e;
    public bka f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public cka(int i, stb stbVar, Context context) {
        super(context);
        this.y = ygc.t0;
        j63 j63Var = j63.h;
        this.F = new tm(this, 0L, 350L, j63Var);
        this.H = new tm(this, 0L, 350L, j63Var);
        this.L = new Paint();
        this.E = stbVar;
        this.e = new aka(this, stbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(af0Var, tye.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(af0Var, tye.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        m69 m69Var = new m69(context, b);
        this.b = m69Var;
        es7.i(m69Var);
        vub.X(m69Var, this.G ? xtb.C6 : xtb.j5, stbVar);
        m69Var.setTextSize(1, 12.0f);
        m69Var.setMaxLines(2);
        m69Var.setGravity(49);
        m69Var.setLines(2);
        m69Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(m69Var, tye.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        vub.W(uraVar, xtb.j5, stbVar);
        uraVar.setTextSize(12);
        uraVar.setMaxLines(2);
        uraVar.setGravity(49);
        uraVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(uraVar, tye.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        di2 di2Var = new di2(21, stbVar, context);
        this.d = di2Var;
        di2Var.b(xtb.B5, xtb.h5, xtb.C5);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(4);
        di2Var.setProgressDelegate(new jk9(this, (byte) 27));
        addView(di2Var, tye.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = xtb.i6;
        Drawable Y = xtb.Y(xtb.v0(i2, stbVar), ol.M(2.0f), ol.M(2.0f));
        rub M = vub.M(i2);
        setBackground(Y);
        vub.j(this, Y, null, M, stbVar);
    }

    public String a() {
        return pf6.M0(2131750441, null);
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
        aka akaVar = this.e;
        akaVar.p = 1.0f;
        m69 m69Var = this.b;
        af0 af0Var = this.a;
        if (j == Long.MAX_VALUE) {
            m69Var.setText(a());
            bka bkaVar = this.f;
            if (bkaVar == null) {
                bka bkaVar2 = new bka(getContext(), af0Var, true, R.drawable.large_repost_story, this.E);
                this.f = bkaVar2;
                bkaVar = bkaVar2;
            }
            af0Var.n(null, null, bkaVar, null);
        } else {
            boolean D = uh3.D(j);
            tm tmVar = this.H;
            tm tmVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = zg7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact O2 = zg7.s1(i).O2(j);
                this.G = O2 instanceof TL_account.requirementToContactPremium;
                this.I = uh3.j(O2);
                int i2 = this.G ? xtb.C6 : xtb.j5;
                stb stbVar = this.E;
                vub.X(m69Var, i2, stbVar);
                tmVar2.a(this.G);
                tmVar.a(this.I > 0);
                invalidate();
                akaVar.q(this.h);
                if (this.n != 2) {
                    if (mhc.B(this.h)) {
                        m69Var.setText(pf6.M0(2131745980, null));
                        akaVar.f(12);
                        af0Var.n(null, null, akaVar, this.h);
                    } else if (mhc.D(this.h)) {
                        m69Var.setText(pf6.M0(2131745616, null));
                        akaVar.f(1);
                        af0Var.n(null, null, akaVar, this.h);
                    }
                    af0Var.setRoundRadius(ol.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? ix2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && zg7.s1(i).r2(j)) {
                    iz9 iz9Var = new iz9(2);
                    iz9Var.b(xtb.v0(xtb.j9, stbVar));
                    mo2 mo2Var = new mo2(2, iz9Var);
                    mo2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                m69Var.setText(str);
                af0Var.g(this.h, akaVar);
                af0Var.setRoundRadius(ol.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                tmVar2.e(true, 0.0f);
                this.I = zg7.s1(i).M1(j);
                tmVar.getClass();
                tmVar.e(true, 0.0f);
                TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    m69Var.setText(str);
                } else if (M0 == null) {
                    m69Var.setText("");
                } else if (M0.monoforum) {
                    m69Var.setText(kr4.j(i, M0, false));
                } else {
                    m69Var.setText(M0.title);
                }
                if (ne2.p0(M0)) {
                    kr4.o(i, M0, akaVar, af0Var);
                } else {
                    akaVar.p(M0);
                    af0Var.g(M0, akaVar);
                }
                af0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? ol.M(28.0f) : ol.M(16.0f));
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
        ura uraVar = this.c;
        nva nvaVar = (nva) uraVar.getTag(R.id.spring_tag);
        if (nvaVar != null) {
            nvaVar.d();
        }
        if (z4) {
            if (z) {
                uraVar.l(zg7.s1(this.y).A1(uh3.n(tL_forumTopic.from_id), false), false);
            } else {
                uraVar.l(kr4.k(tL_forumTopic, uraVar.getTextPaint(), null), false);
            }
            uraVar.requestLayout();
        }
        if (z2) {
            nva nvaVar2 = new nva(new pn4(z4 ? 0.0f : 1000.0f));
            ova ovaVar = new ova(z4 ? 1000.0f : 0.0f);
            ovaVar.b(1500.0f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            nvaVar2.b(new f20(this, (byte) 16));
            nvaVar2.a(new fx0(this, (byte) 13));
            uraVar.setTag(R.id.spring_tag, nvaVar2);
            nvaVar2.h();
        } else {
            m69 m69Var = this.b;
            if (z4) {
                uraVar.setAlpha(1.0f);
                m69Var.setAlpha(0.0f);
                uraVar.setTranslationX(0.0f);
                m69Var.setTranslationX(ol.M(10.0f));
            } else {
                uraVar.setAlpha(0.0f);
                m69Var.setAlpha(1.0f);
                uraVar.setTranslationX(-ol.M(10.0f));
                m69Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.j3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact O2 = user != null ? zg7.s1(i3).O2(this.h.id) : null;
            long M1 = this.w < 0 ? zg7.s1(i3).M1(this.w) : uh3.j(O2);
            boolean z = O2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            vub.X(this.b, z ? xtb.C6 : xtb.j5, this.E);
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
        stb stbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        gq8 gq8Var;
        float f4;
        nqb nqbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        af0 af0Var = this.a;
        if (view == af0Var && this.n != 2 && (user = this.h) != null && !zg7.J2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            stb stbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (af0Var.getMeasuredWidth() / 2.0f) + af0Var.getLeft() + ol.M(18.0f);
                float measuredHeight = ((af0Var.getMeasuredHeight() / 2.0f) + af0Var.getTop()) - ol.M(20.83f);
                nqb nqbVar2 = this.N;
                if (nqbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = nqbVar2.c + ol.M(10.0f);
                        float M2 = ol.M(14.33f);
                        RectF rectF = ol.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-ol.M(1.33f), ol.M(-1.33f));
                        int v0 = xtb.v0(xtb.h5, stbVar2);
                        Paint paint = this.L;
                        paint.setColor(v0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(ol.M(1.33f), ol.M(1.33f));
                        paint.setColor(xtb.v0(xtb.B5, stbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        nqbVar = this.N;
                        if (nqbVar == null) {
                            stbVar = stbVar2;
                            nqbVar.c(ol.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            stbVar = stbVar2;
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
                sb.append(ol.p0((int) j6, 0));
                f2 = 9.33f;
                nqbVar2 = new nqb(f5b.U0(sb.toString(), 0.65f, null), 9.33f, ol.o());
                this.N = nqbVar2;
                float M3 = nqbVar2.c + ol.M(10.0f);
                float M22 = ol.M(14.33f);
                RectF rectF2 = ol.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-ol.M(1.33f), ol.M(-1.33f));
                int v02 = xtb.v0(xtb.h5, stbVar2);
                Paint paint2 = this.L;
                paint2.setColor(v02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(ol.M(1.33f), ol.M(1.33f));
                paint2.setColor(xtb.v0(xtb.B5, stbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                nqbVar = this.N;
                if (nqbVar == null) {
                }
            } else {
                stbVar = stbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = af0Var.getBottom() - ol.M(9.0f);
                int right = af0Var.getRight() - ol.M(f2);
                canvas.save();
                xtb.s0.setColor(xtb.v0(xtb.d6, stbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, ol.M(12.0f) * d2, xtb.s0);
                gq8 gq8Var2 = this.J;
                if (gq8Var2 == null) {
                    gq8Var = new gq8(xtb.Ck, xtb.Dk, -1, -1, this.E);
                    this.J = gq8Var;
                } else {
                    gq8Var = gq8Var2;
                }
                gq8Var.d(right - ol.M(10.0f), 0.0f, bottom - ol.M(10.0f), ol.M(10.0f) + right, 0.0f, ol.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, ol.M(10.0f) * d2, this.J.f);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || zg7.s1(i).a0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = af0Var.getBottom() - ol.M(6.0f);
                            int right2 = af0Var.getRight() - ol.M(10.0f);
                            xtb.s0.setColor(xtb.v0(xtb.d6, stbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, ol.M(7.0f) * this.r * f12 * f13, xtb.s0);
                            xtb.s0.setColor(xtb.v0(xtb.T8, stbVar));
                            canvas.drawCircle(f10, f11, utb.C(ol.M(f3), this.r, f12, f13), xtb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    af0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                af0Var.invalidate();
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
            int bottom22 = af0Var.getBottom() - ol.M(6.0f);
            int right22 = af0Var.getRight() - ol.M(10.0f);
            xtb.s0.setColor(xtb.v0(xtb.d6, stbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, ol.M(7.0f) * this.r * f122 * f132, xtb.s0);
            xtb.s0.setColor(xtb.v0(xtb.T8, stbVar));
            canvas.drawCircle(f102, f112, utb.C(ol.M(f3), this.r, f122, f132), xtb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public af0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.y).b(this, es7.j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.y).n(this, es7.j3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        af0 af0Var = this.a;
        int measuredWidth = (af0Var.getMeasuredWidth() / 2) + af0Var.getLeft();
        int measuredHeight = (af0Var.getMeasuredHeight() / 2) + af0Var.getTop();
        xtb.n0.setColor(xtb.v0(xtb.B5, this.E));
        xtb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = ol.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = ol.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, af0Var.getRoundRadius()[0], af0Var.getRoundRadius()[0], xtb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
