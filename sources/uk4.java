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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uk4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public uk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // mf9
    public final int b() {
        return this.e.n.size();
    }

    @Override // mf9
    public final int d(int i) {
        sk4 sk4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (sk4Var = (sk4) arrayList.get(i)) == null) {
            return 3;
        }
        return sk4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c9  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        sk4 sk4Var = (sk4) arrayList.get(i);
        if (sk4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((sk4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = ig9Var.f;
            View view = ig9Var.a;
            if (i3 == 0) {
                ((zk5) view).setText(sk4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    wtb wtbVar = (wtb) view;
                    if (TextUtils.isEmpty(sk4Var.c)) {
                        wtbVar.setText(null);
                        wtbVar.setFixedSize(12);
                    } else {
                        wtbVar.setFixedSize(0);
                        wtbVar.setText(sk4Var.c);
                    }
                    wtbVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        ktb ktbVar = (ktb) view;
                        ktbVar.f(sk4Var.c, filtersSetupActivity.getMessagesController().o4, z2);
                        ktbVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    vk4 vk4Var = (vk4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = sk4Var.e;
                    vk4Var.d = z2;
                    vk4Var.e = tL_dialogFilterSuggested;
                    vk4Var.setWillNotDraw(!z2);
                    vk4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    vk4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                wk4 wk4Var = (wk4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int x0 = nwb.x0(null, nwb.N6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(x0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.k7, false), mode));
                zo2 zo2Var = new zo2(drawable, drawable2);
                wk4Var.a.l(((Object) sk4Var.c) + "", false);
                wk4Var.b.setImageDrawable(zo2Var);
                return;
            }
            qk4 qk4Var = (qk4) view;
            di7 di7Var = sk4Var.d;
            ImageView imageView = qk4Var.c;
            qua quaVar = qk4Var.a;
            View view2 = qk4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = qk4Var.I;
            di7 di7Var2 = qk4Var.y;
            int i4 = di7Var2 == null ? -1 : di7Var2.a;
            qk4Var.y = di7Var;
            int i5 = di7Var == null ? -1 : di7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().o4 ? di7Var.m : -1;
            if (i6 >= 0 && di7Var.m != qk4Var.e) {
                int M = bm.M(22.0f);
                int[] iArr = nwb.r8;
                qk4Var.e = i6;
                ShapeDrawable K = nwb.K(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                qk4Var.e = i6;
                lxb.B(view2, K, lxb.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != qk4Var.d) {
                ValueAnimator valueAnimator = qk4Var.E;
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
                    qk4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new gc4(qk4Var, b));
                    qk4Var.E.setInterpolator(t63.h);
                    qk4Var.E.setDuration(340L);
                    qk4Var.E.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    qk4Var.E.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                qk4Var.d = i6;
            }
            qk4Var.n.setVisibility(di7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!di7Var.d()) {
                int i7 = di7Var.g;
                int i8 = xi7.x5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.M0(2131750749, null));
                    }
                    if ((di7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.M0(2131750676, null));
                    }
                    if ((di7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.M0(2131750732, null));
                    }
                    if ((di7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.M0(2131750758, null));
                    }
                    if ((di7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.M0(2131750759, null));
                    }
                    if (di7Var.h.isEmpty() || !di7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.G(di7Var.i.size() + di7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(kh6.M0(2131750684, null));
                    } else {
                        str = null;
                    }
                    String str2 = di7Var.b;
                    if (di7Var.d()) {
                        str2 = kh6.M0(2131750765, str);
                    }
                    if (!z) {
                        qk4Var.x = qk4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable C5 = pa7.C5(k10.f(quaVar, str2, false, null, 0), di7Var.c, quaVar.getPaint().getFontMetricsInt(), false);
                    quaVar.setEmojiCacheType(!di7Var.n ? 26 : 0);
                    quaVar.l(C5, false);
                    qk4Var.b.setText(sb);
                    qk4Var.w = z2;
                    d = di7Var.d();
                    ImageView imageView2 = qk4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    qk4Var.invalidate();
                }
            }
            sb.append(kh6.M0(2131750765, null));
            if (di7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(kh6.G(di7Var.i.size() + di7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = di7Var.b;
            if (di7Var.d()) {
            }
            if (!z) {
            }
            Spannable C52 = pa7.C5(k10.f(quaVar, str22, false, null, 0), di7Var.c, quaVar.getPaint().getFontMetricsInt(), false);
            quaVar.setEmojiCacheType(!di7Var.n ? 26 : 0);
            quaVar.l(C52, false);
            qk4Var.b.setText(sb);
            qk4Var.w = z2;
            d = di7Var.d();
            ImageView imageView22 = qk4Var.h;
            if (d) {
            }
            qk4Var.invalidate();
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new zk5(context);
        } else if (i != 1) {
            if (i == 2) {
                qk4 qk4Var = new qk4(this.e, context);
                qk4Var.setOnReorderButtonTouchListener(new h8(this, qk4Var, r8));
                qk4Var.setOnOptionsClick(new kh3(this, (byte) 19));
                frameLayout = qk4Var;
            } else if (i == 3) {
                frameLayout = new wtb(context);
            } else if (i == 4) {
                wk4 wk4Var = new wk4(context);
                qua quaVar = new qua(context);
                wk4Var.a = quaVar;
                quaVar.setTextSize(16);
                quaVar.setGravity(kh6.a0 ? (byte) 5 : (byte) 3);
                int i2 = nwb.o6;
                lxb.W(quaVar, i2, null);
                quaVar.setTag(Integer.valueOf(i2));
                wk4Var.addView(quaVar);
                ImageView imageView = new ImageView(context);
                wk4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                wk4Var.addView(imageView);
                frameLayout = wk4Var;
            } else if (i != 6) {
                vk4 vk4Var = new vk4(context);
                TextView textView = new TextView(context);
                vk4Var.a = textView;
                lxb.X(textView, nwb.G6, null);
                js8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(kh6.a0 ? 5 : 3);
                vk4Var.addView(textView, k1f.d(-2, -2.0f, kh6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                vk4Var.b = textView2;
                lxb.X(textView2, nwb.z6, null);
                js8.w(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(kh6.a0 ? 5 : 3);
                vk4Var.addView(textView2, k1f.d(-2, -2.0f, kh6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                f49 f49Var = new f49(context);
                vk4Var.c = f49Var;
                f49Var.setText(kh6.M0(2131754479, null));
                lxb.X(f49Var, nwb.Hi, null);
                f49Var.setProgressColor(nwb.x0(null, nwb.Ci, false));
                int i3 = nwb.Di;
                int x0 = nwb.x0(null, i3, false);
                nwb.x0(null, nwb.Fi, false);
                f49Var.setBackground(ewb.e(x0, 14.0f));
                Drawable background = f49Var.getBackground();
                hxb M = lxb.M(i3);
                f49Var.setBackground(background);
                lxb.j(f49Var, background, M, null, null);
                vk4Var.addView(f49Var, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                vk4Var.setAddOnClickListener(new tg3(this, vk4Var, (byte) 13));
                frameLayout = vk4Var;
            } else {
                frameLayout = new ktb(context);
            }
        } else {
            SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, 2131751673, new Object[0]));
            rk4 rk4Var = new rk4(context);
            la9 la9Var = new la9(context);
            rk4Var.a = la9Var;
            la9Var.f(R.raw.filters, 90, 90, null);
            la9Var.setScaleType(ImageView.ScaleType.CENTER);
            la9Var.d();
            la9Var.setImportantForAccessibility(2);
            rk4Var.addView(la9Var, k1f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            la9Var.setOnClickListener(new kh3(rk4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            lxb.X(textView3, nwb.B6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(V2);
            rk4Var.addView(textView3, k1f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = rk4Var;
        }
        return new re9(frameLayout);
    }
}
