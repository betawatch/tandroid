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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fl4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public fl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // fg9
    public final int b() {
        return this.e.n.size();
    }

    @Override // fg9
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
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
            int i4 = bh9Var.f;
            View view = bh9Var.a;
            if (i4 == 0) {
                ((tl5) view).setText(dl4Var.c);
                return;
            }
            byte b = 6;
            if (i4 != 2) {
                if (i4 == 3) {
                    fvb fvbVar = (fvb) view;
                    if (TextUtils.isEmpty(dl4Var.c)) {
                        fvbVar.setText(null);
                        fvbVar.setFixedSize(12);
                    } else {
                        fvbVar.setFixedSize(0);
                        fvbVar.setText(dl4Var.c);
                    }
                    fvbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        tub tubVar = (tub) view;
                        tubVar.f(dl4Var.c, filtersSetupActivity.getMessagesController().o4, z);
                        tubVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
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
                int v0 = vxb.v0(null, vxb.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.e7, false), mode));
                lp2 lp2Var = new lp2(drawable, drawable2);
                hl4Var.a.l(((Object) dl4Var.c) + "", false);
                hl4Var.b.setImageDrawable(lp2Var);
                return;
            }
            bl4 bl4Var = (bl4) view;
            ni7 ni7Var = dl4Var.d;
            ImageView imageView = bl4Var.c;
            sva svaVar = bl4Var.a;
            View view2 = bl4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = bl4Var.I;
            ni7 ni7Var2 = bl4Var.y;
            int i5 = ni7Var2 == null ? -1 : ni7Var2.a;
            bl4Var.y = ni7Var;
            int i6 = ni7Var == null ? -1 : ni7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().o4 ? ni7Var.m : -1;
            if (i7 < 0 || ni7Var.m == bl4Var.e) {
                i2 = 0;
            } else {
                int M = bm.M(22.0f);
                int[] iArr = vxb.l8;
                bl4Var.e = i7;
                i2 = 0;
                ShapeDrawable H = vxb.H(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                bl4Var.e = i7;
                xyb.B(view2, H, xyb.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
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
                    bl4Var.E.setInterpolator(f73.h);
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
            bl4Var.n.setVisibility(ni7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!ni7Var.d()) {
                int i8 = ni7Var.g;
                int i9 = ij7.x5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.M0(2131750750, null));
                    }
                    if ((ni7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.M0(2131750677, null));
                    }
                    if ((ni7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.M0(2131750733, null));
                    }
                    if ((ni7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.M0(2131750759, null));
                    }
                    if ((ni7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.M0(2131750760, null));
                    }
                    if (ni7Var.h.isEmpty() || !ni7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.G(ni7Var.i.size() + ni7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(fi6.M0(2131750685, null));
                    } else {
                        str = null;
                    }
                    String str2 = ni7Var.b;
                    if (ni7Var.d()) {
                        str2 = fi6.M0(2131750766, str);
                    }
                    if (!z3) {
                        bl4Var.x = bl4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable E5 = xa7.E5(o40.f(svaVar, str2, false, null, 0), ni7Var.c, svaVar.getPaint().getFontMetricsInt(), false);
                    svaVar.setEmojiCacheType(!ni7Var.n ? 26 : 0);
                    svaVar.l(E5, false);
                    bl4Var.b.setText(sb);
                    bl4Var.w = z;
                    d = ni7Var.d();
                    ImageView imageView2 = bl4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    bl4Var.invalidate();
                }
            }
            sb.append(fi6.M0(2131750766, null));
            if (ni7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(fi6.G(ni7Var.i.size() + ni7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = ni7Var.b;
            if (ni7Var.d()) {
            }
            if (!z3) {
            }
            Spannable E52 = xa7.E5(o40.f(svaVar, str22, false, null, 0), ni7Var.c, svaVar.getPaint().getFontMetricsInt(), false);
            svaVar.setEmojiCacheType(!ni7Var.n ? 26 : 0);
            svaVar.l(E52, false);
            bl4Var.b.setText(sb);
            bl4Var.w = z;
            d = ni7Var.d();
            ImageView imageView22 = bl4Var.h;
            if (d) {
            }
            bl4Var.invalidate();
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new tl5(context);
        } else if (i != 1) {
            if (i == 2) {
                bl4 bl4Var = new bl4(this.e, context);
                bl4Var.setOnReorderButtonTouchListener(new h8(this, bl4Var, r8));
                bl4Var.setOnOptionsClick(new vh3(this, (byte) 19));
                frameLayout = bl4Var;
            } else if (i == 3) {
                frameLayout = new fvb(context);
            } else if (i == 4) {
                hl4 hl4Var = new hl4(context);
                sva svaVar = new sva(context);
                hl4Var.a = svaVar;
                svaVar.setTextSize(16);
                svaVar.setGravity(fi6.a0 ? (byte) 5 : (byte) 3);
                int i2 = vxb.i6;
                xyb.W(svaVar, i2, null);
                svaVar.setTag(Integer.valueOf(i2));
                hl4Var.addView(svaVar);
                ImageView imageView = new ImageView(context);
                hl4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                hl4Var.addView(imageView);
                frameLayout = hl4Var;
            } else if (i != 6) {
                gl4 gl4Var = new gl4(context);
                TextView textView = new TextView(context);
                gl4Var.a = textView;
                xyb.X(textView, vxb.A6, null);
                zs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(fi6.a0 ? 5 : 3);
                gl4Var.addView(textView, x2f.d(-2, -2.0f, fi6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                gl4Var.b = textView2;
                xyb.X(textView2, vxb.t6, null);
                zs8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(fi6.a0 ? 5 : 3);
                gl4Var.addView(textView2, x2f.d(-2, -2.0f, fi6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                w49 w49Var = new w49(context);
                gl4Var.c = w49Var;
                w49Var.setText(fi6.M0(2131754479, null));
                xyb.X(w49Var, vxb.Bi, null);
                w49Var.setProgressColor(vxb.v0(null, vxb.wi, false));
                int i3 = vxb.xi;
                int v0 = vxb.v0(null, i3, false);
                vxb.v0(null, vxb.zi, false);
                w49Var.setBackground(nxb.e(v0, 14.0f));
                Drawable background = w49Var.getBackground();
                tyb M = xyb.M(i3);
                w49Var.setBackground(background);
                xyb.j(w49Var, background, M, null, null);
                gl4Var.addView(w49Var, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                gl4Var.setAddOnClickListener(new eh3(this, gl4Var, (byte) 13));
                frameLayout = gl4Var;
            } else {
                frameLayout = new tub(context);
            }
        } else {
            SpannableStringBuilder V2 = bm.V2(fi6.a0(null, null, 2131751674, new Object[0]));
            cl4 cl4Var = new cl4(context);
            db9 db9Var = new db9(context);
            cl4Var.a = db9Var;
            db9Var.f(R.raw.filters, 90, 90, null);
            db9Var.setScaleType(ImageView.ScaleType.CENTER);
            db9Var.d();
            db9Var.setImportantForAccessibility(2);
            cl4Var.addView(db9Var, x2f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            db9Var.setOnClickListener(new vh3(cl4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            xyb.X(textView3, vxb.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(V2);
            cl4Var.addView(textView3, x2f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = cl4Var;
        }
        return new kf9(frameLayout);
    }
}
