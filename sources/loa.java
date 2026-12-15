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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class loa extends FrameLayout implements zxb, jt3 {
    public final int E;
    public db7 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final gb9 L;
    public final cyb M;
    public ro4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final vc0 b;
    public final TextView c;
    public final TextView d;
    public final an e;
    public final jb9 f;
    public final gb6 h;
    public final yi2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public loa(int i, cyb cybVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = ilc.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = cybVar;
        this.I = i;
        this.E = lt3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = ki6.a0;
        if (i == 1) {
            addView(imageView, l3f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, l3f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        zu2.s(textView, gyb.kj, cybVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = ki6.a0;
        if (i == 1) {
            addView(textView, l3f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, l3f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        vc0 vc0Var = new vc0((byte) 9, context, this);
        this.b = vc0Var;
        vc0Var.setRoundRadius(bm.M(4.0f));
        boolean z3 = ki6.a0;
        if (i == 1) {
            addView(vc0Var, l3f.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(vc0Var, l3f.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = gyb.A6;
        zu2.s(textView2, i3, cybVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = ki6.a0;
            addView(textView2, l3f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout i4 = ss9.i(context, 0);
            boolean z5 = ki6.a0;
            addView(i4, l3f.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            izb.X(textView3, gyb.u6, cybVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (ki6.a0) {
                i4.addView(textView3, l3f.l(0.0f, -2, -2));
                i4.addView(textView2, l3f.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                i4.addView(textView2, l3f.l(1.0f, -2, -2));
                i4.addView(textView3, l3f.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            izb.X(textView4, i3, cybVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((ki6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = ki6.a0;
            addView(textView4, l3f.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = ki6.a0;
            addView(textView2, l3f.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        gb9 gb9Var = new gb9(R.raw.download_arrow, bm.M(f), bm.M(f), true, null);
        this.L = gb9Var;
        jb9 jb9Var = new jb9(context);
        this.f = jb9Var;
        jb9Var.setAnimation(gb9Var);
        jb9Var.setVisibility(4);
        int i5 = gyb.ri;
        izb.s(jb9Var, i5, cybVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = ki6.a0;
        if (i == 1) {
            addView(jb9Var, l3f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(jb9Var, l3f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        an anVar = new an(context);
        this.e = anVar;
        izb.X(anVar, gyb.u6, cybVar);
        anVar.setLines(1);
        anVar.setMaxLines(1);
        anVar.setSingleLine(true);
        anVar.setEllipsize(truncateAt);
        anVar.setGravity((ki6.a0 ? 5 : 3) | 16);
        uv7.i(anVar);
        if (i == 1) {
            anVar.setTextSize(1, 13.0f);
            boolean z9 = ki6.a0;
            addView(anVar, l3f.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            anVar.setTextSize(1, 13.0f);
            boolean z10 = ki6.a0;
            addView(anVar, l3f.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        gb6 gb6Var = new gb6(context);
        this.h = gb6Var;
        gb6Var.setProgressColor(gyb.u0(i5, cybVar));
        boolean z11 = ki6.a0;
        addView(gb6Var, l3f.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        yi2 yi2Var = new yi2(21, cybVar, context);
        this.n = yi2Var;
        yi2Var.setVisibility(4);
        yi2Var.b(-1, gyb.X5, gyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(2);
        boolean z12 = ki6.a0;
        if (i == 1) {
            addView(yi2Var, l3f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(yi2Var, l3f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ns3(), 0, 1, 0);
        }
    }

    @Override // jt3
    public final void C(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // jt3
    public final void O(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(bm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, gyb.T0(this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        yi2 yi2Var = this.n;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, z2);
    }

    public final void c(db7 db7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        db7 db7Var2 = this.F;
        boolean z2 = (db7Var2 == null || db7Var == null || db7Var2.f1() == db7Var.f1()) ? false : true;
        this.x = z;
        this.F = db7Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = db7Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        vc0 vc0Var = this.b;
        if (F0 != null) {
            if (db7Var.K3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = db7Var.x1(true) + " - " + db7Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (db7.N4(db7Var.k) || (db7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || db7.u3(F0, false)) ? null : xf4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? db7.u3(F0, false) ? ki6.M0(2131753956, null) : ki6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? db7.u3(F0, false) ? ki6.M0(2131753956, null) : ki6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? ki6.M0(2131753967, null) : ki6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = db7Var.a2;
            cyb cybVar = this.M;
            CharSequence y1 = bm.y1(str5, arrayList, cybVar);
            if (y1 != null) {
                textView.setText(y1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(bm.o1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = xf4.x(F0.thumbs, uv7.q5, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                vc0Var.setVisibility(4);
                vc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                vc0Var.getImageReceiver().G0 = x == null;
                vc0Var.getImageReceiver().H0 = x == null;
                vc0Var.setVisibility(0);
                if (db7Var.I1 != null) {
                    vc0Var.l(vt5.c(x, F0), "40_40", null, null, db7Var.I1, null, 1, db7Var);
                } else {
                    vc0Var.h(1, 0L, vt5.c(x, F0), vt5.c(x2, F0), db7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (db7Var.s2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence y12 = bm.y1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, cybVar);
                this.K = y12;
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
            vc0Var.setVisibility(4);
            vc0Var.setImageBitmap(null);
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
            imageView.setImageResource(bm.o1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        vc0 vc0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    vc0Var.setImageBitmap(null);
                    vc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            lp2 J = gyb.J(bm.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = gyb.ha;
                i3 = gyb.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = gyb.fa;
                i3 = gyb.ca;
            } else if (i == R.drawable.files_music) {
                i2 = gyb.ea;
                i3 = gyb.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = gyb.da;
                i3 = gyb.ca;
            } else {
                i2 = gyb.jj;
                i3 = gyb.ij;
            }
            cyb cybVar = this.M;
            gyb.z1(J, gyb.u0(i2, cybVar), false);
            gyb.z1(J, gyb.u0(i3, cybVar), true);
            vc0Var.setImageDrawable(J);
        } else if (b != 3) {
            vc0Var.p(str4, "42_42", null);
        }
        vc0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - bm.M(12.0f)) - gyb.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - gyb.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (gyb.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (gyb.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = gyb.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, gyb.W0.getIntrinsicHeight() + measuredHeight);
        gyb.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String x;
        db7 db7Var = this.F;
        if (db7Var == null || db7Var.F0() == null) {
            return;
        }
        db7 db7Var2 = this.F;
        long j = db7Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            x = bm.j0(db7Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            x = jo4.x(bm.j0(j2, false, false), " / ", bm.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        an anVar = this.e;
        if (b == 2) {
            anVar.setText(new SpannableStringBuilder().append((CharSequence) x).append(' ').append((CharSequence) this.J).append(' ').append(zk4.c(this.F, true, 2, anVar.getPaint())));
            this.r.setText(ki6.e1(this.F.k.date));
            return;
        }
        anVar.setText(x + ", " + ki6.a0("formatDateAtTime", null, 2131742240, ki6.D0().B0().format(new Date(j)), ki6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) f73.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        db7 db7Var = this.F;
        int i = this.y;
        gb6 gb6Var = this.h;
        jb9 jb9Var = this.f;
        an anVar = this.e;
        if (db7Var == null || db7Var.k.media == null) {
            this.G = false;
            this.H = true;
            gb6Var.setVisibility(4);
            gb6Var.a(false, 0.0f);
            jb9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) anVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = bm.M(ki6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = bm.M(ki6.a0 ? 72.0f : 8.0f);
                anVar.requestLayout();
            }
            lt3.q(i).v(this);
            return;
        }
        this.H = false;
        if (db7Var.y0 || db7Var.z0 || !this.w) {
            jb9Var.setVisibility(4);
            gb6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) anVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = bm.M(ki6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = bm.M(ki6.a0 ? 72.0f : 8.0f);
                anVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            lt3.q(i).v(this);
            return;
        }
        String s = xf4.s(null, db7Var.F0());
        lt3.q(i).a(s, this.F, this);
        this.G = xf4.H(i).U(s);
        jb9Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        gb9 gb9Var = this.L;
        gb9Var.L(i2);
        gb9Var.h = true;
        if (z) {
            jb9Var.d();
        } else {
            gb9Var.I(this.G ? 15 : 0);
            jb9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) anVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = bm.M(ki6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = bm.M(ki6.a0 ? 86.0f : 8.0f);
            anVar.requestLayout();
        }
        if (!this.G) {
            gb6Var.setVisibility(4);
            return;
        }
        gb6Var.setVisibility(0);
        Float s2 = ut5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        gb6Var.a(false, s2.floatValue());
    }

    public mf0 getImageView() {
        return this.b;
    }

    public db7 getMessage() {
        return this.F;
    }

    @Override // jt3
    public int getObserverTag() {
        return this.E;
    }

    @Override // jt3
    public final void i(long j, long j2) {
        gb6 gb6Var = this.h;
        if (gb6Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        gb6Var.a(true, Math.min(1.0f, j / j2));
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
        lt3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yi2 yi2Var = this.n;
        if (yi2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(yi2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - bm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = ss9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                an anVar = this.e;
                anVar.layout(anVar.getLeft(), anVar.getTop() + measuredHeight, anVar.getRight(), anVar.getBottom() + measuredHeight);
                jb9 jb9Var = this.f;
                jb9Var.layout(jb9Var.getLeft(), jb9Var.getTop() + measuredHeight, jb9Var.getRight(), jb9Var.getBottom() + measuredHeight);
                gb6 gb6Var = this.h;
                gb6Var.layout(gb6Var.getLeft(), (getMeasuredHeight() - gb6Var.getMeasuredHeight()) - (this.x ? 1 : 0), gb6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + bm.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.s2()) {
            this.R = true;
            textView.setText(bm.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = ss9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(ro4 ro4Var) {
        this.N = ro4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        vc0 vc0Var = this.b;
        if (endsWith) {
            vc0Var.p("vthumb://0:".concat(str), null, null);
            vc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            vc0Var.setVisibility(8);
        } else {
            vc0Var.p("thumb://0:".concat(str), null, null);
            vc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(wu6 wu6Var) {
        String str;
        String str2 = wu6Var.c;
        int i = wu6Var.C;
        vc0 vc0Var = this.b;
        if (str2 != null) {
            vc0Var.p(str2, null, gyb.L4);
            str = wu6Var.c;
        } else if (wu6Var.I != null) {
            if (wu6Var.b) {
                vc0Var.r();
                vc0Var.p("vthumb://" + i + ":" + wu6Var.I, null, gyb.L4);
            } else {
                vc0Var.s(wu6Var.J, wu6Var.K, true);
                vc0Var.p("thumb://" + i + ":" + wu6Var.I, null, gyb.L4);
            }
            str = wu6Var.I;
        } else {
            vc0Var.setImageDrawable(gyb.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        xf4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (wu6Var.F != 0 && wu6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(wu6Var.F + "x" + wu6Var.G);
        }
        if (wu6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(bm.h0(wu6Var.E, false, false));
        }
        if (wu6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(bm.j0(wu6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(ki6.D0().y0().format(wu6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.h.setProgressColor(gyb.u0(gyb.ri, this.M));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // jt3
    public final void m(long j, long j2) {
    }
}
