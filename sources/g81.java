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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g81 extends na {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ g81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = zf9Var.b();
                i81 i81Var = (i81) this.f;
                if (b == i81Var.K || (((i = zf9Var.f) == 2 && i81Var.H > 0 && !i81Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = zf9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // df9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((i81) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // df9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((e81) ((i81) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((xw7) arrayList.get(i)).a;
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        btb btbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                i81 i81Var = (i81) eVar;
                ArrayList arrayList = i81Var.g0;
                e81 e81Var = (e81) arrayList.get(i);
                int i3 = zf9Var.f;
                View view = zf9Var.a;
                if (i3 == 0) {
                    avb avbVar = (avb) view;
                    if (i == i81Var.K) {
                        avbVar.c(jh6.M0(2131748161, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((rtb) view).setText(am.V2(e81Var.e));
                    break;
                } else if (i3 == 2) {
                    final ndb ndbVar = (ndb) view;
                    boolean z = i81Var.L;
                    long j = i81Var.e;
                    long j2 = i81Var.H;
                    long j3 = i81Var.J;
                    long j4 = i81Var.I;
                    hl4 hl4Var = ndbVar.J;
                    View view2 = ndbVar.x;
                    TextView textView = ndbVar.n;
                    TextView textView2 = ndbVar.h;
                    TextView textView3 = ndbVar.w;
                    avb avbVar2 = ndbVar.E;
                    ndbVar.e = z;
                    TextView textView4 = ndbVar.r;
                    textView4.setText(jh6.a0("TotalDeviceFreeSize", null, 2131743547, am.j0(j3, false, false)));
                    TextView textView5 = ndbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(jh6.a0("TotalDeviceSize", null, 2131743546, am.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        avbVar2.setVisibility(8);
                        ndbVar.F = 0.0f;
                        ndbVar.G = 0.0f;
                        if (hl4Var != null) {
                            hl4Var.c(textView3);
                        }
                    } else {
                        if (hl4Var != null) {
                            hl4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            avbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            avbVar2.c(jh6.M0(2131752006, null), am.j0(j2, false, false), false, true);
                            textView2.setText(jh6.a0("TelegramCacheSize", null, 2131743818, am.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(jh6.a0("LocalDatabaseSize", null, 2131748496, am.j0(j, false, false)));
                            view2.setVisibility(8);
                            avbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (ndbVar.F != f3) {
                            ValueAnimator valueAnimator = ndbVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(ndbVar.F, f3);
                            ndbVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mdb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    ndb ndbVar2 = ndbVar;
                                    ndbVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            ndbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ndbVar2.invalidate();
                                            break;
                                        default:
                                            ndbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ndbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ndbVar.H.start();
                        }
                        if (ndbVar.G != f4) {
                            ValueAnimator valueAnimator2 = ndbVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ndbVar.G, f4);
                            ndbVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mdb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    ndb ndbVar2 = ndbVar;
                                    ndbVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            ndbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ndbVar2.invalidate();
                                            break;
                                        default:
                                            ndbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ndbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ndbVar.I.start();
                        }
                    }
                    hxb.X(avbVar2.getTextView(), jwb.G6, null);
                    ndbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    yk5 yk5Var = (yk5) view;
                    yk5Var.setText(((e81) arrayList.get(i)).d);
                    ((e81) arrayList.get(i)).getClass();
                    yk5Var.setTopMargin(15);
                    ((e81) arrayList.get(i)).getClass();
                    yk5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    btb btbVar2 = (btb) view;
                    f71 f71Var = i81Var.getMessagesController().k4;
                    int i4 = e81Var.c;
                    int size = f71Var.d(((e81) arrayList.get(i)).c).size();
                    String G = size > 0 ? jh6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = f71.f(f71Var.c(i4));
                    if (((e81) arrayList.get(i)).c == 0) {
                        btbVar = btbVar2;
                        btbVar.r(jh6.M0(2131746413, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        btbVar = btbVar2;
                        if (((e81) arrayList.get(i)).c == 1) {
                            btbVar.r(jh6.M0(2131749187, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((e81) arrayList.get(i)).c == 2) {
                            btbVar.r(jh6.M0(2131752625, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((e81) arrayList.get(i)).c == 3) {
                            btbVar.r(jh6.M0(2131752621, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    btbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            i81Var.z0();
                            break;
                        case 10:
                            w71 w71Var = i81Var.Y;
                            if (w71Var != null && !i81Var.L) {
                                long j6 = i81Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = i81Var.I;
                                w71Var.b(j7 <= 0 ? 0.0f : j6 / j7, (i81Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            ri2 ri2Var = (ri2) view;
                            int i5 = e81Var.f;
                            boolean p0 = i5 < 0 ? i81Var.p0() : i81Var.d[i5];
                            String str = e81Var.d;
                            int[] iArr = i81Var.V;
                            int i6 = e81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new dgc(am.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ri2Var.e(spannableStringBuilder, am.j0(e81Var.g, false, false), p0, e81Var.f >= 0 ? !e81Var.j : !i81Var.M, false);
                            int i8 = e81Var.h;
                            int i9 = jwb.k7;
                            mi2 mi2Var = ri2Var.r;
                            if (mi2Var != null) {
                                mi2Var.b(i8, i8, i9);
                            }
                            ri2Var.setCollapsed(e81Var.f < 0 ? Boolean.valueOf(i81Var.M) : null);
                            if (e81Var.f == -1) {
                                ri2Var.d(new k1(this, (byte) 29), new t(this, ri2Var, (byte) 27));
                            } else {
                                ri2Var.d(null, null);
                            }
                            ri2Var.setPad(e81Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    xw7 xw7Var = (xw7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((xw7) arrayList2.get(i10)).a != 4;
                    int i11 = zf9Var.f;
                    View view3 = zf9Var.a;
                    switch (i11) {
                        case 0:
                            ((yk5) view3).setText(xw7Var.e);
                            break;
                        case 1:
                            ((ftb) view3).f(String.valueOf(xw7Var.e), xw7Var.i, z3);
                            break;
                        case 2:
                            ((ajc) view3).f(xw7Var.g, null, z3);
                            break;
                        case 3:
                            ((htb) view3).b(xw7Var.h, String.valueOf(xw7Var.e), z3);
                            break;
                        case 4:
                            rtb rtbVar = (rtb) view3;
                            if (xw7Var.e != null) {
                                rtbVar.setFixedSize(0);
                                rtbVar.setText(xw7Var.e);
                                break;
                            } else {
                                rtbVar.setFixedSize(12);
                                rtbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((avb) view3).c(xw7Var.e, xw7Var.f, false, z3);
                            break;
                        case 6:
                            cw7 cw7Var = (cw7) view3;
                            cw7Var.setDrawLine(true);
                            cw7Var.setChecked(xw7Var.i);
                            cw7Var.b(xw7Var.e, xw7Var.f, xw7Var.d, xw7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            btb btbVar3 = (btb) view3;
                            if (xw7Var.d != 0) {
                                btbVar3.g(jwb.v6, jwb.u6);
                                btbVar3.o(xw7Var.d, String.valueOf(xw7Var.e), z3);
                                break;
                            } else {
                                btbVar3.g(-1, jwb.p7);
                                btbVar3.k(String.valueOf(xw7Var.e), z3);
                                break;
                            }
                        case 8:
                            ww7 ww7Var = (ww7) view3;
                            ww7Var.g(jwb.v6, jwb.u6);
                            String str2 = xw7Var.e;
                            zr8.t(ww7Var.b0.animate().rotation(xw7Var.d == 1 ? 0.0f : 180.0f), r63.h, 340L);
                            ww7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        ewb ewbVar;
        FrameLayout cw7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                i81 i81Var = (i81) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            ndb ndbVar = new ndb(context);
                            Paint paint = new Paint(1);
                            ndbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            ndbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            ndbVar.c = paint4;
                            ndbVar.d = new Paint();
                            pf1 pf1Var = new pf1(ru7.w3, ru7.d4);
                            ndbVar.M = pf1Var;
                            ndbVar.setWillNotDraw(false);
                            pf1Var.k = false;
                            paint.setStrokeWidth(am.M(6.0f));
                            paint2.setStrokeWidth(am.M(6.0f));
                            paint3.setStrokeWidth(am.M(6.0f));
                            paint4.setStrokeWidth(am.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            ly8 ly8Var = new ly8((byte) 12, context, ndbVar);
                            ndbVar.f = ly8Var;
                            ndbVar.addView(ly8Var, b1f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            ndbVar.addView(linearLayout, b1f.c(-2.0f, -1));
                            dz8 dz8Var = new dz8(context, (byte) 14);
                            linearLayout.addView(dz8Var, b1f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            ndbVar.w = textView;
                            int i2 = jwb.y6;
                            hxb.X(textView, i2, null);
                            String M0 = jh6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                hl4 hl4Var = new hl4(textView);
                                ndbVar.J = hl4Var;
                                hl4Var.L(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            ndbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            ndbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            ndbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            ndbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView5, i2, null);
                            ndbVar.y = jwb.x0(null, jwb.Kj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), ndbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(am.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), vo2.o(ndbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(am.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), vo2.o(ndbVar.y, ru7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(am.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), ndbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(am.M(6.0f));
                            dz8Var.addView(textView, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView3, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView2, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView5, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView4, b1f.c(-2.0f, -2));
                            View view3 = new View(ndbVar.getContext());
                            ndbVar.x = view3;
                            linearLayout.addView(view3, b1f.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            hxb.h(jwb.d7, null, view3);
                            avb avbVar = new avb(ndbVar.getContext());
                            ndbVar.E = avbVar;
                            linearLayout.addView(avbVar, b1f.o(-1, -2));
                            view = ndbVar;
                            break;
                        case 3:
                            view = new yk5(context);
                            break;
                        case 4:
                            eva evaVar = new eva(context, null);
                            evaVar.setCallback(new ao0((byte) 15));
                            int i3 = uma.F;
                            evaVar.b(i3 == 3 ? 0 : i3 + 1, null, jh6.G(3, "Days", new Object[0]), jh6.G(1, "Weeks", new Object[0]), jh6.G(1, "Months", new Object[0]), jh6.M0(2131748789, null));
                            view = evaVar;
                            break;
                        case 5:
                            view = new h81(i81Var.getParentActivity(), i81Var.getResourceProvider());
                            break;
                        case 6:
                            ao4 ao4Var = new ao4(i81Var.getParentActivity(), null);
                            ao4Var.setIsSingleCell(true);
                            ao4Var.setItemsCount(3);
                            ao4Var.setIgnoreHeightCheck(true);
                            ao4Var.setViewType(25);
                            view = ao4Var;
                            break;
                        case 7:
                            view = new btb(context);
                            break;
                        case 8:
                            vsa vsaVar = i81Var.c0;
                            vsaVar.getClass();
                            View ly8Var2 = new ly8((byte) 9, context, vsaVar);
                            ly8Var2.setTag(-33024);
                            ly8Var2.setLayoutParams(new lf9(-1, -1));
                            view2 = ly8Var2;
                            view = view2;
                            break;
                        case 9:
                            f81 f81Var = new f81(this, context);
                            i81Var.X = f81Var;
                            f81Var.setTag(-33024);
                            view2 = f81Var;
                            view = view2;
                            break;
                        case 10:
                            w71 w71Var = new w71(i81Var, context);
                            i81Var.Y = w71Var;
                            w71Var.setTag(-33024);
                            view = w71Var;
                            break;
                        case 11:
                            view2 = new ri2(this.e, 4, 21, false, i81Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            ao4 ao4Var2 = new ao4(i81Var.getParentActivity(), null);
                            ao4Var2.setIsSingleCell(true);
                            ao4Var2.setItemsCount(1);
                            ao4Var2.setIgnoreHeightCheck(true);
                            ao4Var2.setViewType(26);
                            view = ao4Var2;
                            break;
                        case 13:
                            a81 a81Var = new a81(i81Var, context);
                            i81Var.Z = a81Var;
                            view = a81Var;
                            break;
                        case 14:
                            eva evaVar2 = new eva(context, null);
                            float f = ((int) ((i81Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = jh6.M0(2131747864, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            evaVar2.setCallback(new mh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(uma.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            evaVar2.b(indexOf2, null, strArr);
                            view = evaVar2;
                            break;
                        default:
                            view = new rtb(context);
                            break;
                    }
                } else {
                    view = new avb(context);
                }
                return new ie9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        cw7Var = new yk5(context);
                        break;
                    case 1:
                        cw7Var = new ftb(context);
                        break;
                    case 2:
                        cw7Var = new ajc(context, 6, 0, false);
                        break;
                    case 3:
                        cw7Var = new htb(context, null);
                        break;
                    case 4:
                        cw7Var = new rtb(context);
                        break;
                    case 5:
                        cw7Var = new avb(context);
                        break;
                    case 6:
                        ewbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        cw7Var = new cw7(this.e, 21, 64, true, ewbVar);
                        break;
                    case 7:
                    default:
                        cw7Var = new btb(context);
                        break;
                    case 8:
                        ww7 ww7Var = new ww7(context);
                        ImageView imageView = new ImageView(context);
                        ww7Var.b0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        hxb.s(imageView, jwb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        ww7Var.addView(imageView, b1f.d(24, 24.0f, (jh6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        cw7Var = ww7Var;
                        break;
                }
                return new ie9(cw7Var);
        }
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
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
                    int b = zf9Var.b();
                    View view = zf9Var.a;
                    xw7 xw7Var = (b < 0 || b >= arrayList3.size()) ? null : (xw7) arrayList3.get(b);
                    if (xw7Var == null || xw7Var.c != 102) {
                        int i2 = zf9Var.f;
                        if (i2 == 0) {
                            ((yk5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((ftb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((htb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((avb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
