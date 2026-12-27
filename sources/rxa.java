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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rxa extends FrameLayout implements hrd, ax3 {
    public final int H;
    public vh7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final qj9 O;
    public final krd P;
    public it4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final ee0 b;
    public final TextView c;
    public final TextView d;
    public final zn e;
    public final tj9 f;
    public final mh6 h;
    public final wk2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public rxa(int i, krd krdVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = mfe.w0;
        this.y = i2;
        this.V = 1.0f;
        this.P = krdVar;
        this.L = i;
        this.H = cx3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = qo6.a0;
        if (i == 1) {
            addView(imageView, tzg.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, tzg.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        kl4.w(textView, ord.kj, krdVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = qo6.a0;
        if (i == 1) {
            addView(textView, tzg.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, tzg.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        ee0 ee0Var = new ee0((byte) 9, context, this);
        this.b = ee0Var;
        ee0Var.setRoundRadius(an.M(4.0f));
        boolean z3 = qo6.a0;
        if (i == 1) {
            addView(ee0Var, tzg.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(ee0Var, tzg.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = ord.A6;
        kl4.w(textView2, i3, krdVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((qo6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = qo6.a0;
            addView(textView2, tzg.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = de9.j(context, 0);
            boolean z5 = qo6.a0;
            addView(j, tzg.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            qsd.X(textView3, ord.u6, krdVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (qo6.a0) {
                j.addView(textView3, tzg.l(0.0f, -2, -2));
                j.addView(textView2, tzg.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, tzg.l(1.0f, -2, -2));
                j.addView(textView3, tzg.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            qsd.X(textView4, i3, krdVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((qo6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = qo6.a0;
            addView(textView4, tzg.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = qo6.a0;
            addView(textView2, tzg.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        qj9 qj9Var = new qj9(R.raw.download_arrow, an.M(f), an.M(f), true, null);
        this.O = qj9Var;
        tj9 tj9Var = new tj9(context);
        this.f = tj9Var;
        tj9Var.setAnimation(qj9Var);
        tj9Var.setVisibility(4);
        int i4 = ord.ri;
        qsd.s(tj9Var, i4, krdVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = qo6.a0;
        if (i == 1) {
            addView(tj9Var, tzg.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(tj9Var, tzg.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        zn znVar = new zn(context);
        this.e = znVar;
        qsd.X(znVar, ord.u6, krdVar);
        znVar.setLines(1);
        znVar.setMaxLines(1);
        znVar.setSingleLine(true);
        znVar.setEllipsize(truncateAt);
        znVar.setGravity((qo6.a0 ? 5 : 3) | 16);
        e38.i(znVar);
        if (i == 1) {
            znVar.setTextSize(1, 13.0f);
            boolean z9 = qo6.a0;
            addView(znVar, tzg.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            znVar.setTextSize(1, 13.0f);
            boolean z10 = qo6.a0;
            addView(znVar, tzg.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        mh6 mh6Var = new mh6(context);
        this.h = mh6Var;
        mh6Var.setProgressColor(ord.u0(i4, krdVar));
        boolean z11 = qo6.a0;
        addView(mh6Var, tzg.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.n = wk2Var;
        wk2Var.setVisibility(4);
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(2);
        boolean z12 = qo6.a0;
        if (i == 1) {
            addView(wk2Var, tzg.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(wk2Var, tzg.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ew3(), 0, 1, 0);
        }
    }

    @Override // ax3
    public final void F(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override // ax3
    public final void S(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(an.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ord.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        wk2 wk2Var = this.n;
        if (wk2Var.getVisibility() != 0) {
            wk2Var.setVisibility(0);
        }
        wk2Var.a(z, z2);
    }

    public final void c(vh7 vh7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        vh7 vh7Var2 = this.I;
        boolean z2 = (vh7Var2 == null || vh7Var == null || vh7Var2.i1() == vh7Var.i1()) ? false : true;
        this.x = z;
        this.I = vh7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = vh7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        ee0 ee0Var = this.b;
        if (I0 != null) {
            if (vh7Var.U3()) {
                str = null;
                for (int i = 0; i < I0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = vh7Var.A1(true) + " - " + vh7Var.C1(true);
                    }
                }
            } else {
                str = null;
            }
            String D = (vh7.X4(vh7Var.k) || (vh7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || vh7.E3(I0, false)) ? null : hk4.D(I0);
            if (TextUtils.isEmpty(D) && (str2 = I0.mime_type) != null) {
                D = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? vh7.E3(I0, false) ? qo6.M0(2131753924, null) : qo6.M0(2131753886, null) : I0.mime_type.startsWith("image") ? vh7.E3(I0, false) ? qo6.M0(2131753924, null) : qo6.M0(2131753901, null) : I0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? qo6.M0(2131753935, null) : qo6.M0(2131753928, null);
            }
            String str5 = str == null ? D : str;
            ArrayList arrayList = vh7Var.b2;
            krd krdVar = this.P;
            CharSequence z1 = an.z1(str5, arrayList, krdVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(an.p1(D, false));
            int lastIndexOf = D.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? D.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize y = hk4.y(I0.thumbs, e38.q5, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if ((y2 instanceof TLRPC.TL_photoSizeEmpty) || y2 == null) {
                ee0Var.setVisibility(4);
                ee0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                ee0Var.getImageReceiver().J0 = y == null;
                ee0Var.getImageReceiver().K0 = y == null;
                ee0Var.setVisibility(0);
                BitmapDrawable bitmapDrawable = vh7Var.I1;
                ee0 ee0Var2 = this.b;
                if (bitmapDrawable != null) {
                    ee0Var2.l(oz5.c(y, I0), "40_40", null, null, vh7Var.I1, null, 1, vh7Var);
                } else {
                    ee0Var2.h(1, 0L, oz5.c(y, I0), oz5.c(y2, I0), vh7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (vh7Var.A2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = an.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, krdVar);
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
            ee0Var.setVisibility(4);
            ee0Var.setImageBitmap(null);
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
            imageView.setImageResource(an.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        ee0 ee0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    ee0Var.setImageBitmap(null);
                    ee0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            kr2 K = ord.K(an.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = ord.ha;
                i3 = ord.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = ord.fa;
                i3 = ord.ca;
            } else if (i == R.drawable.files_music) {
                i2 = ord.ea;
                i3 = ord.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = ord.da;
                i3 = ord.ca;
            } else {
                i2 = ord.jj;
                i3 = ord.ij;
            }
            krd krdVar = this.P;
            ord.A1(K, ord.u0(i2, krdVar), false);
            ord.A1(K, ord.u0(i3, krdVar), true);
            ee0Var.setImageDrawable(K);
        } else if (b != 3) {
            ee0Var.p(str4, "42_42", null);
        }
        ee0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - an.M(12.0f)) - ord.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - ord.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (ord.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (ord.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = ord.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, ord.W0.getIntrinsicHeight() + measuredHeight);
        ord.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String n;
        vh7 vh7Var = this.I;
        if (vh7Var == null || vh7Var.I0() == null) {
            return;
        }
        vh7 vh7Var2 = this.I;
        long j = vh7Var2.k.date * 1000;
        long j2 = this.R;
        if (j2 == 0) {
            n = an.j0(vh7Var2.I0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            n = qz6.n(an.j0(j2, false, false), " / ", an.j0(this.I.I0().size, false, false));
        }
        byte b = this.L;
        zn znVar = this.e;
        if (b == 2) {
            znVar.setText(new SpannableStringBuilder().append((CharSequence) n).append(' ').append((CharSequence) this.M).append(' ').append(op4.c(this.I, true, 2, znVar.getPaint())));
            this.r.setText(qo6.e1(this.I.k.date));
            return;
        }
        znVar.setText(n + ", " + qo6.a0("formatDateAtTime", null, 2131742129, qo6.D0().B0().format(new Date(j)), qo6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) d93.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        vh7 vh7Var = this.I;
        int i = this.y;
        mh6 mh6Var = this.h;
        tj9 tj9Var = this.f;
        zn znVar = this.e;
        if (vh7Var == null || vh7Var.k.media == null) {
            this.J = false;
            this.K = true;
            mh6Var.setVisibility(4);
            mh6Var.a(false, 0.0f);
            tj9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) znVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = an.M(qo6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = an.M(qo6.a0 ? 72.0f : 8.0f);
                znVar.requestLayout();
            }
            cx3.q(i).v(this);
            return;
        }
        this.K = false;
        if (vh7Var.y0 || vh7Var.z0 || !this.w) {
            tj9Var.setVisibility(4);
            mh6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) znVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = an.M(qo6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = an.M(qo6.a0 ? 72.0f : 8.0f);
                znVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            cx3.q(i).v(this);
            return;
        }
        String t = hk4.t(null, vh7Var.I0());
        cx3.q(i).a(t, this.I, this);
        this.J = hk4.I(i).V(t);
        tj9Var.setVisibility(0);
        int i2 = this.J ? 15 : 0;
        qj9 qj9Var = this.O;
        qj9Var.L(i2);
        qj9Var.h = true;
        if (z) {
            tj9Var.d();
        } else {
            qj9Var.I(this.J ? 15 : 0);
            tj9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) znVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = an.M(qo6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = an.M(qo6.a0 ? 86.0f : 8.0f);
            znVar.requestLayout();
        }
        if (!this.J) {
            mh6Var.setVisibility(4);
            return;
        }
        mh6Var.setVisibility(0);
        Float s = nz5.z().s(t);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        mh6Var.a(false, s.floatValue());
    }

    public vg0 getImageView() {
        return this.b;
    }

    public vh7 getMessage() {
        return this.I;
    }

    @Override // ax3
    public int getObserverTag() {
        return this.H;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        mh6 mh6Var = this.h;
        if (mh6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        mh6Var.a(true, Math.min(1.0f, j / j2));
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
        cx3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        wk2 wk2Var = this.n;
        if (wk2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(wk2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - an.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = de9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                zn znVar = this.e;
                znVar.layout(znVar.getLeft(), znVar.getTop() + measuredHeight, znVar.getRight(), znVar.getBottom() + measuredHeight);
                tj9 tj9Var = this.f;
                tj9Var.layout(tj9Var.getLeft(), tj9Var.getTop() + measuredHeight, tj9Var.getRight(), tj9Var.getBottom() + measuredHeight);
                mh6 mh6Var = this.h;
                mh6Var.layout(mh6Var.getLeft(), (getMeasuredHeight() - mh6Var.getMeasuredHeight()) - (this.x ? 1 : 0), mh6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + an.M(34.0f) + (this.x ? 1 : 0);
        if (this.N != null && (textView = this.s) != null && this.I.A2()) {
            this.U = true;
            textView.setText(an.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.U = false;
            measuredHeight = de9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(it4 it4Var) {
        this.Q = it4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        ee0 ee0Var = this.b;
        if (endsWith) {
            ee0Var.p("vthumb://0:".concat(str), null, null);
            ee0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            ee0Var.setVisibility(8);
        } else {
            ee0Var.p("thumb://0:".concat(str), null, null);
            ee0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(t17 t17Var) {
        String str;
        String str2 = t17Var.c;
        int i = t17Var.C;
        ee0 ee0Var = this.b;
        if (str2 != null) {
            ee0Var.p(str2, null, ord.L4);
            str = t17Var.c;
        } else if (t17Var.I != null) {
            if (t17Var.b) {
                ee0Var.r();
                ee0Var.p("vthumb://" + i + ":" + t17Var.I, null, ord.L4);
            } else {
                ee0Var.s(t17Var.J, t17Var.K, true);
                ee0Var.p("thumb://" + i + ":" + t17Var.I, null, ord.L4);
            }
            str = t17Var.I;
        } else {
            ee0Var.setImageDrawable(ord.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        hk4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (t17Var.F != 0 && t17Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(t17Var.F + "x" + t17Var.G);
        }
        if (t17Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(an.h0(t17Var.E, false, false));
        }
        if (t17Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(an.j0(t17Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(qo6.D0().y0().format(t17Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.h.setProgressColor(ord.u0(ord.ri, this.P));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
