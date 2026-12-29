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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class em4 extends ma {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public em4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // gh9
    public final int b() {
        return this.e.n.size();
    }

    @Override // gh9
    public final int d(int i) {
        cm4 cm4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (cm4Var = (cm4) arrayList.get(i)) == null) {
            return 3;
        }
        return cm4Var.a;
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        cm4 cm4Var = (cm4) arrayList.get(i);
        if (cm4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((cm4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = ci9Var.f;
            View view = ci9Var.a;
            if (i3 == 0) {
                ((bm5) view).setText(cm4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    fje fjeVar = (fje) view;
                    if (TextUtils.isEmpty(cm4Var.c)) {
                        fjeVar.setText(null);
                        fjeVar.setFixedSize(12);
                    } else {
                        fjeVar.setFixedSize(0);
                        fjeVar.setText(cm4Var.c);
                    }
                    fjeVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        tie tieVar = (tie) view;
                        tieVar.f(cm4Var.c, filtersSetupActivity.getMessagesController().s4, z2);
                        tieVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    fm4 fm4Var = (fm4) view;
                    i0c i0cVar = cm4Var.e;
                    fm4Var.d = z2;
                    fm4Var.e = i0cVar;
                    fm4Var.setWillNotDraw(!z2);
                    fm4Var.a.setText(i0cVar.filter.title.text);
                    fm4Var.b.setText(i0cVar.description);
                    return;
                }
                gm4 gm4Var = (gm4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = yle.v0(null, yle.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.e7, false), mode));
                wo2 wo2Var = new wo2(drawable, drawable2);
                gm4Var.a.l(((Object) cm4Var.c) + "", false);
                gm4Var.b.setImageDrawable(wo2Var);
                return;
            }
            am4 am4Var = (am4) view;
            sj7 sj7Var = cm4Var.d;
            ImageView imageView = am4Var.c;
            bwa bwaVar = am4Var.a;
            View view2 = am4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = am4Var.L;
            sj7 sj7Var2 = am4Var.y;
            int i4 = sj7Var2 == null ? -1 : sj7Var2.a;
            am4Var.y = sj7Var;
            int i5 = sj7Var == null ? -1 : sj7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().s4 ? sj7Var.m : -1;
            if (i6 >= 0 && sj7Var.m != am4Var.e) {
                int M = nm.M(22.0f);
                int[] iArr = yle.l8;
                am4Var.e = i6;
                ShapeDrawable I = yle.I(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                am4Var.e = i6;
                ane.B(view2, I, ane.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != am4Var.d) {
                ValueAnimator valueAnimator = am4Var.H;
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
                    am4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new od4(am4Var, b));
                    am4Var.H.setInterpolator(i63.h);
                    am4Var.H.setDuration(340L);
                    am4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    am4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                am4Var.d = i6;
            }
            am4Var.n.setVisibility(sj7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!sj7Var.d()) {
                int i7 = sj7Var.g;
                int i8 = mk7.B5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.M0(2131750714, null));
                    }
                    if ((sj7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.M0(2131750641, null));
                    }
                    if ((sj7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.M0(2131750697, null));
                    }
                    if ((sj7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.M0(2131750723, null));
                    }
                    if ((sj7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.M0(2131750724, null));
                    }
                    if (sj7Var.h.isEmpty() || !sj7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.G(sj7Var.i.size() + sj7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(fj6.M0(2131750649, null));
                    } else {
                        str = null;
                    }
                    String str2 = sj7Var.b;
                    if (sj7Var.d()) {
                        str2 = fj6.M0(2131750730, str);
                    }
                    if (!z) {
                        am4Var.x = am4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable Q5 = dc7.Q5(h50.f(bwaVar, str2, false, null, 0), sj7Var.c, bwaVar.getPaint().getFontMetricsInt(), false);
                    bwaVar.setEmojiCacheType(!sj7Var.n ? 26 : 0);
                    bwaVar.l(Q5, false);
                    am4Var.b.setText(sb);
                    am4Var.w = z2;
                    d = sj7Var.d();
                    ImageView imageView2 = am4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    am4Var.invalidate();
                }
            }
            sb.append(fj6.M0(2131750730, null));
            if (sj7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(fj6.G(sj7Var.i.size() + sj7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = sj7Var.b;
            if (sj7Var.d()) {
            }
            if (!z) {
            }
            Spannable Q52 = dc7.Q5(h50.f(bwaVar, str22, false, null, 0), sj7Var.c, bwaVar.getPaint().getFontMetricsInt(), false);
            bwaVar.setEmojiCacheType(!sj7Var.n ? 26 : 0);
            bwaVar.l(Q52, false);
            am4Var.b.setText(sb);
            am4Var.w = z2;
            d = sj7Var.d();
            ImageView imageView22 = am4Var.h;
            if (d) {
            }
            am4Var.invalidate();
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new bm5(context);
        } else if (i != 1) {
            if (i == 2) {
                am4 am4Var = new am4(this.e, context);
                am4Var.setOnReorderButtonTouchListener(new f8(this, am4Var, r8));
                am4Var.setOnOptionsClick(new uh3(this, (byte) 20));
                frameLayout = am4Var;
            } else if (i == 3) {
                frameLayout = new fje(context);
            } else if (i == 4) {
                gm4 gm4Var = new gm4(context);
                bwa bwaVar = new bwa(context);
                gm4Var.a = bwaVar;
                bwaVar.setTextSize(16);
                bwaVar.setGravity(fj6.a0 ? (byte) 5 : (byte) 3);
                int i2 = yle.i6;
                ane.W(bwaVar, i2, null);
                bwaVar.setTag(Integer.valueOf(i2));
                gm4Var.addView(bwaVar);
                ImageView imageView = new ImageView(context);
                gm4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                gm4Var.addView(imageView);
                frameLayout = gm4Var;
            } else if (i != 6) {
                fm4 fm4Var = new fm4(context);
                TextView textView = new TextView(context);
                fm4Var.a = textView;
                ane.X(textView, yle.A6, null);
                nu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(fj6.a0 ? 5 : 3);
                fm4Var.addView(textView, euh.d(-2, -2.0f, fj6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                fm4Var.b = textView2;
                ane.X(textView2, yle.t6, null);
                nu8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(fj6.a0 ? 5 : 3);
                fm4Var.addView(textView2, euh.d(-2, -2.0f, fj6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                d69 d69Var = new d69(context);
                fm4Var.c = d69Var;
                d69Var.setText(fj6.M0(2131754479, null));
                ane.X(d69Var, yle.Bi, null);
                d69Var.setProgressColor(yle.v0(null, yle.wi, false));
                int i3 = yle.xi;
                int v0 = yle.v0(null, i3, false);
                yle.v0(null, yle.zi, false);
                d69Var.setBackground(qle.e(v0, 14.0f));
                Drawable background = d69Var.getBackground();
                wme M = ane.M(i3);
                d69Var.setBackground(background);
                ane.j(d69Var, background, M, null, null);
                fm4Var.addView(d69Var, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                fm4Var.setAddOnClickListener(new vh3(this, fm4Var, (byte) 13));
                frameLayout = fm4Var;
            } else {
                frameLayout = new tie(context);
            }
        } else {
            SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, 2131751638, new Object[0]));
            bm4 bm4Var = new bm4(context);
            lc9 lc9Var = new lc9(context);
            bm4Var.a = lc9Var;
            lc9Var.f(R.raw.filters, 90, 90, null);
            lc9Var.setScaleType(ImageView.ScaleType.CENTER);
            lc9Var.d();
            lc9Var.setImportantForAccessibility(2);
            bm4Var.addView(lc9Var, euh.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            lc9Var.setOnClickListener(new uh3(bm4Var, (byte) 19));
            TextView textView3 = new TextView(context);
            ane.X(textView3, yle.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(X2);
            bm4Var.addView(textView3, euh.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = bm4Var;
        }
        return new mg9(frameLayout);
    }
}
