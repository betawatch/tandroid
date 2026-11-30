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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mha extends FrameLayout implements hqb, tq3 {
    public final int E;
    public y57 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final j49 L;
    public final kqb M;
    public pl4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final mb0 b;
    public final TextView c;
    public final TextView d;
    public final fm e;
    public final m49 f;
    public final q56 h;
    public final xg2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public mha(int i, kqb kqbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = pdc.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = kqbVar;
        this.I = i;
        this.E = vq3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = sc6.a0;
        if (i == 1) {
            addView(imageView, que.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, que.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        me4.w(textView, pqb.sj, kqbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = sc6.a0;
        if (i == 1) {
            addView(textView, que.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, que.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        mb0 mb0Var = new mb0((byte) 9, context, this);
        this.b = mb0Var;
        mb0Var.setRoundRadius(gl.M(4.0f));
        boolean z3 = sc6.a0;
        if (i == 1) {
            addView(mb0Var, que.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(mb0Var, que.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = pqb.G6;
        me4.w(textView2, i3, kqbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((sc6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = sc6.a0;
            addView(textView2, que.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = ck9.j(context, 0);
            boolean z5 = sc6.a0;
            addView(j, que.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            nrb.X(textView3, pqb.A6, kqbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (sc6.a0) {
                j.addView(textView3, que.l(0.0f, -2, -2));
                j.addView(textView2, que.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, que.l(1.0f, -2, -2));
                j.addView(textView3, que.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            nrb.X(textView4, i3, kqbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((sc6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = sc6.a0;
            addView(textView4, que.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = sc6.a0;
            addView(textView2, que.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        j49 j49Var = new j49(R.raw.download_arrow, gl.M(f), gl.M(f), true, null);
        this.L = j49Var;
        m49 m49Var = new m49(context);
        this.f = m49Var;
        m49Var.setAnimation(j49Var);
        m49Var.setVisibility(4);
        int i4 = pqb.zi;
        nrb.s(m49Var, i4, kqbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = sc6.a0;
        if (i == 1) {
            addView(m49Var, que.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(m49Var, que.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        fm fmVar = new fm(context);
        this.e = fmVar;
        nrb.X(fmVar, pqb.A6, kqbVar);
        fmVar.setLines(1);
        fmVar.setMaxLines(1);
        fmVar.setSingleLine(true);
        fmVar.setEllipsize(truncateAt);
        fmVar.setGravity((sc6.a0 ? 5 : 3) | 16);
        ep7.i(fmVar);
        if (i == 1) {
            fmVar.setTextSize(1, 13.0f);
            boolean z9 = sc6.a0;
            addView(fmVar, que.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            fmVar.setTextSize(1, 13.0f);
            boolean z10 = sc6.a0;
            addView(fmVar, que.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        q56 q56Var = new q56(context);
        this.h = q56Var;
        q56Var.setProgressColor(pqb.v0(i4, kqbVar));
        boolean z11 = sc6.a0;
        addView(q56Var, que.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        xg2 xg2Var = new xg2(21, kqbVar, context);
        this.n = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, pqb.d6, pqb.k7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(2);
        boolean z12 = sc6.a0;
        if (i == 1) {
            addView(xg2Var, que.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(xg2Var, que.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new xp3(), 0, 1, 0);
        }
    }

    @Override // tq3
    public final void B(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // tq3
    public final void M(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(gl.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, pqb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        xg2 xg2Var = this.n;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, z2);
    }

    public final void c(y57 y57Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        y57 y57Var2 = this.F;
        boolean z2 = (y57Var2 == null || y57Var == null || y57Var2.e1() == y57Var.e1()) ? false : true;
        this.x = z;
        this.F = y57Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = y57Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        mb0 mb0Var = this.b;
        if (F0 != null) {
            if (y57Var.I3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = y57Var.w1(true) + " - " + y57Var.y1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (y57.K4(y57Var.k) || (y57Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || y57.s3(F0, false)) ? null : tc4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? y57.s3(F0, false) ? sc6.M0(2131753956, null) : sc6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? y57.s3(F0, false) ? sc6.M0(2131753956, null) : sc6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? sc6.M0(2131753967, null) : sc6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = y57Var.a2;
            kqb kqbVar = this.M;
            CharSequence w1 = gl.w1(str5, arrayList, kqbVar);
            if (w1 != null) {
                textView.setText(w1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(gl.m1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = tc4.x(F0.thumbs, ep7.q5, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(F0.thumbs, 40, false, null, false);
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
                if (y57Var.I1 != null) {
                    mb0Var.m(io5.c(x, F0), "40_40", null, null, y57Var.I1, null, 1, y57Var);
                } else {
                    mb0Var.h(1, 0L, io5.c(x, F0), io5.c(x2, F0), y57Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (y57Var.r2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence w12 = gl.w1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, kqbVar);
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
            imageView.setImageResource(gl.m1(str, false));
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
            in2 M = pqb.M(gl.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = pqb.na;
                i3 = pqb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = pqb.la;
                i3 = pqb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = pqb.ka;
                i3 = pqb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = pqb.ja;
                i3 = pqb.ia;
            } else {
                i2 = pqb.rj;
                i3 = pqb.qj;
            }
            kqb kqbVar = this.M;
            pqb.z1(M, pqb.v0(i2, kqbVar), false);
            pqb.z1(M, pqb.v0(i3, kqbVar), true);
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
        int measuredWidth = (getMeasuredWidth() - gl.M(12.0f)) - pqb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - pqb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (pqb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (pqb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = pqb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, pqb.Y0.getIntrinsicHeight() + measuredHeight);
        pqb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        y57 y57Var = this.F;
        if (y57Var == null || y57Var.F0() == null) {
            return;
        }
        y57 y57Var2 = this.F;
        long j = y57Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            y = gl.j0(y57Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            y = me4.y(gl.j0(j2, false, false), " / ", gl.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        fm fmVar = this.e;
        if (b == 2) {
            fmVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(vh4.c(this.F, true, 2, fmVar.getPaint())));
            this.r.setText(sc6.e1(this.F.k.date));
            return;
        }
        fmVar.setText(y + ", " + sc6.a0("formatDateAtTime", null, 2131742406, sc6.D0().B0().format(new Date(j)), sc6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) t43.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        y57 y57Var = this.F;
        int i = this.y;
        q56 q56Var = this.h;
        m49 m49Var = this.f;
        fm fmVar = this.e;
        if (y57Var == null || y57Var.k.media == null) {
            this.G = false;
            this.H = true;
            q56Var.setVisibility(4);
            q56Var.a(false, 0.0f);
            m49Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fmVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = gl.M(sc6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = gl.M(sc6.a0 ? 72.0f : 8.0f);
                fmVar.requestLayout();
            }
            vq3.q(i).v(this);
            return;
        }
        this.H = false;
        if (y57Var.y0 || y57Var.z0 || !this.w) {
            m49Var.setVisibility(4);
            q56Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fmVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = gl.M(sc6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = gl.M(sc6.a0 ? 72.0f : 8.0f);
                fmVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            vq3.q(i).v(this);
            return;
        }
        String s = tc4.s(null, y57Var.F0());
        vq3.q(i).a(s, this.F, this);
        this.G = tc4.H(i).T(s);
        m49Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        j49 j49Var = this.L;
        j49Var.K(i2);
        j49Var.h = true;
        if (z) {
            m49Var.d();
        } else {
            j49Var.H(this.G ? 15 : 0);
            m49Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fmVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = gl.M(sc6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = gl.M(sc6.a0 ? 86.0f : 8.0f);
            fmVar.requestLayout();
        }
        if (!this.G) {
            q56Var.setVisibility(4);
            return;
        }
        q56Var.setVisibility(0);
        Float s2 = ho5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        q56Var.a(false, s2.floatValue());
    }

    public de0 getImageView() {
        return this.b;
    }

    public y57 getMessage() {
        return this.F;
    }

    @Override // tq3
    public int getObserverTag() {
        return this.E;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        q56 q56Var = this.h;
        if (q56Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        q56Var.a(true, Math.min(1.0f, j / j2));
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
        vq3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.n;
        if (xg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(xg2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - gl.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = ck9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                fm fmVar = this.e;
                fmVar.layout(fmVar.getLeft(), fmVar.getTop() + measuredHeight, fmVar.getRight(), fmVar.getBottom() + measuredHeight);
                m49 m49Var = this.f;
                m49Var.layout(m49Var.getLeft(), m49Var.getTop() + measuredHeight, m49Var.getRight(), m49Var.getBottom() + measuredHeight);
                q56 q56Var = this.h;
                q56Var.layout(q56Var.getLeft(), (getMeasuredHeight() - q56Var.getMeasuredHeight()) - (this.x ? 1 : 0), q56Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + gl.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.r2()) {
            this.R = true;
            textView.setText(gl.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = ck9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(pl4 pl4Var) {
        this.N = pl4Var;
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

    public void setPhotoEntry(rp6 rp6Var) {
        String str = rp6Var.c;
        long j = rp6Var.H;
        int i = rp6Var.G;
        int i2 = rp6Var.F;
        int i3 = rp6Var.C;
        String str2 = rp6Var.I;
        mb0 mb0Var = this.b;
        if (str != null) {
            mb0Var.p(str, null, pqb.R4);
            str2 = rp6Var.c;
        } else if (str2 == null) {
            mb0Var.setImageDrawable(pqb.R4);
            str2 = "";
        } else if (rp6Var.b) {
            mb0Var.r();
            mb0Var.p("vthumb://" + i3 + ":" + str2, null, pqb.R4);
        } else {
            mb0Var.s(rp6Var.J, rp6Var.K, true);
            mb0Var.p("thumb://" + i3 + ":" + str2, null, pqb.R4);
        }
        File file = new File(str2);
        this.c.setText(file.getName());
        tc4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (i2 != 0 && i != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(i2 + "x" + i);
        }
        if (rp6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(gl.h0(rp6Var.E, false, false));
        }
        if (j != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(gl.j0(j, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(sc6.D0().y0().format(rp6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            this.h.setProgressColor(pqb.v0(pqb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
