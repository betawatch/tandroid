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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mi4 extends la {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public mi4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // xa9
    public final int b() {
        return this.e.n.size();
    }

    @Override // xa9
    public final int d(int i) {
        ki4 ki4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (ki4Var = (ki4) arrayList.get(i)) == null) {
            return 3;
        }
        return ki4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c2  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        ki4 ki4Var = (ki4) arrayList.get(i);
        if (ki4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((ki4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = ub9Var.f;
            View view = ub9Var.a;
            if (i3 == 0) {
                ((oh5) view).setText(ki4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    fpb fpbVar = (fpb) view;
                    if (TextUtils.isEmpty(ki4Var.c)) {
                        fpbVar.setText(null);
                        fpbVar.setFixedSize(12);
                    } else {
                        fpbVar.setFixedSize(0);
                        fpbVar.setText(ki4Var.c);
                    }
                    fpbVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        tob tobVar = (tob) view;
                        tobVar.f(ki4Var.c, filtersSetupActivity.getMessagesController().m4, z2);
                        tobVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? (byte) 0 : (byte) 2131232532);
                        return;
                    }
                    ni4 ni4Var = (ni4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = ki4Var.e;
                    ni4Var.d = z2;
                    ni4Var.e = tL_dialogFilterSuggested;
                    ni4Var.setWillNotDraw(!z2);
                    ni4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    ni4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                oi4 oi4Var = (oi4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = xrb.w0(null, xrb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.k7, false), mode));
                jn2 jn2Var = new jn2(drawable, drawable2);
                oi4Var.a.l(((Object) ki4Var.c) + "", false);
                oi4Var.b.setImageDrawable(jn2Var);
                return;
            }
            ii4 ii4Var = (ii4) view;
            ke7 ke7Var = ki4Var.d;
            ImageView imageView = ii4Var.c;
            xpa xpaVar = ii4Var.a;
            View view2 = ii4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = ii4Var.I;
            ke7 ke7Var2 = ii4Var.y;
            int i4 = ke7Var2 == null ? -1 : ke7Var2.a;
            ii4Var.y = ke7Var;
            int i5 = ke7Var == null ? -1 : ke7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().m4 ? ke7Var.m : -1;
            if (i6 >= 0 && ke7Var.m != ii4Var.e) {
                int M = hl.M(22.0f);
                int[] iArr = xrb.r8;
                ii4Var.e = i6;
                ShapeDrawable K = xrb.K(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                ii4Var.e = i6;
                vsb.B(view2, K, vsb.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i6 != ii4Var.d) {
                ValueAnimator valueAnimator = ii4Var.E;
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
                    ii4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new gi4(ii4Var, r10));
                    ii4Var.E.setInterpolator(v43.h);
                    ii4Var.E.setDuration(340L);
                    ii4Var.E.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    ii4Var.E.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                ii4Var.d = i6;
            }
            ii4Var.n.setVisibility(ke7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!ke7Var.d()) {
                int i7 = ke7Var.g;
                int i8 = ef7.t5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.M0(2131750748, null));
                    }
                    if ((ke7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.M0(2131750675, null));
                    }
                    if ((ke7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.M0(2131750731, null));
                    }
                    if ((ke7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.M0(2131750757, null));
                    }
                    if ((ke7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.M0(2131750758, null));
                    }
                    if (ke7Var.h.isEmpty() || !ke7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.G(ke7Var.i.size() + ke7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(xd6.M0(2131750683, null));
                    } else {
                        str = null;
                    }
                    String str2 = ke7Var.b;
                    if (ke7Var.d()) {
                        str2 = xd6.M0(2131750764, str);
                    }
                    if (!z) {
                        ii4Var.x = ii4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable A5 = a77.A5(b00.f(xpaVar, str2, false, null, 0), ke7Var.c, xpaVar.getPaint().getFontMetricsInt(), false);
                    xpaVar.setEmojiCacheType(!ke7Var.n ? 26 : 0);
                    xpaVar.l(A5, false);
                    ii4Var.b.setText(sb);
                    ii4Var.w = z2;
                    d = ke7Var.d();
                    ImageView imageView2 = ii4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    ii4Var.invalidate();
                }
            }
            sb.append(xd6.M0(2131750764, null));
            if (ke7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(xd6.G(ke7Var.i.size() + ke7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = ke7Var.b;
            if (ke7Var.d()) {
            }
            if (!z) {
            }
            Spannable A52 = a77.A5(b00.f(xpaVar, str22, false, null, 0), ke7Var.c, xpaVar.getPaint().getFontMetricsInt(), false);
            xpaVar.setEmojiCacheType(!ke7Var.n ? 26 : 0);
            xpaVar.l(A52, false);
            ii4Var.b.setText(sb);
            ii4Var.w = z2;
            d = ke7Var.d();
            ImageView imageView22 = ii4Var.h;
            if (d) {
            }
            ii4Var.invalidate();
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new oh5(context);
        } else if (i != 1) {
            if (i == 2) {
                ii4 ii4Var = new ii4(this.e, context);
                ii4Var.setOnReorderButtonTouchListener(new f8(this, ii4Var, r8));
                ii4Var.setOnOptionsClick(new yh3(this, (byte) 18));
                frameLayout = ii4Var;
            } else if (i == 3) {
                frameLayout = new fpb(context);
            } else if (i == 4) {
                oi4 oi4Var = new oi4(context);
                xpa xpaVar = new xpa(context);
                oi4Var.a = xpaVar;
                xpaVar.setTextSize(16);
                xpaVar.setGravity(xd6.a0 ? (byte) 5 : (byte) 3);
                int i2 = xrb.o6;
                vsb.W(xpaVar, i2, null);
                xpaVar.setTag(Integer.valueOf(i2));
                oi4Var.addView(xpaVar);
                ImageView imageView = new ImageView(context);
                oi4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                oi4Var.addView(imageView);
                frameLayout = oi4Var;
            } else if (i != 6) {
                ni4 ni4Var = new ni4(context);
                TextView textView = new TextView(context);
                ni4Var.a = textView;
                vsb.X(textView, xrb.G6, null);
                tn8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(xd6.a0 ? 5 : 3);
                ni4Var.addView(textView, rwe.d(-2, -2.0f, xd6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                ni4Var.b = textView2;
                vsb.X(textView2, xrb.z6, null);
                tn8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(xd6.a0 ? 5 : 3);
                ni4Var.addView(textView2, rwe.d(-2, -2.0f, xd6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                jz8 jz8Var = new jz8(context);
                ni4Var.c = jz8Var;
                jz8Var.setText(xd6.M0(2131754479, null));
                vsb.X(jz8Var, xrb.Ji, null);
                jz8Var.setProgressColor(xrb.w0(null, xrb.Ei, false));
                int i3 = xrb.Fi;
                int w0 = xrb.w0(null, i3, false);
                xrb.w0(null, xrb.Hi, false);
                jz8Var.setBackground(prb.e(w0, 14.0f));
                Drawable background = jz8Var.getBackground();
                rsb M = vsb.M(i3);
                jz8Var.setBackground(background);
                vsb.j(jz8Var, background, M, null, null);
                ni4Var.addView(jz8Var, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                ni4Var.setAddOnClickListener(new ve3(this, ni4Var, (byte) 12));
                frameLayout = ni4Var;
            } else {
                frameLayout = new tob(context);
            }
        } else {
            SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, 2131751672, new Object[0]));
            ji4 ji4Var = new ji4(context);
            s59 s59Var = new s59(context);
            ji4Var.a = s59Var;
            s59Var.f(R.raw.filters, 90, 90, null);
            s59Var.setScaleType(ImageView.ScaleType.CENTER);
            s59Var.d();
            s59Var.setImportantForAccessibility(2);
            ji4Var.addView(s59Var, rwe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            s59Var.setOnClickListener(new yh3(ji4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            vsb.X(textView3, xrb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(T2);
            ji4Var.addView(textView3, rwe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = ji4Var;
        }
        return new ba9(frameLayout);
    }
}
