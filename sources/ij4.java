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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ij4 extends ka {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public ij4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // cc9
    public final int b() {
        return this.e.n.size();
    }

    @Override // cc9
    public final int d(int i) {
        gj4 gj4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (gj4Var = (gj4) arrayList.get(i)) == null) {
            return 3;
        }
        return gj4Var.a;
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        gj4 gj4Var = (gj4) arrayList.get(i);
        if (gj4Var != null) {
            int i3 = i + 1;
            byte b = 3;
            boolean z = i3 < arrayList.size() && ((gj4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = zc9Var.f;
            View view = zc9Var.a;
            if (i4 == 0) {
                ((li5) view).setText(gj4Var.c);
                return;
            }
            if (i4 != 2) {
                if (i4 == 3) {
                    nqb nqbVar = (nqb) view;
                    if (TextUtils.isEmpty(gj4Var.c)) {
                        nqbVar.setText(null);
                        nqbVar.setFixedSize(12);
                    } else {
                        nqbVar.setFixedSize(0);
                        nqbVar.setText(gj4Var.c);
                    }
                    nqbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        bqb bqbVar = (bqb) view;
                        bqbVar.f(gj4Var.c, filtersSetupActivity.getMessagesController().m4, z);
                        bqbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    jj4 jj4Var = (jj4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = gj4Var.e;
                    jj4Var.d = z;
                    jj4Var.e = tL_dialogFilterSuggested;
                    jj4Var.setWillNotDraw(!z);
                    jj4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    jj4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                kj4 kj4Var = (kj4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = etb.w0(null, etb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.k7, false), mode));
                co2 co2Var = new co2(drawable, drawable2);
                kj4Var.a.l(((Object) gj4Var.c) + "", false);
                kj4Var.b.setImageDrawable(co2Var);
                return;
            }
            ej4 ej4Var = (ej4) view;
            lf7 lf7Var = gj4Var.d;
            ImageView imageView = ej4Var.c;
            era eraVar = ej4Var.a;
            View view2 = ej4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = ej4Var.I;
            lf7 lf7Var2 = ej4Var.y;
            int i5 = lf7Var2 == null ? -1 : lf7Var2.a;
            ej4Var.y = lf7Var;
            int i6 = lf7Var == null ? -1 : lf7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().m4 ? lf7Var.m : -1;
            if (i7 < 0 || lf7Var.m == ej4Var.e) {
                i2 = 0;
            } else {
                int M = gl.M(22.0f);
                int[] iArr = etb.r8;
                ej4Var.e = i7;
                i2 = 0;
                ShapeDrawable K = etb.K(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                ej4Var.e = i7;
                cub.B(view2, K, cub.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != ej4Var.d) {
                ValueAnimator valueAnimator = ej4Var.E;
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
                    ej4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new ch4(ej4Var, b));
                    ej4Var.E.setInterpolator(q53.h);
                    ej4Var.E.setDuration(340L);
                    ej4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    ej4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                ej4Var.d = i7;
            }
            ej4Var.n.setVisibility(lf7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!lf7Var.d()) {
                int i8 = lf7Var.g;
                int i9 = fg7.t5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.M0(2131750748, null));
                    }
                    if ((lf7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.M0(2131750675, null));
                    }
                    if ((lf7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.M0(2131750731, null));
                    }
                    if ((lf7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.M0(2131750757, null));
                    }
                    if ((lf7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.M0(2131750758, null));
                    }
                    if (lf7Var.h.isEmpty() || !lf7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.G(lf7Var.i.size() + lf7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(ue6.M0(2131750683, null));
                    } else {
                        str = null;
                    }
                    String str2 = lf7Var.b;
                    if (lf7Var.d()) {
                        str2 = ue6.M0(2131750764, str);
                    }
                    if (!z3) {
                        ej4Var.x = ej4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable A5 = z77.A5(m00.f(eraVar, str2, false, null, 0), lf7Var.c, eraVar.getPaint().getFontMetricsInt(), false);
                    eraVar.setEmojiCacheType(!lf7Var.n ? 26 : 0);
                    eraVar.l(A5, false);
                    ej4Var.b.setText(sb);
                    ej4Var.w = z;
                    d = lf7Var.d();
                    ImageView imageView2 = ej4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    ej4Var.invalidate();
                }
            }
            sb.append(ue6.M0(2131750764, null));
            if (lf7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(ue6.G(lf7Var.i.size() + lf7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = lf7Var.b;
            if (lf7Var.d()) {
            }
            if (!z3) {
            }
            Spannable A52 = z77.A5(m00.f(eraVar, str22, false, null, 0), lf7Var.c, eraVar.getPaint().getFontMetricsInt(), false);
            eraVar.setEmojiCacheType(!lf7Var.n ? 26 : 0);
            eraVar.l(A52, false);
            ej4Var.b.setText(sb);
            ej4Var.w = z;
            d = lf7Var.d();
            ImageView imageView22 = ej4Var.h;
            if (d) {
            }
            ej4Var.invalidate();
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new li5(context);
        } else if (i != 1) {
            if (i == 2) {
                ej4 ej4Var = new ej4(this.e, context);
                ej4Var.setOnReorderButtonTouchListener(new f8(this, ej4Var, r8));
                ej4Var.setOnOptionsClick(new ri3(this, (byte) 18));
                frameLayout = ej4Var;
            } else if (i == 3) {
                frameLayout = new nqb(context);
            } else if (i == 4) {
                kj4 kj4Var = new kj4(context);
                era eraVar = new era(context);
                kj4Var.a = eraVar;
                eraVar.setTextSize(16);
                eraVar.setGravity(ue6.a0 ? (byte) 5 : (byte) 3);
                int i2 = etb.o6;
                cub.W(eraVar, i2, null);
                eraVar.setTag(Integer.valueOf(i2));
                kj4Var.addView(eraVar);
                ImageView imageView = new ImageView(context);
                kj4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                kj4Var.addView(imageView);
                frameLayout = kj4Var;
            } else if (i != 6) {
                jj4 jj4Var = new jj4(context);
                TextView textView = new TextView(context);
                jj4Var.a = textView;
                cub.X(textView, etb.G6, null);
                zo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(ue6.a0 ? 5 : 3);
                jj4Var.addView(textView, vxe.d(-2, -2.0f, ue6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                jj4Var.b = textView2;
                cub.X(textView2, etb.z6, null);
                zo8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(ue6.a0 ? 5 : 3);
                jj4Var.addView(textView2, vxe.d(-2, -2.0f, ue6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                n09 n09Var = new n09(context);
                jj4Var.c = n09Var;
                n09Var.setText(ue6.M0(2131754479, null));
                cub.X(n09Var, etb.Ji, null);
                n09Var.setProgressColor(etb.w0(null, etb.Ei, false));
                int i3 = etb.Fi;
                int w0 = etb.w0(null, i3, false);
                etb.w0(null, etb.Hi, false);
                n09Var.setBackground(wsb.e(w0, 14.0f));
                Drawable background = n09Var.getBackground();
                ytb M = cub.M(i3);
                n09Var.setBackground(background);
                cub.j(n09Var, background, M, null, null);
                jj4Var.addView(n09Var, vxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                jj4Var.setAddOnClickListener(new pf3(this, jj4Var, (byte) 12));
                frameLayout = jj4Var;
            } else {
                frameLayout = new bqb(context);
            }
        } else {
            SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, 2131751672, new Object[0]));
            fj4 fj4Var = new fj4(context);
            w69 w69Var = new w69(context);
            fj4Var.a = w69Var;
            w69Var.f(R.raw.filters, 90, 90, null);
            w69Var.setScaleType(ImageView.ScaleType.CENTER);
            w69Var.d();
            w69Var.setImportantForAccessibility(2);
            fj4Var.addView(w69Var, vxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            w69Var.setOnClickListener(new ri3(fj4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            cub.X(textView3, etb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(T2);
            fj4Var.addView(textView3, vxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = fj4Var;
        }
        return new eb9(frameLayout);
    }
}
