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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eq4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public eq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // zn9
    public final int b() {
        return this.e.n.size();
    }

    @Override // zn9
    public final int d(int i) {
        cq4 cq4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (cq4Var = (cq4) arrayList.get(i)) == null) {
            return 3;
        }
        return cq4Var.a;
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        cq4 cq4Var = (cq4) arrayList.get(i);
        if (cq4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((cq4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = vo9Var.f;
            View view = vo9Var.a;
            if (i3 == 0) {
                ((tr5) view).setText(cq4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    m4c m4cVar = (m4c) view;
                    if (TextUtils.isEmpty(cq4Var.c)) {
                        m4cVar.setText(null);
                        m4cVar.setFixedSize(12);
                    } else {
                        m4cVar.setFixedSize(0);
                        m4cVar.setText(cq4Var.c);
                    }
                    m4cVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        a4c a4cVar = (a4c) view;
                        a4cVar.f(cq4Var.c, filtersSetupActivity.getMessagesController().s4, z2);
                        a4cVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    fq4 fq4Var = (fq4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = cq4Var.e;
                    fq4Var.d = z2;
                    fq4Var.e = tL_dialogFilterSuggested;
                    fq4Var.setWillNotDraw(!z2);
                    fq4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    fq4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                gq4 gq4Var = (gq4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = d7c.v0(null, d7c.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.e7, false), mode));
                qr2 qr2Var = new qr2(drawable, drawable2);
                gq4Var.a.l(((Object) cq4Var.c) + "", false);
                gq4Var.b.setImageDrawable(qr2Var);
                return;
            }
            aq4 aq4Var = (aq4) view;
            ip7 ip7Var = cq4Var.d;
            ImageView imageView = aq4Var.c;
            q4b q4bVar = aq4Var.a;
            View view2 = aq4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = aq4Var.L;
            ip7 ip7Var2 = aq4Var.y;
            int i4 = ip7Var2 == null ? -1 : ip7Var2.a;
            aq4Var.y = ip7Var;
            int i5 = ip7Var == null ? -1 : ip7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().s4 ? ip7Var.m : -1;
            if (i6 >= 0 && ip7Var.m != aq4Var.e) {
                int M = cn.M(22.0f);
                int[] iArr = d7c.l8;
                aq4Var.e = i6;
                ShapeDrawable I = d7c.I(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                aq4Var.e = i6;
                f8c.B(view2, I, f8c.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != aq4Var.d) {
                ValueAnimator valueAnimator = aq4Var.H;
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
                    aq4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new lh4(aq4Var, b));
                    aq4Var.H.setInterpolator(k93.h);
                    aq4Var.H.setDuration(340L);
                    aq4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    aq4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                aq4Var.d = i6;
            }
            aq4Var.n.setVisibility(ip7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!ip7Var.d()) {
                int i7 = ip7Var.g;
                int i8 = cq7.B5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.M0(2131750714, null));
                    }
                    if ((ip7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.M0(2131750641, null));
                    }
                    if ((ip7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.M0(2131750697, null));
                    }
                    if ((ip7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.M0(2131750723, null));
                    }
                    if ((ip7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.M0(2131750724, null));
                    }
                    if (ip7Var.h.isEmpty() || !ip7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.G(ip7Var.i.size() + ip7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(uo6.M0(2131750649, null));
                    } else {
                        str = null;
                    }
                    String str2 = ip7Var.b;
                    if (ip7Var.d()) {
                        str2 = uo6.M0(2131750730, str);
                    }
                    if (!z) {
                        aq4Var.x = aq4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable O5 = qh7.O5(y50.f(q4bVar, str2, false, null, 0), ip7Var.c, q4bVar.getPaint().getFontMetricsInt(), false);
                    q4bVar.setEmojiCacheType(!ip7Var.n ? 26 : 0);
                    q4bVar.l(O5, false);
                    aq4Var.b.setText(sb);
                    aq4Var.w = z2;
                    d = ip7Var.d();
                    ImageView imageView2 = aq4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    aq4Var.invalidate();
                }
            }
            sb.append(uo6.M0(2131750730, null));
            if (ip7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(uo6.G(ip7Var.i.size() + ip7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = ip7Var.b;
            if (ip7Var.d()) {
            }
            if (!z) {
            }
            Spannable O52 = qh7.O5(y50.f(q4bVar, str22, false, null, 0), ip7Var.c, q4bVar.getPaint().getFontMetricsInt(), false);
            q4bVar.setEmojiCacheType(!ip7Var.n ? 26 : 0);
            q4bVar.l(O52, false);
            aq4Var.b.setText(sb);
            aq4Var.w = z2;
            d = ip7Var.d();
            ImageView imageView22 = aq4Var.h;
            if (d) {
            }
            aq4Var.invalidate();
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new tr5(context);
        } else if (i != 1) {
            if (i == 2) {
                aq4 aq4Var = new aq4(this.e, context);
                aq4Var.setOnReorderButtonTouchListener(new h8(this, aq4Var, r8));
                aq4Var.setOnOptionsClick(new vk3(this, (byte) 20));
                frameLayout = aq4Var;
            } else if (i == 3) {
                frameLayout = new m4c(context);
            } else if (i == 4) {
                gq4 gq4Var = new gq4(context);
                q4b q4bVar = new q4b(context);
                gq4Var.a = q4bVar;
                q4bVar.setTextSize(16);
                q4bVar.setGravity(uo6.a0 ? (byte) 5 : (byte) 3);
                int i2 = d7c.i6;
                f8c.W(q4bVar, i2, null);
                q4bVar.setTag(Integer.valueOf(i2));
                gq4Var.addView(q4bVar);
                ImageView imageView = new ImageView(context);
                gq4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                gq4Var.addView(imageView);
                frameLayout = gq4Var;
            } else if (i != 6) {
                fq4 fq4Var = new fq4(context);
                TextView textView = new TextView(context);
                fq4Var.a = textView;
                f8c.X(textView, d7c.A6, null);
                k09.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(uo6.a0 ? 5 : 3);
                fq4Var.addView(textView, eff.d(-2, -2.0f, uo6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                fq4Var.b = textView2;
                f8c.X(textView2, d7c.t6, null);
                k09.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(uo6.a0 ? 5 : 3);
                fq4Var.addView(textView2, eff.d(-2, -2.0f, uo6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                mc9 mc9Var = new mc9(context);
                fq4Var.c = mc9Var;
                mc9Var.setText(uo6.M0(2131754479, null));
                f8c.X(mc9Var, d7c.Bi, null);
                mc9Var.setProgressColor(d7c.v0(null, d7c.wi, false));
                int i3 = d7c.xi;
                int v0 = d7c.v0(null, i3, false);
                d7c.v0(null, d7c.zi, false);
                mc9Var.setBackground(v6c.e(v0, 14.0f));
                Drawable background = mc9Var.getBackground();
                b8c M = f8c.M(i3);
                mc9Var.setBackground(background);
                f8c.j(mc9Var, background, M, null, null);
                fq4Var.addView(mc9Var, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                fq4Var.setAddOnClickListener(new wk3(this, fq4Var, (byte) 13));
                frameLayout = fq4Var;
            } else {
                frameLayout = new a4c(context);
            }
        } else {
            SpannableStringBuilder W2 = cn.W2(uo6.a0(null, null, 2131751638, new Object[0]));
            bq4 bq4Var = new bq4(context);
            yi9 yi9Var = new yi9(context);
            bq4Var.a = yi9Var;
            yi9Var.f(R.raw.filters, 90, 90, null);
            yi9Var.setScaleType(ImageView.ScaleType.CENTER);
            yi9Var.d();
            yi9Var.setImportantForAccessibility(2);
            bq4Var.addView(yi9Var, eff.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            yi9Var.setOnClickListener(new vk3(bq4Var, (byte) 19));
            TextView textView3 = new TextView(context);
            f8c.X(textView3, d7c.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(W2);
            bq4Var.addView(textView3, eff.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = bq4Var;
        }
        return new en9(frameLayout);
    }
}
