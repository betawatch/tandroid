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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g81 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ g81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = ig9Var.b();
                i81 i81Var = (i81) this.f;
                if (b == i81Var.K || (((i = ig9Var.f) == 2 && i81Var.H > 0 && !i81Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = ig9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // mf9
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

    @Override // mf9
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
                return ((kx7) arrayList.get(i)).a;
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        gtb gtbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                i81 i81Var = (i81) eVar;
                ArrayList arrayList = i81Var.g0;
                e81 e81Var = (e81) arrayList.get(i);
                int i3 = ig9Var.f;
                View view = ig9Var.a;
                if (i3 == 0) {
                    evb evbVar = (evb) view;
                    if (i == i81Var.K) {
                        evbVar.c(kh6.M0(2131748169, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((wtb) view).setText(bm.V2(e81Var.e));
                    break;
                } else if (i3 == 2) {
                    final sdb sdbVar = (sdb) view;
                    boolean z = i81Var.L;
                    long j = i81Var.e;
                    long j2 = i81Var.H;
                    long j3 = i81Var.J;
                    long j4 = i81Var.I;
                    hl4 hl4Var = sdbVar.J;
                    View view2 = sdbVar.x;
                    TextView textView = sdbVar.n;
                    TextView textView2 = sdbVar.h;
                    TextView textView3 = sdbVar.w;
                    evb evbVar2 = sdbVar.E;
                    sdbVar.e = z;
                    TextView textView4 = sdbVar.r;
                    textView4.setText(kh6.a0("TotalDeviceFreeSize", null, 2131743561, bm.j0(j3, false, false)));
                    TextView textView5 = sdbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(kh6.a0("TotalDeviceSize", null, 2131743560, bm.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        evbVar2.setVisibility(8);
                        sdbVar.F = 0.0f;
                        sdbVar.G = 0.0f;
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
                            evbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            evbVar2.c(kh6.M0(2131752005, null), bm.j0(j2, false, false), false, true);
                            textView2.setText(kh6.a0("TelegramCacheSize", null, 2131743832, bm.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(kh6.a0("LocalDatabaseSize", null, 2131748504, bm.j0(j, false, false)));
                            view2.setVisibility(8);
                            evbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (sdbVar.F != f3) {
                            ValueAnimator valueAnimator = sdbVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(sdbVar.F, f3);
                            sdbVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rdb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    sdb sdbVar2 = sdbVar;
                                    sdbVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            sdbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            sdbVar2.invalidate();
                                            break;
                                        default:
                                            sdbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            sdbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            sdbVar.H.start();
                        }
                        if (sdbVar.G != f4) {
                            ValueAnimator valueAnimator2 = sdbVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sdbVar.G, f4);
                            sdbVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rdb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    sdb sdbVar2 = sdbVar;
                                    sdbVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            sdbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            sdbVar2.invalidate();
                                            break;
                                        default:
                                            sdbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            sdbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            sdbVar.I.start();
                        }
                    }
                    lxb.X(evbVar2.getTextView(), nwb.G6, null);
                    sdbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    zk5 zk5Var = (zk5) view;
                    zk5Var.setText(((e81) arrayList.get(i)).d);
                    ((e81) arrayList.get(i)).getClass();
                    zk5Var.setTopMargin(15);
                    ((e81) arrayList.get(i)).getClass();
                    zk5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    gtb gtbVar2 = (gtb) view;
                    f71 f71Var = i81Var.getMessagesController().k4;
                    int i4 = e81Var.c;
                    int size = f71Var.d(((e81) arrayList.get(i)).c).size();
                    String G = size > 0 ? kh6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = f71.f(f71Var.c(i4));
                    if (((e81) arrayList.get(i)).c == 0) {
                        gtbVar = gtbVar2;
                        gtbVar.r(kh6.M0(2131746421, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        gtbVar = gtbVar2;
                        if (((e81) arrayList.get(i)).c == 1) {
                            gtbVar.r(kh6.M0(2131749195, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((e81) arrayList.get(i)).c == 2) {
                            gtbVar.r(kh6.M0(2131752624, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((e81) arrayList.get(i)).c == 3) {
                            gtbVar.r(kh6.M0(2131752620, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    gtbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            i81Var.y0();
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
                            boolean o0 = i5 < 0 ? i81Var.o0() : i81Var.d[i5];
                            String str = e81Var.d;
                            int[] iArr = i81Var.V;
                            int i6 = e81Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new pgc(bm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ri2Var.e(spannableStringBuilder, bm.j0(e81Var.g, false, false), o0, e81Var.f >= 0 ? !e81Var.j : !i81Var.M, false);
                            int i8 = e81Var.h;
                            int i9 = nwb.k7;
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
                    kx7 kx7Var = (kx7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((kx7) arrayList2.get(i10)).a != 4;
                    int i11 = ig9Var.f;
                    View view3 = ig9Var.a;
                    switch (i11) {
                        case 0:
                            ((zk5) view3).setText(kx7Var.e);
                            break;
                        case 1:
                            ((ktb) view3).f(String.valueOf(kx7Var.e), kx7Var.i, z3);
                            break;
                        case 2:
                            ((kjc) view3).f(kx7Var.g, null, z3);
                            break;
                        case 3:
                            ((mtb) view3).b(kx7Var.h, String.valueOf(kx7Var.e), z3);
                            break;
                        case 4:
                            wtb wtbVar = (wtb) view3;
                            if (kx7Var.e != null) {
                                wtbVar.setFixedSize(0);
                                wtbVar.setText(kx7Var.e);
                                break;
                            } else {
                                wtbVar.setFixedSize(12);
                                wtbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((evb) view3).c(kx7Var.e, kx7Var.f, false, z3);
                            break;
                        case 6:
                            ow7 ow7Var = (ow7) view3;
                            ow7Var.setDrawLine(true);
                            ow7Var.setChecked(kx7Var.i);
                            ow7Var.b(kx7Var.e, kx7Var.f, kx7Var.d, kx7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            gtb gtbVar3 = (gtb) view3;
                            if (kx7Var.d != 0) {
                                gtbVar3.g(nwb.v6, nwb.u6);
                                gtbVar3.o(kx7Var.d, String.valueOf(kx7Var.e), z3);
                                break;
                            } else {
                                gtbVar3.g(-1, nwb.p7);
                                gtbVar3.k(String.valueOf(kx7Var.e), z3);
                                break;
                            }
                        case 8:
                            jx7 jx7Var = (jx7) view3;
                            jx7Var.g(nwb.v6, nwb.u6);
                            String str2 = kx7Var.e;
                            js8.t(jx7Var.a0.animate().rotation(kx7Var.d == 1 ? 0.0f : 180.0f), t63.h, 340L);
                            jx7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        iwb iwbVar;
        FrameLayout ow7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                i81 i81Var = (i81) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            sdb sdbVar = new sdb(context);
                            Paint paint = new Paint(1);
                            sdbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            sdbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            sdbVar.c = paint4;
                            sdbVar.d = new Paint();
                            qf1 qf1Var = new qf1(dv7.w3, dv7.d4);
                            sdbVar.M = qf1Var;
                            sdbVar.setWillNotDraw(false);
                            qf1Var.k = false;
                            paint.setStrokeWidth(bm.M(6.0f));
                            paint2.setStrokeWidth(bm.M(6.0f));
                            paint3.setStrokeWidth(bm.M(6.0f));
                            paint4.setStrokeWidth(bm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            uy8 uy8Var = new uy8((byte) 12, context, sdbVar);
                            sdbVar.f = uy8Var;
                            sdbVar.addView(uy8Var, k1f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            sdbVar.addView(linearLayout, k1f.c(-2.0f, -1));
                            mz8 mz8Var = new mz8(context, (byte) 14);
                            linearLayout.addView(mz8Var, k1f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            sdbVar.w = textView;
                            int i2 = nwb.y6;
                            lxb.X(textView, i2, null);
                            String M0 = kh6.M0(2131752617, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                hl4 hl4Var = new hl4(textView);
                                sdbVar.J = hl4Var;
                                hl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            sdbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            sdbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            sdbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            sdbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView5, i2, null);
                            sdbVar.y = nwb.x0(null, nwb.Kj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), sdbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), vo2.o(sdbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), vo2.o(sdbVar.y, dv7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), sdbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            mz8Var.addView(textView, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView3, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView2, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView5, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView4, k1f.c(-2.0f, -2));
                            View view3 = new View(sdbVar.getContext());
                            sdbVar.x = view3;
                            linearLayout.addView(view3, k1f.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            lxb.h(nwb.d7, null, view3);
                            evb evbVar = new evb(sdbVar.getContext());
                            sdbVar.E = evbVar;
                            linearLayout.addView(evbVar, k1f.o(-1, -2));
                            view = sdbVar;
                            break;
                        case 3:
                            view = new zk5(context);
                            break;
                        case 4:
                            kva kvaVar = new kva(context, null);
                            kvaVar.setCallback(new zn0((byte) 15));
                            int i3 = bna.F;
                            kvaVar.b(i3 == 3 ? 0 : i3 + 1, null, kh6.G(3, "Days", new Object[0]), kh6.G(1, "Weeks", new Object[0]), kh6.G(1, "Months", new Object[0]), kh6.M0(2131748797, null));
                            view = kvaVar;
                            break;
                        case 5:
                            view = new h81(i81Var.getParentActivity(), i81Var.getResourceProvider());
                            break;
                        case 6:
                            bo4 bo4Var = new bo4(i81Var.getParentActivity(), null);
                            bo4Var.setIsSingleCell(true);
                            bo4Var.setItemsCount(3);
                            bo4Var.setIgnoreHeightCheck(true);
                            bo4Var.setViewType(25);
                            view = bo4Var;
                            break;
                        case 7:
                            view = new gtb(context);
                            break;
                        case 8:
                            cta ctaVar = i81Var.c0;
                            ctaVar.getClass();
                            View uy8Var2 = new uy8((byte) 9, context, ctaVar);
                            uy8Var2.setTag(-33024);
                            uy8Var2.setLayoutParams(new uf9(-1, -1));
                            view2 = uy8Var2;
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
                            bo4 bo4Var2 = new bo4(i81Var.getParentActivity(), null);
                            bo4Var2.setIsSingleCell(true);
                            bo4Var2.setItemsCount(1);
                            bo4Var2.setIgnoreHeightCheck(true);
                            bo4Var2.setViewType(26);
                            view = bo4Var2;
                            break;
                        case 13:
                            a81 a81Var = new a81(i81Var, context);
                            i81Var.Z = a81Var;
                            view = a81Var;
                            break;
                        case 14:
                            kva kvaVar2 = new kva(context, null);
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
                                    strArr[i4] = kh6.M0(2131747872, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            kvaVar2.setCallback(new lh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(bna.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            kvaVar2.b(indexOf2, null, strArr);
                            view = kvaVar2;
                            break;
                        default:
                            view = new wtb(context);
                            break;
                    }
                } else {
                    view = new evb(context);
                }
                return new re9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        ow7Var = new zk5(context);
                        break;
                    case 1:
                        ow7Var = new ktb(context);
                        break;
                    case 2:
                        ow7Var = new kjc(context, 6, 0, false);
                        break;
                    case 3:
                        ow7Var = new mtb(context, null);
                        break;
                    case 4:
                        ow7Var = new wtb(context);
                        break;
                    case 5:
                        ow7Var = new evb(context);
                        break;
                    case 6:
                        iwbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        ow7Var = new ow7(this.e, 21, 64, true, iwbVar);
                        break;
                    case 7:
                    default:
                        ow7Var = new gtb(context);
                        break;
                    case 8:
                        jx7 jx7Var = new jx7(context);
                        ImageView imageView = new ImageView(context);
                        jx7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        lxb.s(imageView, nwb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        jx7Var.addView(imageView, k1f.d(24, 24.0f, (kh6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        ow7Var = jx7Var;
                        break;
                }
                return new re9(ow7Var);
        }
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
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
                    int b = ig9Var.b();
                    View view = ig9Var.a;
                    kx7 kx7Var = (b < 0 || b >= arrayList3.size()) ? null : (kx7) arrayList3.get(b);
                    if (kx7Var == null || kx7Var.c != 102) {
                        int i2 = ig9Var.f;
                        if (i2 == 0) {
                            ((zk5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((ktb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((mtb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((evb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
