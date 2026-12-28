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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dm4 extends ma {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public dm4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // of9
    public final int b() {
        return this.e.n.size();
    }

    @Override // of9
    public final int d(int i) {
        bm4 bm4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (bm4Var = (bm4) arrayList.get(i)) == null) {
            return 3;
        }
        return bm4Var.a;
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        bm4 bm4Var = (bm4) arrayList.get(i);
        if (bm4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((bm4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = kg9Var.f;
            View view = kg9Var.a;
            if (i3 == 0) {
                ((zl5) view).setText(bm4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    jge jgeVar = (jge) view;
                    if (TextUtils.isEmpty(bm4Var.c)) {
                        jgeVar.setText(null);
                        jgeVar.setFixedSize(12);
                    } else {
                        jgeVar.setFixedSize(0);
                        jgeVar.setText(bm4Var.c);
                    }
                    jgeVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        xfe xfeVar = (xfe) view;
                        xfeVar.f(bm4Var.c, filtersSetupActivity.getMessagesController().s4, z2);
                        xfeVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    em4 em4Var = (em4) view;
                    ayb aybVar = bm4Var.e;
                    em4Var.d = z2;
                    em4Var.e = aybVar;
                    em4Var.setWillNotDraw(!z2);
                    em4Var.a.setText(aybVar.filter.title.text);
                    em4Var.b.setText(aybVar.description);
                    return;
                }
                fm4 fm4Var = (fm4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = aje.v0(null, aje.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.e7, false), mode));
                vo2 vo2Var = new vo2(drawable, drawable2);
                fm4Var.a.l(((Object) bm4Var.c) + "", false);
                fm4Var.b.setImageDrawable(vo2Var);
                return;
            }
            zl4 zl4Var = (zl4) view;
            ni7 ni7Var = bm4Var.d;
            ImageView imageView = zl4Var.c;
            hua huaVar = zl4Var.a;
            View view2 = zl4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = zl4Var.L;
            ni7 ni7Var2 = zl4Var.y;
            int i4 = ni7Var2 == null ? -1 : ni7Var2.a;
            zl4Var.y = ni7Var;
            int i5 = ni7Var == null ? -1 : ni7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().s4 ? ni7Var.m : -1;
            if (i6 >= 0 && ni7Var.m != zl4Var.e) {
                int M = nm.M(22.0f);
                int[] iArr = aje.l8;
                zl4Var.e = i6;
                ShapeDrawable I = aje.I(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                zl4Var.e = i6;
                cke.B(view2, I, cke.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != zl4Var.d) {
                ValueAnimator valueAnimator = zl4Var.H;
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
                    zl4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new nd4(zl4Var, b));
                    zl4Var.H.setInterpolator(h63.h);
                    zl4Var.H.setDuration(340L);
                    zl4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    zl4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                zl4Var.d = i6;
            }
            zl4Var.n.setVisibility(ni7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!ni7Var.d()) {
                int i7 = ni7Var.g;
                int i8 = gj7.B5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.M0(2131750714, null));
                    }
                    if ((ni7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.M0(2131750641, null));
                    }
                    if ((ni7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.M0(2131750697, null));
                    }
                    if ((ni7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.M0(2131750723, null));
                    }
                    if ((ni7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.M0(2131750724, null));
                    }
                    if (ni7Var.h.isEmpty() || !ni7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.G(ni7Var.i.size() + ni7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(ki6.M0(2131750649, null));
                    } else {
                        str = null;
                    }
                    String str2 = ni7Var.b;
                    if (ni7Var.d()) {
                        str2 = ki6.M0(2131750730, str);
                    }
                    if (!z) {
                        zl4Var.x = zl4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable P5 = xa7.P5(h50.f(huaVar, str2, false, null, 0), ni7Var.c, huaVar.getPaint().getFontMetricsInt(), false);
                    huaVar.setEmojiCacheType(!ni7Var.n ? 26 : 0);
                    huaVar.l(P5, false);
                    zl4Var.b.setText(sb);
                    zl4Var.w = z2;
                    d = ni7Var.d();
                    ImageView imageView2 = zl4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    zl4Var.invalidate();
                }
            }
            sb.append(ki6.M0(2131750730, null));
            if (ni7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(ki6.G(ni7Var.i.size() + ni7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = ni7Var.b;
            if (ni7Var.d()) {
            }
            if (!z) {
            }
            Spannable P52 = xa7.P5(h50.f(huaVar, str22, false, null, 0), ni7Var.c, huaVar.getPaint().getFontMetricsInt(), false);
            huaVar.setEmojiCacheType(!ni7Var.n ? 26 : 0);
            huaVar.l(P52, false);
            zl4Var.b.setText(sb);
            zl4Var.w = z2;
            d = ni7Var.d();
            ImageView imageView22 = zl4Var.h;
            if (d) {
            }
            zl4Var.invalidate();
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new zl5(context);
        } else if (i != 1) {
            if (i == 2) {
                zl4 zl4Var = new zl4(this.e, context);
                zl4Var.setOnReorderButtonTouchListener(new f8(this, zl4Var, r8));
                zl4Var.setOnOptionsClick(new th3(this, (byte) 20));
                frameLayout = zl4Var;
            } else if (i == 3) {
                frameLayout = new jge(context);
            } else if (i == 4) {
                fm4 fm4Var = new fm4(context);
                hua huaVar = new hua(context);
                fm4Var.a = huaVar;
                huaVar.setTextSize(16);
                huaVar.setGravity(ki6.a0 ? (byte) 5 : (byte) 3);
                int i2 = aje.i6;
                cke.W(huaVar, i2, null);
                huaVar.setTag(Integer.valueOf(i2));
                fm4Var.addView(huaVar);
                ImageView imageView = new ImageView(context);
                fm4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                fm4Var.addView(imageView);
                frameLayout = fm4Var;
            } else if (i != 6) {
                em4 em4Var = new em4(context);
                TextView textView = new TextView(context);
                em4Var.a = textView;
                cke.X(textView, aje.A6, null);
                vs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(ki6.a0 ? 5 : 3);
                em4Var.addView(textView, nqh.d(-2, -2.0f, ki6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                em4Var.b = textView2;
                cke.X(textView2, aje.t6, null);
                vs8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(ki6.a0 ? 5 : 3);
                em4Var.addView(textView2, nqh.d(-2, -2.0f, ki6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                l49 l49Var = new l49(context);
                em4Var.c = l49Var;
                l49Var.setText(ki6.M0(2131754479, null));
                cke.X(l49Var, aje.Bi, null);
                l49Var.setProgressColor(aje.v0(null, aje.wi, false));
                int i3 = aje.xi;
                int v0 = aje.v0(null, i3, false);
                aje.v0(null, aje.zi, false);
                l49Var.setBackground(sie.e(v0, 14.0f));
                Drawable background = l49Var.getBackground();
                yje M = cke.M(i3);
                l49Var.setBackground(background);
                cke.j(l49Var, background, M, null, null);
                em4Var.addView(l49Var, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                em4Var.setAddOnClickListener(new uh3(this, em4Var, (byte) 13));
                frameLayout = em4Var;
            } else {
                frameLayout = new xfe(context);
            }
        } else {
            SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, 2131751638, new Object[0]));
            am4 am4Var = new am4(context);
            sa9 sa9Var = new sa9(context);
            am4Var.a = sa9Var;
            sa9Var.f(R.raw.filters, 90, 90, null);
            sa9Var.setScaleType(ImageView.ScaleType.CENTER);
            sa9Var.d();
            sa9Var.setImportantForAccessibility(2);
            am4Var.addView(sa9Var, nqh.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            sa9Var.setOnClickListener(new th3(am4Var, (byte) 19));
            TextView textView3 = new TextView(context);
            cke.X(textView3, aje.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(X2);
            am4Var.addView(textView3, nqh.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = am4Var;
        }
        return new ue9(frameLayout);
    }
}
