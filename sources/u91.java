// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u91 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ u91(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = qo9Var.b();
                w91 w91Var = (w91) this.f;
                if (b == w91Var.N || (((i = qo9Var.f) == 2 && w91Var.K > 0 && !w91Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = qo9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // un9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((w91) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // un9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((r91) ((w91) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((x48) arrayList.get(i)).a;
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        ymd ymdVar;
        byte b = this.d;
        e eVar = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                w91 w91Var = (w91) eVar;
                ArrayList arrayList = w91Var.j0;
                r91 r91Var = (r91) arrayList.get(i);
                int i3 = qo9Var.f;
                View view = qo9Var.a;
                if (i3 == 0) {
                    wod wodVar = (wod) view;
                    if (i == w91Var.N) {
                        wodVar.c(oo6.M0(2131748068, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((ond) view).setText(an.X2(r91Var.e));
                    break;
                } else if (i3 == 2) {
                    final pnb pnbVar = (pnb) view;
                    boolean z = w91Var.O;
                    long j = w91Var.e;
                    long j2 = w91Var.K;
                    long j3 = w91Var.M;
                    long j4 = w91Var.L;
                    lq4 lq4Var = pnbVar.M;
                    View view2 = pnbVar.x;
                    TextView textView = pnbVar.n;
                    TextView textView2 = pnbVar.h;
                    TextView textView3 = pnbVar.w;
                    wod wodVar2 = pnbVar.H;
                    pnbVar.e = z;
                    TextView textView4 = pnbVar.r;
                    textView4.setText(oo6.a0("TotalDeviceFreeSize", null, 2131743422, an.j0(j3, false, false)));
                    TextView textView5 = pnbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(oo6.a0("TotalDeviceSize", null, 2131743421, an.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        wodVar2.setVisibility(8);
                        pnbVar.I = 0.0f;
                        pnbVar.J = 0.0f;
                        if (lq4Var != null) {
                            lq4Var.c(textView3);
                        }
                    } else {
                        if (lq4Var != null) {
                            lq4Var.D(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            wodVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            wodVar2.c(oo6.M0(2131751970, null), an.j0(j2, false, false), false, true);
                            textView2.setText(oo6.a0("TelegramCacheSize", null, 2131743695, an.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(oo6.a0("LocalDatabaseSize", null, 2131748408, an.j0(j, false, false)));
                            view2.setVisibility(8);
                            wodVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (pnbVar.I != f3) {
                            ValueAnimator valueAnimator = pnbVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b3 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(pnbVar.I, f3);
                            pnbVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: onb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b4 = b3;
                                    pnb pnbVar2 = pnbVar;
                                    pnbVar2.getClass();
                                    switch (b4) {
                                        case 0:
                                            pnbVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            pnbVar2.invalidate();
                                            break;
                                        default:
                                            pnbVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            pnbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            pnbVar.K.start();
                        }
                        if (pnbVar.J != f4) {
                            ValueAnimator valueAnimator2 = pnbVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b4 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(pnbVar.J, f4);
                            pnbVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: onb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b42 = b4;
                                    pnb pnbVar2 = pnbVar;
                                    pnbVar2.getClass();
                                    switch (b42) {
                                        case 0:
                                            pnbVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            pnbVar2.invalidate();
                                            break;
                                        default:
                                            pnbVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            pnbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            pnbVar.L.start();
                        }
                    }
                    hrd.X(wodVar2.getTextView(), fqd.A6, null);
                    pnbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    mr5 mr5Var = (mr5) view;
                    mr5Var.setText(((r91) arrayList.get(i)).d);
                    ((r91) arrayList.get(i)).getClass();
                    mr5Var.setTopMargin(15);
                    ((r91) arrayList.get(i)).getClass();
                    mr5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    ymd ymdVar2 = (ymd) view;
                    s81 s81Var = w91Var.getMessagesController().n4;
                    int i4 = r91Var.c;
                    int size = s81Var.d(((r91) arrayList.get(i)).c).size();
                    String G = size > 0 ? oo6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = s81.f(s81Var.c(i4));
                    if (((r91) arrayList.get(i)).c == 0) {
                        ymdVar = ymdVar2;
                        ymdVar.r(oo6.M0(2131746319, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        ymdVar = ymdVar2;
                        if (((r91) arrayList.get(i)).c == 1) {
                            ymdVar.r(oo6.M0(2131749099, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((r91) arrayList.get(i)).c == 2) {
                            ymdVar.r(oo6.M0(2131752593, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((r91) arrayList.get(i)).c == 3) {
                            ymdVar.r(oo6.M0(2131752589, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    ymdVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            w91Var.G0();
                            break;
                        case 10:
                            j91 j91Var = w91Var.b0;
                            if (j91Var != null && !w91Var.O) {
                                long j6 = w91Var.K;
                                boolean z2 = j6 > 0;
                                long j7 = w91Var.L;
                                j91Var.b(j7 <= 0 ? 0.0f : j6 / j7, (w91Var.M <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            zk2 zk2Var = (zk2) view;
                            int i5 = r91Var.f;
                            boolean w0 = i5 < 0 ? w91Var.w0() : w91Var.d[i5];
                            String str = r91Var.d;
                            int[] iArr = w91Var.Y;
                            int i6 = r91Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new wae(an.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            zk2Var.e(spannableStringBuilder, an.j0(r91Var.g, false, false), w0, r91Var.f >= 0 ? !r91Var.j : !w91Var.P, false);
                            int i8 = r91Var.h;
                            int i9 = fqd.e7;
                            vk2 vk2Var = zk2Var.r;
                            if (vk2Var != null) {
                                vk2Var.b(i8, i8, i9);
                            }
                            zk2Var.setCollapsed(r91Var.f < 0 ? Boolean.valueOf(w91Var.P) : null);
                            if (r91Var.f == -1) {
                                zk2Var.d(new s91(this, b2), new s(this, zk2Var, (byte) 27));
                            } else {
                                zk2Var.d(null, null);
                            }
                            zk2Var.setPad(r91Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    x48 x48Var = (x48) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((x48) arrayList2.get(i10)).a != 4;
                    int i11 = qo9Var.f;
                    View view3 = qo9Var.a;
                    switch (i11) {
                        case 0:
                            ((mr5) view3).setText(x48Var.e);
                            break;
                        case 1:
                            ((cnd) view3).f(String.valueOf(x48Var.e), x48Var.i, z3);
                            break;
                        case 2:
                            ((xde) view3).f(x48Var.g, null, z3);
                            break;
                        case 3:
                            ((end) view3).b(x48Var.h, String.valueOf(x48Var.e), z3);
                            break;
                        case 4:
                            ond ondVar = (ond) view3;
                            if (x48Var.e != null) {
                                ondVar.setFixedSize(0);
                                ondVar.setText(x48Var.e);
                                break;
                            } else {
                                ondVar.setFixedSize(12);
                                ondVar.setText(null);
                                break;
                            }
                        case 5:
                            ((wod) view3).c(x48Var.e, x48Var.f, false, z3);
                            break;
                        case 6:
                            b48 b48Var = (b48) view3;
                            b48Var.setDrawLine(true);
                            b48Var.setChecked(x48Var.i);
                            b48Var.b(x48Var.e, x48Var.f, x48Var.d, x48Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            ymd ymdVar3 = (ymd) view3;
                            if (x48Var.d != 0) {
                                ymdVar3.g(fqd.p6, fqd.o6);
                                ymdVar3.o(x48Var.d, String.valueOf(x48Var.e), z3);
                                break;
                            } else {
                                ymdVar3.g(-1, fqd.j7);
                                ymdVar3.k(String.valueOf(x48Var.e), z3);
                                break;
                            }
                        case 8:
                            w48 w48Var = (w48) view3;
                            w48Var.g(fqd.p6, fqd.o6);
                            String str2 = x48Var.e;
                            g09.u(w48Var.e0.animate().rotation(x48Var.d == 1 ? 0.0f : 180.0f), c93.h, 340L);
                            w48Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        bqd bqdVar;
        FrameLayout b48Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                w91 w91Var = (w91) eVar;
                if (i != 0) {
                    byte b2 = 26;
                    switch (i) {
                        case 2:
                            pnb pnbVar = new pnb(context);
                            Paint paint = new Paint(1);
                            pnbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            pnbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            pnbVar.c = paint4;
                            pnbVar.d = new Paint();
                            ch1 ch1Var = new ch1(q28.w3, q28.d4);
                            pnbVar.P = ch1Var;
                            pnbVar.setWillNotDraw(false);
                            ch1Var.k = false;
                            paint.setStrokeWidth(an.M(6.0f));
                            paint2.setStrokeWidth(an.M(6.0f));
                            paint3.setStrokeWidth(an.M(6.0f));
                            paint4.setStrokeWidth(an.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            v69 v69Var = new v69((byte) 12, context, pnbVar);
                            pnbVar.f = v69Var;
                            pnbVar.addView(v69Var, hyg.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            pnbVar.addView(linearLayout, hyg.c(-2.0f, -1));
                            l69 l69Var = new l69(context, (byte) 14);
                            linearLayout.addView(l69Var, hyg.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            pnbVar.w = textView;
                            int i2 = fqd.s6;
                            hrd.X(textView, i2, null);
                            String M0 = oo6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                lq4 lq4Var = new lq4(textView);
                                pnbVar.M = lq4Var;
                                lq4Var.K(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            pnbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(an.M(6.0f));
                            hrd.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            pnbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(an.M(6.0f));
                            hrd.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            pnbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(an.M(6.0f));
                            hrd.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            pnbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(an.M(6.0f));
                            hrd.X(textView5, i2, null);
                            pnbVar.y = fqd.v0(null, fqd.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), pnbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(an.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), fr2.p(pnbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(an.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), fr2.p(pnbVar.y, q28.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(an.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(fqd.I(an.M(10.0f), pnbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(an.M(6.0f));
                            l69Var.addView(textView, hyg.c(-2.0f, -2));
                            l69Var.addView(textView3, hyg.c(-2.0f, -2));
                            l69Var.addView(textView2, hyg.c(-2.0f, -2));
                            l69Var.addView(textView5, hyg.c(-2.0f, -2));
                            l69Var.addView(textView4, hyg.c(-2.0f, -2));
                            View view3 = new View(pnbVar.getContext());
                            pnbVar.x = view3;
                            linearLayout.addView(view3, hyg.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            hrd.h(fqd.X6, null, view3);
                            wod wodVar = new wod(pnbVar.getContext());
                            pnbVar.H = wodVar;
                            linearLayout.addView(wodVar, hyg.o(-1, -2));
                            view = pnbVar;
                            break;
                        case 3:
                            view = new mr5(context);
                            break;
                        case 4:
                            f5b f5bVar = new f5b(context, null);
                            f5bVar.setCallback(new lo0((byte) 17));
                            int i3 = pwa.E;
                            f5bVar.b(i3 == 3 ? 0 : i3 + 1, null, oo6.G(3, "Days", new Object[0]), oo6.G(1, "Weeks", new Object[0]), oo6.G(1, "Months", new Object[0]), oo6.M0(2131748701, null));
                            view = f5bVar;
                            break;
                        case 5:
                            view = new v91(w91Var.getParentActivity(), w91Var.getResourceProvider());
                            break;
                        case 6:
                            ht4 ht4Var = new ht4(w91Var.getParentActivity(), null);
                            ht4Var.setIsSingleCell(true);
                            ht4Var.setItemsCount(3);
                            ht4Var.setIgnoreHeightCheck(true);
                            ht4Var.setViewType(25);
                            view = ht4Var;
                            break;
                        case 7:
                            view = new ymd(context);
                            break;
                        case 8:
                            l2b l2bVar = w91Var.f0;
                            l2bVar.getClass();
                            View v69Var2 = new v69((byte) 9, context, l2bVar);
                            v69Var2.setTag(-33024);
                            v69Var2.setLayoutParams(new co9(-1, -1));
                            view2 = v69Var2;
                            view = view2;
                            break;
                        case 9:
                            t91 t91Var = new t91(this, context);
                            w91Var.a0 = t91Var;
                            t91Var.setTag(-33024);
                            view2 = t91Var;
                            view = view2;
                            break;
                        case 10:
                            j91 j91Var = new j91(w91Var, context);
                            w91Var.b0 = j91Var;
                            j91Var.setTag(-33024);
                            view = j91Var;
                            break;
                        case 11:
                            view = new zk2(4, 21, w91Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            ht4 ht4Var2 = new ht4(w91Var.getParentActivity(), null);
                            ht4Var2.setIsSingleCell(true);
                            ht4Var2.setItemsCount(1);
                            ht4Var2.setIgnoreHeightCheck(true);
                            ht4Var2.setViewType(26);
                            view = ht4Var2;
                            break;
                        case 13:
                            n91 n91Var = new n91(w91Var, context);
                            w91Var.c0 = n91Var;
                            view = n91Var;
                            break;
                        case 14:
                            f5b f5bVar2 = new f5b(context, null);
                            float f = ((int) ((w91Var.L / 1024) / 1024)) / 1000.0f;
                            ArrayList arrayList = new ArrayList();
                            if (f <= 17.0f) {
                                arrayList.add(2);
                            }
                            if (f > 5.0f) {
                                arrayList.add(5);
                            }
                            if (f > 16.0f) {
                                arrayList.add(16);
                            }
                            if (f > 32.0f) {
                                arrayList.add(32);
                            }
                            arrayList.add(Integer.valueOf(ConnectionsManager.DEFAULT_DATACENTER_ID));
                            String[] strArr = new String[arrayList.size()];
                            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                if (((Integer) arrayList.get(i4)).intValue() == 1) {
                                    strArr[i4] = "300 MB";
                                } else if (((Integer) arrayList.get(i4)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i4] = oo6.M0(2131747771, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            f5bVar2.setCallback(new tg0(arrayList, b2));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(pwa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            f5bVar2.b(indexOf2, null, strArr);
                            view = f5bVar2;
                            break;
                        default:
                            view = new ond(context);
                            break;
                    }
                } else {
                    view = new wod(context);
                }
                return new zm9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        b48Var = new mr5(context);
                        break;
                    case 1:
                        b48Var = new cnd(context);
                        break;
                    case 2:
                        b48Var = new xde(context, 6, 0, false);
                        break;
                    case 3:
                        b48Var = new end(context, null);
                        break;
                    case 4:
                        b48Var = new ond(context);
                        break;
                    case 5:
                        b48Var = new wod(context);
                        break;
                    case 6:
                        bqdVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        b48Var = new b48(21, 64, bqdVar, this.e, true);
                        break;
                    case 7:
                    default:
                        b48Var = new ymd(context);
                        break;
                    case 8:
                        w48 w48Var = new w48(context);
                        ImageView imageView = new ImageView(context);
                        w48Var.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        hrd.s(imageView, fqd.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        w48Var.addView(imageView, hyg.d(24, 24.0f, (oo6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        b48Var = w48Var;
                        break;
                }
                return new zm9(b48Var);
        }
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        boolean v;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        v = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = qo9Var.b();
                    View view = qo9Var.a;
                    x48 x48Var = (b < 0 || b >= arrayList3.size()) ? null : (x48) arrayList3.get(b);
                    if (x48Var == null || x48Var.c != 102) {
                        int i2 = qo9Var.f;
                        if (i2 == 0) {
                            ((mr5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((cnd) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((end) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((wod) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
