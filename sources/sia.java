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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sia extends FrameLayout implements qrb, wq3 {
    public final int E;
    public a77 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final p59 L;
    public final trb M;
    public ul4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final mb0 b;
    public final TextView c;
    public final TextView d;
    public final gm e;
    public final s59 f;
    public final u66 h;
    public final yg2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public sia(int i, trb trbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = wec.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = trbVar;
        this.I = i;
        this.E = yq3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = xd6.a0;
        if (i == 1) {
            addView(imageView, rwe.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, rwe.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        se4.x(textView, xrb.sj, trbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = xd6.a0;
        if (i == 1) {
            addView(textView, rwe.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, rwe.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        mb0 mb0Var = new mb0((byte) 9, context, this);
        this.b = mb0Var;
        mb0Var.setRoundRadius(hl.M(4.0f));
        boolean z3 = xd6.a0;
        if (i == 1) {
            addView(mb0Var, rwe.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(mb0Var, rwe.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = xrb.G6;
        se4.x(textView2, i3, trbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((xd6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = xd6.a0;
            addView(textView2, rwe.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout i4 = jl9.i(context, 0);
            boolean z5 = xd6.a0;
            addView(i4, rwe.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            vsb.X(textView3, xrb.A6, trbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (xd6.a0) {
                i4.addView(textView3, rwe.l(0.0f, -2, -2));
                i4.addView(textView2, rwe.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                i4.addView(textView2, rwe.l(1.0f, -2, -2));
                i4.addView(textView3, rwe.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            vsb.X(textView4, i3, trbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((xd6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = xd6.a0;
            addView(textView4, rwe.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = xd6.a0;
            addView(textView2, rwe.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        p59 p59Var = new p59(R.raw.download_arrow, hl.M(f), hl.M(f), true, null);
        this.L = p59Var;
        s59 s59Var = new s59(context);
        this.f = s59Var;
        s59Var.setAnimation(p59Var);
        s59Var.setVisibility(4);
        int i5 = xrb.zi;
        vsb.s(s59Var, i5, trbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = xd6.a0;
        if (i == 1) {
            addView(s59Var, rwe.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(s59Var, rwe.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        gm gmVar = new gm(context);
        this.e = gmVar;
        vsb.X(gmVar, xrb.A6, trbVar);
        gmVar.setLines(1);
        gmVar.setMaxLines(1);
        gmVar.setSingleLine(true);
        gmVar.setEllipsize(truncateAt);
        gmVar.setGravity((xd6.a0 ? 5 : 3) | 16);
        lq7.i(gmVar);
        if (i == 1) {
            gmVar.setTextSize(1, 13.0f);
            boolean z9 = xd6.a0;
            addView(gmVar, rwe.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            gmVar.setTextSize(1, 13.0f);
            boolean z10 = xd6.a0;
            addView(gmVar, rwe.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        u66 u66Var = new u66(context);
        this.h = u66Var;
        u66Var.setProgressColor(xrb.v0(i5, trbVar));
        boolean z11 = xd6.a0;
        addView(u66Var, rwe.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        yg2 yg2Var = new yg2(21, trbVar, context);
        this.n = yg2Var;
        yg2Var.setVisibility(4);
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(2);
        boolean z12 = xd6.a0;
        if (i == 1) {
            addView(yg2Var, rwe.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(yg2Var, rwe.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new aq3(), 0, 1, 0);
        }
    }

    @Override // wq3
    public final void A(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // wq3
    public final void M(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(hl.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, xrb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        yg2 yg2Var = this.n;
        if (yg2Var.getVisibility() != 0) {
            yg2Var.setVisibility(0);
        }
        yg2Var.a(z, z2);
    }

    public final void c(a77 a77Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        a77 a77Var2 = this.F;
        boolean z2 = (a77Var2 == null || a77Var == null || a77Var2.e1() == a77Var.e1()) ? false : true;
        this.x = z;
        this.F = a77Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = a77Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        mb0 mb0Var = this.b;
        if (F0 != null) {
            if (a77Var.I3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = a77Var.w1(true) + " - " + a77Var.y1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (a77.K4(a77Var.k) || (a77Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || a77.s3(F0, false)) ? null : zc4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? a77.s3(F0, false) ? xd6.M0(2131753956, null) : xd6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? a77.s3(F0, false) ? xd6.M0(2131753956, null) : xd6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? xd6.M0(2131753967, null) : xd6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = a77Var.a2;
            trb trbVar = this.M;
            CharSequence w1 = hl.w1(str5, arrayList, trbVar);
            if (w1 != null) {
                textView.setText(w1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(hl.m1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = zc4.x(F0.thumbs, lq7.q5, false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                mb0Var.setVisibility(4);
                mb0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                mb0Var.getImageReceiver().G0 = x == null;
                mb0Var.getImageReceiver().H0 = x == null;
                mb0Var.setVisibility(0);
                if (a77Var.I1 != null) {
                    mb0Var.m(mp5.c(x, F0), "40_40", null, null, a77Var.I1, null, 1, a77Var);
                } else {
                    mb0Var.i(1, 0L, mp5.c(x, F0), mp5.c(x2, F0), a77Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (a77Var.r2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence w12 = hl.w1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, trbVar);
                this.K = w12;
                if (textView2 != null) {
                    textView2.setVisibility(w12 == null ? 8 : 0);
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
            mb0Var.setVisibility(4);
            mb0Var.setImageBitmap(null);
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
            imageView.setImageResource(hl.m1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        mb0 mb0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    mb0Var.setImageBitmap(null);
                    mb0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            jn2 M = xrb.M(hl.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = xrb.na;
                i3 = xrb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = xrb.la;
                i3 = xrb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = xrb.ka;
                i3 = xrb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = xrb.ja;
                i3 = xrb.ia;
            } else {
                i2 = xrb.rj;
                i3 = xrb.qj;
            }
            trb trbVar = this.M;
            xrb.z1(M, xrb.v0(i2, trbVar), false);
            xrb.z1(M, xrb.v0(i3, trbVar), true);
            mb0Var.setImageDrawable(M);
        } else if (b != 3) {
            mb0Var.p(str4, "42_42", null);
        }
        mb0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - hl.M(12.0f)) - xrb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - xrb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (xrb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (xrb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = xrb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, xrb.Y0.getIntrinsicHeight() + measuredHeight);
        xrb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String o;
        a77 a77Var = this.F;
        if (a77Var == null || a77Var.F0() == null) {
            return;
        }
        a77 a77Var2 = this.F;
        long j = a77Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            o = hl.j0(a77Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            o = uv6.o(hl.j0(j2, false, false), " / ", hl.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        gm gmVar = this.e;
        if (b == 2) {
            gmVar.setText(new SpannableStringBuilder().append((CharSequence) o).append(' ').append((CharSequence) this.J).append(' ').append(ci4.c(this.F, true, 2, gmVar.getPaint())));
            this.r.setText(xd6.e1(this.F.k.date));
            return;
        }
        gmVar.setText(o + ", " + xd6.a0("formatDateAtTime", null, 2131742333, xd6.D0().B0().format(new Date(j)), xd6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) v43.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        a77 a77Var = this.F;
        int i = this.y;
        u66 u66Var = this.h;
        s59 s59Var = this.f;
        gm gmVar = this.e;
        if (a77Var == null || a77Var.k.media == null) {
            this.G = false;
            this.H = true;
            u66Var.setVisibility(4);
            u66Var.a(false, 0.0f);
            s59Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gmVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = hl.M(xd6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = hl.M(xd6.a0 ? 72.0f : 8.0f);
                gmVar.requestLayout();
            }
            yq3.q(i).v(this);
            return;
        }
        this.H = false;
        if (a77Var.y0 || a77Var.z0 || !this.w) {
            s59Var.setVisibility(4);
            u66Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gmVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = hl.M(xd6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = hl.M(xd6.a0 ? 72.0f : 8.0f);
                gmVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            yq3.q(i).v(this);
            return;
        }
        String s = zc4.s(null, a77Var.F0());
        yq3.q(i).a(s, this.F, this);
        this.G = zc4.H(i).T(s);
        s59Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        p59 p59Var = this.L;
        p59Var.K(i2);
        p59Var.h = true;
        if (z) {
            s59Var.d();
        } else {
            p59Var.H(this.G ? 15 : 0);
            s59Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) gmVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = hl.M(xd6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = hl.M(xd6.a0 ? 86.0f : 8.0f);
            gmVar.requestLayout();
        }
        if (!this.G) {
            u66Var.setVisibility(4);
            return;
        }
        u66Var.setVisibility(0);
        Float s2 = lp5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        u66Var.a(false, s2.floatValue());
    }

    public de0 getImageView() {
        return this.b;
    }

    public a77 getMessage() {
        return this.F;
    }

    @Override // wq3
    public int getObserverTag() {
        return this.E;
    }

    @Override // wq3
    public final void h(long j, long j2) {
        u66 u66Var = this.h;
        if (u66Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        u66Var.a(true, Math.min(1.0f, j / j2));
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
        yq3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yg2 yg2Var = this.n;
        if (yg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(yg2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - hl.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = jl9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                gm gmVar = this.e;
                gmVar.layout(gmVar.getLeft(), gmVar.getTop() + measuredHeight, gmVar.getRight(), gmVar.getBottom() + measuredHeight);
                s59 s59Var = this.f;
                s59Var.layout(s59Var.getLeft(), s59Var.getTop() + measuredHeight, s59Var.getRight(), s59Var.getBottom() + measuredHeight);
                u66 u66Var = this.h;
                u66Var.layout(u66Var.getLeft(), (getMeasuredHeight() - u66Var.getMeasuredHeight()) - (this.x ? 1 : 0), u66Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + hl.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.r2()) {
            this.R = true;
            textView.setText(hl.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = jl9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(ul4 ul4Var) {
        this.N = ul4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        mb0 mb0Var = this.b;
        if (endsWith) {
            mb0Var.p("vthumb://0:".concat(str), null, null);
            mb0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            mb0Var.setVisibility(8);
        } else {
            mb0Var.p("thumb://0:".concat(str), null, null);
            mb0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(uq6 uq6Var) {
        String str;
        String str2 = uq6Var.c;
        int i = uq6Var.C;
        mb0 mb0Var = this.b;
        if (str2 != null) {
            mb0Var.p(str2, null, xrb.R4);
            str = uq6Var.c;
        } else if (uq6Var.I != null) {
            if (uq6Var.b) {
                mb0Var.r();
                mb0Var.p("vthumb://" + i + ":" + uq6Var.I, null, xrb.R4);
            } else {
                mb0Var.s(uq6Var.J, uq6Var.K, true);
                mb0Var.p("thumb://" + i + ":" + uq6Var.I, null, xrb.R4);
            }
            str = uq6Var.I;
        } else {
            mb0Var.setImageDrawable(xrb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        zc4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (uq6Var.F != 0 && uq6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(uq6Var.F + "x" + uq6Var.G);
        }
        if (uq6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hl.h0(uq6Var.E, false, false));
        }
        if (uq6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hl.j0(uq6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(xd6.D0().y0().format(uq6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.h.setProgressColor(xrb.v0(xrb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // wq3
    public final void l(long j, long j2) {
    }
}
