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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dk4 extends la {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public dk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // sc9
    public final int b() {
        return this.e.n.size();
    }

    @Override // sc9
    public final int d(int i) {
        bk4 bk4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (bk4Var = (bk4) arrayList.get(i)) == null) {
            return 3;
        }
        return bk4Var.a;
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        bk4 bk4Var = (bk4) arrayList.get(i);
        if (bk4Var != null) {
            int i3 = i + 1;
            byte b = 3;
            boolean z = i3 < arrayList.size() && ((bk4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = pd9Var.f;
            View view = pd9Var.a;
            if (i4 == 0) {
                ((gj5) view).setText(bk4Var.c);
                return;
            }
            if (i4 != 2) {
                if (i4 == 3) {
                    grb grbVar = (grb) view;
                    if (TextUtils.isEmpty(bk4Var.c)) {
                        grbVar.setText(null);
                        grbVar.setFixedSize(12);
                    } else {
                        grbVar.setFixedSize(0);
                        grbVar.setText(bk4Var.c);
                    }
                    grbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        uqb uqbVar = (uqb) view;
                        uqbVar.f(bk4Var.c, filtersSetupActivity.getMessagesController().m4, z);
                        uqbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    ek4 ek4Var = (ek4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = bk4Var.e;
                    ek4Var.d = z;
                    ek4Var.e = tL_dialogFilterSuggested;
                    ek4Var.setWillNotDraw(!z);
                    ek4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    ek4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                fk4 fk4Var = (fk4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = xtb.w0(null, xtb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.k7, false), mode));
                po2 po2Var = new po2(drawable, drawable2);
                fk4Var.a.l(((Object) bk4Var.c) + "", false);
                fk4Var.b.setImageDrawable(po2Var);
                return;
            }
            zj4 zj4Var = (zj4) view;
            fg7 fg7Var = bk4Var.d;
            ImageView imageView = zj4Var.c;
            ura uraVar = zj4Var.a;
            View view2 = zj4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = zj4Var.I;
            fg7 fg7Var2 = zj4Var.y;
            int i5 = fg7Var2 == null ? -1 : fg7Var2.a;
            zj4Var.y = fg7Var;
            int i6 = fg7Var == null ? -1 : fg7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().m4 ? fg7Var.m : -1;
            if (i7 < 0 || fg7Var.m == zj4Var.e) {
                i2 = 0;
            } else {
                int M = ol.M(22.0f);
                int[] iArr = xtb.r8;
                zj4Var.e = i7;
                i2 = 0;
                ShapeDrawable K = xtb.K(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                zj4Var.e = i7;
                vub.B(view2, K, vub.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != zj4Var.d) {
                ValueAnimator valueAnimator = zj4Var.E;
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
                    zj4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new yh4(zj4Var, b));
                    zj4Var.E.setInterpolator(j63.h);
                    zj4Var.E.setDuration(340L);
                    zj4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    zj4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                zj4Var.d = i7;
            }
            zj4Var.n.setVisibility(fg7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!fg7Var.d()) {
                int i8 = fg7Var.g;
                int i9 = zg7.t5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(pf6.M0(2131750748, null));
                    }
                    if ((fg7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(pf6.M0(2131750675, null));
                    }
                    if ((fg7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(pf6.M0(2131750731, null));
                    }
                    if ((fg7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(pf6.M0(2131750757, null));
                    }
                    if ((fg7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(pf6.M0(2131750758, null));
                    }
                    if (fg7Var.h.isEmpty() || !fg7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(pf6.G(fg7Var.i.size() + fg7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(pf6.M0(2131750683, null));
                    } else {
                        str = null;
                    }
                    String str2 = fg7Var.b;
                    if (fg7Var.d()) {
                        str2 = pf6.M0(2131750764, str);
                    }
                    if (!z3) {
                        zj4Var.x = zj4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable B5 = t87.B5(z00.f(uraVar, str2, false, null, 0), fg7Var.c, uraVar.getPaint().getFontMetricsInt(), false);
                    uraVar.setEmojiCacheType(!fg7Var.n ? 26 : 0);
                    uraVar.l(B5, false);
                    zj4Var.b.setText(sb);
                    zj4Var.w = z;
                    d = fg7Var.d();
                    ImageView imageView2 = zj4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    zj4Var.invalidate();
                }
            }
            sb.append(pf6.M0(2131750764, null));
            if (fg7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(pf6.G(fg7Var.i.size() + fg7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = fg7Var.b;
            if (fg7Var.d()) {
            }
            if (!z3) {
            }
            Spannable B52 = t87.B5(z00.f(uraVar, str22, false, null, 0), fg7Var.c, uraVar.getPaint().getFontMetricsInt(), false);
            uraVar.setEmojiCacheType(!fg7Var.n ? 26 : 0);
            uraVar.l(B52, false);
            zj4Var.b.setText(sb);
            zj4Var.w = z;
            d = fg7Var.d();
            ImageView imageView22 = zj4Var.h;
            if (d) {
            }
            zj4Var.invalidate();
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new gj5(context);
        } else if (i != 1) {
            if (i == 2) {
                zj4 zj4Var = new zj4(this.e, context);
                zj4Var.setOnReorderButtonTouchListener(new f8(this, zj4Var, r8));
                zj4Var.setOnOptionsClick(new kj3(this, (byte) 18));
                frameLayout = zj4Var;
            } else if (i == 3) {
                frameLayout = new grb(context);
            } else if (i == 4) {
                fk4 fk4Var = new fk4(context);
                ura uraVar = new ura(context);
                fk4Var.a = uraVar;
                uraVar.setTextSize(16);
                uraVar.setGravity(pf6.a0 ? (byte) 5 : (byte) 3);
                int i2 = xtb.o6;
                vub.W(uraVar, i2, null);
                uraVar.setTag(Integer.valueOf(i2));
                fk4Var.addView(uraVar);
                ImageView imageView = new ImageView(context);
                fk4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                fk4Var.addView(imageView);
                frameLayout = fk4Var;
            } else if (i != 6) {
                ek4 ek4Var = new ek4(context);
                TextView textView = new TextView(context);
                ek4Var.a = textView;
                vub.X(textView, xtb.G6, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(pf6.a0 ? 5 : 3);
                ek4Var.addView(textView, tye.d(-2, -2.0f, pf6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                ek4Var.b = textView2;
                vub.X(textView2, xtb.z6, null);
                op8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(pf6.a0 ? 5 : 3);
                ek4Var.addView(textView2, tye.d(-2, -2.0f, pf6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                e19 e19Var = new e19(context);
                ek4Var.c = e19Var;
                e19Var.setText(pf6.M0(2131754479, null));
                vub.X(e19Var, xtb.Ji, null);
                e19Var.setProgressColor(xtb.w0(null, xtb.Ei, false));
                int i3 = xtb.Fi;
                int w0 = xtb.w0(null, i3, false);
                xtb.w0(null, xtb.Hi, false);
                e19Var.setBackground(otb.e(w0, 14.0f));
                Drawable background = e19Var.getBackground();
                rub M = vub.M(i3);
                e19Var.setBackground(background);
                vub.j(e19Var, background, M, null, null);
                ek4Var.addView(e19Var, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                ek4Var.setAddOnClickListener(new ig3(this, ek4Var, (byte) 12));
                frameLayout = ek4Var;
            } else {
                frameLayout = new uqb(context);
            }
        } else {
            SpannableStringBuilder T2 = ol.T2(pf6.a0(null, null, 2131751672, new Object[0]));
            ak4 ak4Var = new ak4(context);
            o79 o79Var = new o79(context);
            ak4Var.a = o79Var;
            o79Var.f(R.raw.filters, 90, 90, null);
            o79Var.setScaleType(ImageView.ScaleType.CENTER);
            o79Var.d();
            o79Var.setImportantForAccessibility(2);
            ak4Var.addView(o79Var, tye.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            o79Var.setOnClickListener(new kj3(ak4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            vub.X(textView3, xtb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(T2);
            ak4Var.addView(textView3, tye.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = ak4Var;
        }
        return new wb9(frameLayout);
    }
}
