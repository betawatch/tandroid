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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pk4 extends na {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public pk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // ie9
    public final int b() {
        return this.e.n.size();
    }

    @Override // ie9
    public final int d(int i) {
        nk4 nk4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (nk4Var = (nk4) arrayList.get(i)) == null) {
            return 3;
        }
        return nk4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c3  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        nk4 nk4Var = (nk4) arrayList.get(i);
        if (nk4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((nk4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = ef9Var.f;
            View view = ef9Var.a;
            if (i3 == 0) {
                ((vj5) view).setText(nk4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    atb atbVar = (atb) view;
                    if (TextUtils.isEmpty(nk4Var.c)) {
                        atbVar.setText(null);
                        atbVar.setFixedSize(12);
                    } else {
                        atbVar.setFixedSize(0);
                        atbVar.setText(nk4Var.c);
                    }
                    atbVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        osb osbVar = (osb) view;
                        osbVar.f(nk4Var.c, filtersSetupActivity.getMessagesController().o4, z2);
                        osbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    qk4 qk4Var = (qk4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = nk4Var.e;
                    qk4Var.d = z2;
                    qk4Var.e = tL_dialogFilterSuggested;
                    qk4Var.setWillNotDraw(!z2);
                    qk4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    qk4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                rk4 rk4Var = (rk4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int x0 = svb.x0(null, svb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(x0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.k7, false), mode));
                uo2 uo2Var = new uo2(drawable, drawable2);
                rk4Var.a.l(((Object) nk4Var.c) + "", false);
                rk4Var.b.setImageDrawable(uo2Var);
                return;
            }
            lk4 lk4Var = (lk4) view;
            wg7 wg7Var = nk4Var.d;
            ImageView imageView = lk4Var.c;
            tta ttaVar = lk4Var.a;
            View view2 = lk4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = lk4Var.I;
            wg7 wg7Var2 = lk4Var.y;
            int i4 = wg7Var2 == null ? -1 : wg7Var2.a;
            lk4Var.y = wg7Var;
            int i5 = wg7Var == null ? -1 : wg7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().o4 ? wg7Var.m : -1;
            if (i6 >= 0 && wg7Var.m != lk4Var.e) {
                int M = ul.M(22.0f);
                int[] iArr = svb.r8;
                lk4Var.e = i6;
                ShapeDrawable K = svb.K(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                lk4Var.e = i6;
                qwb.B(view2, K, qwb.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i6 != lk4Var.d) {
                ValueAnimator valueAnimator = lk4Var.E;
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
                    lk4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new dc4((Object) lk4Var, (byte) 7));
                    lk4Var.E.setInterpolator(n63.h);
                    lk4Var.E.setDuration(340L);
                    lk4Var.E.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    lk4Var.E.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                lk4Var.d = i6;
            }
            lk4Var.n.setVisibility(wg7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!wg7Var.d()) {
                int i7 = wg7Var.g;
                int i8 = qh7.x5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.M0(2131750749, null));
                    }
                    if ((wg7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.M0(2131750676, null));
                    }
                    if ((wg7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.M0(2131750732, null));
                    }
                    if ((wg7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.M0(2131750758, null));
                    }
                    if ((wg7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.M0(2131750759, null));
                    }
                    if (wg7Var.h.isEmpty() || !wg7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.G(wg7Var.i.size() + wg7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(fg6.M0(2131750684, null));
                    } else {
                        str = null;
                    }
                    String str2 = wg7Var.b;
                    if (wg7Var.d()) {
                        str2 = fg6.M0(2131750765, str);
                    }
                    if (!z) {
                        lk4Var.x = lk4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable C5 = k97.C5(f10.f(ttaVar, str2, false, null, 0), wg7Var.c, ttaVar.getPaint().getFontMetricsInt(), false);
                    ttaVar.setEmojiCacheType(!wg7Var.n ? 26 : 0);
                    ttaVar.l(C5, false);
                    lk4Var.b.setText(sb);
                    lk4Var.w = z2;
                    d = wg7Var.d();
                    ImageView imageView2 = lk4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    lk4Var.invalidate();
                }
            }
            sb.append(fg6.M0(2131750765, null));
            if (wg7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(fg6.G(wg7Var.i.size() + wg7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = wg7Var.b;
            if (wg7Var.d()) {
            }
            if (!z) {
            }
            Spannable C52 = k97.C5(f10.f(ttaVar, str22, false, null, 0), wg7Var.c, ttaVar.getPaint().getFontMetricsInt(), false);
            ttaVar.setEmojiCacheType(!wg7Var.n ? 26 : 0);
            ttaVar.l(C52, false);
            lk4Var.b.setText(sb);
            lk4Var.w = z2;
            d = wg7Var.d();
            ImageView imageView22 = lk4Var.h;
            if (d) {
            }
            lk4Var.invalidate();
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new vj5(context);
        } else if (i != 1) {
            if (i == 2) {
                lk4 lk4Var = new lk4(this.e, context);
                lk4Var.setOnReorderButtonTouchListener(new h8(this, lk4Var, r8));
                lk4Var.setOnOptionsClick(new qj3(this, (byte) 18));
                frameLayout = lk4Var;
            } else if (i == 3) {
                frameLayout = new atb(context);
            } else if (i == 4) {
                rk4 rk4Var = new rk4(context);
                tta ttaVar = new tta(context);
                rk4Var.a = ttaVar;
                ttaVar.setTextSize(16);
                ttaVar.setGravity(fg6.a0 ? (byte) 5 : (byte) 3);
                int i2 = svb.o6;
                qwb.W(ttaVar, i2, null);
                ttaVar.setTag(Integer.valueOf(i2));
                rk4Var.addView(ttaVar);
                ImageView imageView = new ImageView(context);
                rk4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                rk4Var.addView(imageView);
                frameLayout = rk4Var;
            } else if (i != 6) {
                qk4 qk4Var = new qk4(context);
                TextView textView = new TextView(context);
                qk4Var.a = textView;
                qwb.X(textView, svb.G6, null);
                er8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(fg6.a0 ? 5 : 3);
                qk4Var.addView(textView, n0f.d(-2, -2.0f, fg6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                qk4Var.b = textView2;
                qwb.X(textView2, svb.z6, null);
                er8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(fg6.a0 ? 5 : 3);
                qk4Var.addView(textView2, n0f.d(-2, -2.0f, fg6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                u29 u29Var = new u29(context);
                qk4Var.c = u29Var;
                u29Var.setText(fg6.M0(2131754479, null));
                qwb.X(u29Var, svb.Hi, null);
                u29Var.setProgressColor(svb.x0(null, svb.Ci, false));
                int i3 = svb.Di;
                int x0 = svb.x0(null, i3, false);
                svb.x0(null, svb.Fi, false);
                u29Var.setBackground(jvb.e(x0, 14.0f));
                Drawable background = u29Var.getBackground();
                mwb M = qwb.M(i3);
                u29Var.setBackground(background);
                qwb.j(u29Var, background, M, null, null);
                qk4Var.addView(u29Var, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                qk4Var.setAddOnClickListener(new og3(this, qk4Var, (byte) 13));
                frameLayout = qk4Var;
            } else {
                frameLayout = new osb(context);
            }
        } else {
            SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, 2131751673, new Object[0]));
            mk4 mk4Var = new mk4(context);
            g99 g99Var = new g99(context);
            mk4Var.a = g99Var;
            g99Var.f(R.raw.filters, 90, 90, null);
            g99Var.setScaleType(ImageView.ScaleType.CENTER);
            g99Var.d();
            g99Var.setImportantForAccessibility(2);
            mk4Var.addView(g99Var, n0f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            g99Var.setOnClickListener(new qj3(mk4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            qwb.X(textView3, svb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(U2);
            mk4Var.addView(textView3, n0f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = mk4Var;
        }
        return new md9(frameLayout);
    }
}
