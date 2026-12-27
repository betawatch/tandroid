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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class nf6 extends FrameLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public e4a M;
    public final krd N;
    public final u04 O;
    public DecimalFormat P;
    public boolean a;
    public final LinearLayout b;
    public ira[] c;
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

    public nf6(Context context, krd krdVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.K = true;
        this.O = new u04(this, (byte) 22);
        this.N = krdVar;
        setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_chevron_right_black_18dp);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(an.M(12.0f));
        radialProgressView.setStrokeWidth(an.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, tzg.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, tzg.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, tzg.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, tzg.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, tzg.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = ord.d5;
        TextView textView = this.d;
        krd krdVar = this.N;
        qsd.X(textView, i, krdVar);
        qsd.X(this.e, i, krdVar);
        int i2 = ord.Pj;
        qsd.s(this.f, i2, krdVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(ord.u0(i2, krdVar));
        this.L = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = an.M(4.0f);
        this.M = ord.h0(M, M, M, M, ord.u0(ord.b5, krdVar), ord.u0(ord.c6, krdVar), -16777216);
        kr2 kr2Var = new kr2(this.L, this.M, an.M(3.0f), an.M(3.0f));
        kr2Var.x = true;
        setBackground(kr2Var);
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
            if (((nh6) arrayList.get(i10)).n) {
                j2 += ((nh6) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            ira iraVar = this.c[i11];
            int i12 = i11 % 2;
            nh6 nh6Var = (nh6) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = nh6Var.n;
            nn1 nn1Var = nh6Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) iraVar.e;
                TextView textView2 = (TextView) iraVar.c;
                TextView textView3 = (TextView) iraVar.d;
                zn znVar = (zn) iraVar.b;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i9);
                int i13 = i11;
                long j3 = nn1Var.a[i];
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
                        charSequence = jm1.L("TON " + this.P.format(j3 / 1.0E9d), znVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + vk0.h().e((long) (j3 / f), "USD");
                    }
                } else if (i2 != 2) {
                    float f2 = j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i14 = 0;
                        while (f2 >= 1000.0f && i14 < an.h0.length - 1) {
                            f2 /= 1000.0f;
                            i14++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + an.h0[i14];
                    }
                } else if (i12 == 0) {
                    charSequence = wib.j1(false, "XTR ".concat(qo6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + vk0.h().e((long) (j3 / f), "USD");
                }
                znVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(qo6.a0(null, null, i12 == 0 ? 2131752175 : 2131752174, nn1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(wib.j1(false, qo6.a0(null, null, i12 == 0 ? 2131752173 : 2131752174, nn1Var.d), 0.7f, null));
                } else {
                    textView2.setText(nn1Var.d);
                }
                int i15 = nn1Var.g;
                krd krdVar = this.N;
                if (i15 < 0 || !ord.e1(i15)) {
                    psd psdVar = qsd.a;
                    znVar.setTag(R.id.theme_bind, null);
                    znVar.setTextColor(ord.B0().o() ? nn1Var.i : nn1Var.h);
                } else {
                    qsd.X(znVar, nn1Var.g, krdVar);
                }
                int i16 = ord.d5;
                qsd.X(textView2, i16, krdVar);
                if (!this.I || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    qsd.X(textView3, i16, krdVar);
                    i3 = i13;
                    float f3 = ((nh6) arrayList.get(i3)).a.a[i] / j2;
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
                ((LinearLayout) iraVar.e).setVisibility(8);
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
        u04 u04Var = this.O;
        if (z) {
            an.i3(u04Var, 300L);
            return;
        }
        an.r(u04Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new jo4((Object) this, (byte) 20)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new ira[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.c[i2] = new ira(this);
            linearLayout.addView((LinearLayout) this.c[i2].e);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
