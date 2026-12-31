// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class e66 extends FrameLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public rq9 M;
    public final wue N;
    public final bt3 O;
    public DecimalFormat P;
    public boolean a;
    public final LinearLayout b;
    public r7g[] c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final RadialProgressView h;
    public final SimpleDateFormat n;
    public final SimpleDateFormat r;
    public final SimpleDateFormat s;
    public final SimpleDateFormat w;
    public final SimpleDateFormat x;
    public boolean y;

    public e66(Context context, wue wueVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.K = true;
        this.O = new bt3(this, (byte) 25);
        this.N = wueVar;
        setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_chevron_right_black_18dp);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(pm.M(12.0f));
        radialProgressView.setStrokeWidth(pm.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, g2i.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, g2i.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, g2i.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, g2i.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, g2i.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = ave.d5;
        TextView textView = this.d;
        wue wueVar = this.N;
        bwe.X(textView, i, wueVar);
        bwe.X(this.e, i, wueVar);
        int i2 = ave.Pj;
        bwe.s(this.f, i2, wueVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(ave.u0(i2, wueVar));
        this.L = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = pm.M(4.0f);
        this.M = ave.h0(M, M, M, M, ave.u0(ave.b5, wueVar), ave.u0(ave.c6, wueVar), -16777216);
        in2 in2Var = new in2(this.L, this.M, pm.M(3.0f), pm.M(3.0f));
        in2Var.x = true;
        setBackground(in2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, long j, ArrayList arrayList, boolean z, int i2, float f) {
        CharSequence charSequence;
        int i3;
        int i4;
        int i5;
        int i6;
        int length = this.c.length;
        int i7 = 2;
        int i8 = 1;
        int i9 = 0;
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(150L)).addTransition(new Fade(1).setDuration(150L));
            transitionSet.setOrdering(0);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        boolean z2 = this.a;
        TextView textView = this.d;
        if (z2) {
            textView.setText(String.format(Locale.ENGLISH, "%02d:00", Long.valueOf(j)));
        } else {
            if (this.y) {
                textView.setText(this.w.format(new Date(j)) + " — " + this.s.format(new Date(604800000 + j)));
            } else {
                Date date = new Date(j);
                boolean z3 = this.H;
                SimpleDateFormat simpleDateFormat = this.r;
                textView.setText(z3 ? a(simpleDateFormat.format(date)) : a(this.n.format(date)).concat(a(simpleDateFormat.format(date))));
            }
            if (this.H) {
                this.e.setText(this.x.format(Long.valueOf(j)));
            }
        }
        long j2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((c86) arrayList.get(i10)).n) {
                j2 += ((c86) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            r7g r7gVar = this.c[i11];
            int i12 = i11 % 2;
            c86 c86Var = (c86) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = c86Var.n;
            kl1 kl1Var = c86Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) r7gVar.d;
                TextView textView2 = (TextView) r7gVar.b;
                TextView textView3 = (TextView) r7gVar.c;
                on onVar = (on) r7gVar.a;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i9);
                int i13 = i11;
                long j3 = kl1Var.a[i];
                if (i2 == i8) {
                    if (i12 == 0) {
                        if (this.P == null) {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            this.P = decimalFormat;
                            decimalFormat.setMinimumFractionDigits(2);
                            i6 = 6;
                            this.P.setMaximumFractionDigits(6);
                            this.P.setGroupingUsed(false);
                        } else {
                            i6 = 6;
                        }
                        DecimalFormat decimalFormat2 = this.P;
                        if (j3 > 1000000000) {
                            i6 = 2;
                        }
                        decimalFormat2.setMaximumFractionDigits(i6);
                        charSequence = gk1.L("TON " + this.P.format(j3 / 1.0E9d), onVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + wj0.h().e((long) (j3 / f), "USD");
                    }
                } else if (i2 != 2) {
                    float f2 = j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i14 = 0;
                        while (f2 >= 1000.0f && i14 < pm.h0.length - 1) {
                            f2 /= 1000.0f;
                            i14++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + pm.h0[i14];
                    }
                } else if (i12 == 0) {
                    charSequence = n2b.j1(false, "XTR ".concat(rf6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + wj0.h().e((long) (j3 / f), "USD");
                }
                onVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(rf6.a0(null, null, i12 == 0 ? 2131752175 : 2131752174, kl1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(n2b.j1(false, rf6.a0(null, null, i12 == 0 ? 2131752173 : 2131752174, kl1Var.d), 0.7f, null));
                } else {
                    textView2.setText(kl1Var.d);
                }
                int i15 = kl1Var.g;
                wue wueVar = this.N;
                if (i15 < 0 || !ave.e1(i15)) {
                    awe aweVar = bwe.a;
                    onVar.setTag(R.id.theme_bind, null);
                    onVar.setTextColor(ave.B0().o() ? kl1Var.i : kl1Var.h);
                } else {
                    bwe.X(onVar, kl1Var.g, wueVar);
                }
                int i16 = ave.d5;
                bwe.X(textView2, i16, wueVar);
                if (!this.I || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    bwe.X(textView3, i16, wueVar);
                    i3 = i13;
                    float f3 = ((c86) arrayList.get(i3)).a.a[i] / j2;
                    if (f3 >= 0.1f || f3 == 0.0f) {
                        i4 = 2;
                        i5 = 1;
                        Locale locale = Locale.ENGLISH;
                        textView3.setText(Math.round(f3 * 100.0f) + "%");
                    } else {
                        i4 = 2;
                        i5 = 1;
                        textView3.setText(String.format(Locale.ENGLISH, "%.1f%s", Float.valueOf(f3 * 100.0f), "%"));
                    }
                }
            } else {
                ((LinearLayout) r7gVar.d).setVisibility(8);
                i5 = i8;
                i3 = i11;
                i4 = i7;
            }
            int i17 = i3 + 1;
            i7 = i4;
            i8 = i5;
            i9 = 0;
            i11 = i17;
        }
        int i18 = i8;
        boolean z5 = this.J;
        ImageView imageView = this.f;
        if (z5) {
            this.K = j2 > 0 ? i18 : 0;
            imageView.setVisibility(j2 > 0 ? 0 : 8);
        } else {
            this.K = false;
            imageView.setVisibility(8);
        }
    }

    public final void d(boolean z, boolean z2) {
        bt3 bt3Var = this.O;
        if (z) {
            pm.i3(bt3Var, 300L);
            return;
        }
        pm.r(bt3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new qg4((Object) this, (byte) 21)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new r7g[i];
        for (int i2 = 0; i2 < i; i2++) {
            r7g[] r7gVarArr = this.c;
            r7g r7gVar = new r7g();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            r7gVar.d = linearLayout2;
            linearLayout2.setPadding(pm.M(4.0f), pm.M(2.0f), pm.M(4.0f), pm.M(2.0f));
            if (this.I) {
                TextView textView = new TextView(getContext());
                r7gVar.c = textView;
                linearLayout2.addView(textView);
                textView.getLayoutParams().width = pm.M(36.0f);
                textView.setVisibility(8);
                textView.setTypeface(pm.o());
                textView.setTextSize(1, 13.0f);
            }
            TextView textView2 = new TextView(getContext());
            r7gVar.b = textView2;
            linearLayout2.addView(textView2, g2i.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
            on onVar = new on(getContext());
            r7gVar.a = onVar;
            linearLayout2.addView(onVar, g2i.o(-1, -2));
            textView2.setGravity(8388611);
            onVar.setGravity(8388613);
            onVar.setTypeface(pm.o());
            onVar.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 13.0f);
            r7gVarArr[i2] = r7gVar;
            linearLayout.addView((LinearLayout) this.c[i2].d);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
