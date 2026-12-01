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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jj4 extends ka {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public jj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // bc9
    public final int b() {
        return this.e.n.size();
    }

    @Override // bc9
    public final int d(int i) {
        hj4 hj4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (hj4Var = (hj4) arrayList.get(i)) == null) {
            return 3;
        }
        return hj4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c7  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        hj4 hj4Var = (hj4) arrayList.get(i);
        if (hj4Var != null) {
            int i3 = i + 1;
            byte b = 3;
            boolean z = i3 < arrayList.size() && ((hj4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = yc9Var.f;
            View view = yc9Var.a;
            if (i4 == 0) {
                ((mi5) view).setText(hj4Var.c);
                return;
            }
            if (i4 != 2) {
                if (i4 == 3) {
                    lqb lqbVar = (lqb) view;
                    if (TextUtils.isEmpty(hj4Var.c)) {
                        lqbVar.setText(null);
                        lqbVar.setFixedSize(12);
                    } else {
                        lqbVar.setFixedSize(0);
                        lqbVar.setText(hj4Var.c);
                    }
                    lqbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        zpb zpbVar = (zpb) view;
                        zpbVar.f(hj4Var.c, filtersSetupActivity.getMessagesController().m4, z);
                        zpbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    kj4 kj4Var = (kj4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = hj4Var.e;
                    kj4Var.d = z;
                    kj4Var.e = tL_dialogFilterSuggested;
                    kj4Var.setWillNotDraw(!z);
                    kj4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    kj4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                lj4 lj4Var = (lj4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = ctb.w0(null, ctb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.k7, false), mode));
                co2 co2Var = new co2(drawable, drawable2);
                lj4Var.a.l(((Object) hj4Var.c) + "", false);
                lj4Var.b.setImageDrawable(co2Var);
                return;
            }
            fj4 fj4Var = (fj4) view;
            lf7 lf7Var = hj4Var.d;
            ImageView imageView = fj4Var.c;
            dra draVar = fj4Var.a;
            View view2 = fj4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = fj4Var.I;
            lf7 lf7Var2 = fj4Var.y;
            int i5 = lf7Var2 == null ? -1 : lf7Var2.a;
            fj4Var.y = lf7Var;
            int i6 = lf7Var == null ? -1 : lf7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().m4 ? lf7Var.m : -1;
            if (i7 < 0 || lf7Var.m == fj4Var.e) {
                i2 = 0;
            } else {
                int M = gl.M(22.0f);
                int[] iArr = ctb.r8;
                fj4Var.e = i7;
                i2 = 0;
                ShapeDrawable K = ctb.K(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                fj4Var.e = i7;
                aub.B(view2, K, aub.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != fj4Var.d) {
                ValueAnimator valueAnimator = fj4Var.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (i5 == i6) {
                    float alpha = imageView.getAlpha();
                    float f = i7 >= 0 ? 0.0f : 1.0f;
                    float[] fArr = new float[2];
                    fArr[i2] = alpha;
                    fArr[1] = f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    fj4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new dh4(fj4Var, b));
                    fj4Var.E.setInterpolator(q53.h);
                    fj4Var.E.setDuration(340L);
                    fj4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    fj4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                fj4Var.d = i7;
            }
            fj4Var.n.setVisibility(lf7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!lf7Var.d()) {
                int i8 = lf7Var.g;
                int i9 = fg7.t5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ve6.M0(2131750748, null));
                    }
                    if ((lf7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ve6.M0(2131750675, null));
                    }
                    if ((lf7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ve6.M0(2131750731, null));
                    }
                    if ((lf7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ve6.M0(2131750757, null));
                    }
                    if ((lf7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ve6.M0(2131750758, null));
                    }
                    if (lf7Var.h.isEmpty() || !lf7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ve6.G(lf7Var.i.size() + lf7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(ve6.M0(2131750683, null));
                    } else {
                        str = null;
                    }
                    String str2 = lf7Var.b;
                    if (lf7Var.d()) {
                        str2 = ve6.M0(2131750764, str);
                    }
                    if (!z3) {
                        fj4Var.x = fj4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable A5 = a87.A5(m00.f(draVar, str2, false, null, 0), lf7Var.c, draVar.getPaint().getFontMetricsInt(), false);
                    draVar.setEmojiCacheType(!lf7Var.n ? 26 : 0);
                    draVar.l(A5, false);
                    fj4Var.b.setText(sb);
                    fj4Var.w = z;
                    d = lf7Var.d();
                    ImageView imageView2 = fj4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    fj4Var.invalidate();
                }
            }
            sb.append(ve6.M0(2131750764, null));
            if (lf7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(ve6.G(lf7Var.i.size() + lf7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = lf7Var.b;
            if (lf7Var.d()) {
            }
            if (!z3) {
            }
            Spannable A52 = a87.A5(m00.f(draVar, str22, false, null, 0), lf7Var.c, draVar.getPaint().getFontMetricsInt(), false);
            draVar.setEmojiCacheType(!lf7Var.n ? 26 : 0);
            draVar.l(A52, false);
            fj4Var.b.setText(sb);
            fj4Var.w = z;
            d = lf7Var.d();
            ImageView imageView22 = fj4Var.h;
            if (d) {
            }
            fj4Var.invalidate();
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new mi5(context);
        } else if (i != 1) {
            if (i == 2) {
                fj4 fj4Var = new fj4(this.e, context);
                fj4Var.setOnReorderButtonTouchListener(new f8(this, fj4Var, r8));
                fj4Var.setOnOptionsClick(new ri3(this, (byte) 18));
                frameLayout = fj4Var;
            } else if (i == 3) {
                frameLayout = new lqb(context);
            } else if (i == 4) {
                lj4 lj4Var = new lj4(context);
                dra draVar = new dra(context);
                lj4Var.a = draVar;
                draVar.setTextSize(16);
                draVar.setGravity(ve6.a0 ? (byte) 5 : (byte) 3);
                int i2 = ctb.o6;
                aub.W(draVar, i2, null);
                draVar.setTag(Integer.valueOf(i2));
                lj4Var.addView(draVar);
                ImageView imageView = new ImageView(context);
                lj4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                lj4Var.addView(imageView);
                frameLayout = lj4Var;
            } else if (i != 6) {
                kj4 kj4Var = new kj4(context);
                TextView textView = new TextView(context);
                kj4Var.a = textView;
                aub.X(textView, ctb.G6, null);
                yo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(ve6.a0 ? 5 : 3);
                kj4Var.addView(textView, uxe.d(-2, -2.0f, ve6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                kj4Var.b = textView2;
                aub.X(textView2, ctb.z6, null);
                yo8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(ve6.a0 ? 5 : 3);
                kj4Var.addView(textView2, uxe.d(-2, -2.0f, ve6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                m09 m09Var = new m09(context);
                kj4Var.c = m09Var;
                m09Var.setText(ve6.M0(2131754479, null));
                aub.X(m09Var, ctb.Ji, null);
                m09Var.setProgressColor(ctb.w0(null, ctb.Ei, false));
                int i3 = ctb.Fi;
                int w0 = ctb.w0(null, i3, false);
                ctb.w0(null, ctb.Hi, false);
                m09Var.setBackground(usb.e(w0, 14.0f));
                Drawable background = m09Var.getBackground();
                wtb M = aub.M(i3);
                m09Var.setBackground(background);
                aub.j(m09Var, background, M, null, null);
                kj4Var.addView(m09Var, uxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                kj4Var.setAddOnClickListener(new pf3(this, kj4Var, (byte) 12));
                frameLayout = kj4Var;
            } else {
                frameLayout = new zpb(context);
            }
        } else {
            SpannableStringBuilder T2 = gl.T2(ve6.a0(null, null, 2131751672, new Object[0]));
            gj4 gj4Var = new gj4(context);
            u69 u69Var = new u69(context);
            gj4Var.a = u69Var;
            u69Var.f(R.raw.filters, 90, 90, null);
            u69Var.setScaleType(ImageView.ScaleType.CENTER);
            u69Var.d();
            u69Var.setImportantForAccessibility(2);
            gj4Var.addView(u69Var, uxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            u69Var.setOnClickListener(new ri3(gj4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            aub.X(textView3, ctb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(T2);
            gj4Var.addView(textView3, uxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = gj4Var;
        }
        return new db9(frameLayout);
    }
}
