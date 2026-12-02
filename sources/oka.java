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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oka extends FrameLayout implements ptb, ks3 {
    public final int E;
    public t87 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final l79 L;
    public final stb M;
    public ln4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final jc0 b;
    public final TextView c;
    public final TextView d;
    public final nm e;
    public final o79 f;
    public final l86 h;
    public final di2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public oka(int i, stb stbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = ygc.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = stbVar;
        this.I = i;
        this.E = ms3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = pf6.a0;
        if (i == 1) {
            addView(imageView, tye.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, tye.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        jg4.w(textView, xtb.sj, stbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = pf6.a0;
        if (i == 1) {
            addView(textView, tye.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, tye.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        jc0 jc0Var = new jc0((byte) 9, context, this);
        this.b = jc0Var;
        jc0Var.setRoundRadius(ol.M(4.0f));
        boolean z3 = pf6.a0;
        if (i == 1) {
            addView(jc0Var, tye.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(jc0Var, tye.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = xtb.G6;
        jg4.w(textView2, i3, stbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((pf6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = pf6.a0;
            addView(textView2, tye.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = dn9.j(context, 0);
            boolean z5 = pf6.a0;
            addView(j, tye.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            vub.X(textView3, xtb.A6, stbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (pf6.a0) {
                j.addView(textView3, tye.l(0.0f, -2, -2));
                j.addView(textView2, tye.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, tye.l(1.0f, -2, -2));
                j.addView(textView3, tye.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            vub.X(textView4, i3, stbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((pf6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = pf6.a0;
            addView(textView4, tye.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = pf6.a0;
            addView(textView2, tye.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        l79 l79Var = new l79(R.raw.download_arrow, ol.M(f), ol.M(f), true, null);
        this.L = l79Var;
        o79 o79Var = new o79(context);
        this.f = o79Var;
        o79Var.setAnimation(l79Var);
        o79Var.setVisibility(4);
        int i4 = xtb.zi;
        vub.s(o79Var, i4, stbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = pf6.a0;
        if (i == 1) {
            addView(o79Var, tye.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(o79Var, tye.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        nm nmVar = new nm(context);
        this.e = nmVar;
        vub.X(nmVar, xtb.A6, stbVar);
        nmVar.setLines(1);
        nmVar.setMaxLines(1);
        nmVar.setSingleLine(true);
        nmVar.setEllipsize(truncateAt);
        nmVar.setGravity((pf6.a0 ? 5 : 3) | 16);
        es7.i(nmVar);
        if (i == 1) {
            nmVar.setTextSize(1, 13.0f);
            boolean z9 = pf6.a0;
            addView(nmVar, tye.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            nmVar.setTextSize(1, 13.0f);
            boolean z10 = pf6.a0;
            addView(nmVar, tye.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        l86 l86Var = new l86(context);
        this.h = l86Var;
        l86Var.setProgressColor(xtb.v0(i4, stbVar));
        boolean z11 = pf6.a0;
        addView(l86Var, tye.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        di2 di2Var = new di2(21, stbVar, context);
        this.n = di2Var;
        di2Var.setVisibility(4);
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(2);
        boolean z12 = pf6.a0;
        if (i == 1) {
            addView(di2Var, tye.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(di2Var, tye.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new or3(), 0, 1, 0);
        }
    }

    @Override // ks3
    public final void B(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // ks3
    public final void O(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(ol.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, xtb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        di2 di2Var = this.n;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, z2);
    }

    public final void c(t87 t87Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        t87 t87Var2 = this.F;
        boolean z2 = (t87Var2 == null || t87Var == null || t87Var2.e1() == t87Var.e1()) ? false : true;
        this.x = z;
        this.F = t87Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = t87Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        jc0 jc0Var = this.b;
        if (F0 != null) {
            if (t87Var.I3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = t87Var.w1(true) + " - " + t87Var.y1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (t87.K4(t87Var.k) || (t87Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || t87.s3(F0, false)) ? null : qe4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? t87.s3(F0, false) ? pf6.M0(2131753956, null) : pf6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? t87.s3(F0, false) ? pf6.M0(2131753956, null) : pf6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? pf6.M0(2131753967, null) : pf6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = t87Var.a2;
            stb stbVar = this.M;
            CharSequence w1 = ol.w1(str5, arrayList, stbVar);
            if (w1 != null) {
                textView.setText(w1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(ol.m1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = qe4.x(F0.thumbs, es7.q5, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                jc0Var.setVisibility(4);
                jc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                jc0Var.getImageReceiver().G0 = x == null;
                jc0Var.getImageReceiver().H0 = x == null;
                jc0Var.setVisibility(0);
                if (t87Var.I1 != null) {
                    jc0Var.l(dr5.c(x, F0), "40_40", null, null, t87Var.I1, null, 1, t87Var);
                } else {
                    jc0Var.i(1, 0L, dr5.c(x, F0), dr5.c(x2, F0), t87Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (t87Var.r2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence w12 = ol.w1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, stbVar);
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
            jc0Var.setVisibility(4);
            jc0Var.setImageBitmap(null);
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
            imageView.setImageResource(ol.m1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        jc0 jc0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    jc0Var.setImageBitmap(null);
                    jc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            po2 M = xtb.M(ol.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = xtb.na;
                i3 = xtb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = xtb.la;
                i3 = xtb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = xtb.ka;
                i3 = xtb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = xtb.ja;
                i3 = xtb.ia;
            } else {
                i2 = xtb.rj;
                i3 = xtb.qj;
            }
            stb stbVar = this.M;
            xtb.z1(M, xtb.v0(i2, stbVar), false);
            xtb.z1(M, xtb.v0(i3, stbVar), true);
            jc0Var.setImageDrawable(M);
        } else if (b != 3) {
            jc0Var.p(str4, "42_42", null);
        }
        jc0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - ol.M(12.0f)) - xtb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - xtb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (xtb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (xtb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = xtb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, xtb.Y0.getIntrinsicHeight() + measuredHeight);
        xtb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        t87 t87Var = this.F;
        if (t87Var == null || t87Var.F0() == null) {
            return;
        }
        t87 t87Var2 = this.F;
        long j = t87Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            y = ol.j0(t87Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            y = jg4.y(ol.j0(j2, false, false), " / ", ol.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        nm nmVar = this.e;
        if (b == 2) {
            nmVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(uj4.c(this.F, true, 2, nmVar.getPaint())));
            this.r.setText(pf6.e1(this.F.k.date));
            return;
        }
        nmVar.setText(y + ", " + pf6.a0("formatDateAtTime", null, 2131742327, pf6.D0().B0().format(new Date(j)), pf6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) j63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        t87 t87Var = this.F;
        int i = this.y;
        l86 l86Var = this.h;
        o79 o79Var = this.f;
        nm nmVar = this.e;
        if (t87Var == null || t87Var.k.media == null) {
            this.G = false;
            this.H = true;
            l86Var.setVisibility(4);
            l86Var.a(false, 0.0f);
            o79Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = ol.M(pf6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = ol.M(pf6.a0 ? 72.0f : 8.0f);
                nmVar.requestLayout();
            }
            ms3.q(i).v(this);
            return;
        }
        this.H = false;
        if (t87Var.y0 || t87Var.z0 || !this.w) {
            o79Var.setVisibility(4);
            l86Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = ol.M(pf6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = ol.M(pf6.a0 ? 72.0f : 8.0f);
                nmVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            ms3.q(i).v(this);
            return;
        }
        String s = qe4.s(null, t87Var.F0());
        ms3.q(i).a(s, this.F, this);
        this.G = qe4.H(i).U(s);
        o79Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        l79 l79Var = this.L;
        l79Var.K(i2);
        l79Var.h = true;
        if (z) {
            o79Var.d();
        } else {
            l79Var.H(this.G ? 15 : 0);
            o79Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = ol.M(pf6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = ol.M(pf6.a0 ? 86.0f : 8.0f);
            nmVar.requestLayout();
        }
        if (!this.G) {
            l86Var.setVisibility(4);
            return;
        }
        l86Var.setVisibility(0);
        Float s2 = cr5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        l86Var.a(false, s2.floatValue());
    }

    public af0 getImageView() {
        return this.b;
    }

    public t87 getMessage() {
        return this.F;
    }

    @Override // ks3
    public int getObserverTag() {
        return this.E;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        l86 l86Var = this.h;
        if (l86Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        l86Var.a(true, Math.min(1.0f, j / j2));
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
        ms3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        di2 di2Var = this.n;
        if (di2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(di2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - ol.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = dn9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                nm nmVar = this.e;
                nmVar.layout(nmVar.getLeft(), nmVar.getTop() + measuredHeight, nmVar.getRight(), nmVar.getBottom() + measuredHeight);
                o79 o79Var = this.f;
                o79Var.layout(o79Var.getLeft(), o79Var.getTop() + measuredHeight, o79Var.getRight(), o79Var.getBottom() + measuredHeight);
                l86 l86Var = this.h;
                l86Var.layout(l86Var.getLeft(), (getMeasuredHeight() - l86Var.getMeasuredHeight()) - (this.x ? 1 : 0), l86Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + ol.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.r2()) {
            this.R = true;
            textView.setText(ol.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = dn9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(ln4 ln4Var) {
        this.N = ln4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        jc0 jc0Var = this.b;
        if (endsWith) {
            jc0Var.p("vthumb://0:".concat(str), null, null);
            jc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            jc0Var.setVisibility(8);
        } else {
            jc0Var.p("thumb://0:".concat(str), null, null);
            jc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(ls6 ls6Var) {
        String str;
        String str2 = ls6Var.c;
        int i = ls6Var.C;
        jc0 jc0Var = this.b;
        if (str2 != null) {
            jc0Var.p(str2, null, xtb.R4);
            str = ls6Var.c;
        } else if (ls6Var.I != null) {
            if (ls6Var.b) {
                jc0Var.r();
                jc0Var.p("vthumb://" + i + ":" + ls6Var.I, null, xtb.R4);
            } else {
                jc0Var.s(ls6Var.J, ls6Var.K, true);
                jc0Var.p("thumb://" + i + ":" + ls6Var.I, null, xtb.R4);
            }
            str = ls6Var.I;
        } else {
            jc0Var.setImageDrawable(xtb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        qe4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (ls6Var.F != 0 && ls6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(ls6Var.F + "x" + ls6Var.G);
        }
        if (ls6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ol.h0(ls6Var.E, false, false));
        }
        if (ls6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ol.j0(ls6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(pf6.D0().y0().format(ls6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.h.setProgressColor(xtb.v0(xtb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
