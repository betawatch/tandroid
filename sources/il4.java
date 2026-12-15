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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class il4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public il4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // jg9
    public final int b() {
        return this.e.n.size();
    }

    @Override // jg9
    public final int d(int i) {
        gl4 gl4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (gl4Var = (gl4) arrayList.get(i)) == null) {
            return 3;
        }
        return gl4Var.a;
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
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        gl4 gl4Var = (gl4) arrayList.get(i);
        if (gl4Var != null) {
            int i3 = i + 1;
            boolean z = i3 < arrayList.size() && ((gl4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = fh9Var.f;
            View view = fh9Var.a;
            if (i4 == 0) {
                ((wl5) view).setText(gl4Var.c);
                return;
            }
            byte b = 6;
            if (i4 != 2) {
                if (i4 == 3) {
                    ovb ovbVar = (ovb) view;
                    if (TextUtils.isEmpty(gl4Var.c)) {
                        ovbVar.setText(null);
                        ovbVar.setFixedSize(12);
                    } else {
                        ovbVar.setFixedSize(0);
                        ovbVar.setText(gl4Var.c);
                    }
                    ovbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        cvb cvbVar = (cvb) view;
                        cvbVar.f(gl4Var.c, filtersSetupActivity.getMessagesController().o4, z);
                        cvbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    jl4 jl4Var = (jl4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = gl4Var.e;
                    jl4Var.d = z;
                    jl4Var.e = tL_dialogFilterSuggested;
                    jl4Var.setWillNotDraw(!z);
                    jl4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    jl4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                kl4 kl4Var = (kl4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = eyb.v0(null, eyb.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, eyb.e7, false), mode));
                lp2 lp2Var = new lp2(drawable, drawable2);
                kl4Var.a.l(((Object) gl4Var.c) + "", false);
                kl4Var.b.setImageDrawable(lp2Var);
                return;
            }
            el4 el4Var = (el4) view;
            ri7 ri7Var = gl4Var.d;
            ImageView imageView = el4Var.c;
            wva wvaVar = el4Var.a;
            View view2 = el4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = el4Var.I;
            ri7 ri7Var2 = el4Var.y;
            int i5 = ri7Var2 == null ? -1 : ri7Var2.a;
            el4Var.y = ri7Var;
            int i6 = ri7Var == null ? -1 : ri7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().o4 ? ri7Var.m : -1;
            if (i7 < 0 || ri7Var.m == el4Var.e) {
                i2 = 0;
            } else {
                int M = bm.M(22.0f);
                int[] iArr = eyb.l8;
                el4Var.e = i7;
                i2 = 0;
                ShapeDrawable H = eyb.H(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                el4Var.e = i7;
                gzb.B(view2, H, gzb.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != el4Var.d) {
                ValueAnimator valueAnimator = el4Var.E;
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
                    el4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new nd4(el4Var, b));
                    el4Var.E.setInterpolator(f73.h);
                    el4Var.E.setDuration(340L);
                    el4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    el4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                el4Var.d = i7;
            }
            el4Var.n.setVisibility(ri7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!ri7Var.d()) {
                int i8 = ri7Var.g;
                int i9 = mj7.x5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ii6.M0(2131750750, null));
                    }
                    if ((ri7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ii6.M0(2131750677, null));
                    }
                    if ((ri7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ii6.M0(2131750733, null));
                    }
                    if ((ri7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ii6.M0(2131750759, null));
                    }
                    if ((ri7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ii6.M0(2131750760, null));
                    }
                    if (ri7Var.h.isEmpty() || !ri7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ii6.G(ri7Var.i.size() + ri7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(ii6.M0(2131750685, null));
                    } else {
                        str = null;
                    }
                    String str2 = ri7Var.b;
                    if (ri7Var.d()) {
                        str2 = ii6.M0(2131750766, str);
                    }
                    if (!z3) {
                        el4Var.x = el4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable E5 = bb7.E5(o40.f(wvaVar, str2, false, null, 0), ri7Var.c, wvaVar.getPaint().getFontMetricsInt(), false);
                    wvaVar.setEmojiCacheType(!ri7Var.n ? 26 : 0);
                    wvaVar.l(E5, false);
                    el4Var.b.setText(sb);
                    el4Var.w = z;
                    d = ri7Var.d();
                    ImageView imageView2 = el4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    el4Var.invalidate();
                }
            }
            sb.append(ii6.M0(2131750766, null));
            if (ri7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(ii6.G(ri7Var.i.size() + ri7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = ri7Var.b;
            if (ri7Var.d()) {
            }
            if (!z3) {
            }
            Spannable E52 = bb7.E5(o40.f(wvaVar, str22, false, null, 0), ri7Var.c, wvaVar.getPaint().getFontMetricsInt(), false);
            wvaVar.setEmojiCacheType(!ri7Var.n ? 26 : 0);
            wvaVar.l(E52, false);
            el4Var.b.setText(sb);
            el4Var.w = z;
            d = ri7Var.d();
            ImageView imageView22 = el4Var.h;
            if (d) {
            }
            el4Var.invalidate();
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new wl5(context);
        } else if (i != 1) {
            if (i == 2) {
                el4 el4Var = new el4(this.e, context);
                el4Var.setOnReorderButtonTouchListener(new h8(this, el4Var, r8));
                el4Var.setOnOptionsClick(new vh3(this, (byte) 19));
                frameLayout = el4Var;
            } else if (i == 3) {
                frameLayout = new ovb(context);
            } else if (i == 4) {
                kl4 kl4Var = new kl4(context);
                wva wvaVar = new wva(context);
                kl4Var.a = wvaVar;
                wvaVar.setTextSize(16);
                wvaVar.setGravity(ii6.a0 ? (byte) 5 : (byte) 3);
                int i2 = eyb.i6;
                gzb.W(wvaVar, i2, null);
                wvaVar.setTag(Integer.valueOf(i2));
                kl4Var.addView(wvaVar);
                ImageView imageView = new ImageView(context);
                kl4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                kl4Var.addView(imageView);
                frameLayout = kl4Var;
            } else if (i != 6) {
                jl4 jl4Var = new jl4(context);
                TextView textView = new TextView(context);
                jl4Var.a = textView;
                gzb.X(textView, eyb.A6, null);
                dt8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(ii6.a0 ? 5 : 3);
                jl4Var.addView(textView, j3f.d(-2, -2.0f, ii6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                jl4Var.b = textView2;
                gzb.X(textView2, eyb.t6, null);
                dt8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(ii6.a0 ? 5 : 3);
                jl4Var.addView(textView2, j3f.d(-2, -2.0f, ii6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                a59 a59Var = new a59(context);
                jl4Var.c = a59Var;
                a59Var.setText(ii6.M0(2131754479, null));
                gzb.X(a59Var, eyb.Bi, null);
                a59Var.setProgressColor(eyb.v0(null, eyb.wi, false));
                int i3 = eyb.xi;
                int v0 = eyb.v0(null, i3, false);
                eyb.v0(null, eyb.zi, false);
                a59Var.setBackground(wxb.e(v0, 14.0f));
                Drawable background = a59Var.getBackground();
                czb M = gzb.M(i3);
                a59Var.setBackground(background);
                gzb.j(a59Var, background, M, null, null);
                jl4Var.addView(a59Var, j3f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                jl4Var.setAddOnClickListener(new eh3(this, jl4Var, (byte) 13));
                frameLayout = jl4Var;
            } else {
                frameLayout = new cvb(context);
            }
        } else {
            SpannableStringBuilder V2 = bm.V2(ii6.a0(null, null, 2131751674, new Object[0]));
            fl4 fl4Var = new fl4(context);
            hb9 hb9Var = new hb9(context);
            fl4Var.a = hb9Var;
            hb9Var.f(R.raw.filters, 90, 90, null);
            hb9Var.setScaleType(ImageView.ScaleType.CENTER);
            hb9Var.d();
            hb9Var.setImportantForAccessibility(2);
            fl4Var.addView(hb9Var, j3f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            hb9Var.setOnClickListener(new vh3(fl4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            gzb.X(textView3, eyb.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(V2);
            fl4Var.addView(textView3, j3f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = fl4Var;
        }
        return new of9(frameLayout);
    }
}
