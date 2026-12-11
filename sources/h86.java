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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class h86 extends FrameLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public Drawable I;
    public pg0 J;
    public final ewb K;
    public final ow3 L;
    public DecimalFormat M;
    public boolean a;
    public final LinearLayout b;
    public k7d[] c;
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

    public h86(Context context, ewb ewbVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.H = true;
        this.L = new ow3(this, (byte) 22);
        this.K = ewbVar;
        setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_chevron_right_black_18dp);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(am.M(12.0f));
        radialProgressView.setStrokeWidth(am.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, b1f.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, b1f.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, b1f.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, b1f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, b1f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = jwb.j5;
        TextView textView = this.d;
        ewb ewbVar = this.K;
        hxb.X(textView, i, ewbVar);
        hxb.X(this.e, i, ewbVar);
        int i2 = jwb.Vj;
        hxb.s(this.f, i2, ewbVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(jwb.w0(i2, ewbVar));
        this.I = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = am.M(4.0f);
        this.J = jwb.i0(M, M, M, M, jwb.w0(jwb.h5, ewbVar), jwb.w0(jwb.i6, ewbVar), -16777216);
        zo2 zo2Var = new zo2(this.I, this.J, am.M(3.0f), am.M(3.0f));
        zo2Var.x = true;
        setBackground(zo2Var);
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
            if (((ga6) arrayList.get(i10)).n) {
                j2 += ((ga6) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            k7d k7dVar = this.c[i11];
            int i12 = i11 % 2;
            ga6 ga6Var = (ga6) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = ga6Var.n;
            wl1 wl1Var = ga6Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) k7dVar.d;
                TextView textView2 = (TextView) k7dVar.b;
                TextView textView3 = (TextView) k7dVar.c;
                zm zmVar = (zm) k7dVar.a;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i9);
                int i13 = i11;
                long j3 = wl1Var.a[i];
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
                        charSequence = sk1.L("TON " + this.M.format(j3 / 1.0E9d), zmVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + mj0.h().e((long) (j3 / f), "USD");
                    }
                } else if (i2 != 2) {
                    float f2 = j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i14 = 0;
                        while (f2 >= 1000.0f && i14 < am.h0.length - 1) {
                            f2 /= 1000.0f;
                            i14++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + am.h0[i14];
                    }
                } else if (i12 == 0) {
                    charSequence = t7b.c1(false, "XTR ".concat(jh6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + mj0.h().e((long) (j3 / f), "USD");
                }
                zmVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(jh6.a0(null, null, i12 == 0 ? 2131752210 : 2131752209, wl1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(t7b.c1(false, jh6.a0(null, null, i12 == 0 ? 2131752208 : 2131752209, wl1Var.d), 0.7f, null));
                } else {
                    textView2.setText(wl1Var.d);
                }
                int i15 = wl1Var.g;
                ewb ewbVar = this.K;
                if (i15 < 0 || !jwb.f1(i15)) {
                    gxb gxbVar = hxb.a;
                    zmVar.setTag(R.id.theme_bind, null);
                    zmVar.setTextColor(jwb.C0().o() ? wl1Var.i : wl1Var.h);
                } else {
                    hxb.X(zmVar, wl1Var.g, ewbVar);
                }
                int i16 = jwb.j5;
                hxb.X(textView2, i16, ewbVar);
                if (!this.F || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    hxb.X(textView3, i16, ewbVar);
                    i3 = i13;
                    float f3 = ((ga6) arrayList.get(i3)).a.a[i] / j2;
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
                ((LinearLayout) k7dVar.d).setVisibility(8);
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
        ow3 ow3Var = this.L;
        if (z) {
            am.g3(ow3Var, 300L);
            return;
        }
        am.r(ow3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new ax4((Object) this, (byte) 17)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new k7d[i];
        for (int i2 = 0; i2 < i; i2++) {
            k7d[] k7dVarArr = this.c;
            k7d k7dVar = new k7d();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            k7dVar.d = linearLayout2;
            linearLayout2.setPadding(am.M(4.0f), am.M(2.0f), am.M(4.0f), am.M(2.0f));
            if (this.F) {
                TextView textView = new TextView(getContext());
                k7dVar.c = textView;
                linearLayout2.addView(textView);
                textView.getLayoutParams().width = am.M(36.0f);
                textView.setVisibility(8);
                textView.setTypeface(am.o());
                textView.setTextSize(1, 13.0f);
            }
            TextView textView2 = new TextView(getContext());
            k7dVar.b = textView2;
            linearLayout2.addView(textView2, b1f.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
            zm zmVar = new zm(getContext());
            k7dVar.a = zmVar;
            linearLayout2.addView(zmVar, b1f.o(-1, -2));
            textView2.setGravity(8388611);
            zmVar.setGravity(8388613);
            zmVar.setTypeface(am.o());
            zmVar.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 13.0f);
            k7dVarArr[i2] = k7dVar;
            linearLayout.addView((LinearLayout) this.c[i2].d);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
