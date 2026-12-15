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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j81 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ j81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = fh9Var.b();
                l81 l81Var = (l81) this.f;
                if (b == l81Var.K || (((i = fh9Var.f) == 2 && l81Var.H > 0 && !l81Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = fh9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // jg9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((l81) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // jg9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((h81) ((l81) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((yx7) arrayList.get(i)).a;
        }
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        yub yubVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                l81 l81Var = (l81) eVar;
                ArrayList arrayList = l81Var.g0;
                h81 h81Var = (h81) arrayList.get(i);
                int i3 = fh9Var.f;
                View view = fh9Var.a;
                if (i3 == 0) {
                    wwb wwbVar = (wwb) view;
                    if (i == l81Var.K) {
                        wwbVar.c(ii6.M0(2131748145, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((ovb) view).setText(bm.V2(h81Var.e));
                    break;
                } else if (i3 == 2) {
                    final efb efbVar = (efb) view;
                    boolean z = l81Var.L;
                    long j = l81Var.e;
                    long j2 = l81Var.H;
                    long j3 = l81Var.J;
                    long j4 = l81Var.I;
                    wl4 wl4Var = efbVar.J;
                    View view2 = efbVar.x;
                    TextView textView = efbVar.n;
                    TextView textView2 = efbVar.h;
                    TextView textView3 = efbVar.w;
                    wwb wwbVar2 = efbVar.E;
                    efbVar.e = z;
                    TextView textView4 = efbVar.r;
                    textView4.setText(ii6.a0("TotalDeviceFreeSize", null, 2131743531, bm.j0(j3, false, false)));
                    TextView textView5 = efbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(ii6.a0("TotalDeviceSize", null, 2131743530, bm.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        wwbVar2.setVisibility(8);
                        efbVar.F = 0.0f;
                        efbVar.G = 0.0f;
                        if (wl4Var != null) {
                            wl4Var.c(textView3);
                        }
                    } else {
                        if (wl4Var != null) {
                            wl4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            wwbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            wwbVar2.c(ii6.M0(2131752006, null), bm.j0(j2, false, false), false, true);
                            textView2.setText(ii6.a0("TelegramCacheSize", null, 2131743802, bm.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(ii6.a0("LocalDatabaseSize", null, 2131748487, bm.j0(j, false, false)));
                            view2.setVisibility(8);
                            wwbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (efbVar.F != f3) {
                            ValueAnimator valueAnimator = efbVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(efbVar.F, f3);
                            efbVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dfb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    efb efbVar2 = efbVar;
                                    efbVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            efbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            efbVar2.invalidate();
                                            break;
                                        default:
                                            efbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            efbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            efbVar.H.start();
                        }
                        if (efbVar.G != f4) {
                            ValueAnimator valueAnimator2 = efbVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(efbVar.G, f4);
                            efbVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dfb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    efb efbVar2 = efbVar;
                                    efbVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            efbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            efbVar2.invalidate();
                                            break;
                                        default:
                                            efbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            efbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            efbVar.I.start();
                        }
                    }
                    gzb.X(wwbVar2.getTextView(), eyb.A6, null);
                    efbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    wl5 wl5Var = (wl5) view;
                    wl5Var.setText(((h81) arrayList.get(i)).d);
                    ((h81) arrayList.get(i)).getClass();
                    wl5Var.setTopMargin(15);
                    ((h81) arrayList.get(i)).getClass();
                    wl5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    yub yubVar2 = (yub) view;
                    i71 i71Var = l81Var.getMessagesController().k4;
                    int i4 = h81Var.c;
                    int size = i71Var.d(((h81) arrayList.get(i)).c).size();
                    String G = size > 0 ? ii6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = i71.f(i71Var.c(i4));
                    if (((h81) arrayList.get(i)).c == 0) {
                        yubVar = yubVar2;
                        yubVar.r(ii6.M0(2131746397, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        yubVar = yubVar2;
                        if (((h81) arrayList.get(i)).c == 1) {
                            yubVar.r(ii6.M0(2131749178, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((h81) arrayList.get(i)).c == 2) {
                            yubVar.r(ii6.M0(2131752625, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((h81) arrayList.get(i)).c == 3) {
                            yubVar.r(ii6.M0(2131752621, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    yubVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            l81Var.z0();
                            break;
                        case 10:
                            z71 z71Var = l81Var.Y;
                            if (z71Var != null && !l81Var.L) {
                                long j6 = l81Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = l81Var.I;
                                z71Var.b(j7 <= 0 ? 0.0f : j6 / j7, (l81Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            dj2 dj2Var = (dj2) view;
                            int i5 = h81Var.f;
                            boolean p0 = i5 < 0 ? l81Var.p0() : l81Var.d[i5];
                            String str = h81Var.d;
                            int[] iArr = l81Var.V;
                            int i6 = h81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new fic(bm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            dj2Var.e(spannableStringBuilder, bm.j0(h81Var.g, false, false), p0, h81Var.f >= 0 ? !h81Var.j : !l81Var.M, false);
                            int i8 = h81Var.h;
                            int i9 = eyb.e7;
                            yi2 yi2Var = dj2Var.r;
                            if (yi2Var != null) {
                                yi2Var.b(i8, i8, i9);
                            }
                            dj2Var.setCollapsed(h81Var.f < 0 ? Boolean.valueOf(l81Var.M) : null);
                            if (h81Var.f == -1) {
                                dj2Var.d(new k1(this, (byte) 29), new t(this, dj2Var, (byte) 27));
                            } else {
                                dj2Var.d(null, null);
                            }
                            dj2Var.setPad(h81Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    yx7 yx7Var = (yx7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((yx7) arrayList2.get(i10)).a != 4;
                    int i11 = fh9Var.f;
                    View view3 = fh9Var.a;
                    switch (i11) {
                        case 0:
                            ((wl5) view3).setText(yx7Var.e);
                            break;
                        case 1:
                            ((cvb) view3).f(String.valueOf(yx7Var.e), yx7Var.i, z3);
                            break;
                        case 2:
                            ((clc) view3).f(yx7Var.g, null, z3);
                            break;
                        case 3:
                            ((evb) view3).b(yx7Var.h, String.valueOf(yx7Var.e), z3);
                            break;
                        case 4:
                            ovb ovbVar = (ovb) view3;
                            if (yx7Var.e != null) {
                                ovbVar.setFixedSize(0);
                                ovbVar.setText(yx7Var.e);
                                break;
                            } else {
                                ovbVar.setFixedSize(12);
                                ovbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((wwb) view3).c(yx7Var.e, yx7Var.f, false, z3);
                            break;
                        case 6:
                            dx7 dx7Var = (dx7) view3;
                            dx7Var.setDrawLine(true);
                            dx7Var.setChecked(yx7Var.i);
                            dx7Var.b(yx7Var.e, yx7Var.f, yx7Var.d, yx7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            yub yubVar3 = (yub) view3;
                            if (yx7Var.d != 0) {
                                yubVar3.g(eyb.p6, eyb.o6);
                                yubVar3.o(yx7Var.d, String.valueOf(yx7Var.e), z3);
                                break;
                            } else {
                                yubVar3.g(-1, eyb.j7);
                                yubVar3.k(String.valueOf(yx7Var.e), z3);
                                break;
                            }
                        case 8:
                            xx7 xx7Var = (xx7) view3;
                            xx7Var.g(eyb.p6, eyb.o6);
                            String str2 = yx7Var.e;
                            dt8.u(xx7Var.b0.animate().rotation(yx7Var.d == 1 ? 0.0f : 180.0f), f73.h, 340L);
                            xx7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        ayb aybVar;
        FrameLayout dx7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                l81 l81Var = (l81) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            efb efbVar = new efb(context);
                            Paint paint = new Paint(1);
                            efbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            efbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            efbVar.c = paint4;
                            efbVar.d = new Paint();
                            tf1 tf1Var = new tf1(sv7.w3, sv7.d4);
                            efbVar.M = tf1Var;
                            efbVar.setWillNotDraw(false);
                            tf1Var.k = false;
                            paint.setStrokeWidth(bm.M(6.0f));
                            paint2.setStrokeWidth(bm.M(6.0f));
                            paint3.setStrokeWidth(bm.M(6.0f));
                            paint4.setStrokeWidth(bm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            qz8 qz8Var = new qz8((byte) 12, context, efbVar);
                            efbVar.f = qz8Var;
                            efbVar.addView(qz8Var, j3f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            efbVar.addView(linearLayout, j3f.c(-2.0f, -1));
                            k09 k09Var = new k09(context, (byte) 14);
                            linearLayout.addView(k09Var, j3f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            efbVar.w = textView;
                            int i2 = eyb.s6;
                            gzb.X(textView, i2, null);
                            String M0 = ii6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                wl4 wl4Var = new wl4(textView);
                                efbVar.J = wl4Var;
                                wl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            efbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            gzb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            efbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            gzb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            efbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            gzb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            efbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            gzb.X(textView5, i2, null);
                            efbVar.y = eyb.v0(null, eyb.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), efbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), hp2.o(efbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), hp2.o(efbVar.y, sv7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(eyb.H(bm.M(10.0f), efbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            k09Var.addView(textView, j3f.c(-2.0f, -2));
                            k09Var.addView(textView3, j3f.c(-2.0f, -2));
                            k09Var.addView(textView2, j3f.c(-2.0f, -2));
                            k09Var.addView(textView5, j3f.c(-2.0f, -2));
                            k09Var.addView(textView4, j3f.c(-2.0f, -2));
                            View view3 = new View(efbVar.getContext());
                            efbVar.x = view3;
                            linearLayout.addView(view3, j3f.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            gzb.h(eyb.X6, null, view3);
                            wwb wwbVar = new wwb(efbVar.getContext());
                            efbVar.E = wwbVar;
                            linearLayout.addView(wwbVar, j3f.o(-1, -2));
                            view = efbVar;
                            break;
                        case 3:
                            view = new wl5(context);
                            break;
                        case 4:
                            qwa qwaVar = new qwa(context, null);
                            qwaVar.setCallback(new ao0((byte) 15));
                            int i3 = hoa.F;
                            qwaVar.b(i3 == 3 ? 0 : i3 + 1, null, ii6.G(3, "Days", new Object[0]), ii6.G(1, "Weeks", new Object[0]), ii6.G(1, "Months", new Object[0]), ii6.M0(2131748780, null));
                            view = qwaVar;
                            break;
                        case 5:
                            view = new k81(l81Var.getParentActivity(), l81Var.getResourceProvider());
                            break;
                        case 6:
                            ro4 ro4Var = new ro4(l81Var.getParentActivity(), null);
                            ro4Var.setIsSingleCell(true);
                            ro4Var.setItemsCount(3);
                            ro4Var.setIgnoreHeightCheck(true);
                            ro4Var.setViewType(25);
                            view = ro4Var;
                            break;
                        case 7:
                            view = new yub(context);
                            break;
                        case 8:
                            iua iuaVar = l81Var.c0;
                            iuaVar.getClass();
                            View qz8Var2 = new qz8((byte) 9, context, iuaVar);
                            qz8Var2.setTag(-33024);
                            qz8Var2.setLayoutParams(new rg9(-1, -1));
                            view2 = qz8Var2;
                            view = view2;
                            break;
                        case 9:
                            i81 i81Var = new i81(this, context);
                            l81Var.X = i81Var;
                            i81Var.setTag(-33024);
                            view2 = i81Var;
                            view = view2;
                            break;
                        case 10:
                            z71 z71Var = new z71(l81Var, context);
                            l81Var.Y = z71Var;
                            z71Var.setTag(-33024);
                            view = z71Var;
                            break;
                        case 11:
                            view2 = new dj2(this.e, 4, 21, false, l81Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            ro4 ro4Var2 = new ro4(l81Var.getParentActivity(), null);
                            ro4Var2.setIsSingleCell(true);
                            ro4Var2.setItemsCount(1);
                            ro4Var2.setIgnoreHeightCheck(true);
                            ro4Var2.setViewType(26);
                            view = ro4Var2;
                            break;
                        case 13:
                            d81 d81Var = new d81(l81Var, context);
                            l81Var.Z = d81Var;
                            view = d81Var;
                            break;
                        case 14:
                            qwa qwaVar2 = new qwa(context, null);
                            float f = ((int) ((l81Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = ii6.M0(2131747848, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            qwaVar2.setCallback(new mh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(hoa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            qwaVar2.b(indexOf2, null, strArr);
                            view = qwaVar2;
                            break;
                        default:
                            view = new ovb(context);
                            break;
                    }
                } else {
                    view = new wwb(context);
                }
                return new of9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        dx7Var = new wl5(context);
                        break;
                    case 1:
                        dx7Var = new cvb(context);
                        break;
                    case 2:
                        dx7Var = new clc(context, 6, 0, false);
                        break;
                    case 3:
                        dx7Var = new evb(context, null);
                        break;
                    case 4:
                        dx7Var = new ovb(context);
                        break;
                    case 5:
                        dx7Var = new wwb(context);
                        break;
                    case 6:
                        aybVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        dx7Var = new dx7(this.e, 21, 64, true, aybVar);
                        break;
                    case 7:
                    default:
                        dx7Var = new yub(context);
                        break;
                    case 8:
                        xx7 xx7Var = new xx7(context);
                        ImageView imageView = new ImageView(context);
                        xx7Var.b0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        gzb.s(imageView, eyb.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        xx7Var.addView(imageView, j3f.d(24, 24.0f, (ii6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        dx7Var = xx7Var;
                        break;
                }
                return new of9(dx7Var);
        }
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        boolean v;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        v = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = fh9Var.b();
                    View view = fh9Var.a;
                    yx7 yx7Var = (b < 0 || b >= arrayList3.size()) ? null : (yx7) arrayList3.get(b);
                    if (yx7Var == null || yx7Var.c != 102) {
                        int i2 = fh9Var.f;
                        if (i2 == 0) {
                            ((wl5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((cvb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((evb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((wwb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
