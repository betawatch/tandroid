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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class c76 extends FrameLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public Drawable I;
    public kg0 J;
    public final nvb K;
    public final lw3 L;
    public DecimalFormat M;
    public boolean a;
    public final LinearLayout b;
    public zfa[] c;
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

    public c76(Context context, nvb nvbVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.H = true;
        this.L = new lw3(this, (byte) 22);
        this.K = nvbVar;
        setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_chevron_right_black_18dp);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(ul.M(12.0f));
        radialProgressView.setStrokeWidth(ul.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, n0f.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, n0f.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, n0f.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, n0f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, n0f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = svb.j5;
        TextView textView = this.d;
        nvb nvbVar = this.K;
        qwb.X(textView, i, nvbVar);
        qwb.X(this.e, i, nvbVar);
        int i2 = svb.Vj;
        qwb.s(this.f, i2, nvbVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(svb.w0(i2, nvbVar));
        this.I = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = ul.M(4.0f);
        this.J = svb.i0(M, M, M, M, svb.w0(svb.h5, nvbVar), svb.w0(svb.i6, nvbVar), -16777216);
        uo2 uo2Var = new uo2(this.I, this.J, ul.M(3.0f), ul.M(3.0f));
        uo2Var.x = true;
        setBackground(uo2Var);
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
                boolean z3 = this.E;
                SimpleDateFormat simpleDateFormat = this.r;
                textView.setText(z3 ? a(simpleDateFormat.format(date)) : a(this.n.format(date)).concat(a(simpleDateFormat.format(date))));
            }
            if (this.E) {
                this.e.setText(this.x.format(Long.valueOf(j)));
            }
        }
        long j2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((c96) arrayList.get(i10)).n) {
                j2 += ((c96) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            zfa zfaVar = this.c[i11];
            int i12 = i11 % 2;
            c96 c96Var = (c96) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = c96Var.n;
            ul1 ul1Var = c96Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) zfaVar.d;
                TextView textView2 = (TextView) zfaVar.b;
                TextView textView3 = (TextView) zfaVar.c;
                tm tmVar = (tm) zfaVar.a;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i9);
                int i13 = i11;
                long j3 = ul1Var.a[i];
                if (i2 == i8) {
                    if (i12 == 0) {
                        if (this.M == null) {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            this.M = decimalFormat;
                            decimalFormat.setMinimumFractionDigits(2);
                            i6 = 6;
                            this.M.setMaximumFractionDigits(6);
                            this.M.setGroupingUsed(false);
                        } else {
                            i6 = 6;
                        }
                        DecimalFormat decimalFormat2 = this.M;
                        if (j3 > 1000000000) {
                            i6 = 2;
                        }
                        decimalFormat2.setMaximumFractionDigits(i6);
                        charSequence = pk1.L("TON " + this.M.format(j3 / 1.0E9d), tmVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + gj0.h().e((long) (j3 / f), "USD");
                    }
                } else if (i2 != 2) {
                    float f2 = j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i14 = 0;
                        while (f2 >= 1000.0f && i14 < ul.h0.length - 1) {
                            f2 /= 1000.0f;
                            i14++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + ul.h0[i14];
                    }
                } else if (i12 == 0) {
                    charSequence = c7b.b1(false, "XTR ".concat(fg6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + gj0.h().e((long) (j3 / f), "USD");
                }
                tmVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(fg6.a0(null, null, i12 == 0 ? 2131752209 : 2131752208, ul1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(c7b.b1(false, fg6.a0(null, null, i12 == 0 ? 2131752207 : 2131752208, ul1Var.d), 0.7f, null));
                } else {
                    textView2.setText(ul1Var.d);
                }
                int i15 = ul1Var.g;
                nvb nvbVar = this.K;
                if (i15 < 0 || !svb.f1(i15)) {
                    pwb pwbVar = qwb.a;
                    tmVar.setTag(R.id.theme_bind, null);
                    tmVar.setTextColor(svb.C0().o() ? ul1Var.i : ul1Var.h);
                } else {
                    qwb.X(tmVar, ul1Var.g, nvbVar);
                }
                int i16 = svb.j5;
                qwb.X(textView2, i16, nvbVar);
                if (!this.F || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    qwb.X(textView3, i16, nvbVar);
                    i3 = i13;
                    float f3 = ((c96) arrayList.get(i3)).a.a[i] / j2;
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
                ((LinearLayout) zfaVar.d).setVisibility(8);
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
        boolean z5 = this.G;
        ImageView imageView = this.f;
        if (z5) {
            this.H = j2 > 0 ? i18 : 0;
            imageView.setVisibility(j2 > 0 ? 0 : 8);
        } else {
            this.H = false;
            imageView.setVisibility(8);
        }
    }

    public final void d(boolean z, boolean z2) {
        lw3 lw3Var = this.L;
        if (z) {
            ul.f3(lw3Var, 300L);
            return;
        }
        ul.r(lw3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new xw4((Object) this, (byte) 15)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new zfa[i];
        for (int i2 = 0; i2 < i; i2++) {
            zfa[] zfaVarArr = this.c;
            zfa zfaVar = new zfa();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            zfaVar.d = linearLayout2;
            linearLayout2.setPadding(ul.M(4.0f), ul.M(2.0f), ul.M(4.0f), ul.M(2.0f));
            if (this.F) {
                TextView textView = new TextView(getContext());
                zfaVar.c = textView;
                linearLayout2.addView(textView);
                textView.getLayoutParams().width = ul.M(36.0f);
                textView.setVisibility(8);
                textView.setTypeface(ul.o());
                textView.setTextSize(1, 13.0f);
            }
            TextView textView2 = new TextView(getContext());
            zfaVar.b = textView2;
            linearLayout2.addView(textView2, n0f.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
            tm tmVar = new tm(getContext());
            zfaVar.a = tmVar;
            linearLayout2.addView(tmVar, n0f.o(-1, -2));
            textView2.setGravity(8388611);
            tmVar.setGravity(8388613);
            tmVar.setTypeface(ul.o());
            tmVar.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 13.0f);
            zfaVarArr[i2] = zfaVar;
            linearLayout.addView((LinearLayout) this.c[i2].d);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
