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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nk4 extends la {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public nk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // yd9
    public final int b() {
        return this.e.n.size();
    }

    @Override // yd9
    public final int d(int i) {
        lk4 lk4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (lk4Var = (lk4) arrayList.get(i)) == null) {
            return 3;
        }
        return lk4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c3  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        lk4 lk4Var = (lk4) arrayList.get(i);
        if (lk4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((lk4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = ue9Var.f;
            View view = ue9Var.a;
            if (i3 == 0) {
                ((pj5) view).setText(lk4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    tsb tsbVar = (tsb) view;
                    if (TextUtils.isEmpty(lk4Var.c)) {
                        tsbVar.setText(null);
                        tsbVar.setFixedSize(12);
                    } else {
                        tsbVar.setFixedSize(0);
                        tsbVar.setText(lk4Var.c);
                    }
                    tsbVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        hsb hsbVar = (hsb) view;
                        hsbVar.f(lk4Var.c, filtersSetupActivity.getMessagesController().o4, z2);
                        hsbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    ok4 ok4Var = (ok4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = lk4Var.e;
                    ok4Var.d = z2;
                    ok4Var.e = tL_dialogFilterSuggested;
                    ok4Var.setWillNotDraw(!z2);
                    ok4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    ok4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                pk4 pk4Var = (pk4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = lvb.w0(null, lvb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.k7, false), mode));
                qo2 qo2Var = new qo2(drawable, drawable2);
                pk4Var.a.l(((Object) lk4Var.c) + "", false);
                pk4Var.b.setImageDrawable(qo2Var);
                return;
            }
            jk4 jk4Var = (jk4) view;
            qg7 qg7Var = lk4Var.d;
            ImageView imageView = jk4Var.c;
            gta gtaVar = jk4Var.a;
            View view2 = jk4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = jk4Var.I;
            qg7 qg7Var2 = jk4Var.y;
            int i4 = qg7Var2 == null ? -1 : qg7Var2.a;
            jk4Var.y = qg7Var;
            int i5 = qg7Var == null ? -1 : qg7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().o4 ? qg7Var.m : -1;
            if (i6 >= 0 && qg7Var.m != jk4Var.e) {
                int M = pl.M(22.0f);
                int[] iArr = lvb.r8;
                jk4Var.e = i6;
                ShapeDrawable K = lvb.K(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                jk4Var.e = i6;
                jwb.B(view2, K, jwb.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i6 != jk4Var.d) {
                ValueAnimator valueAnimator = jk4Var.E;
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
                    jk4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new zb4((Object) jk4Var, (byte) 7));
                    jk4Var.E.setInterpolator(j63.h);
                    jk4Var.E.setDuration(340L);
                    jk4Var.E.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    jk4Var.E.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                jk4Var.d = i6;
            }
            jk4Var.n.setVisibility(qg7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!qg7Var.d()) {
                int i7 = qg7Var.g;
                int i8 = kh7.v5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.M0(2131750748, null));
                    }
                    if ((qg7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.M0(2131750675, null));
                    }
                    if ((qg7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.M0(2131750731, null));
                    }
                    if ((qg7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.M0(2131750757, null));
                    }
                    if ((qg7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.M0(2131750758, null));
                    }
                    if (qg7Var.h.isEmpty() || !qg7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.G(qg7Var.i.size() + qg7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(ag6.M0(2131750683, null));
                    } else {
                        str = null;
                    }
                    String str2 = qg7Var.b;
                    if (qg7Var.d()) {
                        str2 = ag6.M0(2131750764, str);
                    }
                    if (!z) {
                        jk4Var.x = jk4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable C5 = e97.C5(a10.f(gtaVar, str2, false, null, 0), qg7Var.c, gtaVar.getPaint().getFontMetricsInt(), false);
                    gtaVar.setEmojiCacheType(!qg7Var.n ? 26 : 0);
                    gtaVar.l(C5, false);
                    jk4Var.b.setText(sb);
                    jk4Var.w = z2;
                    d = qg7Var.d();
                    ImageView imageView2 = jk4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    jk4Var.invalidate();
                }
            }
            sb.append(ag6.M0(2131750764, null));
            if (qg7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(ag6.G(qg7Var.i.size() + qg7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = qg7Var.b;
            if (qg7Var.d()) {
            }
            if (!z) {
            }
            Spannable C52 = e97.C5(a10.f(gtaVar, str22, false, null, 0), qg7Var.c, gtaVar.getPaint().getFontMetricsInt(), false);
            gtaVar.setEmojiCacheType(!qg7Var.n ? 26 : 0);
            gtaVar.l(C52, false);
            jk4Var.b.setText(sb);
            jk4Var.w = z2;
            d = qg7Var.d();
            ImageView imageView22 = jk4Var.h;
            if (d) {
            }
            jk4Var.invalidate();
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new pj5(context);
        } else if (i != 1) {
            if (i == 2) {
                jk4 jk4Var = new jk4(this.e, context);
                jk4Var.setOnReorderButtonTouchListener(new g8(this, jk4Var, r8));
                jk4Var.setOnOptionsClick(new kj3(this, (byte) 18));
                frameLayout = jk4Var;
            } else if (i == 3) {
                frameLayout = new tsb(context);
            } else if (i == 4) {
                pk4 pk4Var = new pk4(context);
                gta gtaVar = new gta(context);
                pk4Var.a = gtaVar;
                gtaVar.setTextSize(16);
                gtaVar.setGravity(ag6.a0 ? (byte) 5 : (byte) 3);
                int i2 = lvb.o6;
                jwb.W(gtaVar, i2, null);
                gtaVar.setTag(Integer.valueOf(i2));
                pk4Var.addView(gtaVar);
                ImageView imageView = new ImageView(context);
                pk4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                pk4Var.addView(imageView);
                frameLayout = pk4Var;
            } else if (i != 6) {
                ok4 ok4Var = new ok4(context);
                TextView textView = new TextView(context);
                ok4Var.a = textView;
                jwb.X(textView, lvb.G6, null);
                xq8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(ag6.a0 ? 5 : 3);
                ok4Var.addView(textView, j0f.d(-2, -2.0f, ag6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                ok4Var.b = textView2;
                jwb.X(textView2, lvb.z6, null);
                xq8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(ag6.a0 ? 5 : 3);
                ok4Var.addView(textView2, j0f.d(-2, -2.0f, ag6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                l29 l29Var = new l29(context);
                ok4Var.c = l29Var;
                l29Var.setText(ag6.M0(2131754479, null));
                jwb.X(l29Var, lvb.Ji, null);
                l29Var.setProgressColor(lvb.w0(null, lvb.Ei, false));
                int i3 = lvb.Fi;
                int w0 = lvb.w0(null, i3, false);
                lvb.w0(null, lvb.Hi, false);
                l29Var.setBackground(dvb.e(w0, 14.0f));
                Drawable background = l29Var.getBackground();
                fwb M = jwb.M(i3);
                l29Var.setBackground(background);
                jwb.j(l29Var, background, M, null, null);
                ok4Var.addView(l29Var, j0f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                ok4Var.setAddOnClickListener(new ig3(this, ok4Var, (byte) 13));
                frameLayout = ok4Var;
            } else {
                frameLayout = new hsb(context);
            }
        } else {
            SpannableStringBuilder U2 = pl.U2(ag6.a0(null, null, 2131751672, new Object[0]));
            kk4 kk4Var = new kk4(context);
            x89 x89Var = new x89(context);
            kk4Var.a = x89Var;
            x89Var.f(R.raw.filters, 90, 90, null);
            x89Var.setScaleType(ImageView.ScaleType.CENTER);
            x89Var.d();
            x89Var.setImportantForAccessibility(2);
            kk4Var.addView(x89Var, j0f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            x89Var.setOnClickListener(new kj3(kk4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            jwb.X(textView3, lvb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(U2);
            kk4Var.addView(textView3, j0f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = kk4Var;
        }
        return new dd9(frameLayout);
    }
}
