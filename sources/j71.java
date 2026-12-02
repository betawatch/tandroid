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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class j71 extends ka {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ j71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = zc9Var.b();
                l71 l71Var = (l71) this.f;
                if (b == l71Var.K || (((i = zc9Var.f) == 2 && l71Var.H > 0 && !l71Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = zc9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // cc9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((l71) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // cc9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((h71) ((l71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((yt7) arrayList.get(i)).a;
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        xpb xpbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                l71 l71Var = (l71) eVar;
                ArrayList arrayList = l71Var.g0;
                h71 h71Var = (h71) arrayList.get(i);
                int i3 = zc9Var.f;
                View view = zc9Var.a;
                if (i3 == 0) {
                    vrb vrbVar = (vrb) view;
                    if (i == l71Var.K) {
                        vrbVar.c(ue6.M0(2131748177, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((nqb) view).setText(gl.T2(h71Var.e));
                    break;
                } else if (i3 == 2) {
                    final gab gabVar = (gab) view;
                    boolean z = l71Var.L;
                    long j = l71Var.e;
                    long j2 = l71Var.H;
                    long j3 = l71Var.J;
                    long j4 = l71Var.I;
                    wj4 wj4Var = gabVar.J;
                    View view2 = gabVar.x;
                    TextView textView = gabVar.n;
                    TextView textView2 = gabVar.h;
                    TextView textView3 = gabVar.w;
                    vrb vrbVar2 = gabVar.E;
                    gabVar.e = z;
                    TextView textView4 = gabVar.r;
                    textView4.setText(ue6.a0("TotalDeviceFreeSize", null, 2131743615, gl.j0(j3, false, false)));
                    TextView textView5 = gabVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(ue6.a0("TotalDeviceSize", null, 2131743614, gl.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        vrbVar2.setVisibility(8);
                        gabVar.F = 0.0f;
                        gabVar.G = 0.0f;
                        if (wj4Var != null) {
                            wj4Var.e(textView3);
                        }
                    } else {
                        if (wj4Var != null) {
                            wj4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            vrbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            vrbVar2.c(ue6.M0(2131752004, null), gl.j0(j2, false, false), false, true);
                            textView2.setText(ue6.a0("TelegramCacheSize", null, 2131743886, gl.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(ue6.a0("LocalDatabaseSize", null, 2131748512, gl.j0(j, false, false)));
                            view2.setVisibility(8);
                            vrbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (gabVar.F != f3) {
                            ValueAnimator valueAnimator = gabVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(gabVar.F, f3);
                            gabVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fab
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    gab gabVar2 = gabVar;
                                    gabVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            gabVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            gabVar2.invalidate();
                                            break;
                                        default:
                                            gabVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            gabVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            gabVar.H.start();
                        }
                        if (gabVar.G != f4) {
                            ValueAnimator valueAnimator2 = gabVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(gabVar.G, f4);
                            gabVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fab
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    gab gabVar2 = gabVar;
                                    gabVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            gabVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            gabVar2.invalidate();
                                            break;
                                        default:
                                            gabVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            gabVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            gabVar.I.start();
                        }
                    }
                    cub.X(vrbVar2.getTextView(), etb.G6, null);
                    gabVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    li5 li5Var = (li5) view;
                    li5Var.setText(((h71) arrayList.get(i)).d);
                    ((h71) arrayList.get(i)).getClass();
                    li5Var.setTopMargin(15);
                    ((h71) arrayList.get(i)).getClass();
                    li5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    xpb xpbVar2 = (xpb) view;
                    i61 i61Var = l71Var.getMessagesController().i4;
                    int i4 = h71Var.c;
                    int size = i61Var.d(((h71) arrayList.get(i)).c).size();
                    String G = size > 0 ? ue6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = i61.f(i61Var.c(i4));
                    if (((h71) arrayList.get(i)).c == 0) {
                        xpbVar = xpbVar2;
                        xpbVar.r(ue6.M0(2131746469, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        xpbVar = xpbVar2;
                        if (((h71) arrayList.get(i)).c == 1) {
                            xpbVar.r(ue6.M0(2131749203, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((h71) arrayList.get(i)).c == 2) {
                            xpbVar.r(ue6.M0(2131752623, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((h71) arrayList.get(i)).c == 3) {
                            xpbVar.r(ue6.M0(2131752619, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    xpbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            l71Var.y0();
                            break;
                        case 10:
                            z61 z61Var = l71Var.Y;
                            if (z61Var != null && !l71Var.L) {
                                long j6 = l71Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = l71Var.I;
                                z61Var.b(j7 <= 0 ? 0.0f : j6 / j7, (l71Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            vh2 vh2Var = (vh2) view;
                            int i5 = h71Var.f;
                            boolean o0 = i5 < 0 ? l71Var.o0() : l71Var.d[i5];
                            String str = h71Var.d;
                            int[] iArr = l71Var.V;
                            int i6 = h71Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new edc(gl.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            vh2Var.e(spannableStringBuilder, gl.j0(h71Var.g, false, false), o0, h71Var.f >= 0 ? !h71Var.j : !l71Var.M, false);
                            int i8 = h71Var.h;
                            int i9 = etb.k7;
                            qh2 qh2Var = vh2Var.r;
                            if (qh2Var != null) {
                                qh2Var.b(i8, i8, i9);
                            }
                            vh2Var.setCollapsed(h71Var.f < 0 ? Boolean.valueOf(l71Var.M) : null);
                            if (h71Var.f == -1) {
                                vh2Var.d(new k1(this, (byte) 28), new t(this, vh2Var, (byte) 27));
                            } else {
                                vh2Var.d(null, null);
                            }
                            vh2Var.setPad(h71Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    yt7 yt7Var = (yt7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((yt7) arrayList2.get(i10)).a != 4;
                    int i11 = zc9Var.f;
                    View view3 = zc9Var.a;
                    switch (i11) {
                        case 0:
                            ((li5) view3).setText(yt7Var.e);
                            break;
                        case 1:
                            ((bqb) view3).f(String.valueOf(yt7Var.e), yt7Var.i, z3);
                            break;
                        case 2:
                            ((agc) view3).f(yt7Var.g, null, z3);
                            break;
                        case 3:
                            ((dqb) view3).b(yt7Var.h, String.valueOf(yt7Var.e), z3);
                            break;
                        case 4:
                            nqb nqbVar = (nqb) view3;
                            if (yt7Var.e != null) {
                                nqbVar.setFixedSize(0);
                                nqbVar.setText(yt7Var.e);
                                break;
                            } else {
                                nqbVar.setFixedSize(12);
                                nqbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((vrb) view3).c(yt7Var.e, yt7Var.f, false, z3);
                            break;
                        case 6:
                            at7 at7Var = (at7) view3;
                            at7Var.setDrawLine(true);
                            at7Var.setChecked(yt7Var.i);
                            at7Var.b(yt7Var.e, yt7Var.f, yt7Var.d, yt7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            xpb xpbVar3 = (xpb) view3;
                            if (yt7Var.d != 0) {
                                xpbVar3.g(etb.v6, etb.u6);
                                xpbVar3.o(yt7Var.d, String.valueOf(yt7Var.e), z3);
                                break;
                            } else {
                                xpbVar3.g(-1, etb.p7);
                                xpbVar3.k(String.valueOf(yt7Var.e), z3);
                                break;
                            }
                        case 8:
                            xt7 xt7Var = (xt7) view3;
                            xt7Var.g(etb.v6, etb.u6);
                            String str2 = yt7Var.e;
                            zo8.t(xt7Var.a0.animate().rotation(yt7Var.d == 1 ? 0.0f : 180.0f), q53.h, 340L);
                            xt7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        atb atbVar;
        FrameLayout at7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                l71 l71Var = (l71) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            gab gabVar = new gab(context);
                            Paint paint = new Paint(1);
                            gabVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            gabVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            gabVar.c = paint4;
                            gabVar.d = new Paint();
                            te1 te1Var = new te1(or7.w3, or7.d4);
                            gabVar.M = te1Var;
                            gabVar.setWillNotDraw(false);
                            te1Var.k = false;
                            paint.setStrokeWidth(gl.M(6.0f));
                            paint2.setStrokeWidth(gl.M(6.0f));
                            paint3.setStrokeWidth(gl.M(6.0f));
                            paint4.setStrokeWidth(gl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            iv8 iv8Var = new iv8((byte) 12, context, gabVar);
                            gabVar.f = iv8Var;
                            gabVar.addView(iv8Var, vxe.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            gabVar.addView(linearLayout, vxe.c(-2.0f, -1));
                            bw8 bw8Var = new bw8(context, (byte) 14);
                            linearLayout.addView(bw8Var, vxe.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            gabVar.w = textView;
                            int i2 = etb.y6;
                            cub.X(textView, i2, null);
                            String M0 = ue6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                wj4 wj4Var = new wj4(textView);
                                gabVar.J = wj4Var;
                                wj4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            gabVar.h = textView2;
                            textView2.setCompoundDrawablePadding(gl.M(6.0f));
                            cub.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            gabVar.n = textView3;
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            cub.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            gabVar.r = textView4;
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            cub.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            gabVar.s = textView5;
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            cub.X(textView5, i2, null);
                            gabVar.y = etb.w0(null, etb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(etb.K(gl.M(10.0f), gabVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(gl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(etb.K(gl.M(10.0f), yn2.o(gabVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(etb.K(gl.M(10.0f), yn2.o(gabVar.y, or7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(etb.K(gl.M(10.0f), gabVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            bw8Var.addView(textView, vxe.c(-2.0f, -2));
                            bw8Var.addView(textView3, vxe.c(-2.0f, -2));
                            bw8Var.addView(textView2, vxe.c(-2.0f, -2));
                            bw8Var.addView(textView5, vxe.c(-2.0f, -2));
                            bw8Var.addView(textView4, vxe.c(-2.0f, -2));
                            View view3 = new View(gabVar.getContext());
                            gabVar.x = view3;
                            linearLayout.addView(view3, vxe.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            cub.h(etb.d7, null, view3);
                            vrb vrbVar = new vrb(gabVar.getContext());
                            gabVar.E = vrbVar;
                            linearLayout.addView(vrbVar, vxe.o(-1, -2));
                            view = gabVar;
                            break;
                        case 3:
                            view = new li5(context);
                            break;
                        case 4:
                            zra zraVar = new zra(context, null);
                            zraVar.setCallback(new cn0((byte) 15));
                            int i3 = wja.F;
                            zraVar.b(i3 == 3 ? 0 : i3 + 1, null, ue6.G(3, "Days", new Object[0]), ue6.G(1, "Weeks", new Object[0]), ue6.G(1, "Months", new Object[0]), ue6.M0(2131748805, null));
                            view = zraVar;
                            break;
                        case 5:
                            view = new k71(l71Var.getParentActivity(), l71Var.getResourceProvider());
                            break;
                        case 6:
                            rm4 rm4Var = new rm4(l71Var.getParentActivity(), null);
                            rm4Var.setIsSingleCell(true);
                            rm4Var.setItemsCount(3);
                            rm4Var.setIgnoreHeightCheck(true);
                            rm4Var.setViewType(25);
                            view = rm4Var;
                            break;
                        case 7:
                            view = new xpb(context);
                            break;
                        case 8:
                            xpa xpaVar = l71Var.c0;
                            xpaVar.getClass();
                            View iv8Var2 = new iv8((byte) 8, context, xpaVar);
                            iv8Var2.setTag(-33024);
                            iv8Var2.setLayoutParams(new lc9(-1, -1));
                            view2 = iv8Var2;
                            view = view2;
                            break;
                        case 9:
                            i71 i71Var = new i71(this, context);
                            l71Var.X = i71Var;
                            i71Var.setTag(-33024);
                            view2 = i71Var;
                            view = view2;
                            break;
                        case 10:
                            z61 z61Var = new z61(l71Var, context);
                            l71Var.Y = z61Var;
                            z61Var.setTag(-33024);
                            view = z61Var;
                            break;
                        case 11:
                            view2 = new vh2(this.e, 4, 21, false, l71Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            rm4 rm4Var2 = new rm4(l71Var.getParentActivity(), null);
                            rm4Var2.setIsSingleCell(true);
                            rm4Var2.setItemsCount(1);
                            rm4Var2.setIgnoreHeightCheck(true);
                            rm4Var2.setViewType(26);
                            view = rm4Var2;
                            break;
                        case 13:
                            d71 d71Var = new d71(l71Var, context);
                            l71Var.Z = d71Var;
                            view = d71Var;
                            break;
                        case 14:
                            zra zraVar2 = new zra(context, null);
                            float f = ((int) ((l71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = ue6.M0(2131747920, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            zraVar2.setCallback(new ng0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(wja.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            zraVar2.b(indexOf2, null, strArr);
                            view = zraVar2;
                            break;
                        default:
                            view = new nqb(context);
                            break;
                    }
                } else {
                    view = new vrb(context);
                }
                return new eb9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        at7Var = new li5(context);
                        break;
                    case 1:
                        at7Var = new bqb(context);
                        break;
                    case 2:
                        at7Var = new agc(context, 6, 0, false);
                        break;
                    case 3:
                        at7Var = new dqb(context, null);
                        break;
                    case 4:
                        at7Var = new nqb(context);
                        break;
                    case 5:
                        at7Var = new vrb(context);
                        break;
                    case 6:
                        atbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        at7Var = new at7(this.e, 21, 64, true, atbVar);
                        break;
                    case 7:
                    default:
                        at7Var = new xpb(context);
                        break;
                    case 8:
                        xt7 xt7Var = new xt7(context);
                        ImageView imageView = new ImageView(context);
                        xt7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        cub.s(imageView, etb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        xt7Var.addView(imageView, vxe.d(24, 24.0f, (ue6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        at7Var = xt7Var;
                        break;
                }
                return new eb9(at7Var);
        }
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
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
                    int b = zc9Var.b();
                    View view = zc9Var.a;
                    yt7 yt7Var = (b < 0 || b >= arrayList3.size()) ? null : (yt7) arrayList3.get(b);
                    if (yt7Var == null || yt7Var.c != 102) {
                        int i2 = zc9Var.f;
                        if (i2 == 0) {
                            ((li5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((bqb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((dqb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((vrb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
