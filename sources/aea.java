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
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aea extends FrameLayout implements xue, ar3 {
    public final int H;
    public n57 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final n39 O;
    public final ave P;
    public fl4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final id0 b;
    public final TextView c;
    public final TextView d;
    public final on e;
    public final p39 f;
    public final w56 h;
    public final cg2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public aea(int i, ave aveVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = yhf.w0;
        this.y = i2;
        this.V = 1.0f;
        this.P = aveVar;
        this.L = i;
        this.H = cr3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = md6.a0;
        if (i == 1) {
            addView(imageView, f2i.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, f2i.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        vd4.x(textView, eve.kj, aveVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = md6.a0;
        if (i == 1) {
            addView(textView, f2i.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, f2i.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        id0 id0Var = new id0((byte) 9, context, this);
        this.b = id0Var;
        id0Var.setRoundRadius(pm.M(4.0f));
        boolean z3 = md6.a0;
        if (i == 1) {
            addView(id0Var, f2i.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(id0Var, f2i.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = eve.A6;
        vd4.x(textView2, i3, aveVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((md6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = md6.a0;
            addView(textView2, f2i.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = s98.j(context, 0);
            boolean z5 = md6.a0;
            addView(j, f2i.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            fwe.X(textView3, eve.u6, aveVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (md6.a0) {
                j.addView(textView3, f2i.l(0.0f, -2, -2));
                j.addView(textView2, f2i.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, f2i.l(1.0f, -2, -2));
                j.addView(textView3, f2i.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            fwe.X(textView4, i3, aveVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((md6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = md6.a0;
            addView(textView4, f2i.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = md6.a0;
            addView(textView2, f2i.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        n39 n39Var = new n39(R.raw.download_arrow, pm.M(f), pm.M(f), true, null);
        this.O = n39Var;
        p39 p39Var = new p39(context);
        this.f = p39Var;
        p39Var.setAnimation(n39Var);
        p39Var.setVisibility(4);
        int i4 = eve.ri;
        fwe.s(p39Var, i4, aveVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = md6.a0;
        if (i == 1) {
            addView(p39Var, f2i.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(p39Var, f2i.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        on onVar = new on(context);
        this.e = onVar;
        fwe.X(onVar, eve.u6, aveVar);
        onVar.setLines(1);
        onVar.setMaxLines(1);
        onVar.setSingleLine(true);
        onVar.setEllipsize(truncateAt);
        onVar.setGravity((md6.a0 ? 5 : 3) | 16);
        jq7.i(onVar);
        if (i == 1) {
            onVar.setTextSize(1, 13.0f);
            boolean z9 = md6.a0;
            addView(onVar, f2i.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            onVar.setTextSize(1, 13.0f);
            boolean z10 = md6.a0;
            addView(onVar, f2i.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        w56 w56Var = new w56(context);
        this.h = w56Var;
        w56Var.setProgressColor(eve.u0(i4, aveVar));
        boolean z11 = md6.a0;
        addView(w56Var, f2i.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        cg2 cg2Var = new cg2(21, aveVar, context);
        this.n = cg2Var;
        cg2Var.setVisibility(4);
        cg2Var.b(-1, eve.X5, eve.e7);
        cg2Var.setDrawUnchecked(false);
        cg2Var.setDrawBackgroundAsArc(2);
        boolean z12 = md6.a0;
        if (i == 1) {
            addView(cg2Var, f2i.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(cg2Var, f2i.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dq3(), 0, 1, 0);
        }
    }

    @Override // ar3
    public final void F(boolean z) {
        g(true);
        this.R = 0L;
        e();
    }

    @Override // ar3
    public final void T(String str) {
        this.h.a(true, 1.0f);
        g(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(pm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, eve.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        cg2 cg2Var = this.n;
        if (cg2Var.getVisibility() != 0) {
            cg2Var.setVisibility(0);
        }
        cg2Var.a(z, z2);
    }

    public final void c(n57 n57Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        n57 n57Var2 = this.I;
        boolean z2 = (n57Var2 == null || n57Var == null || n57Var2.j1() == n57Var.j1()) ? false : true;
        this.x = z;
        this.I = n57Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        dsb I0 = n57Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        id0 id0Var = this.b;
        if (I0 != null) {
            if (n57Var.W3()) {
                str = null;
                for (int i = 0; i < I0.attributes.size(); i++) {
                    esb esbVar = I0.attributes.get(i);
                    if ((esbVar instanceof gsb) && (((str3 = esbVar.performer) != null && str3.length() != 0) || ((str4 = esbVar.title) != null && str4.length() != 0))) {
                        str = n57Var.B1(true) + " - " + n57Var.D1(true);
                    }
                }
            } else {
                str = null;
            }
            String D = (n57.Z4(n57Var.k) || (n57Var.k.media instanceof zec) || n57.F3(I0, false)) ? null : sc4.D(I0);
            if (TextUtils.isEmpty(D) && (str2 = I0.mime_type) != null) {
                D = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? n57.F3(I0, false) ? md6.M0(2131753924, null) : md6.M0(2131753886, null) : I0.mime_type.startsWith("image") ? n57.F3(I0, false) ? md6.M0(2131753924, null) : md6.M0(2131753901, null) : I0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? md6.M0(2131753935, null) : md6.M0(2131753928, null);
            }
            String str5 = str == null ? D : str;
            ArrayList arrayList = n57Var.b2;
            ave aveVar = this.P;
            CharSequence z1 = pm.z1(str5, arrayList, aveVar);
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
            qnc y = sc4.y(I0.thumbs, jq7.q5, false, null, false);
            qnc y2 = sc4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if ((y2 instanceof vnc) || y2 == null) {
                id0Var.setVisibility(4);
                id0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                id0Var.getImageReceiver().J0 = y == null;
                id0Var.getImageReceiver().K0 = y == null;
                id0Var.setVisibility(0);
                BitmapDrawable bitmapDrawable = n57Var.I1;
                id0 id0Var2 = this.b;
                if (bitmapDrawable != null) {
                    id0Var2.l(vo5.c(y, I0), "40_40", null, null, n57Var.I1, null, 1, n57Var);
                } else {
                    id0Var2.i(1, 0L, vo5.c(y, I0), vo5.c(y2, I0), n57Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (n57Var.C2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = pm.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, aveVar);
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
            id0Var.setVisibility(4);
            id0Var.setImageBitmap(null);
            this.N = null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        setWillNotDraw(!this.x);
        this.h.a(false, 0.0f);
        g(z2);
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
        id0 id0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    id0Var.setImageBitmap(null);
                    id0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            mm2 K = eve.K(pm.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = eve.ha;
                i3 = eve.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = eve.fa;
                i3 = eve.ca;
            } else if (i == R.drawable.files_music) {
                i2 = eve.ea;
                i3 = eve.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = eve.da;
                i3 = eve.ca;
            } else {
                i2 = eve.jj;
                i3 = eve.ij;
            }
            ave aveVar = this.P;
            eve.A1(K, eve.u0(i2, aveVar), false);
            eve.A1(K, eve.u0(i3, aveVar), true);
            id0Var.setImageDrawable(K);
        } else if (b != 3) {
            id0Var.p(str4, "42_42", null);
        }
        id0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - pm.M(12.0f)) - eve.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - eve.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (eve.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (eve.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = eve.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, eve.W0.getIntrinsicHeight() + measuredHeight);
        eve.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String p;
        n57 n57Var = this.I;
        if (n57Var == null || n57Var.I0() == null) {
            return;
        }
        n57 n57Var2 = this.I;
        long j = n57Var2.k.date * 1000;
        long j2 = this.R;
        if (j2 == 0) {
            p = pm.j0(n57Var2.I0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            p = tm6.p(pm.j0(j2, false, false), " / ", pm.j0(this.I.I0().size, false, false));
        }
        byte b = this.L;
        on onVar = this.e;
        if (b == 2) {
            onVar.setText(new SpannableStringBuilder().append((CharSequence) p).append(' ').append((CharSequence) this.M).append(' ').append(oh4.c(this.I, true, 2, onVar.getPaint())));
            this.r.setText(md6.e1(this.I.k.date));
            return;
        }
        onVar.setText(p + ", " + md6.a0("formatDateAtTime", null, 2131742030, md6.D0().B0().format(new Date(j)), md6.D0().o0().format(new Date(j))));
    }

    @Override // ar3
    public final void f(long j, long j2) {
        w56 w56Var = this.h;
        if (w56Var.getVisibility() != 0) {
            g(true);
        }
        this.R = j;
        e();
        w56Var.a(true, Math.min(1.0f, j / j2));
    }

    public final void g(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) q33.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        n57 n57Var = this.I;
        int i = this.y;
        w56 w56Var = this.h;
        p39 p39Var = this.f;
        on onVar = this.e;
        if (n57Var == null || n57Var.k.media == null) {
            this.J = false;
            this.K = true;
            w56Var.setVisibility(4);
            w56Var.a(false, 0.0f);
            p39Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) onVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = pm.M(md6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = pm.M(md6.a0 ? 72.0f : 8.0f);
                onVar.requestLayout();
            }
            cr3.q(i).v(this);
            return;
        }
        this.K = false;
        if (n57Var.y0 || n57Var.z0 || !this.w) {
            p39Var.setVisibility(4);
            w56Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) onVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = pm.M(md6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = pm.M(md6.a0 ? 72.0f : 8.0f);
                onVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            cr3.q(i).v(this);
            return;
        }
        String t = sc4.t(null, n57Var.I0());
        cr3.q(i).a(t, this.I, this);
        this.J = sc4.I(i).V(t);
        p39Var.setVisibility(0);
        int i2 = this.J ? 15 : 0;
        n39 n39Var = this.O;
        n39Var.L(i2);
        n39Var.h = true;
        if (z) {
            p39Var.d();
        } else {
            n39Var.I(this.J ? 15 : 0);
            p39Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) onVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = pm.M(md6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = pm.M(md6.a0 ? 86.0f : 8.0f);
            onVar.requestLayout();
        }
        if (!this.J) {
            w56Var.setVisibility(4);
            return;
        }
        w56Var.setVisibility(0);
        Float s = uo5.z().s(t);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        w56Var.a(false, s.floatValue());
    }

    public vf0 getImageView() {
        return this.b;
    }

    public n57 getMessage() {
        return this.I;
    }

    @Override // ar3
    public int getObserverTag() {
        return this.H;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h.getVisibility() == 0) {
            g(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cr3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        cg2 cg2Var = this.n;
        if (cg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(cg2Var.a.q);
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
                    measuredHeight = s98.u(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                on onVar = this.e;
                onVar.layout(onVar.getLeft(), onVar.getTop() + measuredHeight, onVar.getRight(), onVar.getBottom() + measuredHeight);
                p39 p39Var = this.f;
                p39Var.layout(p39Var.getLeft(), p39Var.getTop() + measuredHeight, p39Var.getRight(), p39Var.getBottom() + measuredHeight);
                w56 w56Var = this.h;
                w56Var.layout(w56Var.getLeft(), (getMeasuredHeight() - w56Var.getMeasuredHeight()) - (this.x ? 1 : 0), w56Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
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
            measuredHeight = s98.u(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(fl4 fl4Var) {
        this.Q = fl4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        id0 id0Var = this.b;
        if (endsWith) {
            id0Var.p("vthumb://0:".concat(str), null, null);
            id0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            id0Var.setVisibility(8);
        } else {
            id0Var.p("thumb://0:".concat(str), null, null);
            id0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(vp6 vp6Var) {
        String str;
        String str2 = vp6Var.c;
        int i = vp6Var.C;
        id0 id0Var = this.b;
        if (str2 != null) {
            id0Var.p(str2, null, eve.L4);
            str = vp6Var.c;
        } else if (vp6Var.I != null) {
            if (vp6Var.b) {
                id0Var.r();
                id0Var.p("vthumb://" + i + ":" + vp6Var.I, null, eve.L4);
            } else {
                id0Var.s(vp6Var.J, vp6Var.K, true);
                id0Var.p("thumb://" + i + ":" + vp6Var.I, null, eve.L4);
            }
            str = vp6Var.I;
        } else {
            id0Var.setImageDrawable(eve.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        sc4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (vp6Var.F != 0 && vp6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(vp6Var.F + "x" + vp6Var.G);
        }
        if (vp6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pm.h0(vp6Var.E, false, false));
        }
        if (vp6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pm.j0(vp6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(md6.D0().y0().format(vp6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.h.setProgressColor(eve.u0(eve.ri, this.P));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
