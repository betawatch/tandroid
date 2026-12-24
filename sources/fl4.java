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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fl4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public fl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // gi9
    public final int b() {
        return this.e.n.size();
    }

    @Override // gi9
    public final int d(int i) {
        dl4 dl4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (dl4Var = (dl4) arrayList.get(i)) == null) {
            return 3;
        }
        return dl4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c7  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        dl4 dl4Var = (dl4) arrayList.get(i);
        if (dl4Var != null) {
            int i3 = i + 1;
            boolean z = i3 < arrayList.size() && ((dl4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = cj9Var.f;
            View view = cj9Var.a;
            if (i4 == 0) {
                ((jm5) view).setText(dl4Var.c);
                return;
            }
            byte b = 6;
            if (i4 != 2) {
                if (i4 == 3) {
                    wxb wxbVar = (wxb) view;
                    if (TextUtils.isEmpty(dl4Var.c)) {
                        wxbVar.setText(null);
                        wxbVar.setFixedSize(12);
                    } else {
                        wxbVar.setFixedSize(0);
                        wxbVar.setText(dl4Var.c);
                    }
                    wxbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        kxb kxbVar = (kxb) view;
                        kxbVar.f(dl4Var.c, filtersSetupActivity.getMessagesController().o4, z);
                        kxbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    gl4 gl4Var = (gl4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = dl4Var.e;
                    gl4Var.d = z;
                    gl4Var.e = tL_dialogFilterSuggested;
                    gl4Var.setWillNotDraw(!z);
                    gl4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    gl4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                hl4 hl4Var = (hl4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = p0c.v0(null, p0c.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.e7, false), mode));
                jp2 jp2Var = new jp2(drawable, drawable2);
                hl4Var.a.l(((Object) dl4Var.c) + "", false);
                hl4Var.b.setImageDrawable(jp2Var);
                return;
            }
            bl4 bl4Var = (bl4) view;
            vj7 vj7Var = dl4Var.d;
            ImageView imageView = bl4Var.c;
            xxa xxaVar = bl4Var.a;
            View view2 = bl4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = bl4Var.I;
            vj7 vj7Var2 = bl4Var.y;
            int i5 = vj7Var2 == null ? -1 : vj7Var2.a;
            bl4Var.y = vj7Var;
            int i6 = vj7Var == null ? -1 : vj7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().o4 ? vj7Var.m : -1;
            if (i7 < 0 || vj7Var.m == bl4Var.e) {
                i2 = 0;
            } else {
                int M = bm.M(22.0f);
                int[] iArr = p0c.l8;
                bl4Var.e = i7;
                i2 = 0;
                ShapeDrawable I = p0c.I(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                bl4Var.e = i7;
                r1c.B(view2, I, r1c.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != bl4Var.d) {
                ValueAnimator valueAnimator = bl4Var.E;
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
                    bl4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new kd4(bl4Var, b));
                    bl4Var.E.setInterpolator(a73.h);
                    bl4Var.E.setDuration(340L);
                    bl4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    bl4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                bl4Var.d = i7;
            }
            bl4Var.n.setVisibility(vj7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!vj7Var.d()) {
                int i8 = vj7Var.g;
                int i9 = pk7.x5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.M0(2131750747, null));
                    }
                    if ((vj7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.M0(2131750674, null));
                    }
                    if ((vj7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.M0(2131750730, null));
                    }
                    if ((vj7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.M0(2131750756, null));
                    }
                    if ((vj7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.M0(2131750757, null));
                    }
                    if (vj7Var.h.isEmpty() || !vj7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.G(vj7Var.i.size() + vj7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(wi6.M0(2131750682, null));
                    } else {
                        str = null;
                    }
                    String str2 = vj7Var.b;
                    if (vj7Var.d()) {
                        str2 = wi6.M0(2131750763, str);
                    }
                    if (!z3) {
                        bl4Var.x = bl4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable M5 = fc7.M5(o40.f(xxaVar, str2, false, null, 0), vj7Var.c, xxaVar.getPaint().getFontMetricsInt(), false);
                    xxaVar.setEmojiCacheType(!vj7Var.n ? 26 : 0);
                    xxaVar.l(M5, false);
                    bl4Var.b.setText(sb);
                    bl4Var.w = z;
                    d = vj7Var.d();
                    ImageView imageView2 = bl4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    bl4Var.invalidate();
                }
            }
            sb.append(wi6.M0(2131750763, null));
            if (vj7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(wi6.G(vj7Var.i.size() + vj7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = vj7Var.b;
            if (vj7Var.d()) {
            }
            if (!z3) {
            }
            Spannable M52 = fc7.M5(o40.f(xxaVar, str22, false, null, 0), vj7Var.c, xxaVar.getPaint().getFontMetricsInt(), false);
            xxaVar.setEmojiCacheType(!vj7Var.n ? 26 : 0);
            xxaVar.l(M52, false);
            bl4Var.b.setText(sb);
            bl4Var.w = z;
            d = vj7Var.d();
            ImageView imageView22 = bl4Var.h;
            if (d) {
            }
            bl4Var.invalidate();
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new jm5(context);
        } else if (i != 1) {
            if (i == 2) {
                bl4 bl4Var = new bl4(this.e, context);
                bl4Var.setOnReorderButtonTouchListener(new h8(this, bl4Var, r8));
                bl4Var.setOnOptionsClick(new th3(this, (byte) 19));
                frameLayout = bl4Var;
            } else if (i == 3) {
                frameLayout = new wxb(context);
            } else if (i == 4) {
                hl4 hl4Var = new hl4(context);
                xxa xxaVar = new xxa(context);
                hl4Var.a = xxaVar;
                xxaVar.setTextSize(16);
                xxaVar.setGravity(wi6.a0 ? (byte) 5 : (byte) 3);
                int i2 = p0c.i6;
                r1c.W(xxaVar, i2, null);
                xxaVar.setTag(Integer.valueOf(i2));
                hl4Var.addView(xxaVar);
                ImageView imageView = new ImageView(context);
                hl4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                hl4Var.addView(imageView);
                frameLayout = hl4Var;
            } else if (i != 6) {
                gl4 gl4Var = new gl4(context);
                TextView textView = new TextView(context);
                gl4Var.a = textView;
                r1c.X(textView, p0c.A6, null);
                vu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(wi6.a0 ? 5 : 3);
                gl4Var.addView(textView, o6f.d(-2, -2.0f, wi6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                gl4Var.b = textView2;
                r1c.X(textView2, p0c.t6, null);
                vu8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(wi6.a0 ? 5 : 3);
                gl4Var.addView(textView2, o6f.d(-2, -2.0f, wi6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                w69 w69Var = new w69(context);
                gl4Var.c = w69Var;
                w69Var.setText(wi6.M0(2131754479, null));
                r1c.X(w69Var, p0c.Bi, null);
                w69Var.setProgressColor(p0c.v0(null, p0c.wi, false));
                int i3 = p0c.xi;
                int v0 = p0c.v0(null, i3, false);
                p0c.v0(null, p0c.zi, false);
                w69Var.setBackground(g0c.e(v0, 14.0f));
                Drawable background = w69Var.getBackground();
                n1c M = r1c.M(i3);
                w69Var.setBackground(background);
                r1c.j(w69Var, background, M, null, null);
                gl4Var.addView(w69Var, o6f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                gl4Var.setAddOnClickListener(new bh3(this, gl4Var, (byte) 13));
                frameLayout = gl4Var;
            } else {
                frameLayout = new kxb(context);
            }
        } else {
            SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, 2131751671, new Object[0]));
            cl4 cl4Var = new cl4(context);
            fd9 fd9Var = new fd9(context);
            cl4Var.a = fd9Var;
            fd9Var.f(R.raw.filters, 90, 90, null);
            fd9Var.setScaleType(ImageView.ScaleType.CENTER);
            fd9Var.d();
            fd9Var.setImportantForAccessibility(2);
            cl4Var.addView(fd9Var, o6f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            fd9Var.setOnClickListener(new th3(cl4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            r1c.X(textView3, p0c.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(W2);
            cl4Var.addView(textView3, o6f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = cl4Var;
        }
        return new lh9(frameLayout);
    }
}
