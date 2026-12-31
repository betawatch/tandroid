// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qia extends FrameLayout implements tue, js3 {
    public final int H;
    public z77 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final a79 O;
    public final wue P;
    public zm4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final jd0 b;
    public final TextView c;
    public final TextView d;
    public final on e;
    public final d79 f;
    public final b86 h;
    public final xg2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public qia(int i, wue wueVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = zhf.w0;
        this.y = i2;
        this.V = 1.0f;
        this.P = wueVar;
        this.L = i;
        this.H = ls3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = rf6.a0;
        if (i == 1) {
            addView(imageView, g2i.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, g2i.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        of4.x(textView, ave.kj, wueVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = rf6.a0;
        if (i == 1) {
            addView(textView, g2i.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, g2i.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        jd0 jd0Var = new jd0((byte) 10, context, this);
        this.b = jd0Var;
        jd0Var.setRoundRadius(pm.M(4.0f));
        boolean z3 = rf6.a0;
        if (i == 1) {
            addView(jd0Var, g2i.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(jd0Var, g2i.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = ave.A6;
        of4.x(textView2, i3, wueVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((rf6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = rf6.a0;
            addView(textView2, g2i.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = dd8.j(context, 0);
            boolean z5 = rf6.a0;
            addView(j, g2i.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            bwe.X(textView3, ave.u6, wueVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (rf6.a0) {
                j.addView(textView3, g2i.l(0.0f, -2, -2));
                j.addView(textView2, g2i.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, g2i.l(1.0f, -2, -2));
                j.addView(textView3, g2i.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            bwe.X(textView4, i3, wueVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((rf6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = rf6.a0;
            addView(textView4, g2i.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = rf6.a0;
            addView(textView2, g2i.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        a79 a79Var = new a79(R.raw.download_arrow, pm.M(f), pm.M(f), true, null);
        this.O = a79Var;
        d79 d79Var = new d79(context);
        this.f = d79Var;
        d79Var.setAnimation(a79Var);
        d79Var.setVisibility(4);
        int i4 = ave.ri;
        bwe.s(d79Var, i4, wueVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = rf6.a0;
        if (i == 1) {
            addView(d79Var, g2i.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(d79Var, g2i.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        on onVar = new on(context);
        this.e = onVar;
        bwe.X(onVar, ave.u6, wueVar);
        onVar.setLines(1);
        onVar.setMaxLines(1);
        onVar.setSingleLine(true);
        onVar.setEllipsize(truncateAt);
        onVar.setGravity((rf6.a0 ? 5 : 3) | 16);
        ws7.i(onVar);
        if (i == 1) {
            onVar.setTextSize(1, 13.0f);
            boolean z9 = rf6.a0;
            addView(onVar, g2i.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            onVar.setTextSize(1, 13.0f);
            boolean z10 = rf6.a0;
            addView(onVar, g2i.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        b86 b86Var = new b86(context);
        this.h = b86Var;
        b86Var.setProgressColor(ave.u0(i4, wueVar));
        boolean z11 = rf6.a0;
        addView(b86Var, g2i.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.n = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(2);
        boolean z12 = rf6.a0;
        if (i == 1) {
            addView(xg2Var, g2i.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(xg2Var, g2i.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new nr3(), 0, 1, 0);
        }
    }

    @Override // js3
    public final void G(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override // js3
    public final void S(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(pm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ave.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        xg2 xg2Var = this.n;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, z2);
    }

    public final void c(z77 z77Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        z77 z77Var2 = this.I;
        boolean z2 = (z77Var2 == null || z77Var == null || z77Var2.j1() == z77Var.j1()) ? false : true;
        this.x = z;
        this.I = z77Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = z77Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        jd0 jd0Var = this.b;
        if (I0 != null) {
            if (z77Var.W3()) {
                str = null;
                for (int i = 0; i < I0.attributes.size(); i++) {
                    jvb jvbVar = I0.attributes.get(i);
                    if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = jvbVar.performer) != null && str3.length() != 0) || ((str4 = jvbVar.title) != null && str4.length() != 0))) {
                        str = z77Var.B1(true) + " - " + z77Var.D1(true);
                    }
                }
            } else {
                str = null;
            }
            String D = (z77.Z4(z77Var.k) || (z77Var.k.media instanceof fgc) || z77.G3(I0, false)) ? null : le4.D(I0);
            if (TextUtils.isEmpty(D) && (str2 = I0.mime_type) != null) {
                D = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? z77.G3(I0, false) ? rf6.M0(2131753924, null) : rf6.M0(2131753886, null) : I0.mime_type.startsWith("image") ? z77.G3(I0, false) ? rf6.M0(2131753924, null) : rf6.M0(2131753901, null) : I0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? rf6.M0(2131753935, null) : rf6.M0(2131753928, null);
            }
            String str5 = str == null ? D : str;
            ArrayList arrayList = z77Var.b2;
            wue wueVar = this.P;
            CharSequence z1 = pm.z1(str5, arrayList, wueVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(pm.p1(D, false));
            int lastIndexOf = D.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? D.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize y = le4.y(I0.thumbs, ws7.q5, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if ((y2 instanceof TLRPC.TL_photoSizeEmpty) || y2 == null) {
                jd0Var.setVisibility(4);
                jd0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                jd0Var.getImageReceiver().J0 = y == null;
                jd0Var.getImageReceiver().K0 = y == null;
                jd0Var.setVisibility(0);
                BitmapDrawable bitmapDrawable = z77Var.I1;
                jd0 jd0Var2 = this.b;
                if (bitmapDrawable != null) {
                    jd0Var2.l(tq5.d(y, I0), "40_40", null, null, z77Var.I1, null, 1, z77Var);
                } else {
                    jd0Var2.h(1, 0L, tq5.d(y, I0), tq5.d(y2, I0), z77Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (z77Var.C2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = pm.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, wueVar);
                this.N = z12;
                if (textView2 != null) {
                    textView2.setVisibility(z12 == null ? 8 : 0);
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
            jd0Var.setVisibility(4);
            jd0Var.setImageBitmap(null);
            this.N = null;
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
            imageView.setImageResource(pm.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        jd0 jd0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    jd0Var.setImageBitmap(null);
                    jd0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            in2 K = ave.K(pm.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = ave.ha;
                i3 = ave.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = ave.fa;
                i3 = ave.ca;
            } else if (i == R.drawable.files_music) {
                i2 = ave.ea;
                i3 = ave.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = ave.da;
                i3 = ave.ca;
            } else {
                i2 = ave.jj;
                i3 = ave.ij;
            }
            wue wueVar = this.P;
            ave.A1(K, ave.u0(i2, wueVar), false);
            ave.A1(K, ave.u0(i3, wueVar), true);
            jd0Var.setImageDrawable(K);
        } else if (b != 3) {
            jd0Var.p(str4, "42_42", null);
        }
        jd0Var.setVisibility(0);
        setWillNotDraw(!this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.V == 1.0f || this.Q == null) {
            super.dispatchDraw(canvas);
            a(canvas);
        } else {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.V) * 255.0f), 31);
            this.Q.setViewType(3);
            this.Q.updateColors();
            this.Q.f();
            this.Q.draw(canvas);
            canvas.restore();
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.V * 255.0f), 31);
            super.dispatchDraw(canvas);
            a(canvas);
            canvas.restore();
        }
        boolean z = this.S;
        float f = this.T;
        if (z) {
            if (f != 1.0f) {
                this.T = f + 0.10666667f;
                invalidate();
            }
        } else {
            if (f == 0.0f) {
                return;
            }
            if (f != 0.0f) {
                this.T = f - 0.10666667f;
                invalidate();
            }
        }
        this.T = Utilities.i(this.T, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - pm.M(12.0f)) - ave.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - ave.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (ave.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (ave.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = ave.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, ave.W0.getIntrinsicHeight() + measuredHeight);
        ave.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String o;
        z77 z77Var = this.I;
        if (z77Var == null || z77Var.I0() == null) {
            return;
        }
        z77 z77Var2 = this.I;
        long j = z77Var2.k.date * 1000;
        long j2 = this.R;
        if (j2 == 0) {
            o = pm.j0(z77Var2.I0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            o = zo6.o(pm.j0(j2, false, false), " / ", pm.j0(this.I.I0().size, false, false));
        }
        byte b = this.L;
        on onVar = this.e;
        if (b == 2) {
            onVar.setText(new SpannableStringBuilder().append((CharSequence) o).append(' ').append((CharSequence) this.M).append(' ').append(hj4.c(this.I, true, 2, onVar.getPaint())));
            this.r.setText(rf6.e1(this.I.k.date));
            return;
        }
        onVar.setText(o + ", " + rf6.a0("formatDateAtTime", null, 2131742092, rf6.D0().B0().format(new Date(j)), rf6.D0().o0().format(new Date(j))));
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
        z77 z77Var = this.I;
        int i = this.y;
        b86 b86Var = this.h;
        d79 d79Var = this.f;
        on onVar = this.e;
        if (z77Var == null || z77Var.k.media == null) {
            this.J = false;
            this.K = true;
            b86Var.setVisibility(4);
            b86Var.a(false, 0.0f);
            d79Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) onVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = pm.M(rf6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = pm.M(rf6.a0 ? 72.0f : 8.0f);
                onVar.requestLayout();
            }
            ls3.q(i).v(this);
            return;
        }
        this.K = false;
        if (z77Var.y0 || z77Var.z0 || !this.w) {
            d79Var.setVisibility(4);
            b86Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) onVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = pm.M(rf6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = pm.M(rf6.a0 ? 72.0f : 8.0f);
                onVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            ls3.q(i).v(this);
            return;
        }
        String t = le4.t(null, z77Var.I0());
        ls3.q(i).a(t, this.I, this);
        this.J = le4.I(i).V(t);
        d79Var.setVisibility(0);
        int i2 = this.J ? 15 : 0;
        a79 a79Var = this.O;
        a79Var.L(i2);
        a79Var.h = true;
        if (z) {
            d79Var.d();
        } else {
            a79Var.I(this.J ? 15 : 0);
            d79Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) onVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = pm.M(rf6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = pm.M(rf6.a0 ? 86.0f : 8.0f);
            onVar.requestLayout();
        }
        if (!this.J) {
            b86Var.setVisibility(4);
            return;
        }
        b86Var.setVisibility(0);
        Float s = sq5.z().s(t);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        b86Var.a(false, s.floatValue());
    }

    public wf0 getImageView() {
        return this.b;
    }

    public z77 getMessage() {
        return this.I;
    }

    @Override // js3
    public int getObserverTag() {
        return this.H;
    }

    @Override // js3
    public final void i(long j, long j2) {
        b86 b86Var = this.h;
        if (b86Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        b86Var.a(true, Math.min(1.0f, j / j2));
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
        ls3.q(this.y).v(this);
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
        if (this.L != 1) {
            TextView textView = this.c;
            int lineCount = textView.getLineCount();
            TextView textView2 = this.s;
            if (lineCount > 1 || (textView2 != null && textView2.getVisibility() == 0)) {
                int measuredHeight = textView.getMeasuredHeight() - pm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = dd8.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                on onVar = this.e;
                onVar.layout(onVar.getLeft(), onVar.getTop() + measuredHeight, onVar.getRight(), onVar.getBottom() + measuredHeight);
                d79 d79Var = this.f;
                d79Var.layout(d79Var.getLeft(), d79Var.getTop() + measuredHeight, d79Var.getRight(), d79Var.getBottom() + measuredHeight);
                b86 b86Var = this.h;
                b86Var.layout(b86Var.getLeft(), (getMeasuredHeight() - b86Var.getMeasuredHeight()) - (this.x ? 1 : 0), b86Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + pm.M(34.0f) + (this.x ? 1 : 0);
        if (this.N != null && (textView = this.s) != null && this.I.C2()) {
            this.U = true;
            textView.setText(pm.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.U = false;
            measuredHeight = dd8.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
        }
        setMeasuredDimension(getMeasuredWidth(), measuredHeight);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawDownloadIcon(boolean z) {
        this.w = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.V != f) {
            this.V = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(zm4 zm4Var) {
        this.Q = zm4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        jd0 jd0Var = this.b;
        if (endsWith) {
            jd0Var.p("vthumb://0:".concat(str), null, null);
            jd0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            jd0Var.setVisibility(8);
        } else {
            jd0Var.p("thumb://0:".concat(str), null, null);
            jd0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(ds6 ds6Var) {
        String str;
        String str2 = ds6Var.c;
        int i = ds6Var.C;
        jd0 jd0Var = this.b;
        if (str2 != null) {
            jd0Var.p(str2, null, ave.L4);
            str = ds6Var.c;
        } else if (ds6Var.I != null) {
            if (ds6Var.b) {
                jd0Var.r();
                jd0Var.p("vthumb://" + i + ":" + ds6Var.I, null, ave.L4);
            } else {
                jd0Var.s(ds6Var.J, ds6Var.K, true);
                jd0Var.p("thumb://" + i + ":" + ds6Var.I, null, ave.L4);
            }
            str = ds6Var.I;
        } else {
            jd0Var.setImageDrawable(ave.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        le4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (ds6Var.F != 0 && ds6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(ds6Var.F + "x" + ds6Var.G);
        }
        if (ds6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pm.h0(ds6Var.E, false, false));
        }
        if (ds6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pm.j0(ds6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(rf6.D0().y0().format(ds6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.h.setProgressColor(ave.u0(ave.ri, this.P));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
