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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class g96 extends FrameLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public Drawable I;
    public xv9 J;
    public final ayb K;
    public final ex3 L;
    public DecimalFormat M;
    public boolean a;
    public final LinearLayout b;
    public q9d[] c;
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

    public g96(Context context, ayb aybVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.H = true;
        this.L = new ex3(this, (byte) 22);
        this.K = aybVar;
        setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_chevron_right_black_18dp);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(bm.M(12.0f));
        radialProgressView.setStrokeWidth(bm.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, j3f.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, j3f.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, j3f.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, j3f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, j3f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = eyb.d5;
        TextView textView = this.d;
        ayb aybVar = this.K;
        gzb.X(textView, i, aybVar);
        gzb.X(this.e, i, aybVar);
        int i2 = eyb.Pj;
        gzb.s(this.f, i2, aybVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(eyb.u0(i2, aybVar));
        this.I = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = bm.M(4.0f);
        this.J = eyb.g0(M, M, M, M, eyb.u0(eyb.b5, aybVar), eyb.u0(eyb.c6, aybVar), -16777216);
        lp2 lp2Var = new lp2(this.I, this.J, bm.M(3.0f), bm.M(3.0f));
        lp2Var.x = true;
        setBackground(lp2Var);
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
            if (((fb6) arrayList.get(i10)).n) {
                j2 += ((fb6) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            q9d q9dVar = this.c[i11];
            int i12 = i11 % 2;
            fb6 fb6Var = (fb6) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = fb6Var.n;
            zl1 zl1Var = fb6Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) q9dVar.d;
                TextView textView2 = (TextView) q9dVar.b;
                TextView textView3 = (TextView) q9dVar.c;
                an anVar = (an) q9dVar.a;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i9);
                int i13 = i11;
                long j3 = zl1Var.a[i];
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
                        charSequence = vk1.L("TON " + this.M.format(j3 / 1.0E9d), anVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + mj0.h().e((long) (j3 / f), "USD");
                    }
                } else if (i2 != 2) {
                    float f2 = j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i14 = 0;
                        while (f2 >= 1000.0f && i14 < bm.h0.length - 1) {
                            f2 /= 1000.0f;
                            i14++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + bm.h0[i14];
                    }
                } else if (i12 == 0) {
                    charSequence = k9b.c1(false, "XTR ".concat(ii6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + mj0.h().e((long) (j3 / f), "USD");
                }
                anVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(ii6.a0(null, null, i12 == 0 ? 2131752210 : 2131752209, zl1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(k9b.c1(false, ii6.a0(null, null, i12 == 0 ? 2131752208 : 2131752209, zl1Var.d), 0.7f, null));
                } else {
                    textView2.setText(zl1Var.d);
                }
                int i15 = zl1Var.g;
                ayb aybVar = this.K;
                if (i15 < 0 || !eyb.d1(i15)) {
                    fzb fzbVar = gzb.a;
                    anVar.setTag(R.id.theme_bind, null);
                    anVar.setTextColor(eyb.A0().o() ? zl1Var.i : zl1Var.h);
                } else {
                    gzb.X(anVar, zl1Var.g, aybVar);
                }
                int i16 = eyb.d5;
                gzb.X(textView2, i16, aybVar);
                if (!this.F || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    gzb.X(textView3, i16, aybVar);
                    i3 = i13;
                    float f3 = ((fb6) arrayList.get(i3)).a.a[i] / j2;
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
                ((LinearLayout) q9dVar.d).setVisibility(8);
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
        ex3 ex3Var = this.L;
        if (z) {
            bm.g3(ex3Var, 300L);
            return;
        }
        bm.r(ex3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new qx4((Object) this, (byte) 18)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new q9d[i];
        for (int i2 = 0; i2 < i; i2++) {
            q9d[] q9dVarArr = this.c;
            q9d q9dVar = new q9d();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            q9dVar.d = linearLayout2;
            linearLayout2.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
            if (this.F) {
                TextView textView = new TextView(getContext());
                q9dVar.c = textView;
                linearLayout2.addView(textView);
                textView.getLayoutParams().width = bm.M(36.0f);
                textView.setVisibility(8);
                textView.setTypeface(bm.o());
                textView.setTextSize(1, 13.0f);
            }
            TextView textView2 = new TextView(getContext());
            q9dVar.b = textView2;
            linearLayout2.addView(textView2, j3f.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
            an anVar = new an(getContext());
            q9dVar.a = anVar;
            linearLayout2.addView(anVar, j3f.o(-1, -2));
            textView2.setGravity(8388611);
            anVar.setGravity(8388613);
            anVar.setTypeface(bm.o());
            anVar.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 13.0f);
            q9dVarArr[i2] = q9dVar;
            linearLayout.addView((LinearLayout) this.c[i2].d);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
