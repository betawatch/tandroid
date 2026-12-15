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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hl4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public hl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // ig9
    public final int b() {
        return this.e.n.size();
    }

    @Override // ig9
    public final int d(int i) {
        fl4 fl4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (fl4Var = (fl4) arrayList.get(i)) == null) {
            return 3;
        }
        return fl4Var.a;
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        fl4 fl4Var = (fl4) arrayList.get(i);
        if (fl4Var != null) {
            int i3 = i + 1;
            boolean z = i3 < arrayList.size() && ((fl4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = eh9Var.f;
            View view = eh9Var.a;
            if (i4 == 0) {
                ((vl5) view).setText(fl4Var.c);
                return;
            }
            byte b = 6;
            if (i4 != 2) {
                if (i4 == 3) {
                    mvb mvbVar = (mvb) view;
                    if (TextUtils.isEmpty(fl4Var.c)) {
                        mvbVar.setText(null);
                        mvbVar.setFixedSize(12);
                    } else {
                        mvbVar.setFixedSize(0);
                        mvbVar.setText(fl4Var.c);
                    }
                    mvbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        avb avbVar = (avb) view;
                        avbVar.f(fl4Var.c, filtersSetupActivity.getMessagesController().o4, z);
                        avbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    il4 il4Var = (il4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = fl4Var.e;
                    il4Var.d = z;
                    il4Var.e = tL_dialogFilterSuggested;
                    il4Var.setWillNotDraw(!z);
                    il4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    il4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                jl4 jl4Var = (jl4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = cyb.v0(null, cyb.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(cyb.v0(null, cyb.e7, false), mode));
                lp2 lp2Var = new lp2(drawable, drawable2);
                jl4Var.a.l(((Object) fl4Var.c) + "", false);
                jl4Var.b.setImageDrawable(lp2Var);
                return;
            }
            dl4 dl4Var = (dl4) view;
            qi7 qi7Var = fl4Var.d;
            ImageView imageView = dl4Var.c;
            vva vvaVar = dl4Var.a;
            View view2 = dl4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = dl4Var.I;
            qi7 qi7Var2 = dl4Var.y;
            int i5 = qi7Var2 == null ? -1 : qi7Var2.a;
            dl4Var.y = qi7Var;
            int i6 = qi7Var == null ? -1 : qi7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().o4 ? qi7Var.m : -1;
            if (i7 < 0 || qi7Var.m == dl4Var.e) {
                i2 = 0;
            } else {
                int M = bm.M(22.0f);
                int[] iArr = cyb.l8;
                dl4Var.e = i7;
                i2 = 0;
                ShapeDrawable H = cyb.H(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                dl4Var.e = i7;
                ezb.B(view2, H, ezb.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != dl4Var.d) {
                ValueAnimator valueAnimator = dl4Var.E;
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
                    dl4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new md4(dl4Var, b));
                    dl4Var.E.setInterpolator(f73.h);
                    dl4Var.E.setDuration(340L);
                    dl4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    dl4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                dl4Var.d = i7;
            }
            dl4Var.n.setVisibility(qi7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!qi7Var.d()) {
                int i8 = qi7Var.g;
                int i9 = lj7.x5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(hi6.M0(2131750750, null));
                    }
                    if ((qi7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(hi6.M0(2131750677, null));
                    }
                    if ((qi7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(hi6.M0(2131750733, null));
                    }
                    if ((qi7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(hi6.M0(2131750759, null));
                    }
                    if ((qi7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(hi6.M0(2131750760, null));
                    }
                    if (qi7Var.h.isEmpty() || !qi7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(hi6.G(qi7Var.i.size() + qi7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(hi6.M0(2131750685, null));
                    } else {
                        str = null;
                    }
                    String str2 = qi7Var.b;
                    if (qi7Var.d()) {
                        str2 = hi6.M0(2131750766, str);
                    }
                    if (!z3) {
                        dl4Var.x = dl4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable E5 = ab7.E5(o40.f(vvaVar, str2, false, null, 0), qi7Var.c, vvaVar.getPaint().getFontMetricsInt(), false);
                    vvaVar.setEmojiCacheType(!qi7Var.n ? 26 : 0);
                    vvaVar.l(E5, false);
                    dl4Var.b.setText(sb);
                    dl4Var.w = z;
                    d = qi7Var.d();
                    ImageView imageView2 = dl4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    dl4Var.invalidate();
                }
            }
            sb.append(hi6.M0(2131750766, null));
            if (qi7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(hi6.G(qi7Var.i.size() + qi7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = qi7Var.b;
            if (qi7Var.d()) {
            }
            if (!z3) {
            }
            Spannable E52 = ab7.E5(o40.f(vvaVar, str22, false, null, 0), qi7Var.c, vvaVar.getPaint().getFontMetricsInt(), false);
            vvaVar.setEmojiCacheType(!qi7Var.n ? 26 : 0);
            vvaVar.l(E52, false);
            dl4Var.b.setText(sb);
            dl4Var.w = z;
            d = qi7Var.d();
            ImageView imageView22 = dl4Var.h;
            if (d) {
            }
            dl4Var.invalidate();
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new vl5(context);
        } else if (i != 1) {
            if (i == 2) {
                dl4 dl4Var = new dl4(this.e, context);
                dl4Var.setOnReorderButtonTouchListener(new h8(this, dl4Var, r8));
                dl4Var.setOnOptionsClick(new vh3(this, (byte) 19));
                frameLayout = dl4Var;
            } else if (i == 3) {
                frameLayout = new mvb(context);
            } else if (i == 4) {
                jl4 jl4Var = new jl4(context);
                vva vvaVar = new vva(context);
                jl4Var.a = vvaVar;
                vvaVar.setTextSize(16);
                vvaVar.setGravity(hi6.a0 ? (byte) 5 : (byte) 3);
                int i2 = cyb.i6;
                ezb.W(vvaVar, i2, null);
                vvaVar.setTag(Integer.valueOf(i2));
                jl4Var.addView(vvaVar);
                ImageView imageView = new ImageView(context);
                jl4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                jl4Var.addView(imageView);
                frameLayout = jl4Var;
            } else if (i != 6) {
                il4 il4Var = new il4(context);
                TextView textView = new TextView(context);
                il4Var.a = textView;
                ezb.X(textView, cyb.A6, null);
                ct8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(hi6.a0 ? 5 : 3);
                il4Var.addView(textView, h3f.d(-2, -2.0f, hi6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                il4Var.b = textView2;
                ezb.X(textView2, cyb.t6, null);
                ct8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(hi6.a0 ? 5 : 3);
                il4Var.addView(textView2, h3f.d(-2, -2.0f, hi6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                z49 z49Var = new z49(context);
                il4Var.c = z49Var;
                z49Var.setText(hi6.M0(2131754479, null));
                ezb.X(z49Var, cyb.Bi, null);
                z49Var.setProgressColor(cyb.v0(null, cyb.wi, false));
                int i3 = cyb.xi;
                int v0 = cyb.v0(null, i3, false);
                cyb.v0(null, cyb.zi, false);
                z49Var.setBackground(uxb.e(v0, 14.0f));
                Drawable background = z49Var.getBackground();
                azb M = ezb.M(i3);
                z49Var.setBackground(background);
                ezb.j(z49Var, background, M, null, null);
                il4Var.addView(z49Var, h3f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                il4Var.setAddOnClickListener(new eh3(this, il4Var, (byte) 13));
                frameLayout = il4Var;
            } else {
                frameLayout = new avb(context);
            }
        } else {
            SpannableStringBuilder V2 = bm.V2(hi6.a0(null, null, 2131751674, new Object[0]));
            el4 el4Var = new el4(context);
            gb9 gb9Var = new gb9(context);
            el4Var.a = gb9Var;
            gb9Var.f(R.raw.filters, 90, 90, null);
            gb9Var.setScaleType(ImageView.ScaleType.CENTER);
            gb9Var.d();
            gb9Var.setImportantForAccessibility(2);
            el4Var.addView(gb9Var, h3f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            gb9Var.setOnClickListener(new vh3(el4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            ezb.X(textView3, cyb.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(V2);
            el4Var.addView(textView3, h3f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = el4Var;
        }
        return new nf9(frameLayout);
    }
}
