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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tha extends FrameLayout implements tqb, qr3 {
    public final int E;
    public s67 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final q49 L;
    public final wqb M;
    public xl4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final mc0 b;
    public final TextView c;
    public final TextView d;
    public final gn e;
    public final t49 f;
    public final l66 h;
    public final vh2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public tha(int i, wqb wqbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = aec.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = wqbVar;
        this.I = i;
        this.E = sr3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = nd6.a0;
        if (i == 1) {
            addView(imageView, dve.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, dve.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        te4.w(textView, brb.sj, wqbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = nd6.a0;
        if (i == 1) {
            addView(textView, dve.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, dve.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        mc0 mc0Var = new mc0((byte) 9, context, this);
        this.b = mc0Var;
        mc0Var.setRoundRadius(hm.L(4.0f));
        boolean z3 = nd6.a0;
        if (i == 1) {
            addView(mc0Var, dve.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(mc0Var, dve.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = brb.G6;
        te4.w(textView2, i3, wqbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((nd6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = nd6.a0;
            addView(textView2, dve.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = mk9.j(context, 0);
            boolean z5 = nd6.a0;
            addView(j, dve.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            asb.X(textView3, brb.A6, wqbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (nd6.a0) {
                j.addView(textView3, dve.l(0.0f, -2, -2));
                j.addView(textView2, dve.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, dve.l(1.0f, -2, -2));
                j.addView(textView3, dve.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            asb.X(textView4, i3, wqbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((nd6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = nd6.a0;
            addView(textView4, dve.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = nd6.a0;
            addView(textView2, dve.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        q49 q49Var = new q49(R.raw.download_arrow, hm.L(f), hm.L(f), true, null);
        this.L = q49Var;
        t49 t49Var = new t49(context);
        this.f = t49Var;
        t49Var.setAnimation(q49Var);
        t49Var.setVisibility(4);
        int i4 = brb.zi;
        asb.s(t49Var, i4, wqbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = nd6.a0;
        if (i == 1) {
            addView(t49Var, dve.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(t49Var, dve.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        gn gnVar = new gn(context);
        this.e = gnVar;
        asb.X(gnVar, brb.A6, wqbVar);
        gnVar.setLines(1);
        gnVar.setMaxLines(1);
        gnVar.setSingleLine(true);
        gnVar.setEllipsize(truncateAt);
        gnVar.setGravity((nd6.a0 ? 5 : 3) | 16);
        op7.i(gnVar);
        if (i == 1) {
            gnVar.setTextSize(1, 13.0f);
            boolean z9 = nd6.a0;
            addView(gnVar, dve.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            gnVar.setTextSize(1, 13.0f);
            boolean z10 = nd6.a0;
            addView(gnVar, dve.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        l66 l66Var = new l66(context);
        this.h = l66Var;
        l66Var.setProgressColor(brb.v0(i4, wqbVar));
        boolean z11 = nd6.a0;
        addView(l66Var, dve.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.n = vh2Var;
        vh2Var.setVisibility(4);
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(2);
        boolean z12 = nd6.a0;
        if (i == 1) {
            addView(vh2Var, dve.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(vh2Var, dve.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new uq3(), 0, 1, 0);
        }
    }

    @Override // qr3
    public final void A(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // qr3
    public final void N(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(hm.L(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, brb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        vh2 vh2Var = this.n;
        if (vh2Var.getVisibility() != 0) {
            vh2Var.setVisibility(0);
        }
        vh2Var.a(z, z2);
    }

    public final void c(s67 s67Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        s67 s67Var2 = this.F;
        boolean z2 = (s67Var2 == null || s67Var == null || s67Var2.e1() == s67Var.e1()) ? false : true;
        this.x = z;
        this.F = s67Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = s67Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        mc0 mc0Var = this.b;
        if (F0 != null) {
            if (s67Var.I3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = s67Var.w1(true) + " - " + s67Var.y1(true);
                    }
                }
            } else {
                str = null;
            }
            String B = (s67.K4(s67Var.k) || (s67Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || s67.s3(F0, false)) ? null : ad4.B(F0);
            if (TextUtils.isEmpty(B) && (str2 = F0.mime_type) != null) {
                B = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? s67.s3(F0, false) ? nd6.M0(2131753932, null) : nd6.M0(2131753894, null) : F0.mime_type.startsWith("image") ? s67.s3(F0, false) ? nd6.M0(2131753932, null) : nd6.M0(2131753909, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? nd6.M0(2131753943, null) : nd6.M0(2131753936, null);
            }
            String str5 = str == null ? B : str;
            ArrayList arrayList = s67Var.a2;
            wqb wqbVar = this.M;
            CharSequence v1 = hm.v1(str5, arrayList, wqbVar);
            if (v1 != null) {
                textView.setText(v1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(hm.l1(B, false));
            int lastIndexOf = B.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? B.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize w = ad4.w(F0.thumbs, op7.q5, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(F0.thumbs, 40, false, null, false);
            if (w2 == w) {
                w = null;
            }
            if ((w2 instanceof TLRPC.TL_photoSizeEmpty) || w2 == null) {
                mc0Var.setVisibility(4);
                mc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                mc0Var.getImageReceiver().G0 = w == null;
                mc0Var.getImageReceiver().H0 = w == null;
                mc0Var.setVisibility(0);
                if (s67Var.I1 != null) {
                    mc0Var.m(ep5.c(w, F0), "40_40", null, null, s67Var.I1, null, 1, s67Var);
                } else {
                    mc0Var.i(1, 0L, ep5.c(w, F0), ep5.c(w2, F0), s67Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (s67Var.r2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence v12 = hm.v1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, wqbVar);
                this.K = v12;
                if (textView2 != null) {
                    textView2.setVisibility(v12 == null ? 8 : 0);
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
            mc0Var.setVisibility(4);
            mc0Var.setImageBitmap(null);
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
            imageView.setImageResource(hm.l1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        mc0 mc0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    mc0Var.setImageBitmap(null);
                    mc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            go2 M = brb.M(hm.L(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = brb.na;
                i3 = brb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = brb.la;
                i3 = brb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = brb.ka;
                i3 = brb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = brb.ja;
                i3 = brb.ia;
            } else {
                i2 = brb.rj;
                i3 = brb.qj;
            }
            wqb wqbVar = this.M;
            brb.z1(M, brb.v0(i2, wqbVar), false);
            brb.z1(M, brb.v0(i3, wqbVar), true);
            mc0Var.setImageDrawable(M);
        } else if (b != 3) {
            mc0Var.p(str4, "42_42", null);
        }
        mc0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - hm.L(12.0f)) - brb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - brb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (brb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (brb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = brb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, brb.Y0.getIntrinsicHeight() + measuredHeight);
        brb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        s67 s67Var = this.F;
        if (s67Var == null || s67Var.F0() == null) {
            return;
        }
        s67 s67Var2 = this.F;
        long j = s67Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            y = hm.i0(s67Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            y = te4.y(hm.i0(j2, false, false), " / ", hm.i0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        gn gnVar = this.e;
        if (b == 2) {
            gnVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(fi4.c(this.F, true, 2, gnVar.getPaint())));
            this.r.setText(nd6.e1(this.F.k.date));
            return;
        }
        gnVar.setText(y + ", " + nd6.a0("formatDateAtTime", null, 2131742382, nd6.D0().B0().format(new Date(j)), nd6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) r53.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        s67 s67Var = this.F;
        int i = this.y;
        l66 l66Var = this.h;
        t49 t49Var = this.f;
        gn gnVar = this.e;
        if (s67Var == null || s67Var.k.media == null) {
            this.G = false;
            this.H = true;
            l66Var.setVisibility(4);
            l66Var.a(false, 0.0f);
            t49Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = hm.L(nd6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = hm.L(nd6.a0 ? 72.0f : 8.0f);
                gnVar.requestLayout();
            }
            sr3.q(i).v(this);
            return;
        }
        this.H = false;
        if (s67Var.y0 || s67Var.z0 || !this.w) {
            t49Var.setVisibility(4);
            l66Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = hm.L(nd6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = hm.L(nd6.a0 ? 72.0f : 8.0f);
                gnVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            sr3.q(i).v(this);
            return;
        }
        String r = ad4.r(null, s67Var.F0());
        sr3.q(i).a(r, this.F, this);
        this.G = ad4.G(i).S(r);
        t49Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        q49 q49Var = this.L;
        q49Var.K(i2);
        q49Var.h = true;
        if (z) {
            t49Var.d();
        } else {
            q49Var.H(this.G ? 15 : 0);
            t49Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = hm.L(nd6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = hm.L(nd6.a0 ? 86.0f : 8.0f);
            gnVar.requestLayout();
        }
        if (!this.G) {
            l66Var.setVisibility(4);
            return;
        }
        l66Var.setVisibility(0);
        Float s = dp5.z().s(r);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        l66Var.a(false, s.floatValue());
    }

    public df0 getImageView() {
        return this.b;
    }

    public s67 getMessage() {
        return this.F;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.E;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        l66 l66Var = this.h;
        if (l66Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        l66Var.a(true, Math.min(1.0f, j / j2));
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
        sr3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        vh2 vh2Var = this.n;
        if (vh2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(vh2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - hm.L(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = mk9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                gn gnVar = this.e;
                gnVar.layout(gnVar.getLeft(), gnVar.getTop() + measuredHeight, gnVar.getRight(), gnVar.getBottom() + measuredHeight);
                t49 t49Var = this.f;
                t49Var.layout(t49Var.getLeft(), t49Var.getTop() + measuredHeight, t49Var.getRight(), t49Var.getBottom() + measuredHeight);
                l66 l66Var = this.h;
                l66Var.layout(l66Var.getLeft(), (getMeasuredHeight() - l66Var.getMeasuredHeight()) - (this.x ? 1 : 0), l66Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + hm.L(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.r2()) {
            this.R = true;
            textView.setText(hm.Q(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = mk9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(xl4 xl4Var) {
        this.N = xl4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        mc0 mc0Var = this.b;
        if (endsWith) {
            mc0Var.p("vthumb://0:".concat(str), null, null);
            mc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            mc0Var.setVisibility(8);
        } else {
            mc0Var.p("thumb://0:".concat(str), null, null);
            mc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(lq6 lq6Var) {
        String str;
        String str2 = lq6Var.c;
        int i = lq6Var.C;
        mc0 mc0Var = this.b;
        if (str2 != null) {
            mc0Var.p(str2, null, brb.R4);
            str = lq6Var.c;
        } else if (lq6Var.I != null) {
            if (lq6Var.b) {
                mc0Var.r();
                mc0Var.p("vthumb://" + i + ":" + lq6Var.I, null, brb.R4);
            } else {
                mc0Var.s(lq6Var.J, lq6Var.K, true);
                mc0Var.p("thumb://" + i + ":" + lq6Var.I, null, brb.R4);
            }
            str = lq6Var.I;
        } else {
            mc0Var.setImageDrawable(brb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        ad4.D(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (lq6Var.F != 0 && lq6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(lq6Var.F + "x" + lq6Var.G);
        }
        if (lq6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hm.g0(lq6Var.E, false, false));
        }
        if (lq6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hm.i0(lq6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(nd6.D0().y0().format(lq6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.h.setProgressColor(brb.v0(brb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
