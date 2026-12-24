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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gq4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public gq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // zo9
    public final int b() {
        return this.e.n.size();
    }

    @Override // zo9
    public final int d(int i) {
        eq4 eq4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (eq4Var = (eq4) arrayList.get(i)) == null) {
            return 3;
        }
        return eq4Var.a;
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        eq4 eq4Var = (eq4) arrayList.get(i);
        if (eq4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((eq4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = vp9Var.f;
            View view = vp9Var.a;
            if (i3 == 0) {
                ((xr5) view).setText(eq4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    s5c s5cVar = (s5c) view;
                    if (TextUtils.isEmpty(eq4Var.c)) {
                        s5cVar.setText(null);
                        s5cVar.setFixedSize(12);
                    } else {
                        s5cVar.setFixedSize(0);
                        s5cVar.setText(eq4Var.c);
                    }
                    s5cVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        g5c g5cVar = (g5c) view;
                        g5cVar.f(eq4Var.c, filtersSetupActivity.getMessagesController().s4, z2);
                        g5cVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    hq4 hq4Var = (hq4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = eq4Var.e;
                    hq4Var.d = z2;
                    hq4Var.e = tL_dialogFilterSuggested;
                    hq4Var.setWillNotDraw(!z2);
                    hq4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    hq4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                iq4 iq4Var = (iq4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = l8c.v0(null, l8c.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.e7, false), mode));
                sr2 sr2Var = new sr2(drawable, drawable2);
                iq4Var.a.l(((Object) eq4Var.c) + "", false);
                iq4Var.b.setImageDrawable(sr2Var);
                return;
            }
            cq4 cq4Var = (cq4) view;
            vp7 vp7Var = eq4Var.d;
            ImageView imageView = cq4Var.c;
            p5b p5bVar = cq4Var.a;
            View view2 = cq4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = cq4Var.L;
            vp7 vp7Var2 = cq4Var.y;
            int i4 = vp7Var2 == null ? -1 : vp7Var2.a;
            cq4Var.y = vp7Var;
            int i5 = vp7Var == null ? -1 : vp7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().s4 ? vp7Var.m : -1;
            if (i6 >= 0 && vp7Var.m != cq4Var.e) {
                int M = cn.M(22.0f);
                int[] iArr = l8c.l8;
                cq4Var.e = i6;
                ShapeDrawable I = l8c.I(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                cq4Var.e = i6;
                n9c.B(view2, I, n9c.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != cq4Var.d) {
                ValueAnimator valueAnimator = cq4Var.H;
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
                    cq4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new nh4(cq4Var, b));
                    cq4Var.H.setInterpolator(m93.h);
                    cq4Var.H.setDuration(340L);
                    cq4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    cq4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                cq4Var.d = i6;
            }
            cq4Var.n.setVisibility(vp7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!vp7Var.d()) {
                int i7 = vp7Var.g;
                int i8 = pq7.B5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.M0(2131750714, null));
                    }
                    if ((vp7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.M0(2131750641, null));
                    }
                    if ((vp7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.M0(2131750697, null));
                    }
                    if ((vp7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.M0(2131750723, null));
                    }
                    if ((vp7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.M0(2131750724, null));
                    }
                    if (vp7Var.h.isEmpty() || !vp7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.G(vp7Var.i.size() + vp7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(xo6.M0(2131750649, null));
                    } else {
                        str = null;
                    }
                    String str2 = vp7Var.b;
                    if (vp7Var.d()) {
                        str2 = xo6.M0(2131750730, str);
                    }
                    if (!z) {
                        cq4Var.x = cq4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable O5 = fi7.O5(y50.f(p5bVar, str2, false, null, 0), vp7Var.c, p5bVar.getPaint().getFontMetricsInt(), false);
                    p5bVar.setEmojiCacheType(!vp7Var.n ? 26 : 0);
                    p5bVar.l(O5, false);
                    cq4Var.b.setText(sb);
                    cq4Var.w = z2;
                    d = vp7Var.d();
                    ImageView imageView2 = cq4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    cq4Var.invalidate();
                }
            }
            sb.append(xo6.M0(2131750730, null));
            if (vp7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(xo6.G(vp7Var.i.size() + vp7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = vp7Var.b;
            if (vp7Var.d()) {
            }
            if (!z) {
            }
            Spannable O52 = fi7.O5(y50.f(p5bVar, str22, false, null, 0), vp7Var.c, p5bVar.getPaint().getFontMetricsInt(), false);
            p5bVar.setEmojiCacheType(!vp7Var.n ? 26 : 0);
            p5bVar.l(O52, false);
            cq4Var.b.setText(sb);
            cq4Var.w = z2;
            d = vp7Var.d();
            ImageView imageView22 = cq4Var.h;
            if (d) {
            }
            cq4Var.invalidate();
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new xr5(context);
        } else if (i != 1) {
            if (i == 2) {
                cq4 cq4Var = new cq4(this.e, context);
                cq4Var.setOnReorderButtonTouchListener(new h8(this, cq4Var, r8));
                cq4Var.setOnOptionsClick(new xk3(this, (byte) 20));
                frameLayout = cq4Var;
            } else if (i == 3) {
                frameLayout = new s5c(context);
            } else if (i == 4) {
                iq4 iq4Var = new iq4(context);
                p5b p5bVar = new p5b(context);
                iq4Var.a = p5bVar;
                p5bVar.setTextSize(16);
                p5bVar.setGravity(xo6.a0 ? (byte) 5 : (byte) 3);
                int i2 = l8c.i6;
                n9c.W(p5bVar, i2, null);
                p5bVar.setTag(Integer.valueOf(i2));
                iq4Var.addView(p5bVar);
                ImageView imageView = new ImageView(context);
                iq4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                iq4Var.addView(imageView);
                frameLayout = iq4Var;
            } else if (i != 6) {
                hq4 hq4Var = new hq4(context);
                TextView textView = new TextView(context);
                hq4Var.a = textView;
                n9c.X(textView, l8c.A6, null);
                j19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(xo6.a0 ? 5 : 3);
                hq4Var.addView(textView, mgf.d(-2, -2.0f, xo6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                hq4Var.b = textView2;
                n9c.X(textView2, l8c.t6, null);
                j19.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(xo6.a0 ? 5 : 3);
                hq4Var.addView(textView2, mgf.d(-2, -2.0f, xo6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                md9 md9Var = new md9(context);
                hq4Var.c = md9Var;
                md9Var.setText(xo6.M0(2131754479, null));
                n9c.X(md9Var, l8c.Bi, null);
                md9Var.setProgressColor(l8c.v0(null, l8c.wi, false));
                int i3 = l8c.xi;
                int v0 = l8c.v0(null, i3, false);
                l8c.v0(null, l8c.zi, false);
                md9Var.setBackground(d8c.e(v0, 14.0f));
                Drawable background = md9Var.getBackground();
                j9c M = n9c.M(i3);
                md9Var.setBackground(background);
                n9c.j(md9Var, background, M, null, null);
                hq4Var.addView(md9Var, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                hq4Var.setAddOnClickListener(new yk3(this, hq4Var, (byte) 13));
                frameLayout = hq4Var;
            } else {
                frameLayout = new g5c(context);
            }
        } else {
            SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, 2131751638, new Object[0]));
            dq4 dq4Var = new dq4(context);
            yj9 yj9Var = new yj9(context);
            dq4Var.a = yj9Var;
            yj9Var.f(R.raw.filters, 90, 90, null);
            yj9Var.setScaleType(ImageView.ScaleType.CENTER);
            yj9Var.d();
            yj9Var.setImportantForAccessibility(2);
            dq4Var.addView(yj9Var, mgf.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            yj9Var.setOnClickListener(new xk3(dq4Var, (byte) 19));
            TextView textView3 = new TextView(context);
            n9c.X(textView3, l8c.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(W2);
            dq4Var.addView(textView3, mgf.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = dq4Var;
        }
        return new eo9(frameLayout);
    }
}
