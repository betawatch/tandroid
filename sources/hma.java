// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hma extends FrameLayout implements kvb, qs3 {
    public final int E;
    public k97 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final d99 L;
    public final nvb M;
    public wn4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final pc0 b;
    public final TextView c;
    public final TextView d;
    public final tm e;
    public final g99 f;
    public final b96 h;
    public final ii2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public hma(int i, nvb nvbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = uic.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = nvbVar;
        this.I = i;
        this.E = ss3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = fg6.a0;
        if (i == 1) {
            addView(imageView, n0f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, n0f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        xg4.w(textView, svb.qj, nvbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = fg6.a0;
        if (i == 1) {
            addView(textView, n0f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, n0f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        pc0 pc0Var = new pc0((byte) 9, context, this);
        this.b = pc0Var;
        pc0Var.setRoundRadius(ul.M(4.0f));
        boolean z3 = fg6.a0;
        if (i == 1) {
            addView(pc0Var, n0f.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(pc0Var, n0f.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = svb.G6;
        xg4.w(textView2, i3, nvbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((fg6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = fg6.a0;
            addView(textView2, n0f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = to9.j(context, 0);
            boolean z5 = fg6.a0;
            addView(j, n0f.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            qwb.X(textView3, svb.A6, nvbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (fg6.a0) {
                j.addView(textView3, n0f.l(0.0f, -2, -2));
                j.addView(textView2, n0f.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, n0f.l(1.0f, -2, -2));
                j.addView(textView3, n0f.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            qwb.X(textView4, i3, nvbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((fg6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = fg6.a0;
            addView(textView4, n0f.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = fg6.a0;
            addView(textView2, n0f.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        d99 d99Var = new d99(R.raw.download_arrow, ul.M(f), ul.M(f), true, null);
        this.L = d99Var;
        g99 g99Var = new g99(context);
        this.f = g99Var;
        g99Var.setAnimation(d99Var);
        g99Var.setVisibility(4);
        int i4 = svb.xi;
        qwb.s(g99Var, i4, nvbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = fg6.a0;
        if (i == 1) {
            addView(g99Var, n0f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(g99Var, n0f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        tm tmVar = new tm(context);
        this.e = tmVar;
        qwb.X(tmVar, svb.A6, nvbVar);
        tmVar.setLines(1);
        tmVar.setMaxLines(1);
        tmVar.setSingleLine(true);
        tmVar.setEllipsize(truncateAt);
        tmVar.setGravity((fg6.a0 ? 5 : 3) | 16);
        yt7.i(tmVar);
        if (i == 1) {
            tmVar.setTextSize(1, 13.0f);
            boolean z9 = fg6.a0;
            addView(tmVar, n0f.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            tmVar.setTextSize(1, 13.0f);
            boolean z10 = fg6.a0;
            addView(tmVar, n0f.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        b96 b96Var = new b96(context);
        this.h = b96Var;
        b96Var.setProgressColor(svb.w0(i4, nvbVar));
        boolean z11 = fg6.a0;
        addView(b96Var, n0f.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.n = ii2Var;
        ii2Var.setVisibility(4);
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(2);
        boolean z12 = fg6.a0;
        if (i == 1) {
            addView(ii2Var, n0f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(ii2Var, n0f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ur3(), 0, 1, 0);
        }
    }

    @Override // qs3
    public final void C(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // qs3
    public final void O(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(ul.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, svb.V0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        ii2 ii2Var = this.n;
        if (ii2Var.getVisibility() != 0) {
            ii2Var.setVisibility(0);
        }
        ii2Var.a(z, z2);
    }

    public final void c(k97 k97Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        k97 k97Var2 = this.F;
        boolean z2 = (k97Var2 == null || k97Var == null || k97Var2.f1() == k97Var.f1()) ? false : true;
        this.x = z;
        this.F = k97Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = k97Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        pc0 pc0Var = this.b;
        if (F0 != null) {
            if (k97Var.J3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = k97Var.x1(true) + " - " + k97Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (k97.L4(k97Var.k) || (k97Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || k97.t3(F0, false)) ? null : df4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? k97.t3(F0, false) ? fg6.M0(2131753956, null) : fg6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? k97.t3(F0, false) ? fg6.M0(2131753956, null) : fg6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? fg6.M0(2131753967, null) : fg6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = k97Var.a2;
            nvb nvbVar = this.M;
            CharSequence x1 = ul.x1(str5, arrayList, nvbVar);
            if (x1 != null) {
                textView.setText(x1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(ul.n1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = df4.x(F0.thumbs, yt7.q5, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                pc0Var.setVisibility(4);
                pc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                pc0Var.getImageReceiver().G0 = x == null;
                pc0Var.getImageReceiver().H0 = x == null;
                pc0Var.setVisibility(0);
                if (k97Var.I1 != null) {
                    pc0Var.l(sr5.c(x, F0), "40_40", null, null, k97Var.I1, null, 1, k97Var);
                } else {
                    pc0Var.i(1, 0L, sr5.c(x, F0), sr5.c(x2, F0), k97Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (k97Var.s2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence x12 = ul.x1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, nvbVar);
                this.K = x12;
                if (textView2 != null) {
                    textView2.setVisibility(x12 == null ? 8 : 0);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            textView.setText("");
            textView3.setText("");
            this.e.setText("");
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            textView3.setAlpha(1.0f);
            imageView.setAlpha(1.0f);
            pc0Var.setVisibility(4);
            pc0Var.setImageBitmap(null);
            this.K = null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        setWillNotDraw(!this.x);
        this.h.a(false, 0.0f);
        f(z2);
    }

    public final void d(String str, String str2, String str3, String str4, int i, boolean z) {
        int i2;
        int i3;
        this.c.setText(str);
        this.e.setText(str2);
        TextView textView = this.d;
        if (str3 != null) {
            textView.setVisibility(0);
            textView.setText(str3.toLowerCase());
        } else {
            textView.setVisibility(4);
        }
        this.x = z;
        ImageView imageView = this.a;
        if (i == 0) {
            imageView.setImageResource(ul.n1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        pc0 pc0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    pc0Var.setImageBitmap(null);
                    pc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            uo2 M = svb.M(ul.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = svb.na;
                i3 = svb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = svb.la;
                i3 = svb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = svb.ka;
                i3 = svb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = svb.ja;
                i3 = svb.ia;
            } else {
                i2 = svb.pj;
                i3 = svb.oj;
            }
            nvb nvbVar = this.M;
            svb.B1(M, svb.w0(i2, nvbVar), false);
            svb.B1(M, svb.w0(i3, nvbVar), true);
            pc0Var.setImageDrawable(M);
        } else if (b != 3) {
            pc0Var.p(str4, "42_42", null);
        }
        pc0Var.setVisibility(0);
        setWillNotDraw(!this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.S == 1.0f || this.N == null) {
            super.dispatchDraw(canvas);
            a(canvas);
        } else {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.S) * 255.0f), 31);
            this.N.setViewType(3);
            this.N.updateColors();
            this.N.f();
            this.N.draw(canvas);
            canvas.restore();
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.S * 255.0f), 31);
            super.dispatchDraw(canvas);
            a(canvas);
            canvas.restore();
        }
        boolean z = this.P;
        float f = this.Q;
        if (z) {
            if (f != 1.0f) {
                this.Q = f + 0.10666667f;
                invalidate();
            }
        } else {
            if (f == 0.0f) {
                return;
            }
            if (f != 0.0f) {
                this.Q = f - 0.10666667f;
                invalidate();
            }
        }
        this.Q = Utilities.i(this.Q, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - ul.M(12.0f)) - svb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - svb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (svb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (svb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = svb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, svb.Y0.getIntrinsicHeight() + measuredHeight);
        svb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        k97 k97Var = this.F;
        if (k97Var == null || k97Var.F0() == null) {
            return;
        }
        k97 k97Var2 = this.F;
        long j = k97Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            y = ul.j0(k97Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            y = xg4.y(ul.j0(j2, false, false), " / ", ul.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        tm tmVar = this.e;
        if (b == 2) {
            tmVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(gk4.c(this.F, true, 2, tmVar.getPaint())));
            this.r.setText(fg6.e1(this.F.k.date));
            return;
        }
        tmVar.setText(y + ", " + fg6.a0("formatDateAtTime", null, 2131742283, fg6.D0().B0().format(new Date(j)), fg6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) n63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        k97 k97Var = this.F;
        int i = this.y;
        b96 b96Var = this.h;
        g99 g99Var = this.f;
        tm tmVar = this.e;
        if (k97Var == null || k97Var.k.media == null) {
            this.G = false;
            this.H = true;
            b96Var.setVisibility(4);
            b96Var.a(false, 0.0f);
            g99Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tmVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = ul.M(fg6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = ul.M(fg6.a0 ? 72.0f : 8.0f);
                tmVar.requestLayout();
            }
            ss3.q(i).v(this);
            return;
        }
        this.H = false;
        if (k97Var.y0 || k97Var.z0 || !this.w) {
            g99Var.setVisibility(4);
            b96Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tmVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = ul.M(fg6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = ul.M(fg6.a0 ? 72.0f : 8.0f);
                tmVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            ss3.q(i).v(this);
            return;
        }
        String s = df4.s(null, k97Var.F0());
        ss3.q(i).a(s, this.F, this);
        this.G = df4.H(i).U(s);
        g99Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        d99 d99Var = this.L;
        d99Var.L(i2);
        d99Var.h = true;
        if (z) {
            g99Var.d();
        } else {
            d99Var.I(this.G ? 15 : 0);
            g99Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) tmVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = ul.M(fg6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = ul.M(fg6.a0 ? 86.0f : 8.0f);
            tmVar.requestLayout();
        }
        if (!this.G) {
            b96Var.setVisibility(4);
            return;
        }
        b96Var.setVisibility(0);
        Float s2 = rr5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        b96Var.a(false, s2.floatValue());
    }

    public gf0 getImageView() {
        return this.b;
    }

    public k97 getMessage() {
        return this.F;
    }

    @Override // qs3
    public int getObserverTag() {
        return this.E;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        b96 b96Var = this.h;
        if (b96Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        b96Var.a(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h.getVisibility() == 0) {
            f(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ss3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ii2 ii2Var = this.n;
        if (ii2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ii2Var.a.q);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.I != 1) {
            TextView textView = this.c;
            int lineCount = textView.getLineCount();
            TextView textView2 = this.s;
            if (lineCount > 1 || (textView2 != null && textView2.getVisibility() == 0)) {
                int measuredHeight = textView.getMeasuredHeight() - ul.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = to9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                tm tmVar = this.e;
                tmVar.layout(tmVar.getLeft(), tmVar.getTop() + measuredHeight, tmVar.getRight(), tmVar.getBottom() + measuredHeight);
                g99 g99Var = this.f;
                g99Var.layout(g99Var.getLeft(), g99Var.getTop() + measuredHeight, g99Var.getRight(), g99Var.getBottom() + measuredHeight);
                b96 b96Var = this.h;
                b96Var.layout(b96Var.getLeft(), (getMeasuredHeight() - b96Var.getMeasuredHeight()) - (this.x ? 1 : 0), b96Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + ul.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.s2()) {
            this.R = true;
            textView.setText(ul.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = to9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
        }
        setMeasuredDimension(getMeasuredWidth(), measuredHeight);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.R) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawDownloadIcon(boolean z) {
        this.w = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.S != f) {
            this.S = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(wn4 wn4Var) {
        this.N = wn4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        pc0 pc0Var = this.b;
        if (endsWith) {
            pc0Var.p("vthumb://0:".concat(str), null, null);
            pc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            pc0Var.setVisibility(8);
        } else {
            pc0Var.p("thumb://0:".concat(str), null, null);
            pc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(ct6 ct6Var) {
        String str;
        String str2 = ct6Var.c;
        int i = ct6Var.C;
        pc0 pc0Var = this.b;
        if (str2 != null) {
            pc0Var.p(str2, null, svb.R4);
            str = ct6Var.c;
        } else if (ct6Var.I != null) {
            if (ct6Var.b) {
                pc0Var.r();
                pc0Var.p("vthumb://" + i + ":" + ct6Var.I, null, svb.R4);
            } else {
                pc0Var.s(ct6Var.J, ct6Var.K, true);
                pc0Var.p("thumb://" + i + ":" + ct6Var.I, null, svb.R4);
            }
            str = ct6Var.I;
        } else {
            pc0Var.setImageDrawable(svb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        df4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (ct6Var.F != 0 && ct6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(ct6Var.F + "x" + ct6Var.G);
        }
        if (ct6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ul.h0(ct6Var.E, false, false));
        }
        if (ct6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ul.j0(ct6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(fg6.D0().y0().format(ct6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.h.setProgressColor(svb.w0(svb.xi, this.M));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
