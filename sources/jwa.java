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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jwa extends FrameLayout implements c6c, zv3 {
    public final int H;
    public ug7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final bi9 O;
    public final f6c P;
    public js4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final gd0 b;
    public final TextView c;
    public final TextView d;
    public final bn e;
    public final ei9 f;
    public final kg6 h;
    public final ck2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public jwa(int i, f6c f6cVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = ztc.w0;
        this.y = i2;
        this.V = 1.0f;
        this.P = f6cVar;
        this.L = i;
        this.H = bw3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = on6.a0;
        if (i == 1) {
            addView(imageView, zdf.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, zdf.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        nk4.w(textView, j6c.kj, f6cVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = on6.a0;
        if (i == 1) {
            addView(textView, zdf.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, zdf.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        gd0 gd0Var = new gd0((byte) 9, context, this);
        this.b = gd0Var;
        gd0Var.setRoundRadius(cm.M(4.0f));
        boolean z3 = on6.a0;
        if (i == 1) {
            addView(gd0Var, zdf.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(gd0Var, zdf.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = j6c.A6;
        nk4.w(textView2, i3, f6cVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((on6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = on6.a0;
            addView(textView2, zdf.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout k = le9.k(context, 0);
            boolean z5 = on6.a0;
            addView(k, zdf.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            m7c.X(textView3, j6c.u6, f6cVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (on6.a0) {
                k.addView(textView3, zdf.l(0.0f, -2, -2));
                k.addView(textView2, zdf.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                k.addView(textView2, zdf.l(1.0f, -2, -2));
                k.addView(textView3, zdf.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            m7c.X(textView4, i3, f6cVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((on6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = on6.a0;
            addView(textView4, zdf.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = on6.a0;
            addView(textView2, zdf.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        bi9 bi9Var = new bi9(R.raw.download_arrow, cm.M(f), cm.M(f), true, null);
        this.O = bi9Var;
        ei9 ei9Var = new ei9(context);
        this.f = ei9Var;
        ei9Var.setAnimation(bi9Var);
        ei9Var.setVisibility(4);
        int i4 = j6c.ri;
        m7c.s(ei9Var, i4, f6cVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = on6.a0;
        if (i == 1) {
            addView(ei9Var, zdf.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(ei9Var, zdf.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        bn bnVar = new bn(context);
        this.e = bnVar;
        m7c.X(bnVar, j6c.u6, f6cVar);
        bnVar.setLines(1);
        bnVar.setMaxLines(1);
        bnVar.setSingleLine(true);
        bnVar.setEllipsize(truncateAt);
        bnVar.setGravity((on6.a0 ? 5 : 3) | 16);
        v18.i(bnVar);
        if (i == 1) {
            bnVar.setTextSize(1, 13.0f);
            boolean z9 = on6.a0;
            addView(bnVar, zdf.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            bnVar.setTextSize(1, 13.0f);
            boolean z10 = on6.a0;
            addView(bnVar, zdf.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        kg6 kg6Var = new kg6(context);
        this.h = kg6Var;
        kg6Var.setProgressColor(j6c.u0(i4, f6cVar));
        boolean z11 = on6.a0;
        addView(kg6Var, zdf.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.n = ck2Var;
        ck2Var.setVisibility(4);
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(2);
        boolean z12 = on6.a0;
        if (i == 1) {
            addView(ck2Var, zdf.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(ck2Var, zdf.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dv3(), 0, 1, 0);
        }
    }

    @Override // zv3
    public final void F(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override // zv3
    public final void S(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(cm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, j6c.T0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        ck2 ck2Var = this.n;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, z2);
    }

    public final void c(ug7 ug7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        ug7 ug7Var2 = this.I;
        boolean z2 = (ug7Var2 == null || ug7Var == null || ug7Var2.f1() == ug7Var.f1()) ? false : true;
        this.x = z;
        this.I = ug7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document F0 = ug7Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        gd0 gd0Var = this.b;
        if (F0 != null) {
            if (ug7Var.N3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = ug7Var.x1(true) + " - " + ug7Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (ug7.Q4(ug7Var.k) || (ug7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || ug7.x3(F0, false)) ? null : kj4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? ug7.x3(F0, false) ? on6.M0(2131753956, null) : on6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? ug7.x3(F0, false) ? on6.M0(2131753956, null) : on6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? on6.M0(2131753967, null) : on6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = ug7Var.a2;
            f6c f6cVar = this.P;
            CharSequence y1 = cm.y1(str5, arrayList, f6cVar);
            if (y1 != null) {
                textView.setText(y1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(cm.o1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = kj4.x(F0.thumbs, v18.q5, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                gd0Var.setVisibility(4);
                gd0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                gd0Var.getImageReceiver().J0 = x == null;
                gd0Var.getImageReceiver().K0 = x == null;
                gd0Var.setVisibility(0);
                if (ug7Var.I1 != null) {
                    gd0Var.l(qy5.c(x, F0), "40_40", null, null, ug7Var.I1, null, 1, ug7Var);
                } else {
                    gd0Var.h(1, 0L, qy5.c(x, F0), qy5.c(x2, F0), ug7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (ug7Var.v2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence y12 = cm.y1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.a2, f6cVar);
                this.N = y12;
                if (textView2 != null) {
                    textView2.setVisibility(y12 == null ? 8 : 0);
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
            gd0Var.setVisibility(4);
            gd0Var.setImageBitmap(null);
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
            imageView.setImageResource(cm.o1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        gd0 gd0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    gd0Var.setImageBitmap(null);
                    gd0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            pq2 J = j6c.J(cm.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = j6c.ha;
                i3 = j6c.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = j6c.fa;
                i3 = j6c.ca;
            } else if (i == R.drawable.files_music) {
                i2 = j6c.ea;
                i3 = j6c.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = j6c.da;
                i3 = j6c.ca;
            } else {
                i2 = j6c.jj;
                i3 = j6c.ij;
            }
            f6c f6cVar = this.P;
            j6c.z1(J, j6c.u0(i2, f6cVar), false);
            j6c.z1(J, j6c.u0(i3, f6cVar), true);
            gd0Var.setImageDrawable(J);
        } else if (b != 3) {
            gd0Var.p(str4, "42_42", null);
        }
        gd0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - cm.M(12.0f)) - j6c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - j6c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (j6c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (j6c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = j6c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, j6c.W0.getIntrinsicHeight() + measuredHeight);
        j6c.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String m;
        ug7 ug7Var = this.I;
        if (ug7Var == null || ug7Var.F0() == null) {
            return;
        }
        ug7 ug7Var2 = this.I;
        long j = ug7Var2.k.date * 1000;
        long j2 = this.R;
        if (j2 == 0) {
            m = cm.j0(ug7Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            m = ny6.m(cm.j0(j2, false, false), " / ", cm.j0(this.I.F0().size, false, false));
        }
        byte b = this.L;
        bn bnVar = this.e;
        if (b == 2) {
            bnVar.setText(new SpannableStringBuilder().append((CharSequence) m).append(' ').append((CharSequence) this.M).append(' ').append(po4.c(this.I, true, 2, bnVar.getPaint())));
            this.r.setText(on6.e1(this.I.k.date));
            return;
        }
        bnVar.setText(m + ", " + on6.a0("formatDateAtTime", null, 2131742202, on6.D0().B0().format(new Date(j)), on6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) i83.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        ug7 ug7Var = this.I;
        int i = this.y;
        kg6 kg6Var = this.h;
        ei9 ei9Var = this.f;
        bn bnVar = this.e;
        if (ug7Var == null || ug7Var.k.media == null) {
            this.J = false;
            this.K = true;
            kg6Var.setVisibility(4);
            kg6Var.a(false, 0.0f);
            ei9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bnVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = cm.M(on6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = cm.M(on6.a0 ? 72.0f : 8.0f);
                bnVar.requestLayout();
            }
            bw3.q(i).v(this);
            return;
        }
        this.K = false;
        if (ug7Var.y0 || ug7Var.z0 || !this.w) {
            ei9Var.setVisibility(4);
            kg6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bnVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = cm.M(on6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = cm.M(on6.a0 ? 72.0f : 8.0f);
                bnVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            bw3.q(i).v(this);
            return;
        }
        String s = kj4.s(null, ug7Var.F0());
        bw3.q(i).a(s, this.I, this);
        this.J = kj4.H(i).U(s);
        ei9Var.setVisibility(0);
        int i2 = this.J ? 15 : 0;
        bi9 bi9Var = this.O;
        bi9Var.L(i2);
        bi9Var.h = true;
        if (z) {
            ei9Var.d();
        } else {
            bi9Var.I(this.J ? 15 : 0);
            ei9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bnVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = cm.M(on6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = cm.M(on6.a0 ? 86.0f : 8.0f);
            bnVar.requestLayout();
        }
        if (!this.J) {
            kg6Var.setVisibility(4);
            return;
        }
        kg6Var.setVisibility(0);
        Float s2 = py5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        kg6Var.a(false, s2.floatValue());
    }

    public xf0 getImageView() {
        return this.b;
    }

    public ug7 getMessage() {
        return this.I;
    }

    @Override // zv3
    public int getObserverTag() {
        return this.H;
    }

    @Override // zv3
    public final void i(long j, long j2) {
        kg6 kg6Var = this.h;
        if (kg6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        kg6Var.a(true, Math.min(1.0f, j / j2));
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
        bw3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ck2 ck2Var = this.n;
        if (ck2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ck2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - cm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = le9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                bn bnVar = this.e;
                bnVar.layout(bnVar.getLeft(), bnVar.getTop() + measuredHeight, bnVar.getRight(), bnVar.getBottom() + measuredHeight);
                ei9 ei9Var = this.f;
                ei9Var.layout(ei9Var.getLeft(), ei9Var.getTop() + measuredHeight, ei9Var.getRight(), ei9Var.getBottom() + measuredHeight);
                kg6 kg6Var = this.h;
                kg6Var.layout(kg6Var.getLeft(), (getMeasuredHeight() - kg6Var.getMeasuredHeight()) - (this.x ? 1 : 0), kg6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + cm.M(34.0f) + (this.x ? 1 : 0);
        if (this.N != null && (textView = this.s) != null && this.I.v2()) {
            this.U = true;
            textView.setText(cm.R(this.N, (String) this.I.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.U = false;
            measuredHeight = le9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(js4 js4Var) {
        this.Q = js4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        gd0 gd0Var = this.b;
        if (endsWith) {
            gd0Var.p("vthumb://0:".concat(str), null, null);
            gd0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            gd0Var.setVisibility(8);
        } else {
            gd0Var.p("thumb://0:".concat(str), null, null);
            gd0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(p07 p07Var) {
        String str;
        String str2 = p07Var.c;
        int i = p07Var.C;
        gd0 gd0Var = this.b;
        if (str2 != null) {
            gd0Var.p(str2, null, j6c.L4);
            str = p07Var.c;
        } else if (p07Var.I != null) {
            if (p07Var.b) {
                gd0Var.r();
                gd0Var.p("vthumb://" + i + ":" + p07Var.I, null, j6c.L4);
            } else {
                gd0Var.s(p07Var.J, p07Var.K, true);
                gd0Var.p("thumb://" + i + ":" + p07Var.I, null, j6c.L4);
            }
            str = p07Var.I;
        } else {
            gd0Var.setImageDrawable(j6c.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        kj4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (p07Var.F != 0 && p07Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(p07Var.F + "x" + p07Var.G);
        }
        if (p07Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cm.h0(p07Var.E, false, false));
        }
        if (p07Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cm.j0(p07Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(on6.D0().y0().format(p07Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.h.setProgressColor(j6c.u0(j6c.ri, this.P));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
