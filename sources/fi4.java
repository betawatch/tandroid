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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fi4 extends ka {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public fi4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // r99
    public final int b() {
        return this.e.n.size();
    }

    @Override // r99
    public final int d(int i) {
        di4 di4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (di4Var = (di4) arrayList.get(i)) == null) {
            return 3;
        }
        return di4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c2  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        di4 di4Var = (di4) arrayList.get(i);
        if (di4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((di4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = na9Var.f;
            View view = na9Var.a;
            if (i3 == 0) {
                ((kg5) view).setText(di4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    xnb xnbVar = (xnb) view;
                    if (TextUtils.isEmpty(di4Var.c)) {
                        xnbVar.setText(null);
                        xnbVar.setFixedSize(12);
                    } else {
                        xnbVar.setFixedSize(0);
                        xnbVar.setText(di4Var.c);
                    }
                    xnbVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        lnb lnbVar = (lnb) view;
                        lnbVar.f(di4Var.c, filtersSetupActivity.getMessagesController().m4, z2);
                        lnbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? (byte) 0 : (byte) 2131232532);
                        return;
                    }
                    gi4 gi4Var = (gi4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = di4Var.e;
                    gi4Var.d = z2;
                    gi4Var.e = tL_dialogFilterSuggested;
                    gi4Var.setWillNotDraw(!z2);
                    gi4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    gi4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                hi4 hi4Var = (hi4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int w0 = pqb.w0(null, pqb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.k7, false), mode));
                in2 in2Var = new in2(drawable, drawable2);
                hi4Var.a.l(((Object) di4Var.c) + "", false);
                hi4Var.b.setImageDrawable(in2Var);
                return;
            }
            bi4 bi4Var = (bi4) view;
            id7 id7Var = di4Var.d;
            ImageView imageView = bi4Var.c;
            qoa qoaVar = bi4Var.a;
            View view2 = bi4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = bi4Var.I;
            id7 id7Var2 = bi4Var.y;
            int i4 = id7Var2 == null ? -1 : id7Var2.a;
            bi4Var.y = id7Var;
            int i5 = id7Var == null ? -1 : id7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().m4 ? id7Var.m : -1;
            if (i6 >= 0 && id7Var.m != bi4Var.e) {
                int M = gl.M(22.0f);
                int[] iArr = pqb.r8;
                bi4Var.e = i6;
                ShapeDrawable K = pqb.K(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                bi4Var.e = i6;
                nrb.B(view2, K, nrb.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i6 != bi4Var.d) {
                ValueAnimator valueAnimator = bi4Var.E;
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
                    bi4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new zh4(bi4Var, r10));
                    bi4Var.E.setInterpolator(t43.h);
                    bi4Var.E.setDuration(340L);
                    bi4Var.E.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    bi4Var.E.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                bi4Var.d = i6;
            }
            bi4Var.n.setVisibility(id7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!id7Var.d()) {
                int i7 = id7Var.g;
                int i8 = ce7.t5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.M0(2131750748, null));
                    }
                    if ((id7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.M0(2131750675, null));
                    }
                    if ((id7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.M0(2131750731, null));
                    }
                    if ((id7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.M0(2131750757, null));
                    }
                    if ((id7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.M0(2131750758, null));
                    }
                    if (id7Var.h.isEmpty() || !id7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.G(id7Var.i.size() + id7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(sc6.M0(2131750683, null));
                    } else {
                        str = null;
                    }
                    String str2 = id7Var.b;
                    if (id7Var.d()) {
                        str2 = sc6.M0(2131750764, str);
                    }
                    if (!z) {
                        bi4Var.x = bi4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable A5 = y57.A5(b00.f(qoaVar, str2, false, null, 0), id7Var.c, qoaVar.getPaint().getFontMetricsInt(), false);
                    qoaVar.setEmojiCacheType(!id7Var.n ? 26 : 0);
                    qoaVar.l(A5, false);
                    bi4Var.b.setText(sb);
                    bi4Var.w = z2;
                    d = id7Var.d();
                    ImageView imageView2 = bi4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    bi4Var.invalidate();
                }
            }
            sb.append(sc6.M0(2131750764, null));
            if (id7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(sc6.G(id7Var.i.size() + id7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = id7Var.b;
            if (id7Var.d()) {
            }
            if (!z) {
            }
            Spannable A52 = y57.A5(b00.f(qoaVar, str22, false, null, 0), id7Var.c, qoaVar.getPaint().getFontMetricsInt(), false);
            qoaVar.setEmojiCacheType(!id7Var.n ? 26 : 0);
            qoaVar.l(A52, false);
            bi4Var.b.setText(sb);
            bi4Var.w = z2;
            d = id7Var.d();
            ImageView imageView22 = bi4Var.h;
            if (d) {
            }
            bi4Var.invalidate();
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new kg5(context);
        } else if (i != 1) {
            if (i == 2) {
                bi4 bi4Var = new bi4(this.e, context);
                bi4Var.setOnReorderButtonTouchListener(new f8(this, bi4Var, r8));
                bi4Var.setOnOptionsClick(new vh3(this, (byte) 18));
                frameLayout = bi4Var;
            } else if (i == 3) {
                frameLayout = new xnb(context);
            } else if (i == 4) {
                hi4 hi4Var = new hi4(context);
                qoa qoaVar = new qoa(context);
                hi4Var.a = qoaVar;
                qoaVar.setTextSize(16);
                qoaVar.setGravity(sc6.a0 ? (byte) 5 : (byte) 3);
                int i2 = pqb.o6;
                nrb.W(qoaVar, i2, null);
                qoaVar.setTag(Integer.valueOf(i2));
                hi4Var.addView(qoaVar);
                ImageView imageView = new ImageView(context);
                hi4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                hi4Var.addView(imageView);
                frameLayout = hi4Var;
            } else if (i != 6) {
                gi4 gi4Var = new gi4(context);
                TextView textView = new TextView(context);
                gi4Var.a = textView;
                nrb.X(textView, pqb.G6, null);
                km8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(sc6.a0 ? 5 : 3);
                gi4Var.addView(textView, que.d(-2, -2.0f, sc6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                gi4Var.b = textView2;
                nrb.X(textView2, pqb.z6, null);
                km8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(sc6.a0 ? 5 : 3);
                gi4Var.addView(textView2, que.d(-2, -2.0f, sc6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                ay8 ay8Var = new ay8(context);
                gi4Var.c = ay8Var;
                ay8Var.setText(sc6.M0(2131754479, null));
                nrb.X(ay8Var, pqb.Ji, null);
                ay8Var.setProgressColor(pqb.w0(null, pqb.Ei, false));
                int i3 = pqb.Fi;
                int w0 = pqb.w0(null, i3, false);
                pqb.w0(null, pqb.Hi, false);
                ay8Var.setBackground(gqb.e(w0, 14.0f));
                Drawable background = ay8Var.getBackground();
                jrb M = nrb.M(i3);
                ay8Var.setBackground(background);
                nrb.j(ay8Var, background, M, null, null);
                gi4Var.addView(ay8Var, que.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                gi4Var.setAddOnClickListener(new se3(this, gi4Var, (byte) 12));
                frameLayout = gi4Var;
            } else {
                frameLayout = new lnb(context);
            }
        } else {
            SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, 2131751672, new Object[0]));
            ci4 ci4Var = new ci4(context);
            m49 m49Var = new m49(context);
            ci4Var.a = m49Var;
            m49Var.f(R.raw.filters, 90, 90, null);
            m49Var.setScaleType(ImageView.ScaleType.CENTER);
            m49Var.d();
            m49Var.setImportantForAccessibility(2);
            ci4Var.addView(m49Var, que.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            m49Var.setOnClickListener(new vh3(ci4Var, (byte) 17));
            TextView textView3 = new TextView(context);
            nrb.X(textView3, pqb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(T2);
            ci4Var.addView(textView3, que.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = ci4Var;
        }
        return new v89(frameLayout);
    }
}
