// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rj4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public rj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // vb9
    public final int b() {
        return this.e.n.size();
    }

    @Override // vb9
    public final int d(int i) {
        pj4 pj4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (pj4Var = (pj4) arrayList.get(i)) == null) {
            return 3;
        }
        return pj4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c9  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        pj4 pj4Var = (pj4) arrayList.get(i);
        if (pj4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((pj4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = rc9Var.f;
            View view = rc9Var.a;
            if (i3 == 0) {
                ((xi5) view).setText(pj4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    hse hseVar = (hse) view;
                    if (TextUtils.isEmpty(pj4Var.c)) {
                        hseVar.setText(null);
                        hseVar.setFixedSize(12);
                    } else {
                        hseVar.setFixedSize(0);
                        hseVar.setText(pj4Var.c);
                    }
                    hseVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        vre vreVar = (vre) view;
                        vreVar.f(pj4Var.c, filtersSetupActivity.getMessagesController().s4, z2);
                        vreVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    sj4 sj4Var = (sj4) view;
                    sub subVar = pj4Var.e;
                    sj4Var.d = z2;
                    sj4Var.e = subVar;
                    sj4Var.setWillNotDraw(!z2);
                    sj4Var.a.setText(subVar.filter.title.text);
                    sj4Var.b.setText(subVar.description);
                    return;
                }
                tj4 tj4Var = (tj4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = ave.v0(null, ave.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.e7, false), mode));
                in2 in2Var = new in2(drawable, drawable2);
                tj4Var.a.l(((Object) pj4Var.c) + "", false);
                tj4Var.b.setImageDrawable(in2Var);
                return;
            }
            nj4 nj4Var = (nj4) view;
            mf7 mf7Var = pj4Var.d;
            ImageView imageView = nj4Var.c;
            kpa kpaVar = nj4Var.a;
            View view2 = nj4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = nj4Var.L;
            mf7 mf7Var2 = nj4Var.y;
            int i4 = mf7Var2 == null ? -1 : mf7Var2.a;
            nj4Var.y = mf7Var;
            int i5 = mf7Var == null ? -1 : mf7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().s4 ? mf7Var.m : -1;
            if (i6 >= 0 && mf7Var.m != nj4Var.e) {
                int M = pm.M(22.0f);
                int[] iArr = ave.l8;
                nj4Var.e = i6;
                ShapeDrawable I = ave.I(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                nj4Var.e = i6;
                bwe.B(view2, I, bwe.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != nj4Var.d) {
                ValueAnimator valueAnimator = nj4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (i4 == i5) {
                    float alpha = imageView.getAlpha();
                    float f = i6 >= 0 ? 0.0f : 1.0f;
                    float[] fArr = new float[2];
                    fArr[0] = alpha;
                    fArr[c] = f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    nj4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new nb4(nj4Var, b));
                    nj4Var.H.setInterpolator(t43.h);
                    nj4Var.H.setDuration(340L);
                    nj4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    nj4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                nj4Var.d = i6;
            }
            nj4Var.n.setVisibility(mf7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!mf7Var.d()) {
                int i7 = mf7Var.g;
                int i8 = gg7.B5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.M0(2131750714, null));
                    }
                    if ((mf7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.M0(2131750641, null));
                    }
                    if ((mf7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.M0(2131750697, null));
                    }
                    if ((mf7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.M0(2131750723, null));
                    }
                    if ((mf7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.M0(2131750724, null));
                    }
                    if (mf7Var.h.isEmpty() || !mf7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.G(mf7Var.i.size() + mf7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(rf6.M0(2131750649, null));
                    } else {
                        str = null;
                    }
                    String str2 = mf7Var.b;
                    if (mf7Var.d()) {
                        str2 = rf6.M0(2131750730, str);
                    }
                    if (!z) {
                        nj4Var.x = nj4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable Q5 = z77.Q5(c50.f(kpaVar, str2, false, null, 0), mf7Var.c, kpaVar.getPaint().getFontMetricsInt(), false);
                    kpaVar.setEmojiCacheType(!mf7Var.n ? 26 : 0);
                    kpaVar.l(Q5, false);
                    nj4Var.b.setText(sb);
                    nj4Var.w = z2;
                    d = mf7Var.d();
                    ImageView imageView2 = nj4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    nj4Var.invalidate();
                }
            }
            sb.append(rf6.M0(2131750730, null));
            if (mf7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(rf6.G(mf7Var.i.size() + mf7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = mf7Var.b;
            if (mf7Var.d()) {
            }
            if (!z) {
            }
            Spannable Q52 = z77.Q5(c50.f(kpaVar, str22, false, null, 0), mf7Var.c, kpaVar.getPaint().getFontMetricsInt(), false);
            kpaVar.setEmojiCacheType(!mf7Var.n ? 26 : 0);
            kpaVar.l(Q52, false);
            nj4Var.b.setText(sb);
            nj4Var.w = z2;
            d = mf7Var.d();
            ImageView imageView22 = nj4Var.h;
            if (d) {
            }
            nj4Var.invalidate();
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new xi5(context);
        } else if (i != 1) {
            if (i == 2) {
                nj4 nj4Var = new nj4(this.e, context);
                nj4Var.setOnReorderButtonTouchListener(new h8(this, nj4Var, r8));
                nj4Var.setOnOptionsClick(new dg3(this, (byte) 20));
                frameLayout = nj4Var;
            } else if (i == 3) {
                frameLayout = new hse(context);
            } else if (i == 4) {
                tj4 tj4Var = new tj4(context);
                kpa kpaVar = new kpa(context);
                tj4Var.a = kpaVar;
                kpaVar.setTextSize(16);
                kpaVar.setGravity(rf6.a0 ? (byte) 5 : (byte) 3);
                int i2 = ave.i6;
                bwe.W(kpaVar, i2, null);
                kpaVar.setTag(Integer.valueOf(i2));
                tj4Var.addView(kpaVar);
                ImageView imageView = new ImageView(context);
                tj4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                tj4Var.addView(imageView);
                frameLayout = tj4Var;
            } else if (i != 6) {
                sj4 sj4Var = new sj4(context);
                TextView textView = new TextView(context);
                sj4Var.a = textView;
                bwe.X(textView, ave.A6, null);
                qp8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(rf6.a0 ? 5 : 3);
                sj4Var.addView(textView, g2i.d(-2, -2.0f, rf6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                sj4Var.b = textView2;
                bwe.X(textView2, ave.t6, null);
                qp8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(rf6.a0 ? 5 : 3);
                sj4Var.addView(textView2, g2i.d(-2, -2.0f, rf6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                w09 w09Var = new w09(context);
                sj4Var.c = w09Var;
                w09Var.setText(rf6.M0(2131754479, null));
                bwe.X(w09Var, ave.Bi, null);
                w09Var.setProgressColor(ave.v0(null, ave.wi, false));
                int i3 = ave.xi;
                int v0 = ave.v0(null, i3, false);
                ave.v0(null, ave.zi, false);
                w09Var.setBackground(sue.e(v0, 14.0f));
                Drawable background = w09Var.getBackground();
                xve M = bwe.M(i3);
                w09Var.setBackground(background);
                bwe.j(w09Var, background, M, null, null);
                sj4Var.addView(w09Var, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                sj4Var.setAddOnClickListener(new ug3(this, sj4Var, (byte) 12));
                frameLayout = sj4Var;
            } else {
                frameLayout = new vre(context);
            }
        } else {
            SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, 2131751638, new Object[0]));
            oj4 oj4Var = new oj4(context);
            d79 d79Var = new d79(context);
            oj4Var.a = d79Var;
            d79Var.f(R.raw.filters, 90, 90, null);
            d79Var.setScaleType(ImageView.ScaleType.CENTER);
            d79Var.d();
            d79Var.setImportantForAccessibility(2);
            oj4Var.addView(d79Var, g2i.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            d79Var.setOnClickListener(new dg3(oj4Var, (byte) 19));
            TextView textView3 = new TextView(context);
            bwe.X(textView3, ave.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(X2);
            oj4Var.addView(textView3, g2i.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = oj4Var;
        }
        return new bb9(frameLayout);
    }
}
