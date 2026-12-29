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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cpa extends FrameLayout implements rle, zt3 {
    public final int H;
    public dc7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final ic9 O;
    public final ule P;
    public lp4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final od0 b;
    public final TextView c;
    public final TextView d;
    public final mn e;
    public final lc9 f;
    public final mb6 h;
    public final ki2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public cpa(int i, ule uleVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = t9f.w0;
        this.y = i2;
        this.V = 1.0f;
        this.P = uleVar;
        this.L = i;
        this.H = bu3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = fj6.a0;
        if (i == 1) {
            addView(imageView, euh.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, euh.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        sh4.w(textView, yle.kj, uleVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = fj6.a0;
        if (i == 1) {
            addView(textView, euh.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, euh.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        od0 od0Var = new od0((byte) 9, context, this);
        this.b = od0Var;
        od0Var.setRoundRadius(nm.M(4.0f));
        boolean z3 = fj6.a0;
        if (i == 1) {
            addView(od0Var, euh.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(od0Var, euh.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = yle.A6;
        sh4.w(textView2, i3, uleVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((fj6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = fj6.a0;
            addView(textView2, euh.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = y69.j(context, 0);
            boolean z5 = fj6.a0;
            addView(j, euh.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            ane.X(textView3, yle.u6, uleVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (fj6.a0) {
                j.addView(textView3, euh.l(0.0f, -2, -2));
                j.addView(textView2, euh.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, euh.l(1.0f, -2, -2));
                j.addView(textView3, euh.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            ane.X(textView4, i3, uleVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((fj6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = fj6.a0;
            addView(textView4, euh.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = fj6.a0;
            addView(textView2, euh.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        ic9 ic9Var = new ic9(R.raw.download_arrow, nm.M(f), nm.M(f), true, null);
        this.O = ic9Var;
        lc9 lc9Var = new lc9(context);
        this.f = lc9Var;
        lc9Var.setAnimation(ic9Var);
        lc9Var.setVisibility(4);
        int i4 = yle.ri;
        ane.s(lc9Var, i4, uleVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = fj6.a0;
        if (i == 1) {
            addView(lc9Var, euh.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(lc9Var, euh.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        mn mnVar = new mn(context);
        this.e = mnVar;
        ane.X(mnVar, yle.u6, uleVar);
        mnVar.setLines(1);
        mnVar.setMaxLines(1);
        mnVar.setSingleLine(true);
        mnVar.setEllipsize(truncateAt);
        mnVar.setGravity((fj6.a0 ? 5 : 3) | 16);
        ex7.i(mnVar);
        if (i == 1) {
            mnVar.setTextSize(1, 13.0f);
            boolean z9 = fj6.a0;
            addView(mnVar, euh.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            mnVar.setTextSize(1, 13.0f);
            boolean z10 = fj6.a0;
            addView(mnVar, euh.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        mb6 mb6Var = new mb6(context);
        this.h = mb6Var;
        mb6Var.setProgressColor(yle.u0(i4, uleVar));
        boolean z11 = fj6.a0;
        addView(mb6Var, euh.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.n = ki2Var;
        ki2Var.setVisibility(4);
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(2);
        boolean z12 = fj6.a0;
        if (i == 1) {
            addView(ki2Var, euh.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(ki2Var, euh.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dt3(), 0, 1, 0);
        }
    }

    @Override // zt3
    public final void H(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override // zt3
    public final void T(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(nm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, yle.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        ki2 ki2Var = this.n;
        if (ki2Var.getVisibility() != 0) {
            ki2Var.setVisibility(0);
        }
        ki2Var.a(z, z2);
    }

    public final void c(dc7 dc7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        dc7 dc7Var2 = this.I;
        boolean z2 = (dc7Var2 == null || dc7Var == null || dc7Var2.j1() == dc7Var.j1()) ? false : true;
        this.x = z;
        this.I = dc7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = dc7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        od0 od0Var = this.b;
        if (I0 != null) {
            if (dc7Var.W3()) {
                str = null;
                for (int i = 0; i < I0.attributes.size(); i++) {
                    u0c u0cVar = I0.attributes.get(i);
                    if ((u0cVar instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = u0cVar.performer) != null && str3.length() != 0) || ((str4 = u0cVar.title) != null && str4.length() != 0))) {
                        str = dc7Var.B1(true) + " - " + dc7Var.D1(true);
                    }
                }
            } else {
                str = null;
            }
            String D = (dc7.Z4(dc7Var.k) || (dc7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || dc7.G3(I0, false)) ? null : pg4.D(I0);
            if (TextUtils.isEmpty(D) && (str2 = I0.mime_type) != null) {
                D = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? dc7.G3(I0, false) ? fj6.M0(2131753924, null) : fj6.M0(2131753886, null) : I0.mime_type.startsWith("image") ? dc7.G3(I0, false) ? fj6.M0(2131753924, null) : fj6.M0(2131753901, null) : I0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? fj6.M0(2131753935, null) : fj6.M0(2131753928, null);
            }
            String str5 = str == null ? D : str;
            ArrayList arrayList = dc7Var.b2;
            ule uleVar = this.P;
            CharSequence z1 = nm.z1(str5, arrayList, uleVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(nm.p1(D, false));
            int lastIndexOf = D.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? D.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize y = pg4.y(I0.thumbs, ex7.q5, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if ((y2 instanceof TLRPC.TL_photoSizeEmpty) || y2 == null) {
                od0Var.setVisibility(4);
                od0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                od0Var.getImageReceiver().J0 = y == null;
                od0Var.getImageReceiver().K0 = y == null;
                od0Var.setVisibility(0);
                BitmapDrawable bitmapDrawable = dc7Var.I1;
                od0 od0Var2 = this.b;
                if (bitmapDrawable != null) {
                    od0Var2.l(au5.c(y, I0), "40_40", null, null, dc7Var.I1, null, 1, dc7Var);
                } else {
                    od0Var2.h(1, 0L, au5.c(y, I0), au5.c(y2, I0), dc7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (dc7Var.C2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = nm.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, uleVar);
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
            od0Var.setVisibility(4);
            od0Var.setImageBitmap(null);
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
            imageView.setImageResource(nm.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        od0 od0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    od0Var.setImageBitmap(null);
                    od0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            wo2 K = yle.K(nm.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = yle.ha;
                i3 = yle.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = yle.fa;
                i3 = yle.ca;
            } else if (i == R.drawable.files_music) {
                i2 = yle.ea;
                i3 = yle.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = yle.da;
                i3 = yle.ca;
            } else {
                i2 = yle.jj;
                i3 = yle.ij;
            }
            ule uleVar = this.P;
            yle.A1(K, yle.u0(i2, uleVar), false);
            yle.A1(K, yle.u0(i3, uleVar), true);
            od0Var.setImageDrawable(K);
        } else if (b != 3) {
            od0Var.p(str4, "42_42", null);
        }
        od0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - nm.M(12.0f)) - yle.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - yle.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (yle.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (yle.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = yle.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, yle.W0.getIntrinsicHeight() + measuredHeight);
        yle.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String o;
        dc7 dc7Var = this.I;
        if (dc7Var == null || dc7Var.I0() == null) {
            return;
        }
        dc7 dc7Var2 = this.I;
        long j = dc7Var2.k.date * 1000;
        long j2 = this.R;
        if (j2 == 0) {
            o = nm.j0(dc7Var2.I0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            o = zt6.o(nm.j0(j2, false, false), " / ", nm.j0(this.I.I0().size, false, false));
        }
        byte b = this.L;
        mn mnVar = this.e;
        if (b == 2) {
            mnVar.setText(new SpannableStringBuilder().append((CharSequence) o).append(' ').append((CharSequence) this.M).append(' ').append(vl4.c(this.I, true, 2, mnVar.getPaint())));
            this.r.setText(fj6.e1(this.I.k.date));
            return;
        }
        mnVar.setText(o + ", " + fj6.a0("formatDateAtTime", null, 2131742094, fj6.D0().B0().format(new Date(j)), fj6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) i63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        dc7 dc7Var = this.I;
        int i = this.y;
        mb6 mb6Var = this.h;
        lc9 lc9Var = this.f;
        mn mnVar = this.e;
        if (dc7Var == null || dc7Var.k.media == null) {
            this.J = false;
            this.K = true;
            mb6Var.setVisibility(4);
            mb6Var.a(false, 0.0f);
            lc9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = nm.M(fj6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = nm.M(fj6.a0 ? 72.0f : 8.0f);
                mnVar.requestLayout();
            }
            bu3.q(i).v(this);
            return;
        }
        this.K = false;
        if (dc7Var.y0 || dc7Var.z0 || !this.w) {
            lc9Var.setVisibility(4);
            mb6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = nm.M(fj6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = nm.M(fj6.a0 ? 72.0f : 8.0f);
                mnVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            bu3.q(i).v(this);
            return;
        }
        String t = pg4.t(null, dc7Var.I0());
        bu3.q(i).a(t, this.I, this);
        this.J = pg4.I(i).V(t);
        lc9Var.setVisibility(0);
        int i2 = this.J ? 15 : 0;
        ic9 ic9Var = this.O;
        ic9Var.L(i2);
        ic9Var.h = true;
        if (z) {
            lc9Var.d();
        } else {
            ic9Var.I(this.J ? 15 : 0);
            lc9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = nm.M(fj6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = nm.M(fj6.a0 ? 86.0f : 8.0f);
            mnVar.requestLayout();
        }
        if (!this.J) {
            mb6Var.setVisibility(4);
            return;
        }
        mb6Var.setVisibility(0);
        Float s = zt5.z().s(t);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        mb6Var.a(false, s.floatValue());
    }

    public cg0 getImageView() {
        return this.b;
    }

    public dc7 getMessage() {
        return this.I;
    }

    @Override // zt3
    public int getObserverTag() {
        return this.H;
    }

    @Override // zt3
    public final void j(long j, long j2) {
        mb6 mb6Var = this.h;
        if (mb6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        mb6Var.a(true, Math.min(1.0f, j / j2));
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
        bu3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ki2 ki2Var = this.n;
        if (ki2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ki2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - nm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = y69.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                mn mnVar = this.e;
                mnVar.layout(mnVar.getLeft(), mnVar.getTop() + measuredHeight, mnVar.getRight(), mnVar.getBottom() + measuredHeight);
                lc9 lc9Var = this.f;
                lc9Var.layout(lc9Var.getLeft(), lc9Var.getTop() + measuredHeight, lc9Var.getRight(), lc9Var.getBottom() + measuredHeight);
                mb6 mb6Var = this.h;
                mb6Var.layout(mb6Var.getLeft(), (getMeasuredHeight() - mb6Var.getMeasuredHeight()) - (this.x ? 1 : 0), mb6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + nm.M(34.0f) + (this.x ? 1 : 0);
        if (this.N != null && (textView = this.s) != null && this.I.C2()) {
            this.U = true;
            textView.setText(nm.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.U = false;
            measuredHeight = y69.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(lp4 lp4Var) {
        this.Q = lp4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        od0 od0Var = this.b;
        if (endsWith) {
            od0Var.p("vthumb://0:".concat(str), null, null);
            od0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            od0Var.setVisibility(8);
        } else {
            od0Var.p("thumb://0:".concat(str), null, null);
            od0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(bw6 bw6Var) {
        String str;
        String str2 = bw6Var.c;
        int i = bw6Var.C;
        od0 od0Var = this.b;
        if (str2 != null) {
            od0Var.p(str2, null, yle.L4);
            str = bw6Var.c;
        } else if (bw6Var.I != null) {
            if (bw6Var.b) {
                od0Var.r();
                od0Var.p("vthumb://" + i + ":" + bw6Var.I, null, yle.L4);
            } else {
                od0Var.s(bw6Var.J, bw6Var.K, true);
                od0Var.p("thumb://" + i + ":" + bw6Var.I, null, yle.L4);
            }
            str = bw6Var.I;
        } else {
            od0Var.setImageDrawable(yle.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        pg4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (bw6Var.F != 0 && bw6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(bw6Var.F + "x" + bw6Var.G);
        }
        if (bw6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(nm.h0(bw6Var.E, false, false));
        }
        if (bw6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(nm.j0(bw6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(fj6.D0().y0().format(bw6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.h.setProgressColor(yle.u0(yle.ri, this.P));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }
}
