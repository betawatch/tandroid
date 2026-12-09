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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class j86 extends FrameLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public Drawable I;
    public pg0 J;
    public final iwb K;
    public final qw3 L;
    public DecimalFormat M;
    public boolean a;
    public final LinearLayout b;
    public t7d[] c;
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

    public j86(Context context, iwb iwbVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.H = true;
        this.L = new qw3(this, (byte) 22);
        this.K = iwbVar;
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
        addView(linearLayout, k1f.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, k1f.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, k1f.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, k1f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, k1f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public void b() {
        int i = nwb.j5;
        TextView textView = this.d;
        iwb iwbVar = this.K;
        lxb.X(textView, i, iwbVar);
        lxb.X(this.e, i, iwbVar);
        int i2 = nwb.Vj;
        lxb.s(this.f, i2, iwbVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(nwb.w0(i2, iwbVar));
        this.I = getContext().getResources().getDrawable(R.drawable.stats_tooltip).mutate();
        int M = bm.M(4.0f);
        this.J = nwb.i0(M, M, M, M, nwb.w0(nwb.h5, iwbVar), nwb.w0(nwb.i6, iwbVar), -16777216);
        zo2 zo2Var = new zo2(this.I, this.J, bm.M(3.0f), bm.M(3.0f));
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
            if (((ia6) arrayList.get(i10)).n) {
                j2 += ((ia6) arrayList.get(i10)).a.a[i];
            }
        }
        int i11 = 0;
        while (i11 < length) {
            t7d t7dVar = this.c[i11];
            int i12 = i11 % 2;
            ia6 ia6Var = (ia6) arrayList.get((i2 == i8 || i2 == i7) ? i11 / 2 : i11);
            boolean z4 = ia6Var.n;
            zl1 zl1Var = ia6Var.a;
            if (z4) {
                LinearLayout linearLayout = (LinearLayout) t7dVar.d;
                TextView textView2 = (TextView) t7dVar.b;
                TextView textView3 = (TextView) t7dVar.c;
                an anVar = (an) t7dVar.a;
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
                        charSequence = "≈" + lj0.h().e((long) (j3 / f), "USD");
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
                    charSequence = y7b.b1(false, "XTR ".concat(kh6.E(j3, ' ')), 0.7f, null);
                } else {
                    charSequence = "≈" + lj0.h().e((long) (j3 / f), "USD");
                }
                anVar.setText(charSequence);
                if (i2 == 1) {
                    textView2.setText(kh6.a0(null, null, i12 == 0 ? 2131752209 : 2131752208, zl1Var.d));
                } else if (i2 == 2) {
                    textView2.setText(y7b.b1(false, kh6.a0(null, null, i12 == 0 ? 2131752207 : 2131752208, zl1Var.d), 0.7f, null));
                } else {
                    textView2.setText(zl1Var.d);
                }
                int i15 = zl1Var.g;
                iwb iwbVar = this.K;
                if (i15 < 0 || !nwb.f1(i15)) {
                    kxb kxbVar = lxb.a;
                    anVar.setTag(R.id.theme_bind, null);
                    anVar.setTextColor(nwb.C0().o() ? zl1Var.i : zl1Var.h);
                } else {
                    lxb.X(anVar, zl1Var.g, iwbVar);
                }
                int i16 = nwb.j5;
                lxb.X(textView2, i16, iwbVar);
                if (!this.F || textView3 == null) {
                    i3 = i13;
                    i4 = 2;
                    i5 = 1;
                } else {
                    textView3.setVisibility(0);
                    lxb.X(textView3, i16, iwbVar);
                    i3 = i13;
                    float f3 = ((ia6) arrayList.get(i3)).a.a[i] / j2;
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
                ((LinearLayout) t7dVar.d).setVisibility(8);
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
        qw3 qw3Var = this.L;
        if (z) {
            bm.g3(qw3Var, 300L);
            return;
        }
        bm.r(qw3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new cx4((Object) this, (byte) 17)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new t7d[i];
        for (int i2 = 0; i2 < i; i2++) {
            t7d[] t7dVarArr = this.c;
            t7d t7dVar = new t7d();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            t7dVar.d = linearLayout2;
            linearLayout2.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
            if (this.F) {
                TextView textView = new TextView(getContext());
                t7dVar.c = textView;
                linearLayout2.addView(textView);
                textView.getLayoutParams().width = bm.M(36.0f);
                textView.setVisibility(8);
                textView.setTypeface(bm.o());
                textView.setTextSize(1, 13.0f);
            }
            TextView textView2 = new TextView(getContext());
            t7dVar.b = textView2;
            linearLayout2.addView(textView2, k1f.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
            an anVar = new an(getContext());
            t7dVar.a = anVar;
            linearLayout2.addView(anVar, k1f.o(-1, -2));
            textView2.setGravity(8388611);
            anVar.setGravity(8388613);
            anVar.setTypeface(bm.o());
            anVar.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 13.0f);
            t7dVarArr[i2] = t7dVar;
            linearLayout.addView((LinearLayout) this.c[i2].d);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
