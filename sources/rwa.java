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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rwa extends FrameLayout implements ypd, zw3 {
    public final int H;
    public hh7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final qi9 O;
    public final bqd P;
    public ht4 Q;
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
    public final ti9 f;
    public final kh6 h;
    public final vk2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public rwa(int i, bqd bqdVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = aee.w0;
        this.y = i2;
        this.V = 1.0f;
        this.P = bqdVar;
        this.L = i;
        this.H = bx3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = oo6.a0;
        if (i == 1) {
            addView(imageView, hyg.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, hyg.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        jl4.w(textView, fqd.kj, bqdVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = oo6.a0;
        if (i == 1) {
            addView(textView, hyg.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, hyg.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        ee0 ee0Var = new ee0((byte) 9, context, this);
        this.b = ee0Var;
        ee0Var.setRoundRadius(an.M(4.0f));
        boolean z3 = oo6.a0;
        if (i == 1) {
            addView(ee0Var, hyg.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(ee0Var, hyg.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = fqd.A6;
        jl4.w(textView2, i3, bqdVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((oo6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = oo6.a0;
            addView(textView2, hyg.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = dd9.j(context, 0);
            boolean z5 = oo6.a0;
            addView(j, hyg.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            hrd.X(textView3, fqd.u6, bqdVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (oo6.a0) {
                j.addView(textView3, hyg.l(0.0f, -2, -2));
                j.addView(textView2, hyg.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, hyg.l(1.0f, -2, -2));
                j.addView(textView3, hyg.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            hrd.X(textView4, i3, bqdVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((oo6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = oo6.a0;
            addView(textView4, hyg.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = oo6.a0;
            addView(textView2, hyg.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        qi9 qi9Var = new qi9(R.raw.download_arrow, an.M(f), an.M(f), true, null);
        this.O = qi9Var;
        ti9 ti9Var = new ti9(context);
        this.f = ti9Var;
        ti9Var.setAnimation(qi9Var);
        ti9Var.setVisibility(4);
        int i4 = fqd.ri;
        hrd.s(ti9Var, i4, bqdVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = oo6.a0;
        if (i == 1) {
            addView(ti9Var, hyg.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(ti9Var, hyg.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        zn znVar = new zn(context);
        this.e = znVar;
        hrd.X(znVar, fqd.u6, bqdVar);
        znVar.setLines(1);
        znVar.setMaxLines(1);
        znVar.setSingleLine(true);
        znVar.setEllipsize(truncateAt);
        znVar.setGravity((oo6.a0 ? 5 : 3) | 16);
        q28.i(znVar);
        if (i == 1) {
            znVar.setTextSize(1, 13.0f);
            boolean z9 = oo6.a0;
            addView(znVar, hyg.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            znVar.setTextSize(1, 13.0f);
            boolean z10 = oo6.a0;
            addView(znVar, hyg.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        kh6 kh6Var = new kh6(context);
        this.h = kh6Var;
        kh6Var.setProgressColor(fqd.u0(i4, bqdVar));
        boolean z11 = oo6.a0;
        addView(kh6Var, hyg.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        vk2 vk2Var = new vk2(21, bqdVar, context);
        this.n = vk2Var;
        vk2Var.setVisibility(4);
        vk2Var.b(-1, fqd.X5, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(2);
        boolean z12 = oo6.a0;
        if (i == 1) {
            addView(vk2Var, hyg.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(vk2Var, hyg.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dw3(), 0, 1, 0);
        }
    }

    @Override // zw3
    public final void F(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override // zw3
    public final void S(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(an.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, fqd.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        vk2 vk2Var = this.n;
        if (vk2Var.getVisibility() != 0) {
            vk2Var.setVisibility(0);
        }
        vk2Var.a(z, z2);
    }

    public final void c(hh7 hh7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        hh7 hh7Var2 = this.I;
        boolean z2 = (hh7Var2 == null || hh7Var == null || hh7Var2.i1() == hh7Var.i1()) ? false : true;
        this.x = z;
        this.I = hh7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = hh7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        ee0 ee0Var = this.b;
        if (I0 != null) {
            if (hh7Var.U3()) {
                str = null;
                for (int i = 0; i < I0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = hh7Var.A1(true) + " - " + hh7Var.C1(true);
                    }
                }
            } else {
                str = null;
            }
            String D = (hh7.X4(hh7Var.k) || (hh7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || hh7.E3(I0, false)) ? null : gk4.D(I0);
            if (TextUtils.isEmpty(D) && (str2 = I0.mime_type) != null) {
                D = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? hh7.E3(I0, false) ? oo6.M0(2131753924, null) : oo6.M0(2131753886, null) : I0.mime_type.startsWith("image") ? hh7.E3(I0, false) ? oo6.M0(2131753924, null) : oo6.M0(2131753901, null) : I0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? oo6.M0(2131753935, null) : oo6.M0(2131753928, null);
            }
            String str5 = str == null ? D : str;
            ArrayList arrayList = hh7Var.b2;
            bqd bqdVar = this.P;
            CharSequence z1 = an.z1(str5, arrayList, bqdVar);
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
            TLRPC.PhotoSize y = gk4.y(I0.thumbs, q28.q5, false, null, false);
            TLRPC.PhotoSize y2 = gk4.y(I0.thumbs, 40, false, null, false);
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
                BitmapDrawable bitmapDrawable = hh7Var.I1;
                ee0 ee0Var2 = this.b;
                if (bitmapDrawable != null) {
                    ee0Var2.l(mz5.c(y, I0), "40_40", null, null, hh7Var.I1, null, 1, hh7Var);
                } else {
                    ee0Var2.h(1, 0L, mz5.c(y, I0), mz5.c(y2, I0), hh7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (hh7Var.A2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = an.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, bqdVar);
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
            jr2 K = fqd.K(an.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = fqd.ha;
                i3 = fqd.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = fqd.fa;
                i3 = fqd.ca;
            } else if (i == R.drawable.files_music) {
                i2 = fqd.ea;
                i3 = fqd.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = fqd.da;
                i3 = fqd.ca;
            } else {
                i2 = fqd.jj;
                i3 = fqd.ij;
            }
            bqd bqdVar = this.P;
            fqd.A1(K, fqd.u0(i2, bqdVar), false);
            fqd.A1(K, fqd.u0(i3, bqdVar), true);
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
        int measuredWidth = (getMeasuredWidth() - an.M(12.0f)) - fqd.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - fqd.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (fqd.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (fqd.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = fqd.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, fqd.W0.getIntrinsicHeight() + measuredHeight);
        fqd.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String n;
        hh7 hh7Var = this.I;
        if (hh7Var == null || hh7Var.I0() == null) {
            return;
        }
        hh7 hh7Var2 = this.I;
        long j = hh7Var2.k.date * 1000;
        long j2 = this.R;
        if (j2 == 0) {
            n = an.j0(hh7Var2.I0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            n = cz6.n(an.j0(j2, false, false), " / ", an.j0(this.I.I0().size, false, false));
        }
        byte b = this.L;
        zn znVar = this.e;
        if (b == 2) {
            znVar.setText(new SpannableStringBuilder().append((CharSequence) n).append(' ').append((CharSequence) this.M).append(' ').append(np4.c(this.I, true, 2, znVar.getPaint())));
            this.r.setText(oo6.e1(this.I.k.date));
            return;
        }
        znVar.setText(n + ", " + oo6.a0("formatDateAtTime", null, 2131742129, oo6.D0().B0().format(new Date(j)), oo6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) c93.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        hh7 hh7Var = this.I;
        int i = this.y;
        kh6 kh6Var = this.h;
        ti9 ti9Var = this.f;
        zn znVar = this.e;
        if (hh7Var == null || hh7Var.k.media == null) {
            this.J = false;
            this.K = true;
            kh6Var.setVisibility(4);
            kh6Var.a(false, 0.0f);
            ti9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) znVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = an.M(oo6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = an.M(oo6.a0 ? 72.0f : 8.0f);
                znVar.requestLayout();
            }
            bx3.q(i).v(this);
            return;
        }
        this.K = false;
        if (hh7Var.y0 || hh7Var.z0 || !this.w) {
            ti9Var.setVisibility(4);
            kh6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) znVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = an.M(oo6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = an.M(oo6.a0 ? 72.0f : 8.0f);
                znVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            bx3.q(i).v(this);
            return;
        }
        String t = gk4.t(null, hh7Var.I0());
        bx3.q(i).a(t, this.I, this);
        this.J = gk4.I(i).V(t);
        ti9Var.setVisibility(0);
        int i2 = this.J ? 15 : 0;
        qi9 qi9Var = this.O;
        qi9Var.L(i2);
        qi9Var.h = true;
        if (z) {
            ti9Var.d();
        } else {
            qi9Var.I(this.J ? 15 : 0);
            ti9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) znVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = an.M(oo6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = an.M(oo6.a0 ? 86.0f : 8.0f);
            znVar.requestLayout();
        }
        if (!this.J) {
            kh6Var.setVisibility(4);
            return;
        }
        kh6Var.setVisibility(0);
        Float s = lz5.z().s(t);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        kh6Var.a(false, s.floatValue());
    }

    public vg0 getImageView() {
        return this.b;
    }

    public hh7 getMessage() {
        return this.I;
    }

    @Override // zw3
    public int getObserverTag() {
        return this.H;
    }

    @Override // zw3
    public final void i(long j, long j2) {
        kh6 kh6Var = this.h;
        if (kh6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        kh6Var.a(true, Math.min(1.0f, j / j2));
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
        bx3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        vk2 vk2Var = this.n;
        if (vk2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(vk2Var.a.q);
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
                    measuredHeight = dd9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                zn znVar = this.e;
                znVar.layout(znVar.getLeft(), znVar.getTop() + measuredHeight, znVar.getRight(), znVar.getBottom() + measuredHeight);
                ti9 ti9Var = this.f;
                ti9Var.layout(ti9Var.getLeft(), ti9Var.getTop() + measuredHeight, ti9Var.getRight(), ti9Var.getBottom() + measuredHeight);
                kh6 kh6Var = this.h;
                kh6Var.layout(kh6Var.getLeft(), (getMeasuredHeight() - kh6Var.getMeasuredHeight()) - (this.x ? 1 : 0), kh6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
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
            measuredHeight = dd9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(ht4 ht4Var) {
        this.Q = ht4Var;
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

    public void setPhotoEntry(f17 f17Var) {
        String str;
        String str2 = f17Var.c;
        int i = f17Var.C;
        ee0 ee0Var = this.b;
        if (str2 != null) {
            ee0Var.p(str2, null, fqd.L4);
            str = f17Var.c;
        } else if (f17Var.I != null) {
            if (f17Var.b) {
                ee0Var.r();
                ee0Var.p("vthumb://" + i + ":" + f17Var.I, null, fqd.L4);
            } else {
                ee0Var.s(f17Var.J, f17Var.K, true);
                ee0Var.p("thumb://" + i + ":" + f17Var.I, null, fqd.L4);
            }
            str = f17Var.I;
        } else {
            ee0Var.setImageDrawable(fqd.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        gk4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (f17Var.F != 0 && f17Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(f17Var.F + "x" + f17Var.G);
        }
        if (f17Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(an.h0(f17Var.E, false, false));
        }
        if (f17Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(an.j0(f17Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(oo6.D0().y0().format(f17Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.h.setProgressColor(fqd.u0(fqd.ri, this.P));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
