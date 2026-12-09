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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class qma extends FrameLayout implements zu7 {
    public final iwb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public bt8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public dtb N;
    public final lf0 a;
    public final j99 b;
    public final qua c;
    public final mi2 d;
    public final oma e;
    public pma f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public qma(int i, iwb iwbVar, Context context) {
        super(context);
        this.y = njc.t0;
        t63 t63Var = t63.h;
        this.F = new gn(this, 0L, 350L, t63Var);
        this.H = new gn(this, 0L, 350L, t63Var);
        this.L = new Paint();
        this.E = iwbVar;
        this.e = new oma(this, iwbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(lf0Var, k1f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(lf0Var, k1f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        j99 j99Var = new j99(context, b);
        this.b = j99Var;
        dv7.i(j99Var);
        lxb.X(j99Var, this.G ? nwb.C6 : nwb.j5, iwbVar);
        j99Var.setTextSize(1, 12.0f);
        j99Var.setMaxLines(2);
        j99Var.setGravity(49);
        j99Var.setLines(2);
        j99Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(j99Var, k1f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        qua quaVar = new qua(context);
        this.c = quaVar;
        lxb.W(quaVar, nwb.j5, iwbVar);
        quaVar.setTextSize(12);
        quaVar.setMaxLines(2);
        quaVar.setGravity(49);
        quaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(quaVar, k1f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        mi2 mi2Var = new mi2(21, iwbVar, context);
        this.d = mi2Var;
        mi2Var.b(nwb.B5, nwb.h5, nwb.C5);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(4);
        mi2Var.setProgressDelegate(new qj9(this, (byte) 28));
        addView(mi2Var, k1f.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = nwb.i6;
        Drawable Y = nwb.Y(nwb.w0(i2, iwbVar), bm.M(2.0f), bm.M(2.0f));
        hxb M = lxb.M(i2);
        setBackground(Y);
        lxb.j(this, Y, null, M, iwbVar);
    }

    public String a() {
        return kh6.M0(2131750442, null);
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
        oma omaVar = this.e;
        omaVar.p = 1.0f;
        j99 j99Var = this.b;
        lf0 lf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            j99Var.setText(a());
            pma pmaVar = this.f;
            if (pmaVar == null) {
                pma pmaVar2 = new pma(getContext(), lf0Var, true, R.drawable.large_repost_story, this.E);
                this.f = pmaVar2;
                pmaVar = pmaVar2;
            }
            lf0Var.n(null, null, pmaVar, null);
        } else {
            boolean D = gi3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = xi7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = xi7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = gi3.j(P2);
                int i2 = this.G ? nwb.C6 : nwb.j5;
                iwb iwbVar = this.E;
                lxb.X(j99Var, i2, iwbVar);
                gnVar2.a(this.G);
                gnVar.a(this.I > 0);
                invalidate();
                omaVar.q(this.h);
                if (this.n != 2) {
                    if (bkc.B(this.h)) {
                        j99Var.setText(kh6.M0(2131745930, null));
                        omaVar.f(12);
                        lf0Var.n(null, null, omaVar, this.h);
                    } else if (bkc.D(this.h)) {
                        j99Var.setText(kh6.M0(2131745565, null));
                        omaVar.f(1);
                        lf0Var.n(null, null, omaVar, this.h);
                    }
                    lf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? sx2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && xi7.s1(i).r2(j)) {
                    v1a v1aVar = new v1a(2);
                    v1aVar.b(nwb.w0(nwb.j9, iwbVar));
                    wo2 wo2Var = new wo2(2, v1aVar);
                    wo2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                j99Var.setText(str);
                lf0Var.g(this.h, omaVar);
                lf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = xi7.s1(i).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    j99Var.setText(str);
                } else if (M0 == null) {
                    j99Var.setText("");
                } else if (M0.monoforum) {
                    j99Var.setText(bs4.j(i, M0, false));
                } else {
                    j99Var.setText(M0.title);
                }
                if (we2.p0(M0)) {
                    bs4.o(i, M0, omaVar, lf0Var);
                } else {
                    omaVar.p(M0);
                    lf0Var.g(M0, omaVar);
                }
                lf0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? bm.M(28.0f) : bm.M(16.0f));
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
        qua quaVar = this.c;
        fya fyaVar = (fya) quaVar.getTag(R.id.spring_tag);
        if (fyaVar != null) {
            fyaVar.d();
        }
        if (z4) {
            if (z) {
                quaVar.l(xi7.s1(this.y).A1(gi3.n(tL_forumTopic.from_id), false), false);
            } else {
                quaVar.l(bs4.k(tL_forumTopic, quaVar.getTextPaint(), null), false);
            }
            quaVar.requestLayout();
        }
        if (z2) {
            fya fyaVar2 = new fya(new fo4(z4 ? 0.0f : 1000.0f));
            gya gyaVar = new gya(z4 ? 1000.0f : 0.0f);
            gyaVar.b(1500.0f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            fyaVar2.b(new q20(this, (byte) 16));
            fyaVar2.a(new qx0(this, (byte) 13));
            quaVar.setTag(R.id.spring_tag, fyaVar2);
            fyaVar2.h();
        } else {
            j99 j99Var = this.b;
            if (z4) {
                quaVar.setAlpha(1.0f);
                j99Var.setAlpha(0.0f);
                quaVar.setTranslationX(0.0f);
                j99Var.setTranslationX(bm.M(10.0f));
            } else {
                quaVar.setAlpha(0.0f);
                j99Var.setAlpha(1.0f);
                quaVar.setTranslationX(-bm.M(10.0f));
                j99Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.l3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? xi7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? xi7.s1(i3).M1(this.w) : gi3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            lxb.X(this.b, z ? nwb.C6 : nwb.j5, this.E);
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
        iwb iwbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        bt8 bt8Var;
        float f4;
        dtb dtbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        lf0 lf0Var = this.a;
        if (view == lf0Var && this.n != 2 && (user = this.h) != null && !xi7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            iwb iwbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (lf0Var.getMeasuredWidth() / 2.0f) + lf0Var.getLeft() + bm.M(18.0f);
                float measuredHeight = ((lf0Var.getMeasuredHeight() / 2.0f) + lf0Var.getTop()) - bm.M(20.83f);
                dtb dtbVar2 = this.N;
                if (dtbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = dtbVar2.c + bm.M(10.0f);
                        float M2 = bm.M(14.33f);
                        RectF rectF = bm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-bm.M(1.33f), bm.M(-1.33f));
                        int w0 = nwb.w0(nwb.h5, iwbVar2);
                        Paint paint = this.L;
                        paint.setColor(w0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(bm.M(1.33f), bm.M(1.33f));
                        paint.setColor(nwb.w0(nwb.B5, iwbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        dtbVar = this.N;
                        if (dtbVar == null) {
                            iwbVar = iwbVar2;
                            dtbVar.c(bm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            iwbVar = iwbVar2;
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
                sb.append(bm.p0((int) j6, 0));
                f2 = 9.33f;
                dtbVar2 = new dtb(y7b.U0(sb.toString(), 0.65f, null), 9.33f, bm.o());
                this.N = dtbVar2;
                float M3 = dtbVar2.c + bm.M(10.0f);
                float M22 = bm.M(14.33f);
                RectF rectF2 = bm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-bm.M(1.33f), bm.M(-1.33f));
                int w02 = nwb.w0(nwb.h5, iwbVar2);
                Paint paint2 = this.L;
                paint2.setColor(w02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(bm.M(1.33f), bm.M(1.33f));
                paint2.setColor(nwb.w0(nwb.B5, iwbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                dtbVar = this.N;
                if (dtbVar == null) {
                }
            } else {
                iwbVar = iwbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = lf0Var.getBottom() - bm.M(9.0f);
                int right = lf0Var.getRight() - bm.M(f2);
                canvas.save();
                nwb.s0.setColor(nwb.w0(nwb.d6, iwbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, bm.M(12.0f) * d2, nwb.s0);
                bt8 bt8Var2 = this.J;
                if (bt8Var2 == null) {
                    bt8Var = new bt8(nwb.Ak, nwb.Bk, -1, -1, this.E);
                    this.J = bt8Var;
                } else {
                    bt8Var = bt8Var2;
                }
                bt8Var.d(right - bm.M(10.0f), 0.0f, bottom - bm.M(10.0f), bm.M(10.0f) + right, 0.0f, bm.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, bm.M(10.0f) * d2, this.J.f);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || xi7.s1(i).c0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = lf0Var.getBottom() - bm.M(6.0f);
                            int right2 = lf0Var.getRight() - bm.M(10.0f);
                            nwb.s0.setColor(nwb.w0(nwb.d6, iwbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, bm.M(7.0f) * this.r * f12 * f13, nwb.s0);
                            nwb.s0.setColor(nwb.w0(nwb.T8, iwbVar));
                            canvas.drawCircle(f10, f11, kwb.C(bm.M(f3), this.r, f12, f13), nwb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    lf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                lf0Var.invalidate();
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
            int bottom22 = lf0Var.getBottom() - bm.M(6.0f);
            int right22 = lf0Var.getRight() - bm.M(10.0f);
            nwb.s0.setColor(nwb.w0(nwb.d6, iwbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, bm.M(7.0f) * this.r * f122 * f132, nwb.s0);
            nwb.s0.setColor(nwb.w0(nwb.T8, iwbVar));
            canvas.drawCircle(f102, f112, kwb.C(bm.M(f3), this.r, f122, f132), nwb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public lf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.y).b(this, dv7.l3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.y).n(this, dv7.l3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        lf0 lf0Var = this.a;
        int measuredWidth = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
        int measuredHeight = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
        nwb.n0.setColor(nwb.w0(nwb.B5, this.E));
        nwb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = bm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, lf0Var.getRoundRadius()[0], lf0Var.getRoundRadius()[0], nwb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
