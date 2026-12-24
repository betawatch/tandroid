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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ba1 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ ba1(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = vp9Var.b();
                da1 da1Var = (da1) this.f;
                if (b == da1Var.N || (((i = vp9Var.f) == 2 && da1Var.K > 0 && !da1Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = vp9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // zo9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((da1) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // zo9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((y91) ((da1) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((q58) arrayList.get(i)).a;
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        c5c c5cVar;
        byte b = this.d;
        e eVar = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                da1 da1Var = (da1) eVar;
                ArrayList arrayList = da1Var.j0;
                y91 y91Var = (y91) arrayList.get(i);
                int i3 = vp9Var.f;
                View view = vp9Var.a;
                if (i3 == 0) {
                    b7c b7cVar = (b7c) view;
                    if (i == da1Var.N) {
                        b7cVar.c(xo6.M0(2131748065, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((s5c) view).setText(cn.W2(y91Var.e));
                    break;
                } else if (i3 == 2) {
                    final vob vobVar = (vob) view;
                    boolean z = da1Var.O;
                    long j = da1Var.e;
                    long j2 = da1Var.K;
                    long j3 = da1Var.M;
                    long j4 = da1Var.L;
                    vq4 vq4Var = vobVar.M;
                    View view2 = vobVar.x;
                    TextView textView = vobVar.n;
                    TextView textView2 = vobVar.h;
                    TextView textView3 = vobVar.w;
                    b7c b7cVar2 = vobVar.H;
                    vobVar.e = z;
                    TextView textView4 = vobVar.r;
                    textView4.setText(xo6.a0("TotalDeviceFreeSize", null, 2131743419, cn.j0(j3, false, false)));
                    TextView textView5 = vobVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(xo6.a0("TotalDeviceSize", null, 2131743418, cn.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        b7cVar2.setVisibility(8);
                        vobVar.I = 0.0f;
                        vobVar.J = 0.0f;
                        if (vq4Var != null) {
                            vq4Var.c(textView3);
                        }
                    } else {
                        if (vq4Var != null) {
                            vq4Var.C(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            b7cVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            b7cVar2.c(xo6.M0(2131751970, null), cn.j0(j2, false, false), false, true);
                            textView2.setText(xo6.a0("TelegramCacheSize", null, 2131743692, cn.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(xo6.a0("LocalDatabaseSize", null, 2131748405, cn.j0(j, false, false)));
                            view2.setVisibility(8);
                            b7cVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (vobVar.I != f3) {
                            ValueAnimator valueAnimator = vobVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b3 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(vobVar.I, f3);
                            vobVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uob
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b4 = b3;
                                    vob vobVar2 = vobVar;
                                    vobVar2.getClass();
                                    switch (b4) {
                                        case 0:
                                            vobVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            vobVar2.invalidate();
                                            break;
                                        default:
                                            vobVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            vobVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            vobVar.K.start();
                        }
                        if (vobVar.J != f4) {
                            ValueAnimator valueAnimator2 = vobVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b4 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vobVar.J, f4);
                            vobVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uob
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b42 = b4;
                                    vob vobVar2 = vobVar;
                                    vobVar2.getClass();
                                    switch (b42) {
                                        case 0:
                                            vobVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            vobVar2.invalidate();
                                            break;
                                        default:
                                            vobVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            vobVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            vobVar.L.start();
                        }
                    }
                    n9c.X(b7cVar2.getTextView(), l8c.A6, null);
                    vobVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    xr5 xr5Var = (xr5) view;
                    xr5Var.setText(((y91) arrayList.get(i)).d);
                    ((y91) arrayList.get(i)).getClass();
                    xr5Var.setTopMargin(15);
                    ((y91) arrayList.get(i)).getClass();
                    xr5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    c5c c5cVar2 = (c5c) view;
                    z81 z81Var = da1Var.getMessagesController().n4;
                    int i4 = y91Var.c;
                    int size = z81Var.d(((y91) arrayList.get(i)).c).size();
                    String G = size > 0 ? xo6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = z81.f(z81Var.c(i4));
                    if (((y91) arrayList.get(i)).c == 0) {
                        c5cVar = c5cVar2;
                        c5cVar.r(xo6.M0(2131746316, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        c5cVar = c5cVar2;
                        if (((y91) arrayList.get(i)).c == 1) {
                            c5cVar.r(xo6.M0(2131749096, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((y91) arrayList.get(i)).c == 2) {
                            c5cVar.r(xo6.M0(2131752593, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((y91) arrayList.get(i)).c == 3) {
                            c5cVar.r(xo6.M0(2131752589, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    c5cVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            da1Var.G0();
                            break;
                        case 10:
                            q91 q91Var = da1Var.b0;
                            if (q91Var != null && !da1Var.O) {
                                long j6 = da1Var.K;
                                boolean z2 = j6 > 0;
                                long j7 = da1Var.L;
                                q91Var.b(j7 <= 0 ? 0.0f : j6 / j7, (da1Var.M <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            jl2 jl2Var = (jl2) view;
                            int i5 = y91Var.f;
                            boolean w0 = i5 < 0 ? da1Var.w0() : da1Var.d[i5];
                            String str = y91Var.d;
                            int[] iArr = da1Var.Y;
                            int i6 = y91Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new etc(cn.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            jl2Var.e(spannableStringBuilder, cn.j0(y91Var.g, false, false), w0, y91Var.f >= 0 ? !y91Var.j : !da1Var.P, false);
                            int i8 = y91Var.h;
                            int i9 = l8c.e7;
                            fl2 fl2Var = jl2Var.r;
                            if (fl2Var != null) {
                                fl2Var.b(i8, i8, i9);
                            }
                            jl2Var.setCollapsed(y91Var.f < 0 ? Boolean.valueOf(da1Var.P) : null);
                            if (y91Var.f == -1) {
                                jl2Var.d(new z91(this, b2), new s(this, jl2Var, (byte) 27));
                            } else {
                                jl2Var.d(null, null);
                            }
                            jl2Var.setPad(y91Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    q58 q58Var = (q58) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((q58) arrayList2.get(i10)).a != 4;
                    int i11 = vp9Var.f;
                    View view3 = vp9Var.a;
                    switch (i11) {
                        case 0:
                            ((xr5) view3).setText(q58Var.e);
                            break;
                        case 1:
                            ((g5c) view3).f(String.valueOf(q58Var.e), q58Var.i, z3);
                            break;
                        case 2:
                            ((ewc) view3).f(q58Var.g, null, z3);
                            break;
                        case 3:
                            ((i5c) view3).b(q58Var.h, String.valueOf(q58Var.e), z3);
                            break;
                        case 4:
                            s5c s5cVar = (s5c) view3;
                            if (q58Var.e != null) {
                                s5cVar.setFixedSize(0);
                                s5cVar.setText(q58Var.e);
                                break;
                            } else {
                                s5cVar.setFixedSize(12);
                                s5cVar.setText(null);
                                break;
                            }
                        case 5:
                            ((b7c) view3).c(q58Var.e, q58Var.f, false, z3);
                            break;
                        case 6:
                            u48 u48Var = (u48) view3;
                            u48Var.setDrawLine(true);
                            u48Var.setChecked(q58Var.i);
                            u48Var.b(q58Var.e, q58Var.f, q58Var.d, q58Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            c5c c5cVar3 = (c5c) view3;
                            if (q58Var.d != 0) {
                                c5cVar3.g(l8c.p6, l8c.o6);
                                c5cVar3.o(q58Var.d, String.valueOf(q58Var.e), z3);
                                break;
                            } else {
                                c5cVar3.g(-1, l8c.j7);
                                c5cVar3.k(String.valueOf(q58Var.e), z3);
                                break;
                            }
                        case 8:
                            p58 p58Var = (p58) view3;
                            p58Var.g(l8c.p6, l8c.o6);
                            String str2 = q58Var.e;
                            j19.u(p58Var.e0.animate().rotation(q58Var.d == 1 ? 0.0f : 180.0f), m93.h, 340L);
                            p58Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        h8c h8cVar;
        FrameLayout u48Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                da1 da1Var = (da1) eVar;
                if (i != 0) {
                    byte b2 = 26;
                    switch (i) {
                        case 2:
                            vob vobVar = new vob(context);
                            Paint paint = new Paint(1);
                            vobVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            vobVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            vobVar.c = paint4;
                            vobVar.d = new Paint();
                            jh1 jh1Var = new jh1(j38.w3, j38.d4);
                            vobVar.P = jh1Var;
                            vobVar.setWillNotDraw(false);
                            jh1Var.k = false;
                            paint.setStrokeWidth(cn.M(6.0f));
                            paint2.setStrokeWidth(cn.M(6.0f));
                            paint3.setStrokeWidth(cn.M(6.0f));
                            paint4.setStrokeWidth(cn.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            x79 x79Var = new x79((byte) 12, context, vobVar);
                            vobVar.f = x79Var;
                            vobVar.addView(x79Var, mgf.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            vobVar.addView(linearLayout, mgf.c(-2.0f, -1));
                            p89 p89Var = new p89(context, (byte) 13);
                            linearLayout.addView(p89Var, mgf.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            vobVar.w = textView;
                            int i2 = l8c.s6;
                            n9c.X(textView, i2, null);
                            String M0 = xo6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                vq4 vq4Var = new vq4(textView);
                                vobVar.M = vq4Var;
                                vq4Var.K(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            vobVar.h = textView2;
                            textView2.setCompoundDrawablePadding(cn.M(6.0f));
                            n9c.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            vobVar.n = textView3;
                            textView3.setCompoundDrawablePadding(cn.M(6.0f));
                            n9c.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            vobVar.r = textView4;
                            textView4.setCompoundDrawablePadding(cn.M(6.0f));
                            n9c.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            vobVar.s = textView5;
                            textView5.setCompoundDrawablePadding(cn.M(6.0f));
                            n9c.X(textView5, i2, null);
                            vobVar.y = l8c.v0(null, l8c.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), vobVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(cn.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), or2.p(vobVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(cn.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), or2.p(vobVar.y, j38.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(cn.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), vobVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(cn.M(6.0f));
                            p89Var.addView(textView, mgf.c(-2.0f, -2));
                            p89Var.addView(textView3, mgf.c(-2.0f, -2));
                            p89Var.addView(textView2, mgf.c(-2.0f, -2));
                            p89Var.addView(textView5, mgf.c(-2.0f, -2));
                            p89Var.addView(textView4, mgf.c(-2.0f, -2));
                            View view3 = new View(vobVar.getContext());
                            vobVar.x = view3;
                            linearLayout.addView(view3, mgf.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            n9c.h(l8c.X6, null, view3);
                            b7c b7cVar = new b7c(vobVar.getContext());
                            vobVar.H = b7cVar;
                            linearLayout.addView(b7cVar, mgf.o(-1, -2));
                            view = vobVar;
                            break;
                        case 3:
                            view = new xr5(context);
                            break;
                        case 4:
                            l6b l6bVar = new l6b(context, null);
                            l6bVar.setCallback(new po0((byte) 17));
                            int i3 = yxa.E;
                            l6bVar.b(i3 == 3 ? 0 : i3 + 1, null, xo6.G(3, "Days", new Object[0]), xo6.G(1, "Weeks", new Object[0]), xo6.G(1, "Months", new Object[0]), xo6.M0(2131748698, null));
                            view = l6bVar;
                            break;
                        case 5:
                            view = new ca1(da1Var.getParentActivity(), da1Var.getResourceProvider());
                            break;
                        case 6:
                            pt4 pt4Var = new pt4(da1Var.getParentActivity(), null);
                            pt4Var.setIsSingleCell(true);
                            pt4Var.setItemsCount(3);
                            pt4Var.setIgnoreHeightCheck(true);
                            pt4Var.setViewType(25);
                            view = pt4Var;
                            break;
                        case 7:
                            view = new c5c(context);
                            break;
                        case 8:
                            s3b s3bVar = da1Var.f0;
                            s3bVar.getClass();
                            View x79Var2 = new x79((byte) 9, context, s3bVar);
                            x79Var2.setTag(-33024);
                            x79Var2.setLayoutParams(new hp9(-1, -1));
                            view2 = x79Var2;
                            view = view2;
                            break;
                        case 9:
                            aa1 aa1Var = new aa1(this, context);
                            da1Var.a0 = aa1Var;
                            aa1Var.setTag(-33024);
                            view2 = aa1Var;
                            view = view2;
                            break;
                        case 10:
                            q91 q91Var = new q91(da1Var, context);
                            da1Var.b0 = q91Var;
                            q91Var.setTag(-33024);
                            view = q91Var;
                            break;
                        case 11:
                            view = new jl2(4, 21, da1Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            pt4 pt4Var2 = new pt4(da1Var.getParentActivity(), null);
                            pt4Var2.setIsSingleCell(true);
                            pt4Var2.setItemsCount(1);
                            pt4Var2.setIgnoreHeightCheck(true);
                            pt4Var2.setViewType(26);
                            view = pt4Var2;
                            break;
                        case 13:
                            u91 u91Var = new u91(da1Var, context);
                            da1Var.c0 = u91Var;
                            view = u91Var;
                            break;
                        case 14:
                            l6b l6bVar2 = new l6b(context, null);
                            float f = ((int) ((da1Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = xo6.M0(2131747768, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            l6bVar2.setCallback(new wg0(arrayList, b2));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(yxa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            l6bVar2.b(indexOf2, null, strArr);
                            view = l6bVar2;
                            break;
                        default:
                            view = new s5c(context);
                            break;
                    }
                } else {
                    view = new b7c(context);
                }
                return new eo9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        u48Var = new xr5(context);
                        break;
                    case 1:
                        u48Var = new g5c(context);
                        break;
                    case 2:
                        u48Var = new ewc(context, 6, 0, false);
                        break;
                    case 3:
                        u48Var = new i5c(context, null);
                        break;
                    case 4:
                        u48Var = new s5c(context);
                        break;
                    case 5:
                        u48Var = new b7c(context);
                        break;
                    case 6:
                        h8cVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        u48Var = new u48(21, 64, h8cVar, this.e, true);
                        break;
                    case 7:
                    default:
                        u48Var = new c5c(context);
                        break;
                    case 8:
                        p58 p58Var = new p58(context);
                        ImageView imageView = new ImageView(context);
                        p58Var.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        n9c.s(imageView, l8c.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        p58Var.addView(imageView, mgf.d(24, 24.0f, (xo6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        u48Var = p58Var;
                        break;
                }
                return new eo9(u48Var);
        }
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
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
                    int b = vp9Var.b();
                    View view = vp9Var.a;
                    q58 q58Var = (b < 0 || b >= arrayList3.size()) ? null : (q58) arrayList3.get(b);
                    if (q58Var == null || q58Var.c != 102) {
                        int i2 = vp9Var.f;
                        if (i2 == 0) {
                            ((xr5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((g5c) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((i5c) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((b7c) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
