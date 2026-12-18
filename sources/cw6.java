// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cw6 extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final obc N;
    public final /* synthetic */ fw6 O;
    public int a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView h;
    public TLRPC.TL_chatInviteExported n;
    public int r;
    public final Paint s;
    public final Paint w;
    public final RectF x;
    public final ImageView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw6(fw6 fw6Var, Context context) {
        super(context);
        this.O = fw6Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new RectF();
        this.I = 1.0f;
        this.N = new obc();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.d(-1, -2.0f, 16, 64.0f, 0.0f, 30.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        int i = j6c.A6;
        m7c.X(textView, i, null);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = j6c.s6;
        m7c.X(textView2, i2, null);
        linearLayout.addView(textView2, zdf.k(0.0f, 4.33f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        this.y = imageView;
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.Di, null, PorterDuff.Mode.SRC_ATOP);
        imageView.setOnClickListener(new ck5(this, (byte) 29));
        int i3 = j6c.c6;
        w2a c0 = j6c.c0(j6c.v0(null, i3, false), 1, -1);
        i7c M = m7c.M(i3);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, null);
        addView(imageView, zdf.d(48, 48.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        m7c.h(j6c.X5, null, this);
        setWillNotDraw(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 16.0f);
        m7c.X(textView3, i, null);
        textView3.setLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setTypeface(cm.o());
        textView3.setGravity(5);
        linearLayout2.addView(textView3, zdf.r(-1, -2, 5));
        TextView textView4 = new TextView(context);
        this.h = textView4;
        textView4.setTextSize(1, 13.0f);
        m7c.X(textView4, i2, null);
        textView4.setGravity(5);
        linearLayout2.addView(textView4, zdf.t(-1, -2, 5, 0, 1, 0, 0));
        addView(linearLayout2, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        linearLayout2.setVisibility(8);
    }

    public final int a(float f, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.n;
        if (tL_chatInviteExported != null && tL_chatInviteExported.subscription_pricing != null) {
            return j6c.v0(null, j6c.dk, false);
        }
        if (i == 3) {
            return j6c.v0(null, j6c.ea, false);
        }
        if (i != 1) {
            return i == 2 ? j6c.v0(null, j6c.ia, false) : i == 4 ? j6c.v0(null, j6c.P8, false) : j6c.v0(null, j6c.xi, false);
        }
        if (f > 0.5f) {
            return lq2.f(1.0f - ((f - 0.5f) / 0.5f), j6c.v0(null, j6c.ha, false), j6c.v0(null, j6c.ia, false));
        }
        return lq2.f(1.0f - (f / 0.5f), j6c.v0(null, j6c.ia, false), j6c.v0(null, j6c.ea, false));
    }

    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, int i) {
        int i2;
        String G;
        int i3;
        this.M = false;
        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.n;
        if (tL_chatInviteExported2 == null || tL_chatInviteExported == null || !tL_chatInviteExported2.link.equals(tL_chatInviteExported.link)) {
            this.a = -1;
            this.I = 1.0f;
        }
        this.n = tL_chatInviteExported;
        this.r = i;
        if (tL_chatInviteExported == null) {
            return;
        }
        int M = cm.M(30.0f);
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = tL_chatInviteExported.subscription_pricing;
        ImageView imageView = this.y;
        LinearLayout linearLayout = this.e;
        if (tL_starsSubscriptionPricing != null) {
            linearLayout.setVisibility(0);
            imageView.setVisibility(8);
            SpannableStringBuilder j1 = fhb.j1(false, "⭐️ ".concat(on6.E(tL_chatInviteExported.subscription_pricing.amount, ',')), 0.75f, null);
            TextView textView = this.f;
            textView.setText(j1);
            int i4 = tL_chatInviteExported.subscription_pricing.period;
            TextView textView2 = this.h;
            if (i4 == 2592000) {
                textView2.setText(on6.M0(2131744580, null));
            } else if (i4 == 300) {
                textView2.setText("per 5 minutes");
            } else if (i4 == 60) {
                textView2.setText("each minute");
            }
            M = cm.M(28.0f) + ((int) Math.max(pr5.h(textView.getText(), textView.getPaint()), pr5.h(textView2.getText(), textView2.getPaint())));
        } else {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
        }
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = M;
        boolean isEmpty = TextUtils.isEmpty(tL_chatInviteExported.title);
        fw6 fw6Var = this.O;
        TextView textView3 = this.c;
        if (!isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            m14.l(spannableStringBuilder, textView3.getPaint().getFontMetricsInt(), false);
            textView3.setText(spannableStringBuilder);
        } else if (tL_chatInviteExported.link.startsWith("https://t.me/+")) {
            StringBuilder sb = new StringBuilder();
            i2 = ((e) fw6Var).currentAccount;
            sb.append(ep7.s1(i2).S2);
            sb.append("/");
            sb.append(tL_chatInviteExported.link.substring(14));
            textView3.setText(sb.toString());
        } else {
            boolean startsWith = tL_chatInviteExported.link.startsWith("https://t.me/joinchat/");
            String str = tL_chatInviteExported.link;
            if (startsWith) {
                textView3.setText(str.substring(22));
            } else {
                boolean startsWith2 = str.startsWith("https://");
                String str2 = tL_chatInviteExported.link;
                if (startsWith2) {
                    textView3.setText(str2.substring(8));
                } else {
                    textView3.setText(str2);
                }
            }
        }
        int i5 = tL_chatInviteExported.usage;
        if (i5 == 0 && tL_chatInviteExported.usage_limit == 0 && tL_chatInviteExported.requested == 0) {
            G = on6.M0(tL_chatInviteExported.subscription_pricing != null ? 2131747795 : 2131747797, null);
        } else {
            int i6 = tL_chatInviteExported.usage_limit;
            if (i6 > 0 && i5 == 0 && !tL_chatInviteExported.expired && !tL_chatInviteExported.revoked) {
                G = on6.G(i6, "CanJoin", new Object[0]);
            } else if (i6 > 0 && tL_chatInviteExported.expired && tL_chatInviteExported.revoked) {
                G = on6.G(i5, "PeopleJoined", new Object[0]) + ", " + on6.G(tL_chatInviteExported.usage_limit - tL_chatInviteExported.usage, "PeopleJoinedRemaining", new Object[0]);
            } else {
                G = i5 > 0 ? on6.G(i5, "PeopleJoined", new Object[0]) : "";
                if (tL_chatInviteExported.requested > 0) {
                    if (tL_chatInviteExported.usage > 0) {
                        G = G.concat(", ");
                    }
                    G = G.concat(on6.G(tL_chatInviteExported.requested, "JoinRequests", new Object[0]));
                }
            }
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(G);
        if (tL_chatInviteExported.permanent && !tL_chatInviteExported.revoked) {
            dv3 dv3Var = new dv3();
            dv3Var.b = cm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dv3Var, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) on6.M0(2131746927, null));
        } else if (tL_chatInviteExported.expired || tL_chatInviteExported.revoked) {
            if (tL_chatInviteExported.revoked && tL_chatInviteExported.usage == 0) {
                String M0 = on6.M0(tL_chatInviteExported.subscription_pricing != null ? 2131747795 : 2131747797, null);
                spannableStringBuilder2.clear();
                spannableStringBuilder2.append((CharSequence) M0);
            }
            dv3 dv3Var2 = new dv3();
            dv3Var2.b = cm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dv3Var2, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            boolean z = tL_chatInviteExported.revoked;
            if (z || (i3 = tL_chatInviteExported.usage_limit) <= 0 || tL_chatInviteExported.usage < i3) {
                spannableStringBuilder2.append((CharSequence) on6.M0(z ? 2131745618 : 2131750835, null));
            } else {
                spannableStringBuilder2.append((CharSequence) on6.M0(2131748582, null));
            }
        } else if (tL_chatInviteExported.expire_date > 0) {
            dv3 dv3Var3 = new dv3();
            dv3Var3.b = cm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dv3Var3, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            long currentTimeMillis = (tL_chatInviteExported.expire_date * 1000) - ((fw6Var.r0 * 1000) + System.currentTimeMillis());
            if (currentTimeMillis < 0) {
                currentTimeMillis = 0;
            }
            if (currentTimeMillis > 86400000) {
                spannableStringBuilder2.append((CharSequence) on6.G((int) (currentTimeMillis / 86400000), "DaysLeft", new Object[0]));
            } else {
                long j = currentTimeMillis / 1000;
                int i7 = (int) (j % 60);
                long j2 = j / 60;
                Locale locale = Locale.ENGLISH;
                spannableStringBuilder2.append((CharSequence) String.format(locale, "%02d", Integer.valueOf((int) (j2 / 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf((int) (j2 % 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf(i7)));
                this.M = true;
            }
        }
        if (tL_chatInviteExported.request_needed) {
            dv3 dv3Var4 = new dv3();
            dv3Var4.b = cm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dv3Var4, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) on6.M0(2131754194, null));
        }
        this.d.setText(spannableStringBuilder2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x010b, code lost:
    
        if (r5.revoked == false) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        boolean z;
        int i2;
        Canvas canvas2 = canvas;
        if (this.n == null) {
            return;
        }
        int M = cm.M(32.0f);
        int measuredHeight = getMeasuredHeight() / 2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.n;
        boolean z2 = tL_chatInviteExported2.expired;
        fw6 fw6Var = this.O;
        if (z2 || tL_chatInviteExported2.revoked) {
            f = 32.0f;
            f2 = 1.0f;
            i = tL_chatInviteExported2.revoked ? 4 : 3;
            f3 = 0.0f;
            f4 = 1.0f;
        } else {
            if (tL_chatInviteExported2.expire_date <= 0) {
                f = 32.0f;
                if (tL_chatInviteExported2.usage_limit > 0) {
                    f4 = 1.0f;
                    f2 = 1.0f;
                } else {
                    i = 0;
                    f3 = 0.0f;
                    f4 = 1.0f;
                    f2 = 1.0f;
                }
            } else {
                long currentTimeMillis = (fw6Var.r0 * 1000) + System.currentTimeMillis();
                TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.n;
                f = 32.0f;
                long j = tL_chatInviteExported3.expire_date * 1000;
                int i3 = tL_chatInviteExported3.start_date;
                if (i3 <= 0) {
                    i3 = tL_chatInviteExported3.date;
                }
                f2 = 1.0f;
                long j2 = i3 * 1000;
                f4 = 1.0f - ((currentTimeMillis - j2) / (j - j2));
                tL_chatInviteExported2 = tL_chatInviteExported3;
            }
            int i4 = tL_chatInviteExported2.usage_limit;
            f3 = Math.min(f4, i4 > 0 ? (i4 - tL_chatInviteExported2.usage) / i4 : f2);
            if (f3 <= 0.0f) {
                this.n.expired = true;
                cm.Y3(fw6Var.b);
                i = 3;
            } else {
                i = 1;
            }
        }
        int i5 = this.a;
        if (i != i5 && i5 >= 0) {
            this.H = i5;
            this.I = 0.0f;
            if ((i5 != 2 && i5 != 1) || i == 2 || i == 1) {
                this.K = false;
            } else {
                this.K = true;
            }
        }
        this.a = i;
        float f6 = this.I;
        if (f6 != f2) {
            float f7 = f6 + 0.064f;
            this.I = f7;
            if (f7 >= f2) {
                f5 = f2;
                this.I = f5;
                this.K = false;
            } else {
                f5 = f2;
                invalidate();
            }
        } else {
            f5 = f2;
        }
        int f8 = this.I != f5 ? lq2.f(this.I, a(f3, this.H), a(f3, i)) : a(f3, i);
        Paint paint = this.s;
        paint.setColor(f8);
        canvas2.drawCircle(M, measuredHeight, cm.M(f) / 2.0f, paint);
        if (!this.K) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.n;
            if (!tL_chatInviteExported4.expired) {
                if (tL_chatInviteExported4.expire_date > 0) {
                }
            }
            tL_chatInviteExported = this.n;
            if (tL_chatInviteExported.subscription_pricing == null) {
                fw6Var.e0.setBounds(M - cm.M(12.0f), measuredHeight - cm.M(12.0f), cm.M(12.0f) + M, cm.M(12.0f) + measuredHeight);
                fw6Var.e0.draw(canvas2);
            } else if (tL_chatInviteExported.revoked) {
                fw6Var.d0.setBounds(M - cm.M(12.0f), measuredHeight - cm.M(12.0f), cm.M(12.0f) + M, cm.M(12.0f) + measuredHeight);
                fw6Var.d0.draw(canvas2);
            } else {
                fw6Var.c0.setBounds(M - cm.M(12.0f), measuredHeight - cm.M(12.0f), cm.M(12.0f) + M, cm.M(12.0f) + measuredHeight);
                fw6Var.c0.draw(canvas2);
            }
            if (this.L) {
                return;
            }
            canvas2.drawLine(cm.M(70.0f), getMeasuredHeight() - 1, cm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), j6c.h0);
            return;
        }
        f4 = this.J;
        float f9 = f4;
        Paint paint2 = this.w;
        paint2.setColor(f8);
        float M2 = M - cm.M(20.0f);
        float M3 = measuredHeight - cm.M(20.0f);
        float M4 = cm.M(20.0f) + M;
        float M5 = cm.M(20.0f) + measuredHeight;
        RectF rectF = this.x;
        rectF.set(M2, M3, M4, M5);
        if (this.I == 1.0f || (((i2 = this.H) == 2 || i2 == 1) && !this.K)) {
            float f10 = (-f9) * 360.0f;
            canvas.drawArc(rectF, -90.0f, f10, false, paint2);
            this.N.a(f10, 1.0f, canvas, paint2, rectF);
            canvas2 = canvas;
        } else {
            canvas2.save();
            boolean z3 = this.K;
            float f11 = this.I;
            if (z3) {
                f11 = 1.0f - f11;
            }
            float f12 = (float) ((0.3f * r10) + 0.7d);
            canvas2.scale(f12, f12, rectF.centerX(), rectF.centerY());
            float f13 = (-f9) * 360.0f;
            canvas2.drawArc(rectF, -90.0f, f13, false, paint2);
            this.N.a(f13, f11, canvas, paint2, rectF);
            canvas.restore();
            canvas2 = canvas;
        }
        z = ((e) fw6Var).isPaused;
        if (!z) {
            invalidate();
        }
        this.J = f9;
        tL_chatInviteExported = this.n;
        if (tL_chatInviteExported.subscription_pricing == null) {
        }
        if (this.L) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(60.0f), TLObject.FLAG_30));
        this.w.setStrokeWidth(cm.M(2.0f));
    }
}
