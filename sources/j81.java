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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = bh9Var.b();
                l81 l81Var = (l81) this.f;
                if (b == l81Var.K || (((i = bh9Var.f) == 2 && l81Var.H > 0 && !l81Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = bh9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // fg9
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

    @Override // fg9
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
                return ((ux7) arrayList.get(i)).a;
        }
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        pub pubVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                l81 l81Var = (l81) eVar;
                ArrayList arrayList = l81Var.g0;
                h81 h81Var = (h81) arrayList.get(i);
                int i3 = bh9Var.f;
                View view = bh9Var.a;
                if (i3 == 0) {
                    nwb nwbVar = (nwb) view;
                    if (i == l81Var.K) {
                        nwbVar.c(fi6.M0(2131748145, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((fvb) view).setText(bm.V2(h81Var.e));
                    break;
                } else if (i3 == 2) {
                    final zeb zebVar = (zeb) view;
                    boolean z = l81Var.L;
                    long j = l81Var.e;
                    long j2 = l81Var.H;
                    long j3 = l81Var.J;
                    long j4 = l81Var.I;
                    tl4 tl4Var = zebVar.J;
                    View view2 = zebVar.x;
                    TextView textView = zebVar.n;
                    TextView textView2 = zebVar.h;
                    TextView textView3 = zebVar.w;
                    nwb nwbVar2 = zebVar.E;
                    zebVar.e = z;
                    TextView textView4 = zebVar.r;
                    textView4.setText(fi6.a0("TotalDeviceFreeSize", null, 2131743531, bm.j0(j3, false, false)));
                    TextView textView5 = zebVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(fi6.a0("TotalDeviceSize", null, 2131743530, bm.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        nwbVar2.setVisibility(8);
                        zebVar.F = 0.0f;
                        zebVar.G = 0.0f;
                        if (tl4Var != null) {
                            tl4Var.c(textView3);
                        }
                    } else {
                        if (tl4Var != null) {
                            tl4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            nwbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            nwbVar2.c(fi6.M0(2131752006, null), bm.j0(j2, false, false), false, true);
                            textView2.setText(fi6.a0("TelegramCacheSize", null, 2131743802, bm.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(fi6.a0("LocalDatabaseSize", null, 2131748487, bm.j0(j, false, false)));
                            view2.setVisibility(8);
                            nwbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (zebVar.F != f3) {
                            ValueAnimator valueAnimator = zebVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(zebVar.F, f3);
                            zebVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yeb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    zeb zebVar2 = zebVar;
                                    zebVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            zebVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            zebVar2.invalidate();
                                            break;
                                        default:
                                            zebVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            zebVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            zebVar.H.start();
                        }
                        if (zebVar.G != f4) {
                            ValueAnimator valueAnimator2 = zebVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(zebVar.G, f4);
                            zebVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yeb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    zeb zebVar2 = zebVar;
                                    zebVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            zebVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            zebVar2.invalidate();
                                            break;
                                        default:
                                            zebVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            zebVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            zebVar.I.start();
                        }
                    }
                    xyb.X(nwbVar2.getTextView(), vxb.A6, null);
                    zebVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    tl5 tl5Var = (tl5) view;
                    tl5Var.setText(((h81) arrayList.get(i)).d);
                    ((h81) arrayList.get(i)).getClass();
                    tl5Var.setTopMargin(15);
                    ((h81) arrayList.get(i)).getClass();
                    tl5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    pub pubVar2 = (pub) view;
                    i71 i71Var = l81Var.getMessagesController().k4;
                    int i4 = h81Var.c;
                    int size = i71Var.d(((h81) arrayList.get(i)).c).size();
                    String G = size > 0 ? fi6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = i71.f(i71Var.c(i4));
                    if (((h81) arrayList.get(i)).c == 0) {
                        pubVar = pubVar2;
                        pubVar.r(fi6.M0(2131746397, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        pubVar = pubVar2;
                        if (((h81) arrayList.get(i)).c == 1) {
                            pubVar.r(fi6.M0(2131749178, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((h81) arrayList.get(i)).c == 2) {
                            pubVar.r(fi6.M0(2131752625, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((h81) arrayList.get(i)).c == 3) {
                            pubVar.r(fi6.M0(2131752621, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    pubVar.setSubtitle(G);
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
                            spannableString.setSpan(new whc(bm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            dj2Var.e(spannableStringBuilder, bm.j0(h81Var.g, false, false), p0, h81Var.f >= 0 ? !h81Var.j : !l81Var.M, false);
                            int i8 = h81Var.h;
                            int i9 = vxb.e7;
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
                    ux7 ux7Var = (ux7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((ux7) arrayList2.get(i10)).a != 4;
                    int i11 = bh9Var.f;
                    View view3 = bh9Var.a;
                    switch (i11) {
                        case 0:
                            ((tl5) view3).setText(ux7Var.e);
                            break;
                        case 1:
                            ((tub) view3).f(String.valueOf(ux7Var.e), ux7Var.i, z3);
                            break;
                        case 2:
                            ((tkc) view3).f(ux7Var.g, null, z3);
                            break;
                        case 3:
                            ((vub) view3).b(ux7Var.h, String.valueOf(ux7Var.e), z3);
                            break;
                        case 4:
                            fvb fvbVar = (fvb) view3;
                            if (ux7Var.e != null) {
                                fvbVar.setFixedSize(0);
                                fvbVar.setText(ux7Var.e);
                                break;
                            } else {
                                fvbVar.setFixedSize(12);
                                fvbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((nwb) view3).c(ux7Var.e, ux7Var.f, false, z3);
                            break;
                        case 6:
                            zw7 zw7Var = (zw7) view3;
                            zw7Var.setDrawLine(true);
                            zw7Var.setChecked(ux7Var.i);
                            zw7Var.b(ux7Var.e, ux7Var.f, ux7Var.d, ux7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            pub pubVar3 = (pub) view3;
                            if (ux7Var.d != 0) {
                                pubVar3.g(vxb.p6, vxb.o6);
                                pubVar3.o(ux7Var.d, String.valueOf(ux7Var.e), z3);
                                break;
                            } else {
                                pubVar3.g(-1, vxb.j7);
                                pubVar3.k(String.valueOf(ux7Var.e), z3);
                                break;
                            }
                        case 8:
                            tx7 tx7Var = (tx7) view3;
                            tx7Var.g(vxb.p6, vxb.o6);
                            String str2 = ux7Var.e;
                            zs8.u(tx7Var.b0.animate().rotation(ux7Var.d == 1 ? 0.0f : 180.0f), f73.h, 340L);
                            tx7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        rxb rxbVar;
        FrameLayout zw7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                l81 l81Var = (l81) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            zeb zebVar = new zeb(context);
                            Paint paint = new Paint(1);
                            zebVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            zebVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            zebVar.c = paint4;
                            zebVar.d = new Paint();
                            tf1 tf1Var = new tf1(ov7.w3, ov7.d4);
                            zebVar.M = tf1Var;
                            zebVar.setWillNotDraw(false);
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
                            lz8 lz8Var = new lz8((byte) 12, context, zebVar);
                            zebVar.f = lz8Var;
                            zebVar.addView(lz8Var, x2f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            zebVar.addView(linearLayout, x2f.c(-2.0f, -1));
                            e09 e09Var = new e09(context, (byte) 14);
                            linearLayout.addView(e09Var, x2f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            zebVar.w = textView;
                            int i2 = vxb.s6;
                            xyb.X(textView, i2, null);
                            String M0 = fi6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                tl4 tl4Var = new tl4(textView);
                                zebVar.J = tl4Var;
                                tl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            zebVar.h = textView2;
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            zebVar.n = textView3;
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            zebVar.r = textView4;
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            zebVar.s = textView5;
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView5, i2, null);
                            zebVar.y = vxb.v0(null, vxb.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), zebVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), hp2.o(zebVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), hp2.o(zebVar.y, ov7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), zebVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            e09Var.addView(textView, x2f.c(-2.0f, -2));
                            e09Var.addView(textView3, x2f.c(-2.0f, -2));
                            e09Var.addView(textView2, x2f.c(-2.0f, -2));
                            e09Var.addView(textView5, x2f.c(-2.0f, -2));
                            e09Var.addView(textView4, x2f.c(-2.0f, -2));
                            View view3 = new View(zebVar.getContext());
                            zebVar.x = view3;
                            linearLayout.addView(view3, x2f.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            xyb.h(vxb.X6, null, view3);
                            nwb nwbVar = new nwb(zebVar.getContext());
                            zebVar.E = nwbVar;
                            linearLayout.addView(nwbVar, x2f.o(-1, -2));
                            view = zebVar;
                            break;
                        case 3:
                            view = new tl5(context);
                            break;
                        case 4:
                            mwa mwaVar = new mwa(context, null);
                            mwaVar.setCallback(new ao0((byte) 15));
                            int i3 = doa.F;
                            mwaVar.b(i3 == 3 ? 0 : i3 + 1, null, fi6.G(3, "Days", new Object[0]), fi6.G(1, "Weeks", new Object[0]), fi6.G(1, "Months", new Object[0]), fi6.M0(2131748780, null));
                            view = mwaVar;
                            break;
                        case 5:
                            view = new k81(l81Var.getParentActivity(), l81Var.getResourceProvider());
                            break;
                        case 6:
                            oo4 oo4Var = new oo4(l81Var.getParentActivity(), null);
                            oo4Var.setIsSingleCell(true);
                            oo4Var.setItemsCount(3);
                            oo4Var.setIgnoreHeightCheck(true);
                            oo4Var.setViewType(25);
                            view = oo4Var;
                            break;
                        case 7:
                            view = new pub(context);
                            break;
                        case 8:
                            eua euaVar = l81Var.c0;
                            euaVar.getClass();
                            View lz8Var2 = new lz8((byte) 9, context, euaVar);
                            lz8Var2.setTag(-33024);
                            lz8Var2.setLayoutParams(new ng9(-1, -1));
                            view2 = lz8Var2;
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
                            oo4 oo4Var2 = new oo4(l81Var.getParentActivity(), null);
                            oo4Var2.setIsSingleCell(true);
                            oo4Var2.setItemsCount(1);
                            oo4Var2.setIgnoreHeightCheck(true);
                            oo4Var2.setViewType(26);
                            view = oo4Var2;
                            break;
                        case 13:
                            d81 d81Var = new d81(l81Var, context);
                            l81Var.Z = d81Var;
                            view = d81Var;
                            break;
                        case 14:
                            mwa mwaVar2 = new mwa(context, null);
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
                                    strArr[i4] = fi6.M0(2131747848, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            mwaVar2.setCallback(new mh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(doa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            mwaVar2.b(indexOf2, null, strArr);
                            view = mwaVar2;
                            break;
                        default:
                            view = new fvb(context);
                            break;
                    }
                } else {
                    view = new nwb(context);
                }
                return new kf9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        zw7Var = new tl5(context);
                        break;
                    case 1:
                        zw7Var = new tub(context);
                        break;
                    case 2:
                        zw7Var = new tkc(context, 6, 0, false);
                        break;
                    case 3:
                        zw7Var = new vub(context, null);
                        break;
                    case 4:
                        zw7Var = new fvb(context);
                        break;
                    case 5:
                        zw7Var = new nwb(context);
                        break;
                    case 6:
                        rxbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        zw7Var = new zw7(this.e, 21, 64, true, rxbVar);
                        break;
                    case 7:
                    default:
                        zw7Var = new pub(context);
                        break;
                    case 8:
                        tx7 tx7Var = new tx7(context);
                        ImageView imageView = new ImageView(context);
                        tx7Var.b0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        xyb.s(imageView, vxb.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        tx7Var.addView(imageView, x2f.d(24, 24.0f, (fi6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        zw7Var = tx7Var;
                        break;
                }
                return new kf9(zw7Var);
        }
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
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
                    int b = bh9Var.b();
                    View view = bh9Var.a;
                    ux7 ux7Var = (b < 0 || b >= arrayList3.size()) ? null : (ux7) arrayList3.get(b);
                    if (ux7Var == null || ux7Var.c != 102) {
                        int i2 = bh9Var.f;
                        if (i2 == 0) {
                            ((tl5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((tub) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((vub) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((nwb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
