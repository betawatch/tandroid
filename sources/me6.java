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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class me6 extends FrameLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public w2a M;
    public final f6c N;
    public final rz3 O;
    public DecimalFormat P;
    public boolean a;
    public final LinearLayout b;
    public zjd[] c;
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

    public me6(Context context, f6c f6cVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.K = true;
        this.O = new rz3(this, (byte) 22);
        this.N = f6cVar;
        setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_chevron_right_black_18dp);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(cm.M(12.0f));
        radialProgressView.setStrokeWidth(cm.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, zdf.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, zdf.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, zdf.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, zdf.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, zdf.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = j6c.d5;
        TextView textView = this.d;
        f6c f6cVar = this.N;
        m7c.X(textView, i, f6cVar);
        m7c.X(this.e, i, f6cVar);
        int i2 = j6c.Pj;
        m7c.s(this.f, i2, f6cVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(j6c.u0(i2, f6cVar));
        this.L = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = cm.M(4.0f);
        this.M = j6c.g0(M, M, M, M, j6c.u0(j6c.b5, f6cVar), j6c.u0(j6c.c6, f6cVar), -16777216);
        pq2 pq2Var = new pq2(this.L, this.M, cm.M(3.0f), cm.M(3.0f));
        pq2Var.x = true;
        setBackground(pq2Var);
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
            if (((lg6) arrayList.get(i10)).n) {
                j2 += ((lg6) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            zjd zjdVar = this.c[i11];
            int i12 = i11 % 2;
            lg6 lg6Var = (lg6) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = lg6Var.n;
            vm1 vm1Var = lg6Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) zjdVar.e;
                TextView textView2 = (TextView) zjdVar.c;
                TextView textView3 = (TextView) zjdVar.d;
                bn bnVar = (bn) zjdVar.b;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i9);
                int i13 = i11;
                long j3 = vm1Var.a[i];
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
                        charSequence = rl1.L("TON " + this.P.format(j3 / 1.0E9d), bnVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + yj0.h().e((long) (j3 / f), "USD");
                    }
                } else if (i2 != 2) {
                    float f2 = j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i14 = 0;
                        while (f2 >= 1000.0f && i14 < cm.h0.length - 1) {
                            f2 /= 1000.0f;
                            i14++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + cm.h0[i14];
                    }
                } else if (i12 == 0) {
                    charSequence = fhb.j1(false, "XTR ".concat(on6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + yj0.h().e((long) (j3 / f), "USD");
                }
                bnVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(on6.a0(null, null, i12 == 0 ? 2131752210 : 2131752209, vm1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(fhb.j1(false, on6.a0(null, null, i12 == 0 ? 2131752208 : 2131752209, vm1Var.d), 0.7f, null));
                } else {
                    textView2.setText(vm1Var.d);
                }
                int i15 = vm1Var.g;
                f6c f6cVar = this.N;
                if (i15 < 0 || !j6c.d1(i15)) {
                    l7c l7cVar = m7c.a;
                    bnVar.setTag(R.id.theme_bind, null);
                    bnVar.setTextColor(j6c.A0().o() ? vm1Var.i : vm1Var.h);
                } else {
                    m7c.X(bnVar, vm1Var.g, f6cVar);
                }
                int i16 = j6c.d5;
                m7c.X(textView2, i16, f6cVar);
                if (!this.I || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    m7c.X(textView3, i16, f6cVar);
                    i3 = i13;
                    float f3 = ((lg6) arrayList.get(i3)).a.a[i] / j2;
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
                ((LinearLayout) zjdVar.e).setVisibility(8);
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
        rz3 rz3Var = this.O;
        if (z) {
            cm.g3(rz3Var, 300L);
            return;
        }
        cm.r(rz3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new g15((Object) this, (byte) 18)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new zjd[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.c[i2] = new zjd(this);
            linearLayout.addView((LinearLayout) this.c[i2].e);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
