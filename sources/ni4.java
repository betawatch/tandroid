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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ni4 extends la {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public ni4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // aa9
    public final int b() {
        return this.e.n.size();
    }

    @Override // aa9
    public final int d(int i) {
        li4 li4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (li4Var = (li4) arrayList.get(i)) == null) {
            return 3;
        }
        return li4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c8  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        li4 li4Var = (li4) arrayList.get(i);
        if (li4Var != null) {
            int i4 = i + 1;
            byte b = 1;
            boolean z = i4 < arrayList.size() && ((li4) arrayList.get(i4)).a != 3;
            boolean z2 = i4 >= arrayList.size();
            int i5 = xa9Var.f;
            View view = xa9Var.a;
            if (i5 == 0) {
                ((fh5) view).setText(li4Var.c);
                return;
            }
            if (i5 != 2) {
                if (i5 == 3) {
                    job jobVar = (job) view;
                    if (TextUtils.isEmpty(li4Var.c)) {
                        jobVar.setText(null);
                        jobVar.setFixedSize(12);
                    } else {
                        jobVar.setFixedSize(0);
                        jobVar.setText(li4Var.c);
                    }
                    jobVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i5 != 4) {
                    if (i5 != 5) {
                        if (i5 != 6) {
                            return;
                        }
                        xnb xnbVar = (xnb) view;
                        xnbVar.f(li4Var.c, filtersSetupActivity.getMessagesController().n4, z);
                        xnbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    oi4 oi4Var = (oi4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = li4Var.e;
                    oi4Var.d = z;
                    oi4Var.e = tL_dialogFilterSuggested;
                    oi4Var.setWillNotDraw(!z);
                    oi4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    oi4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                pi4 pi4Var = (pi4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = brb.w0(null, brb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.k7, false), mode));
                go2 go2Var = new go2(drawable, drawable2);
                pi4Var.a.l(((Object) li4Var.c) + "", false);
                pi4Var.b.setImageDrawable(go2Var);
                return;
            }
            ji4 ji4Var = (ji4) view;
            ee7 ee7Var = li4Var.d;
            ImageView imageView = ji4Var.c;
            yoa yoaVar = ji4Var.a;
            View view2 = ji4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = ji4Var.I;
            ee7 ee7Var2 = ji4Var.y;
            int i6 = ee7Var2 == null ? -1 : ee7Var2.a;
            ji4Var.y = ee7Var;
            int i7 = ee7Var == null ? -1 : ee7Var.a;
            boolean z3 = i6 != i7;
            int i8 = filtersSetupActivity2.getMessagesController().n4 ? ee7Var.m : -1;
            if (i8 < 0 || ee7Var.m == ji4Var.e) {
                i2 = 0;
            } else {
                int L = hm.L(22.0f);
                int[] iArr = brb.r8;
                ji4Var.e = i8;
                i2 = 0;
                ShapeDrawable K = brb.K(L, filtersSetupActivity2.getThemedColor(iArr[i8 % iArr.length]));
                ji4Var.e = i8;
                asb.B(view2, K, asb.M(iArr[i8 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i8 != ji4Var.d) {
                ValueAnimator valueAnimator = ji4Var.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (i6 == i7) {
                    float alpha = imageView.getAlpha();
                    float f = i8 >= 0 ? 0.0f : 1.0f;
                    float[] fArr = new float[2];
                    fArr[i2] = alpha;
                    fArr[1] = f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    ji4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new ah4(ji4Var, b));
                    ji4Var.E.setInterpolator(r53.h);
                    i3 = 1;
                    ji4Var.E.setDuration(340L);
                    ji4Var.E.setStartDelay((i8 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    ji4Var.E.start();
                } else {
                    i3 = 1;
                    imageView.setScaleX(i8 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i8 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i8 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i8 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i8 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i8 >= 0 ? 1.0f : 0.0f);
                }
                ji4Var.d = i8;
            } else {
                i3 = 1;
            }
            ji4Var.n.setVisibility(ee7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!ee7Var.d()) {
                int i9 = ee7Var.g;
                int i10 = ye7.u5;
                if ((i9 & i10) != i10) {
                    if ((i9 & i3) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.M0(2131750724, null));
                    }
                    if ((ee7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.M0(2131750651, null));
                    }
                    if ((ee7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.M0(2131750707, null));
                    }
                    if ((ee7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.M0(2131750733, null));
                    }
                    if ((ee7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.M0(2131750734, null));
                    }
                    if (ee7Var.h.isEmpty() || !ee7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.G(ee7Var.i.size() + ee7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(nd6.M0(2131750659, null));
                    } else {
                        str = null;
                    }
                    String str2 = ee7Var.b;
                    if (ee7Var.d()) {
                        str2 = nd6.M0(2131750740, str);
                    }
                    if (!z3) {
                        ji4Var.x = ji4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable A5 = s67.A5(b10.f(yoaVar, str2, false, null, 0), ee7Var.c, yoaVar.getPaint().getFontMetricsInt(), false);
                    yoaVar.setEmojiCacheType(!ee7Var.n ? 26 : 0);
                    yoaVar.l(A5, false);
                    ji4Var.b.setText(sb);
                    ji4Var.w = z;
                    d = ee7Var.d();
                    ImageView imageView2 = ji4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    ji4Var.invalidate();
                }
            }
            sb.append(nd6.M0(2131750740, null));
            if (ee7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(nd6.G(ee7Var.i.size() + ee7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = ee7Var.b;
            if (ee7Var.d()) {
            }
            if (!z3) {
            }
            Spannable A52 = s67.A5(b10.f(yoaVar, str22, false, null, 0), ee7Var.c, yoaVar.getPaint().getFontMetricsInt(), false);
            yoaVar.setEmojiCacheType(!ee7Var.n ? 26 : 0);
            yoaVar.l(A52, false);
            ji4Var.b.setText(sb);
            ji4Var.w = z;
            d = ee7Var.d();
            ImageView imageView22 = ji4Var.h;
            if (d) {
            }
            ji4Var.invalidate();
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new fh5(context);
        } else if (i != 1) {
            if (i == 2) {
                ji4 ji4Var = new ji4(this.e, context);
                ji4Var.setOnReorderButtonTouchListener(new f8(this, ji4Var, r8));
                ji4Var.setOnOptionsClick(new jg3(this, (byte) 19));
                frameLayout = ji4Var;
            } else if (i == 3) {
                frameLayout = new job(context);
            } else if (i == 4) {
                pi4 pi4Var = new pi4(context);
                yoa yoaVar = new yoa(context);
                pi4Var.a = yoaVar;
                yoaVar.setTextSize(16);
                yoaVar.setGravity(nd6.a0 ? (byte) 5 : (byte) 3);
                int i2 = brb.o6;
                asb.W(yoaVar, i2, null);
                yoaVar.setTag(Integer.valueOf(i2));
                pi4Var.addView(yoaVar);
                ImageView imageView = new ImageView(context);
                pi4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                pi4Var.addView(imageView);
                frameLayout = pi4Var;
            } else if (i != 6) {
                oi4 oi4Var = new oi4(context);
                TextView textView = new TextView(context);
                oi4Var.a = textView;
                asb.X(textView, brb.G6, null);
                um8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(nd6.a0 ? 5 : 3);
                oi4Var.addView(textView, dve.d(-2, -2.0f, nd6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                oi4Var.b = textView2;
                asb.X(textView2, brb.z6, null);
                um8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(nd6.a0 ? 5 : 3);
                oi4Var.addView(textView2, dve.d(-2, -2.0f, nd6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                jy8 jy8Var = new jy8(context);
                oi4Var.c = jy8Var;
                jy8Var.setText(nd6.M0(2131754479, null));
                asb.X(jy8Var, brb.Ji, null);
                jy8Var.setProgressColor(brb.w0(null, brb.Ei, false));
                int i3 = brb.Fi;
                int w0 = brb.w0(null, i3, false);
                brb.w0(null, brb.Hi, false);
                jy8Var.setBackground(sqb.e(w0, 14.0f));
                Drawable background = jy8Var.getBackground();
                wrb M = asb.M(i3);
                jy8Var.setBackground(background);
                asb.j(jy8Var, background, M, null, null);
                oi4Var.addView(jy8Var, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                oi4Var.setAddOnClickListener(new sf3(this, oi4Var, (byte) 12));
                frameLayout = oi4Var;
            } else {
                frameLayout = new xnb(context);
            }
        } else {
            SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, 2131751648, new Object[0]));
            ki4 ki4Var = new ki4(context);
            t49 t49Var = new t49(context);
            ki4Var.a = t49Var;
            t49Var.f(R.raw.filters, 90, 90, null);
            t49Var.setScaleType(ImageView.ScaleType.CENTER);
            t49Var.d();
            t49Var.setImportantForAccessibility(2);
            ki4Var.addView(t49Var, dve.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            t49Var.setOnClickListener(new jg3(ki4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            asb.X(textView3, brb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(S2);
            ki4Var.addView(textView3, dve.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = ki4Var;
        }
        return new e99(frameLayout);
    }
}
