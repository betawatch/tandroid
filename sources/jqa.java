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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jqa extends FrameLayout implements h0c, mt3 {
    public final int E;
    public fc7 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final cd9 L;
    public final k0c M;
    public po4 N;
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
    public final fd9 f;
    public final sb6 h;
    public final yi2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public jqa(int i, k0c k0cVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = znc.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = k0cVar;
        this.I = i;
        this.E = ot3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = wi6.a0;
        if (i == 1) {
            addView(imageView, n6f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, n6f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        xu2.s(textView, p0c.kj, k0cVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = wi6.a0;
        if (i == 1) {
            addView(textView, n6f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, n6f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        vc0 vc0Var = new vc0((byte) 9, context, this);
        this.b = vc0Var;
        vc0Var.setRoundRadius(bm.M(4.0f));
        boolean z3 = wi6.a0;
        if (i == 1) {
            addView(vc0Var, n6f.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(vc0Var, n6f.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = p0c.A6;
        xu2.s(textView2, i3, k0cVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((wi6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = wi6.a0;
            addView(textView2, n6f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout i4 = nu9.i(context, 0);
            boolean z5 = wi6.a0;
            addView(i4, n6f.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            r1c.X(textView3, p0c.u6, k0cVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (wi6.a0) {
                i4.addView(textView3, n6f.l(0.0f, -2, -2));
                i4.addView(textView2, n6f.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                i4.addView(textView2, n6f.l(1.0f, -2, -2));
                i4.addView(textView3, n6f.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            r1c.X(textView4, i3, k0cVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((wi6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = wi6.a0;
            addView(textView4, n6f.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = wi6.a0;
            addView(textView2, n6f.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        cd9 cd9Var = new cd9(R.raw.download_arrow, bm.M(f), bm.M(f), true, null);
        this.L = cd9Var;
        fd9 fd9Var = new fd9(context);
        this.f = fd9Var;
        fd9Var.setAnimation(cd9Var);
        fd9Var.setVisibility(4);
        int i5 = p0c.ri;
        r1c.s(fd9Var, i5, k0cVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = wi6.a0;
        if (i == 1) {
            addView(fd9Var, n6f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(fd9Var, n6f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        an anVar = new an(context);
        this.e = anVar;
        r1c.X(anVar, p0c.u6, k0cVar);
        anVar.setLines(1);
        anVar.setMaxLines(1);
        anVar.setSingleLine(true);
        anVar.setEllipsize(truncateAt);
        anVar.setGravity((wi6.a0 ? 5 : 3) | 16);
        xw7.i(anVar);
        if (i == 1) {
            anVar.setTextSize(1, 13.0f);
            boolean z9 = wi6.a0;
            addView(anVar, n6f.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            anVar.setTextSize(1, 13.0f);
            boolean z10 = wi6.a0;
            addView(anVar, n6f.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        sb6 sb6Var = new sb6(context);
        this.h = sb6Var;
        sb6Var.setProgressColor(p0c.u0(i5, k0cVar));
        boolean z11 = wi6.a0;
        addView(sb6Var, n6f.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        yi2 yi2Var = new yi2(21, k0cVar, context);
        this.n = yi2Var;
        yi2Var.setVisibility(4);
        yi2Var.b(-1, p0c.X5, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(2);
        boolean z12 = wi6.a0;
        if (i == 1) {
            addView(yi2Var, n6f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(yi2Var, n6f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new qs3(), 0, 1, 0);
        }
    }

    @Override // mt3
    public final void C(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // mt3
    public final void N(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(bm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, p0c.U0(this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        yi2 yi2Var = this.n;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, z2);
    }

    public final void c(fc7 fc7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        fc7 fc7Var2 = this.F;
        boolean z2 = (fc7Var2 == null || fc7Var == null || fc7Var2.i1() == fc7Var.i1()) ? false : true;
        this.x = z;
        this.F = fc7Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document I0 = fc7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        vc0 vc0Var = this.b;
        if (I0 != null) {
            if (fc7Var.S3()) {
                str = null;
                for (int i = 0; i < I0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = fc7Var.A1(true) + " - " + fc7Var.C1(true);
                    }
                }
            } else {
                str = null;
            }
            String D = (fc7.V4(fc7Var.k) || (fc7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || fc7.C3(I0, false)) ? null : uf4.D(I0);
            if (TextUtils.isEmpty(D) && (str2 = I0.mime_type) != null) {
                D = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? fc7.C3(I0, false) ? wi6.M0(2131753956, null) : wi6.M0(2131753918, null) : I0.mime_type.startsWith("image") ? fc7.C3(I0, false) ? wi6.M0(2131753956, null) : wi6.M0(2131753933, null) : I0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? wi6.M0(2131753967, null) : wi6.M0(2131753960, null);
            }
            String str5 = str == null ? D : str;
            ArrayList arrayList = fc7Var.b2;
            k0c k0cVar = this.M;
            CharSequence z1 = bm.z1(str5, arrayList, k0cVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(bm.p1(D, false));
            int lastIndexOf = D.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? D.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize y = uf4.y(I0.thumbs, xw7.q5, false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if ((y2 instanceof TLRPC.TL_photoSizeEmpty) || y2 == null) {
                vc0Var.setVisibility(4);
                vc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                vc0Var.getImageReceiver().G0 = y == null;
                vc0Var.getImageReceiver().H0 = y == null;
                vc0Var.setVisibility(0);
                BitmapDrawable bitmapDrawable = fc7Var.I1;
                vc0 vc0Var2 = this.b;
                if (bitmapDrawable != null) {
                    vc0Var2.l(gu5.c(y, I0), "40_40", null, null, fc7Var.I1, null, 1, fc7Var);
                } else {
                    vc0Var2.i(1, 0L, gu5.c(y, I0), gu5.c(y2, I0), fc7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (fc7Var.w2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence z12 = bm.z1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.b2, k0cVar);
                this.K = z12;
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
            imageView.setImageResource(bm.p1(str, false));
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
            jp2 K = p0c.K(bm.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = p0c.ha;
                i3 = p0c.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = p0c.fa;
                i3 = p0c.ca;
            } else if (i == R.drawable.files_music) {
                i2 = p0c.ea;
                i3 = p0c.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = p0c.da;
                i3 = p0c.ca;
            } else {
                i2 = p0c.jj;
                i3 = p0c.ij;
            }
            k0c k0cVar = this.M;
            p0c.z1(K, p0c.u0(i2, k0cVar), false);
            p0c.z1(K, p0c.u0(i3, k0cVar), true);
            vc0Var.setImageDrawable(K);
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
        int measuredWidth = (getMeasuredWidth() - bm.M(12.0f)) - p0c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - p0c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (p0c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (p0c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = p0c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, p0c.W0.getIntrinsicHeight() + measuredHeight);
        p0c.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String x;
        fc7 fc7Var = this.F;
        if (fc7Var == null || fc7Var.I0() == null) {
            return;
        }
        fc7 fc7Var2 = this.F;
        long j = fc7Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            x = bm.j0(fc7Var2.I0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            x = ho4.x(bm.j0(j2, false, false), " / ", bm.j0(this.F.I0().size, false, false));
        }
        byte b = this.I;
        an anVar = this.e;
        if (b == 2) {
            anVar.setText(new SpannableStringBuilder().append((CharSequence) x).append(' ').append((CharSequence) this.J).append(' ').append(vk4.c(this.F, true, 2, anVar.getPaint())));
            this.r.setText(wi6.e1(this.F.k.date));
            return;
        }
        anVar.setText(x + ", " + wi6.a0("formatDateAtTime", null, 2131742157, wi6.D0().B0().format(new Date(j)), wi6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) a73.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        fc7 fc7Var = this.F;
        int i = this.y;
        sb6 sb6Var = this.h;
        fd9 fd9Var = this.f;
        an anVar = this.e;
        if (fc7Var == null || fc7Var.k.media == null) {
            this.G = false;
            this.H = true;
            sb6Var.setVisibility(4);
            sb6Var.a(false, 0.0f);
            fd9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) anVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = bm.M(wi6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = bm.M(wi6.a0 ? 72.0f : 8.0f);
                anVar.requestLayout();
            }
            ot3.q(i).v(this);
            return;
        }
        this.H = false;
        if (fc7Var.y0 || fc7Var.z0 || !this.w) {
            fd9Var.setVisibility(4);
            sb6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) anVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = bm.M(wi6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = bm.M(wi6.a0 ? 72.0f : 8.0f);
                anVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            ot3.q(i).v(this);
            return;
        }
        String t = uf4.t(null, fc7Var.I0());
        ot3.q(i).a(t, this.F, this);
        this.G = uf4.I(i).V(t);
        fd9Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        cd9 cd9Var = this.L;
        cd9Var.L(i2);
        cd9Var.h = true;
        if (z) {
            fd9Var.d();
        } else {
            cd9Var.I(this.G ? 15 : 0);
            fd9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) anVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = bm.M(wi6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = bm.M(wi6.a0 ? 86.0f : 8.0f);
            anVar.requestLayout();
        }
        if (!this.G) {
            sb6Var.setVisibility(4);
            return;
        }
        sb6Var.setVisibility(0);
        Float s = fu5.z().s(t);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        sb6Var.a(false, s.floatValue());
    }

    public mf0 getImageView() {
        return this.b;
    }

    public fc7 getMessage() {
        return this.F;
    }

    @Override // mt3
    public int getObserverTag() {
        return this.E;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        sb6 sb6Var = this.h;
        if (sb6Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        sb6Var.a(true, Math.min(1.0f, j / j2));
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
        ot3.q(this.y).v(this);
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
                    measuredHeight = nu9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                an anVar = this.e;
                anVar.layout(anVar.getLeft(), anVar.getTop() + measuredHeight, anVar.getRight(), anVar.getBottom() + measuredHeight);
                fd9 fd9Var = this.f;
                fd9Var.layout(fd9Var.getLeft(), fd9Var.getTop() + measuredHeight, fd9Var.getRight(), fd9Var.getBottom() + measuredHeight);
                sb6 sb6Var = this.h;
                sb6Var.layout(sb6Var.getLeft(), (getMeasuredHeight() - sb6Var.getMeasuredHeight()) - (this.x ? 1 : 0), sb6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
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
        if (this.K != null && (textView = this.s) != null && this.F.w2()) {
            this.R = true;
            textView.setText(bm.R(this.K, (String) this.F.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = nu9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(po4 po4Var) {
        this.N = po4Var;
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

    public void setPhotoEntry(xv6 xv6Var) {
        String str;
        String str2 = xv6Var.c;
        int i = xv6Var.C;
        vc0 vc0Var = this.b;
        if (str2 != null) {
            vc0Var.p(str2, null, p0c.L4);
            str = xv6Var.c;
        } else if (xv6Var.I != null) {
            if (xv6Var.b) {
                vc0Var.r();
                vc0Var.p("vthumb://" + i + ":" + xv6Var.I, null, p0c.L4);
            } else {
                vc0Var.s(xv6Var.J, xv6Var.K, true);
                vc0Var.p("thumb://" + i + ":" + xv6Var.I, null, p0c.L4);
            }
            str = xv6Var.I;
        } else {
            vc0Var.setImageDrawable(p0c.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        uf4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (xv6Var.F != 0 && xv6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(xv6Var.F + "x" + xv6Var.G);
        }
        if (xv6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(bm.h0(xv6Var.E, false, false));
        }
        if (xv6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(bm.j0(xv6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(wi6.D0().y0().format(xv6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.h.setProgressColor(p0c.u0(p0c.ri, this.M));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
