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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ck4 extends la {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public ck4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // rc9
    public final int b() {
        return this.e.n.size();
    }

    @Override // rc9
    public final int d(int i) {
        ak4 ak4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (ak4Var = (ak4) arrayList.get(i)) == null) {
            return 3;
        }
        return ak4Var.a;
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        ak4 ak4Var = (ak4) arrayList.get(i);
        if (ak4Var != null) {
            int i3 = i + 1;
            byte b = 3;
            boolean z = i3 < arrayList.size() && ((ak4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = od9Var.f;
            View view = od9Var.a;
            if (i4 == 0) {
                ((fj5) view).setText(ak4Var.c);
                return;
            }
            if (i4 != 2) {
                if (i4 == 3) {
                    frb frbVar = (frb) view;
                    if (TextUtils.isEmpty(ak4Var.c)) {
                        frbVar.setText(null);
                        frbVar.setFixedSize(12);
                    } else {
                        frbVar.setFixedSize(0);
                        frbVar.setText(ak4Var.c);
                    }
                    frbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        tqb tqbVar = (tqb) view;
                        tqbVar.f(ak4Var.c, filtersSetupActivity.getMessagesController().m4, z);
                        tqbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    dk4 dk4Var = (dk4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = ak4Var.e;
                    dk4Var.d = z;
                    dk4Var.e = tL_dialogFilterSuggested;
                    dk4Var.setWillNotDraw(!z);
                    dk4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    dk4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                ek4 ek4Var = (ek4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = wtb.w0(null, wtb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.k7, false), mode));
                po2 po2Var = new po2(drawable, drawable2);
                ek4Var.a.l(((Object) ak4Var.c) + "", false);
                ek4Var.b.setImageDrawable(po2Var);
                return;
            }
            yj4 yj4Var = (yj4) view;
            eg7 eg7Var = ak4Var.d;
            ImageView imageView = yj4Var.c;
            tra traVar = yj4Var.a;
            View view2 = yj4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = yj4Var.I;
            eg7 eg7Var2 = yj4Var.y;
            int i5 = eg7Var2 == null ? -1 : eg7Var2.a;
            yj4Var.y = eg7Var;
            int i6 = eg7Var == null ? -1 : eg7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().m4 ? eg7Var.m : -1;
            if (i7 < 0 || eg7Var.m == yj4Var.e) {
                i2 = 0;
            } else {
                int M = ol.M(22.0f);
                int[] iArr = wtb.r8;
                yj4Var.e = i7;
                i2 = 0;
                ShapeDrawable K = wtb.K(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                yj4Var.e = i7;
                uub.B(view2, K, uub.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != yj4Var.d) {
                ValueAnimator valueAnimator = yj4Var.E;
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
                    yj4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new xh4(yj4Var, b));
                    yj4Var.E.setInterpolator(j63.h);
                    yj4Var.E.setDuration(340L);
                    yj4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    yj4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                yj4Var.d = i7;
            }
            yj4Var.n.setVisibility(eg7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!eg7Var.d()) {
                int i8 = eg7Var.g;
                int i9 = yg7.t5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.M0(2131750748, null));
                    }
                    if ((eg7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.M0(2131750675, null));
                    }
                    if ((eg7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.M0(2131750731, null));
                    }
                    if ((eg7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.M0(2131750757, null));
                    }
                    if ((eg7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.M0(2131750758, null));
                    }
                    if (eg7Var.h.isEmpty() || !eg7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.G(eg7Var.i.size() + eg7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(of6.M0(2131750683, null));
                    } else {
                        str = null;
                    }
                    String str2 = eg7Var.b;
                    if (eg7Var.d()) {
                        str2 = of6.M0(2131750764, str);
                    }
                    if (!z3) {
                        yj4Var.x = yj4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable B5 = s87.B5(z00.f(traVar, str2, false, null, 0), eg7Var.c, traVar.getPaint().getFontMetricsInt(), false);
                    traVar.setEmojiCacheType(!eg7Var.n ? 26 : 0);
                    traVar.l(B5, false);
                    yj4Var.b.setText(sb);
                    yj4Var.w = z;
                    d = eg7Var.d();
                    ImageView imageView2 = yj4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    yj4Var.invalidate();
                }
            }
            sb.append(of6.M0(2131750764, null));
            if (eg7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(of6.G(eg7Var.i.size() + eg7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = eg7Var.b;
            if (eg7Var.d()) {
            }
            if (!z3) {
            }
            Spannable B52 = s87.B5(z00.f(traVar, str22, false, null, 0), eg7Var.c, traVar.getPaint().getFontMetricsInt(), false);
            traVar.setEmojiCacheType(!eg7Var.n ? 26 : 0);
            traVar.l(B52, false);
            yj4Var.b.setText(sb);
            yj4Var.w = z;
            d = eg7Var.d();
            ImageView imageView22 = yj4Var.h;
            if (d) {
            }
            yj4Var.invalidate();
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new fj5(context);
        } else if (i != 1) {
            if (i == 2) {
                yj4 yj4Var = new yj4(this.e, context);
                yj4Var.setOnReorderButtonTouchListener(new f8(this, yj4Var, r8));
                yj4Var.setOnOptionsClick(new kj3(this, (byte) 18));
                frameLayout = yj4Var;
            } else if (i == 3) {
                frameLayout = new frb(context);
            } else if (i == 4) {
                ek4 ek4Var = new ek4(context);
                tra traVar = new tra(context);
                ek4Var.a = traVar;
                traVar.setTextSize(16);
                traVar.setGravity(of6.a0 ? (byte) 5 : (byte) 3);
                int i2 = wtb.o6;
                uub.W(traVar, i2, null);
                traVar.setTag(Integer.valueOf(i2));
                ek4Var.addView(traVar);
                ImageView imageView = new ImageView(context);
                ek4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ek4Var.addView(imageView);
                frameLayout = ek4Var;
            } else if (i != 6) {
                dk4 dk4Var = new dk4(context);
                TextView textView = new TextView(context);
                dk4Var.a = textView;
                uub.X(textView, wtb.G6, null);
                np8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(of6.a0 ? 5 : 3);
                dk4Var.addView(textView, sye.d(-2, -2.0f, of6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                dk4Var.b = textView2;
                uub.X(textView2, wtb.z6, null);
                np8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(of6.a0 ? 5 : 3);
                dk4Var.addView(textView2, sye.d(-2, -2.0f, of6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                d19 d19Var = new d19(context);
                dk4Var.c = d19Var;
                d19Var.setText(of6.M0(2131754479, null));
                uub.X(d19Var, wtb.Ji, null);
                d19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
                int i3 = wtb.Fi;
                int w0 = wtb.w0(null, i3, false);
                wtb.w0(null, wtb.Hi, false);
                d19Var.setBackground(ntb.e(w0, 14.0f));
                Drawable background = d19Var.getBackground();
                qub M = uub.M(i3);
                d19Var.setBackground(background);
                uub.j(d19Var, background, M, null, null);
                dk4Var.addView(d19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                dk4Var.setAddOnClickListener(new ig3(this, dk4Var, (byte) 12));
                frameLayout = dk4Var;
            } else {
                frameLayout = new tqb(context);
            }
        } else {
            SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, 2131751672, new Object[0]));
            zj4 zj4Var = new zj4(context);
            n79 n79Var = new n79(context);
            zj4Var.a = n79Var;
            n79Var.f(R.raw.filters, 90, 90, null);
            n79Var.setScaleType(ImageView.ScaleType.CENTER);
            n79Var.d();
            n79Var.setImportantForAccessibility(2);
            zj4Var.addView(n79Var, sye.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            n79Var.setOnClickListener(new kj3(zj4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            uub.X(textView3, wtb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(T2);
            zj4Var.addView(textView3, sye.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = zj4Var;
        }
        return new vb9(frameLayout);
    }
}
