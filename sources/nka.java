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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nka extends FrameLayout implements otb, ks3 {
    public final int E;
    public s87 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final k79 L;
    public final rtb M;
    public kn4 N;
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
    public final n79 f;
    public final k86 h;
    public final di2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public nka(int i, rtb rtbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = xgc.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = rtbVar;
        this.I = i;
        this.E = ms3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = of6.a0;
        if (i == 1) {
            addView(imageView, sye.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, sye.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        ig4.w(textView, wtb.sj, rtbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = of6.a0;
        if (i == 1) {
            addView(textView, sye.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, sye.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        jc0 jc0Var = new jc0((byte) 9, context, this);
        this.b = jc0Var;
        jc0Var.setRoundRadius(ol.M(4.0f));
        boolean z3 = of6.a0;
        if (i == 1) {
            addView(jc0Var, sye.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(jc0Var, sye.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = wtb.G6;
        ig4.w(textView2, i3, rtbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((of6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = of6.a0;
            addView(textView2, sye.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = cn9.j(context, 0);
            boolean z5 = of6.a0;
            addView(j, sye.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            uub.X(textView3, wtb.A6, rtbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (of6.a0) {
                j.addView(textView3, sye.l(0.0f, -2, -2));
                j.addView(textView2, sye.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, sye.l(1.0f, -2, -2));
                j.addView(textView3, sye.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            uub.X(textView4, i3, rtbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((of6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = of6.a0;
            addView(textView4, sye.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = of6.a0;
            addView(textView2, sye.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        k79 k79Var = new k79(R.raw.download_arrow, ol.M(f), ol.M(f), true, null);
        this.L = k79Var;
        n79 n79Var = new n79(context);
        this.f = n79Var;
        n79Var.setAnimation(k79Var);
        n79Var.setVisibility(4);
        int i4 = wtb.zi;
        uub.s(n79Var, i4, rtbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = of6.a0;
        if (i == 1) {
            addView(n79Var, sye.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(n79Var, sye.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        nm nmVar = new nm(context);
        this.e = nmVar;
        uub.X(nmVar, wtb.A6, rtbVar);
        nmVar.setLines(1);
        nmVar.setMaxLines(1);
        nmVar.setSingleLine(true);
        nmVar.setEllipsize(truncateAt);
        nmVar.setGravity((of6.a0 ? 5 : 3) | 16);
        ds7.i(nmVar);
        if (i == 1) {
            nmVar.setTextSize(1, 13.0f);
            boolean z9 = of6.a0;
            addView(nmVar, sye.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            nmVar.setTextSize(1, 13.0f);
            boolean z10 = of6.a0;
            addView(nmVar, sye.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        k86 k86Var = new k86(context);
        this.h = k86Var;
        k86Var.setProgressColor(wtb.v0(i4, rtbVar));
        boolean z11 = of6.a0;
        addView(k86Var, sye.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        di2 di2Var = new di2(21, rtbVar, context);
        this.n = di2Var;
        di2Var.setVisibility(4);
        di2Var.b(-1, wtb.d6, wtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(2);
        boolean z12 = of6.a0;
        if (i == 1) {
            addView(di2Var, sye.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(di2Var, sye.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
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
            canvas.drawLine(ol.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, wtb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        di2 di2Var = this.n;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, z2);
    }

    public final void c(s87 s87Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        s87 s87Var2 = this.F;
        boolean z2 = (s87Var2 == null || s87Var == null || s87Var2.e1() == s87Var.e1()) ? false : true;
        this.x = z;
        this.F = s87Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = s87Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        jc0 jc0Var = this.b;
        if (F0 != null) {
            if (s87Var.I3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = s87Var.w1(true) + " - " + s87Var.y1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (s87.K4(s87Var.k) || (s87Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || s87.s3(F0, false)) ? null : pe4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? s87.s3(F0, false) ? of6.M0(2131753956, null) : of6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? s87.s3(F0, false) ? of6.M0(2131753956, null) : of6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? of6.M0(2131753967, null) : of6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = s87Var.a2;
            rtb rtbVar = this.M;
            CharSequence w1 = ol.w1(str5, arrayList, rtbVar);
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
            TLRPC.PhotoSize x = pe4.x(F0.thumbs, ds7.q5, false, null, false);
            TLRPC.PhotoSize x2 = pe4.x(F0.thumbs, 40, false, null, false);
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
                if (s87Var.I1 != null) {
                    jc0Var.l(cr5.c(x, F0), "40_40", null, null, s87Var.I1, null, 1, s87Var);
                } else {
                    jc0Var.i(1, 0L, cr5.c(x, F0), cr5.c(x2, F0), s87Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (s87Var.r2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence w12 = ol.w1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, rtbVar);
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
            po2 M = wtb.M(ol.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = wtb.na;
                i3 = wtb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = wtb.la;
                i3 = wtb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = wtb.ka;
                i3 = wtb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = wtb.ja;
                i3 = wtb.ia;
            } else {
                i2 = wtb.rj;
                i3 = wtb.qj;
            }
            rtb rtbVar = this.M;
            wtb.z1(M, wtb.v0(i2, rtbVar), false);
            wtb.z1(M, wtb.v0(i3, rtbVar), true);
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
        int measuredWidth = (getMeasuredWidth() - ol.M(12.0f)) - wtb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - wtb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (wtb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (wtb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = wtb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, wtb.Y0.getIntrinsicHeight() + measuredHeight);
        wtb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        s87 s87Var = this.F;
        if (s87Var == null || s87Var.F0() == null) {
            return;
        }
        s87 s87Var2 = this.F;
        long j = s87Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            y = ol.j0(s87Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            y = ig4.y(ol.j0(j2, false, false), " / ", ol.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        nm nmVar = this.e;
        if (b == 2) {
            nmVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(tj4.c(this.F, true, 2, nmVar.getPaint())));
            this.r.setText(of6.e1(this.F.k.date));
            return;
        }
        nmVar.setText(y + ", " + of6.a0("formatDateAtTime", null, 2131742327, of6.D0().B0().format(new Date(j)), of6.D0().o0().format(new Date(j))));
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
        s87 s87Var = this.F;
        int i = this.y;
        k86 k86Var = this.h;
        n79 n79Var = this.f;
        nm nmVar = this.e;
        if (s87Var == null || s87Var.k.media == null) {
            this.G = false;
            this.H = true;
            k86Var.setVisibility(4);
            k86Var.a(false, 0.0f);
            n79Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = ol.M(of6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = ol.M(of6.a0 ? 72.0f : 8.0f);
                nmVar.requestLayout();
            }
            ms3.q(i).v(this);
            return;
        }
        this.H = false;
        if (s87Var.y0 || s87Var.z0 || !this.w) {
            n79Var.setVisibility(4);
            k86Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = ol.M(of6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = ol.M(of6.a0 ? 72.0f : 8.0f);
                nmVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            ms3.q(i).v(this);
            return;
        }
        String s = pe4.s(null, s87Var.F0());
        ms3.q(i).a(s, this.F, this);
        this.G = pe4.H(i).U(s);
        n79Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        k79 k79Var = this.L;
        k79Var.L(i2);
        k79Var.h = true;
        if (z) {
            n79Var.d();
        } else {
            k79Var.I(this.G ? 15 : 0);
            n79Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = ol.M(of6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = ol.M(of6.a0 ? 86.0f : 8.0f);
            nmVar.requestLayout();
        }
        if (!this.G) {
            k86Var.setVisibility(4);
            return;
        }
        k86Var.setVisibility(0);
        Float s2 = br5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        k86Var.a(false, s2.floatValue());
    }

    public af0 getImageView() {
        return this.b;
    }

    public s87 getMessage() {
        return this.F;
    }

    @Override // ks3
    public int getObserverTag() {
        return this.E;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        k86 k86Var = this.h;
        if (k86Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        k86Var.a(true, Math.min(1.0f, j / j2));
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
                    measuredHeight = cn9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                nm nmVar = this.e;
                nmVar.layout(nmVar.getLeft(), nmVar.getTop() + measuredHeight, nmVar.getRight(), nmVar.getBottom() + measuredHeight);
                n79 n79Var = this.f;
                n79Var.layout(n79Var.getLeft(), n79Var.getTop() + measuredHeight, n79Var.getRight(), n79Var.getBottom() + measuredHeight);
                k86 k86Var = this.h;
                k86Var.layout(k86Var.getLeft(), (getMeasuredHeight() - k86Var.getMeasuredHeight()) - (this.x ? 1 : 0), k86Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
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
            measuredHeight = cn9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(kn4 kn4Var) {
        this.N = kn4Var;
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

    public void setPhotoEntry(ks6 ks6Var) {
        String str;
        String str2 = ks6Var.c;
        int i = ks6Var.C;
        jc0 jc0Var = this.b;
        if (str2 != null) {
            jc0Var.p(str2, null, wtb.R4);
            str = ks6Var.c;
        } else if (ks6Var.I != null) {
            if (ks6Var.b) {
                jc0Var.r();
                jc0Var.p("vthumb://" + i + ":" + ks6Var.I, null, wtb.R4);
            } else {
                jc0Var.s(ks6Var.J, ks6Var.K, true);
                jc0Var.p("thumb://" + i + ":" + ks6Var.I, null, wtb.R4);
            }
            str = ks6Var.I;
        } else {
            jc0Var.setImageDrawable(wtb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        pe4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (ks6Var.F != 0 && ks6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(ks6Var.F + "x" + ks6Var.G);
        }
        if (ks6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ol.h0(ks6Var.E, false, false));
        }
        if (ks6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ol.j0(ks6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(of6.D0().y0().format(ks6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.h.setProgressColor(wtb.v0(wtb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
