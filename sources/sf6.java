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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class sf6 extends FrameLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public k3a M;
    public final z6c N;
    public final x04 O;
    public DecimalFormat P;
    public boolean a;
    public final LinearLayout b;
    public fld[] c;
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

    public sf6(Context context, z6c z6cVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.K = true;
        this.O = new x04(this, (byte) 22);
        this.N = z6cVar;
        setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_chevron_right_black_18dp);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(cn.M(12.0f));
        radialProgressView.setStrokeWidth(cn.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, eff.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, eff.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, eff.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, eff.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, eff.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = d7c.d5;
        TextView textView = this.d;
        z6c z6cVar = this.N;
        f8c.X(textView, i, z6cVar);
        f8c.X(this.e, i, z6cVar);
        int i2 = d7c.Pj;
        f8c.s(this.f, i2, z6cVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(d7c.u0(i2, z6cVar));
        this.L = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = cn.M(4.0f);
        this.M = d7c.h0(M, M, M, M, d7c.u0(d7c.b5, z6cVar), d7c.u0(d7c.c6, z6cVar), -16777216);
        qr2 qr2Var = new qr2(this.L, this.M, cn.M(3.0f), cn.M(3.0f));
        qr2Var.x = true;
        setBackground(qr2Var);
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
            if (((sh6) arrayList.get(i10)).n) {
                j2 += ((sh6) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            fld fldVar = this.c[i11];
            int i12 = i11 % 2;
            sh6 sh6Var = (sh6) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = sh6Var.n;
            rn1 rn1Var = sh6Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) fldVar.e;
                TextView textView2 = (TextView) fldVar.c;
                TextView textView3 = (TextView) fldVar.d;
                bo boVar = (bo) fldVar.b;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i9);
                int i13 = i11;
                long j3 = rn1Var.a[i];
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
                        charSequence = nm1.L("TON " + this.P.format(j3 / 1.0E9d), boVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + yk0.h().e((long) (j3 / f), "USD");
                    }
                } else if (i2 != 2) {
                    float f2 = j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i14 = 0;
                        while (f2 >= 1000.0f && i14 < cn.h0.length - 1) {
                            f2 /= 1000.0f;
                            i14++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + cn.h0[i14];
                    }
                } else if (i12 == 0) {
                    charSequence = eib.j1(false, "XTR ".concat(uo6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + yk0.h().e((long) (j3 / f), "USD");
                }
                boVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(uo6.a0(null, null, i12 == 0 ? 2131752175 : 2131752174, rn1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(eib.j1(false, uo6.a0(null, null, i12 == 0 ? 2131752173 : 2131752174, rn1Var.d), 0.7f, null));
                } else {
                    textView2.setText(rn1Var.d);
                }
                int i15 = rn1Var.g;
                z6c z6cVar = this.N;
                if (i15 < 0 || !d7c.e1(i15)) {
                    e8c e8cVar = f8c.a;
                    boVar.setTag(R.id.theme_bind, null);
                    boVar.setTextColor(d7c.B0().o() ? rn1Var.i : rn1Var.h);
                } else {
                    f8c.X(boVar, rn1Var.g, z6cVar);
                }
                int i16 = d7c.d5;
                f8c.X(textView2, i16, z6cVar);
                if (!this.I || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    f8c.X(textView3, i16, z6cVar);
                    i3 = i13;
                    float f3 = ((sh6) arrayList.get(i3)).a.a[i] / j2;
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
                ((LinearLayout) fldVar.e).setVisibility(8);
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
        x04 x04Var = this.O;
        if (z) {
            cn.h3(x04Var, 300L);
            return;
        }
        cn.r(x04Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new qo4((Object) this, (byte) 20)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new fld[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.c[i2] = new fld(this);
            linearLayout.addView((LinearLayout) this.c[i2].e);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
