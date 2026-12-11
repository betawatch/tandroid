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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tk4 extends na {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public tk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // df9
    public final int b() {
        return this.e.n.size();
    }

    @Override // df9
    public final int d(int i) {
        rk4 rk4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (rk4Var = (rk4) arrayList.get(i)) == null) {
            return 3;
        }
        return rk4Var.a;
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        int i2;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        rk4 rk4Var = (rk4) arrayList.get(i);
        if (rk4Var != null) {
            int i3 = i + 1;
            boolean z = i3 < arrayList.size() && ((rk4) arrayList.get(i3)).a != 3;
            boolean z2 = i3 >= arrayList.size();
            int i4 = zf9Var.f;
            View view = zf9Var.a;
            if (i4 == 0) {
                ((yk5) view).setText(rk4Var.c);
                return;
            }
            byte b = 6;
            if (i4 != 2) {
                if (i4 == 3) {
                    rtb rtbVar = (rtb) view;
                    if (TextUtils.isEmpty(rk4Var.c)) {
                        rtbVar.setText(null);
                        rtbVar.setFixedSize(12);
                    } else {
                        rtbVar.setFixedSize(0);
                        rtbVar.setText(rk4Var.c);
                    }
                    rtbVar.setBottomPadding(z2 ? 32 : 17);
                    return;
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            return;
                        }
                        ftb ftbVar = (ftb) view;
                        ftbVar.f(rk4Var.c, filtersSetupActivity.getMessagesController().o4, z);
                        ftbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    uk4 uk4Var = (uk4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = rk4Var.e;
                    uk4Var.d = z;
                    uk4Var.e = tL_dialogFilterSuggested;
                    uk4Var.setWillNotDraw(!z);
                    uk4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    uk4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                vk4 vk4Var = (vk4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int x0 = jwb.x0(null, jwb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(x0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.k7, false), mode));
                zo2 zo2Var = new zo2(drawable, drawable2);
                vk4Var.a.l(((Object) rk4Var.c) + "", false);
                vk4Var.b.setImageDrawable(zo2Var);
                return;
            }
            pk4 pk4Var = (pk4) view;
            qh7 qh7Var = rk4Var.d;
            ImageView imageView = pk4Var.c;
            kua kuaVar = pk4Var.a;
            View view2 = pk4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = pk4Var.I;
            qh7 qh7Var2 = pk4Var.y;
            int i5 = qh7Var2 == null ? -1 : qh7Var2.a;
            pk4Var.y = qh7Var;
            int i6 = qh7Var == null ? -1 : qh7Var.a;
            boolean z3 = i5 != i6;
            int i7 = filtersSetupActivity2.getMessagesController().o4 ? qh7Var.m : -1;
            if (i7 < 0 || qh7Var.m == pk4Var.e) {
                i2 = 0;
            } else {
                int M = am.M(22.0f);
                int[] iArr = jwb.r8;
                pk4Var.e = i7;
                i2 = 0;
                ShapeDrawable K = jwb.K(M, filtersSetupActivity2.getThemedColor(iArr[i7 % iArr.length]));
                pk4Var.e = i7;
                hxb.B(view2, K, hxb.M(iArr[i7 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i7 != pk4Var.d) {
                ValueAnimator valueAnimator = pk4Var.E;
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
                    pk4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new wc4(pk4Var, b));
                    pk4Var.E.setInterpolator(r63.h);
                    pk4Var.E.setDuration(340L);
                    pk4Var.E.setStartDelay((i7 >= 0 ? Math.max(i2, filtersSetupActivity2.w - i) : Math.max(i2, i - filtersSetupActivity2.s)) * 27);
                    pk4Var.E.start();
                } else {
                    imageView.setScaleX(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i7 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i7 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i7 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i7 >= 0 ? 1.0f : 0.0f);
                }
                pk4Var.d = i7;
            }
            pk4Var.n.setVisibility(qh7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!qh7Var.d()) {
                int i8 = qh7Var.g;
                int i9 = li7.x5;
                if ((i8 & i9) != i9) {
                    if ((i8 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.M0(2131750750, null));
                    }
                    if ((qh7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.M0(2131750677, null));
                    }
                    if ((qh7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.M0(2131750733, null));
                    }
                    if ((qh7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.M0(2131750759, null));
                    }
                    if ((qh7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.M0(2131750760, null));
                    }
                    if (qh7Var.h.isEmpty() || !qh7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.G(qh7Var.i.size() + qh7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(jh6.M0(2131750685, null));
                    } else {
                        str = null;
                    }
                    String str2 = qh7Var.b;
                    if (qh7Var.d()) {
                        str2 = jh6.M0(2131750766, str);
                    }
                    if (!z3) {
                        pk4Var.x = pk4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable D5 = ca7.D5(j10.f(kuaVar, str2, false, null, 0), qh7Var.c, kuaVar.getPaint().getFontMetricsInt(), false);
                    kuaVar.setEmojiCacheType(!qh7Var.n ? 26 : 0);
                    kuaVar.l(D5, false);
                    pk4Var.b.setText(sb);
                    pk4Var.w = z;
                    d = qh7Var.d();
                    ImageView imageView2 = pk4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    pk4Var.invalidate();
                }
            }
            sb.append(jh6.M0(2131750766, null));
            if (qh7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(jh6.G(qh7Var.i.size() + qh7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = qh7Var.b;
            if (qh7Var.d()) {
            }
            if (!z3) {
            }
            Spannable D52 = ca7.D5(j10.f(kuaVar, str22, false, null, 0), qh7Var.c, kuaVar.getPaint().getFontMetricsInt(), false);
            kuaVar.setEmojiCacheType(!qh7Var.n ? 26 : 0);
            kuaVar.l(D52, false);
            pk4Var.b.setText(sb);
            pk4Var.w = z;
            d = qh7Var.d();
            ImageView imageView22 = pk4Var.h;
            if (d) {
            }
            pk4Var.invalidate();
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new yk5(context);
        } else if (i != 1) {
            if (i == 2) {
                pk4 pk4Var = new pk4(this.e, context);
                pk4Var.setOnReorderButtonTouchListener(new h8(this, pk4Var, r8));
                pk4Var.setOnOptionsClick(new jh3(this, (byte) 19));
                frameLayout = pk4Var;
            } else if (i == 3) {
                frameLayout = new rtb(context);
            } else if (i == 4) {
                vk4 vk4Var = new vk4(context);
                kua kuaVar = new kua(context);
                vk4Var.a = kuaVar;
                kuaVar.setTextSize(16);
                kuaVar.setGravity(jh6.a0 ? (byte) 5 : (byte) 3);
                int i2 = jwb.o6;
                hxb.W(kuaVar, i2, null);
                kuaVar.setTag(Integer.valueOf(i2));
                vk4Var.addView(kuaVar);
                ImageView imageView = new ImageView(context);
                vk4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                vk4Var.addView(imageView);
                frameLayout = vk4Var;
            } else if (i != 6) {
                uk4 uk4Var = new uk4(context);
                TextView textView = new TextView(context);
                uk4Var.a = textView;
                hxb.X(textView, jwb.G6, null);
                zr8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(jh6.a0 ? 5 : 3);
                uk4Var.addView(textView, b1f.d(-2, -2.0f, jh6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                uk4Var.b = textView2;
                hxb.X(textView2, jwb.z6, null);
                zr8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(jh6.a0 ? 5 : 3);
                uk4Var.addView(textView2, b1f.d(-2, -2.0f, jh6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                u39 u39Var = new u39(context);
                uk4Var.c = u39Var;
                u39Var.setText(jh6.M0(2131754479, null));
                hxb.X(u39Var, jwb.Hi, null);
                u39Var.setProgressColor(jwb.x0(null, jwb.Ci, false));
                int i3 = jwb.Di;
                int x0 = jwb.x0(null, i3, false);
                jwb.x0(null, jwb.Fi, false);
                u39Var.setBackground(awb.e(x0, 14.0f));
                Drawable background = u39Var.getBackground();
                dxb M = hxb.M(i3);
                u39Var.setBackground(background);
                hxb.j(u39Var, background, M, null, null);
                uk4Var.addView(u39Var, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                uk4Var.setAddOnClickListener(new sg3(this, uk4Var, (byte) 13));
                frameLayout = uk4Var;
            } else {
                frameLayout = new ftb(context);
            }
        } else {
            SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, 2131751674, new Object[0]));
            qk4 qk4Var = new qk4(context);
            ca9 ca9Var = new ca9(context);
            qk4Var.a = ca9Var;
            ca9Var.f(R.raw.filters, 90, 90, null);
            ca9Var.setScaleType(ImageView.ScaleType.CENTER);
            ca9Var.d();
            ca9Var.setImportantForAccessibility(2);
            qk4Var.addView(ca9Var, b1f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            ca9Var.setOnClickListener(new jh3(qk4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            hxb.X(textView3, jwb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(V2);
            qk4Var.addView(textView3, b1f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = qk4Var;
        }
        return new ie9(frameLayout);
    }
}
