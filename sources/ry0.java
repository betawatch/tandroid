// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ry0 extends be9 {
    public final /* synthetic */ byte c;
    public final Object d;

    public ry0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = ef9Var.f;
                return i == 0 || i == 2;
            case 6:
                return ef9Var.f == 1;
            case 7:
                int b = ef9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = ef9Var.f;
                return i2 == 1 || i2 == 2;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
            default:
                return true;
        }
    }

    public final k97 E(int i) {
        c3a c3aVar = (c3a) this.d;
        int i2 = c3aVar.w;
        if (i >= i2 && i < c3aVar.x) {
            return (k97) c3aVar.e.get(i - i2);
        }
        int i3 = c3aVar.E;
        if (i < i3 || i >= c3aVar.F) {
            return null;
        }
        return (k97) c3aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((m2b) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // ie9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((hh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((qb4) obj).d.size();
            case 3:
                return ((zk4) obj).g3.size();
            case 4:
                return ((ua7) obj).c.size();
            case 5:
                return ((pw7) obj).h;
            case 6:
                return ((gs8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((c3a) obj).r;
            case 9:
                return ((r3a) obj).r.size();
            case 10:
                return ((m2b) obj).J2.length;
            case 11:
                return ((f8c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // ie9
    public final long c(int i) {
        nw7 nw7Var;
        switch (this.c) {
            case 5:
                pw7 pw7Var = (pw7) this.d;
                int i2 = pw7Var.E;
                if (i < i2 || i >= pw7Var.F) {
                    int i3 = pw7Var.n;
                    nw7Var = (i < i3 || i >= pw7Var.r) ? null : (nw7) pw7Var.a.get(i - i3);
                } else {
                    nw7Var = (nw7) pw7Var.b.get(i - i2);
                }
                if (nw7Var != null) {
                    return nw7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == pw7Var.y) {
                    return 2L;
                }
                if (i == pw7Var.s) {
                    return 3L;
                }
                if (i == pw7Var.w) {
                    return 4L;
                }
                if (i == pw7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // ie9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((ob4) ((qb4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                pw7 pw7Var = (pw7) obj;
                if (i < pw7Var.E || i >= pw7Var.F) {
                    if (i == 0 || i == pw7Var.y) {
                        return 1;
                    }
                    if (i == pw7Var.s) {
                        return 2;
                    }
                    if (i == pw7Var.w || i == pw7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                gs8 gs8Var = (gs8) obj;
                if (i != gs8Var.X1) {
                    if (i >= gs8Var.Y1 && i < gs8Var.Z1) {
                        return gs8Var.V0();
                    }
                    if (i >= gs8Var.a2 && i < gs8Var.b2) {
                        return 1;
                    }
                    if (i == gs8Var.c2) {
                        return 2;
                    }
                    if (i == gs8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == gs8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 7:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                return (i == 5 || i == 8) ? 3 : 2;
            case 8:
                c3a c3aVar = (c3a) obj;
                if (i == c3aVar.s || i == c3aVar.y) {
                    return 0;
                }
                k97 E = E(i);
                return (E == null || !E.J3()) ? 1 : 2;
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        p3a p3aVar;
        nw7 nw7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                qb4 qb4Var = (qb4) this.d;
                ArrayList arrayList = qb4Var.d;
                if (((ob4) arrayList.get(i)).a == 1) {
                    pb4 pb4Var = (pb4) ef9Var.a;
                    pb4Var.c.setColorFilter(new PorterDuffColorFilter(qb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    pb4Var.c.setImageDrawable(qb4Var.getContext().getDrawable(((ob4) arrayList.get(i)).b));
                    pb4Var.a.setText(((ob4) arrayList.get(i)).c);
                    pb4Var.b.setText(((ob4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((yk4) ef9Var).v.setData((xk4) ((zk4) this.d).g3.get(i));
                break;
            case 4:
                ta7 ta7Var = (ta7) ef9Var.a;
                ua7 ua7Var = (ua7) this.d;
                ta7Var.a((TLObject) ua7Var.c.get(i), ((Integer) ua7Var.b.get(i)).intValue(), false);
                break;
            case 5:
                pw7 pw7Var = (pw7) this.d;
                nvb nvbVar = pw7Var.f;
                int i2 = ef9Var.f;
                View view = ef9Var.a;
                if (i2 == 0) {
                    ow7 ow7Var = (ow7) view;
                    int i3 = pw7Var.E;
                    if (i >= i3 && i < pw7Var.F) {
                        nw7Var = (nw7) pw7Var.b.get(i - i3);
                    }
                    int i4 = pw7Var.n;
                    if (i >= i4 && i < pw7Var.r) {
                        nw7Var = (nw7) pw7Var.a.get(i - i4);
                    }
                    if (nw7Var != null) {
                        boolean z2 = ow7Var.e == nw7Var;
                        boolean z3 = nw7Var == pw7Var.H;
                        boolean z4 = pw7Var.J.get(nw7Var.c) != null;
                        ow7Var.e = nw7Var;
                        ow7Var.a.setText(nw7Var.f);
                        ow7Var.d = i != pw7Var.F - 1;
                        ow7Var.b.a(z3, z2);
                        ow7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    vj5 vj5Var = (vj5) view;
                    if (i != 0) {
                        if (i == pw7Var.y) {
                            vj5Var.setText(fg6.M0(2131743884, null));
                            break;
                        }
                    } else {
                        vj5Var.setText(fg6.M0(2131743806, null));
                        break;
                    }
                } else if (i2 == 2) {
                    h43 h43Var = (h43) view;
                    Drawable drawable = h43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = h43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = svb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    qwb.x(h43Var, drawable, i5, nvbVar, mode);
                    qwb.x(h43Var, drawable2, svb.k7, nvbVar, mode);
                    uo2 uo2Var = new uo2(drawable, drawable2);
                    h43Var.a.l(fg6.M0(2131743400, null), false);
                    h43Var.b.setImageDrawable(uo2Var);
                    h43Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = ef9Var.a;
                gs8 gs8Var = (gs8) this.d;
                int i6 = gs8Var.a2;
                if (i >= i6 && i < gs8Var.b2) {
                    ((ur8) view2).a((ps8) gs8Var.O1.get(i - i6), i != gs8Var.b2 - 1);
                    break;
                } else if (i >= gs8Var.Y1 && i < gs8Var.Z1) {
                    gs8Var.W0(view2);
                    break;
                }
                break;
            case 7:
                int i7 = ef9Var.f;
                if (i7 != 0) {
                    View view3 = ef9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((atb) view3).setText(i == 5 ? fg6.M0(2131745659, null) : fg6.M0(2131745662, null));
                            break;
                        } else {
                            iub iubVar = (iub) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        iubVar.c(fg6.M0(2131745669, null), mw9.b0(eqd.f.a()), false, false);
                                        break;
                                    } else {
                                        iubVar.c(fg6.M0(2131745661, null), to9.l(new StringBuilder(), ((ew9) eqd.e.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = fg6.M0(2131745668, null);
                                    dw9 dw9Var = (dw9) eqd.d.a();
                                    iubVar.c(M0, dw9Var == dw9.a ? fg6.M0(2131745667, null) : dw9Var == dw9.b ? fg6.M0(2131745665, null) : fg6.M0(2131745666, null), false, true);
                                    break;
                                }
                            } else {
                                iubVar.c(fg6.M0(2131745658, null), to9.l(new StringBuilder(), ((hw9) eqd.c.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = fg6.M0(2131745663, null);
                        ln0 ln0Var = eqd.g;
                        ln0Var.a();
                        ((osb) view3).f(M02, ln0Var.d, false);
                        break;
                    }
                } else {
                    ((vj5) ef9Var.a).setText(i == 0 ? fg6.M0(2131745660, null) : fg6.M0(2131745664, null));
                    break;
                }
            case 8:
                c3a c3aVar = (c3a) this.d;
                yj4 yj4Var = c3aVar.K;
                int i8 = ef9Var.f;
                View view4 = ef9Var.a;
                if (i8 != 0) {
                    k97 E = E(i);
                    if (E != null) {
                        boolean z5 = c3aVar.J.v() && i >= c3aVar.w && i < c3aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                cma cmaVar = (cma) view4;
                                int f1 = cmaVar.getMessage() == null ? 0 : cmaVar.getMessage().f1();
                                cmaVar.f(E, true);
                                int f12 = cmaVar.getMessage().f1();
                                yj4Var.a = k97.B0(cmaVar.getMessage().k);
                                yj4Var.b = f12;
                                cmaVar.e(c3aVar.J.e(yj4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (cmaVar.e0 != z5) {
                                    cmaVar.e0 = z5;
                                    if (!z) {
                                        cmaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    cmaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            z2a z2aVar = (z2a) view4;
                            qwb.h(svb.d6, null, z2aVar);
                            hma hmaVar = z2aVar.a;
                            int f13 = hmaVar.getMessage() == null ? 0 : hmaVar.getMessage().f1();
                            hmaVar.c(E, true);
                            int f14 = hmaVar.getMessage().f1();
                            yj4Var.a = k97.B0(hmaVar.getMessage().k);
                            yj4Var.b = f14;
                            hmaVar.b(c3aVar.J.e(yj4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (hmaVar.P != z5) {
                                hmaVar.P = z5;
                                if (!z) {
                                    hmaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                hmaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    w95 w95Var = (w95) view4;
                    if (i != c3aVar.s) {
                        if (i == c3aVar.y) {
                            w95Var.b(fg6.M0(2131746037, null), fg6.M0(2131745168, null), new gu8(this, (byte) 16));
                            break;
                        }
                    } else {
                        String M03 = fg6.M0(2131751302, null);
                        boolean equals = w95Var.getText().equals(M03);
                        boolean z6 = c3aVar.I;
                        if (!equals) {
                            w95Var.b(M03, z6 ? fg6.M0(2131747108, null) : fg6.M0(2131745725, null), new b3a(this));
                            break;
                        } else {
                            String M04 = z6 ? fg6.M0(2131747108, null) : fg6.M0(2131745725, null);
                            boolean z7 = c3aVar.I;
                            gj gjVar = w95Var.b;
                            gjVar.c(M04, true, z7);
                            gjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = ef9Var.a;
                r3a r3aVar = (r3a) this.d;
                ArrayList arrayList2 = r3aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    o3a o3aVar = (o3a) arrayList2.get(i);
                    q3a q3aVar = (q3a) view5;
                    wb9 wb9Var = q3aVar.d;
                    boolean z8 = wb9Var == null || !wb9Var.equals(o3aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = o3aVar.a.g();
                        tL_reactionCount.count = o3aVar.b;
                        r3a r3aVar2 = q3aVar.s;
                        p3a p3aVar2 = new p3a(q3aVar, r3aVar2.a, q3aVar, tL_reactionCount, r3aVar2.c);
                        q3aVar.a = p3aVar2;
                        p3aVar2.E.d(ul.M(29.0f), ul.M(100.0f));
                        p3aVar = q3aVar.a;
                        p3aVar.p = true;
                        p3aVar.R = true;
                    } else {
                        p3aVar = q3aVar.a;
                        p3aVar.v = o3aVar.b;
                    }
                    q3aVar.d = o3aVar.a;
                    if (!z8) {
                        p3aVar.e = p3aVar.z;
                    }
                    p3aVar.z = ul.M(44.33f);
                    q3aVar.a.t = !TextUtils.isEmpty(o3aVar.c);
                    p3a p3aVar3 = q3aVar.a;
                    boolean z9 = p3aVar3.t;
                    zn znVar = p3aVar3.F;
                    if (z9) {
                        znVar.t(yx3.m(o3aVar.c, znVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (znVar != null) {
                        znVar.t("", !z8, true);
                    }
                    q3aVar.a.getClass();
                    q3aVar.a.E.c(o3aVar.b, !z8);
                    p3a p3aVar4 = q3aVar.a;
                    if (p3aVar4.E != null && (p3aVar4.v > 0 || p3aVar4.t)) {
                        float f = p3aVar4.z;
                        float M = ul.M(q3aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        p3a p3aVar5 = q3aVar.a;
                        p3aVar4.z = (int) (M + p3aVar5.F.d + f);
                        p3aVar4 = p3aVar5;
                    }
                    if (z8) {
                        p3aVar4.e = p3aVar4.z;
                    }
                    p3aVar4.A = ul.M(28.0f);
                    p3a p3aVar6 = q3aVar.a;
                    p3aVar6.o = q3aVar.e;
                    if (q3aVar.r) {
                        p3aVar6.a();
                    }
                    if (!z8) {
                        q3aVar.requestLayout();
                    }
                    ((q3a) view5).a(o3aVar.a.h == r3aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((m2b) this.d).J2;
                int length = (iArr.length - 1) - i;
                sy0 sy0Var = (sy0) ef9Var.a;
                int i9 = iArr[length];
                if (sy0Var.a != i9) {
                    sy0Var.a = i9;
                    sy0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                d8c d8cVar = (d8c) ef9Var.a;
                c8c c8cVar = (c8c) ((f8c) this.d).U.get(i);
                f8c f8cVar = d8cVar.s;
                gf0 gf0Var = d8cVar.a;
                c8c c8cVar2 = d8cVar.e;
                z = c8cVar2 != null && c8cVar2.a == c8cVar.a && Objects.equals(c8cVar2.b, c8cVar.b);
                if (f8cVar.a0 >= 1.0f && f8cVar.k0 == null) {
                    d8cVar.setScaleX(1.0f);
                    d8cVar.setScaleY(1.0f);
                    d8cVar.setAlpha(1.0f);
                }
                d8cVar.e = c8cVar;
                if (!z) {
                    gf0Var.setAnimatedEmojiDrawable(null);
                    d8cVar.h = null;
                    d8cVar.n = 0;
                    if (c8cVar.a != 0) {
                        d8cVar.f = null;
                        gf0Var.setVisibility(0);
                        jm jmVar = new jm(3, f8cVar.a, c8cVar.a);
                        d8cVar.h = jmVar;
                        gf0Var.setAnimatedEmojiDrawable(jmVar);
                    } else {
                        d8cVar.f = fg6.M0(c8cVar.b.booleanValue() ? 2131743588 : 2131743587, null);
                        gf0Var.setVisibility(8);
                    }
                    d8cVar.setContentDescription(d8cVar.f);
                }
                d8cVar.a(z);
                d8cVar.requestLayout();
                d8cVar.invalidate();
                break;
            default:
                ((j4d) ef9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 5;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new md9(((ty0) obj).O1);
            case 1:
                hh3 hh3Var = (hh3) obj;
                if (i == 0) {
                    view = hh3Var.U1;
                } else if (i == 2) {
                    View view5 = hh3Var.V1;
                    qe9 qe9Var = new qe9(-1, -2);
                    int i2 = hh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin = i2;
                    view5.setLayoutParams(qe9Var);
                    view = view5;
                } else {
                    atb atbVar = new atb(viewGroup.getContext());
                    atbVar.setFixedSize(12);
                    int i3 = svb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(svb.x0(null, i3, false));
                    qwb.x(atbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    uo2 uo2Var = new uo2(colorDrawable, svb.X0(viewGroup.getContext(), R.drawable.greydivider_bottom, svb.b7));
                    uo2Var.x = true;
                    atbVar.setBackgroundDrawable(uo2Var);
                    view = atbVar;
                }
                return new md9(view);
            case 2:
                qb4 qb4Var = (qb4) obj;
                nvb nvbVar = qb4Var.a;
                if (i == 0) {
                    view2 = new nb4(qb4Var, qb4Var.getContext());
                } else if (i == 2) {
                    view2 = new en4(qb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = qb4Var.getContext();
                    pb4 pb4Var = new pb4(context);
                    ImageView imageView = new ImageView(context);
                    pb4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    pb4Var.addView(imageView, n0f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    pb4Var.a = textView;
                    textView.setTypeface(ul.o());
                    qwb.X(textView, svb.G6, nvbVar);
                    textView.setTextSize(1, 14.0f);
                    pb4Var.addView(textView, n0f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    pb4Var.b = textView2;
                    qwb.X(textView2, svb.y6, nvbVar);
                    textView2.setTextSize(1, 14.0f);
                    pb4Var.addView(textView2, n0f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = pb4Var;
                }
                return ez6.h(view2, view2, -1, -2);
            case 3:
                wk4 wk4Var = new wk4(viewGroup.getContext(), ((zk4) obj).o2);
                yk4 yk4Var = new yk4(wk4Var);
                yk4Var.v = wk4Var;
                wk4Var.setLayoutParams(new qe9(-2, ul.M(30.0f)));
                return yk4Var;
            case 4:
                ta7 ta7Var = new ta7(viewGroup.getContext());
                ta7Var.setLayoutParams(new qe9(-1, ul.M(50.0f)));
                return new md9(ta7Var);
            case 5:
                nvb nvbVar2 = ((pw7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    ow7 ow7Var = new ow7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    ow7Var.b = radioButton;
                    radioButton.setSize(ul.M(20.0f));
                    qwb.O(radioButton, svb.g7, svb.h7, nvbVar2);
                    boolean z = fg6.a0;
                    ow7Var.addView(radioButton, n0f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    ii2 ii2Var = new ii2(24, nvbVar2, context2);
                    ow7Var.c = ii2Var;
                    int i4 = svb.d6;
                    ii2Var.b(-1, i4, svb.k7);
                    ii2Var.setDrawUnchecked(false);
                    ii2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = fg6.a0;
                    ow7Var.addView(ii2Var, n0f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    ii2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    ow7Var.a = textView3;
                    qwb.X(textView3, svb.G6, nvbVar2);
                    er8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((fg6.a0 ? 5 : 3) | 16);
                    boolean z3 = fg6.a0;
                    ow7Var.addView(textView3, n0f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    qwb.h(i4, nvbVar2, ow7Var);
                    view3 = ow7Var;
                } else if (i == 2) {
                    h43 h43Var = new h43(70, nvbVar2, context2);
                    h43Var.d = (byte) 61;
                    qwb.h(svb.d6, nvbVar2, h43Var);
                    view3 = h43Var;
                } else if (i != 3) {
                    vj5 vj5Var = new vj5(context2, nvbVar2);
                    qwb.h(svb.d6, nvbVar2, vj5Var);
                    view3 = vj5Var;
                } else {
                    view3 = new xja(context2, (to9) null);
                }
                return ez6.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                gs8 gs8Var = (gs8) obj;
                View X0 = gs8Var.X0(context3, i);
                if (X0 != null) {
                    return ez6.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    gwb gwbVar = new gwb((byte) 10, context3, this);
                    gs8Var.j2 = gwbVar;
                    gwbVar.setOrientation(1);
                    View view6 = gs8Var.s2;
                    if (view6 == null) {
                        gs8Var.i2 = new mb4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = svb.Bk;
                        canvas.drawColor(qo2.f(0.5f, svb.w0(i5, gs8Var.H0), svb.w0(svb.h5, gs8Var.H0)));
                        gs8Var.i2.setBackgroundBitmap(createBitmap);
                        ew4 ew4Var = gs8Var.i2.b;
                        ew4Var.z = i5;
                        ew4Var.A = svb.Ak;
                        ew4Var.b();
                        gwbVar.addView(gs8Var.i2, n0f.r(yt7.p2, yt7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) gs8Var.s2.getParent()).removeView(gs8Var.s2);
                        }
                        gs8Var.U0(gwbVar);
                    }
                    if (gs8Var.E2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        gs8Var.E2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = gs8Var.l2;
                        new PorterDuffColorFilter(num == null ? svb.w0(svb.v6, gs8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        gs8Var.F2 = new db6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            gs8Var.F2[i6] = new f31(context3, gs8Var.H0, (byte) 5);
                            gs8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            gs8Var.F2[i6].setTextSize(1, 16.0f);
                            gs8Var.F2[i6].setTypeface(ul.o());
                            gs8Var.F2[i6].setGravity(1);
                            qwb.X(gs8Var.F2[i6], svb.G6, gs8Var.H0);
                            qwb.G(gs8Var.F2[i6], svb.J6, gs8Var.H0);
                            gs8Var.E2.addView(gs8Var.F2[i6], n0f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (gs8Var.E2.getParent() != null) {
                        ((ViewGroup) gs8Var.E2.getParent()).removeView(gs8Var.E2);
                    }
                    gwbVar.addView(gs8Var.E2, n0f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (gs8Var.G2 == null) {
                        db6 db6Var = new db6(gs8Var.getContext(), gs8Var.H0);
                        gs8Var.G2 = db6Var;
                        db6Var.setTextSize(1, 14.0f);
                        gs8Var.G2.setGravity(1);
                        qwb.X(gs8Var.G2, svb.G6, gs8Var.H0);
                        qwb.G(gs8Var.G2, svb.J6, gs8Var.H0);
                    }
                    if (gs8Var.G2.getParent() != null) {
                        ((ViewGroup) gs8Var.G2.getParent()).removeView(gs8Var.G2);
                    }
                    gwbVar.addView(gs8Var.G2, n0f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    gs8Var.Z0(false);
                    gs8Var.h2 = new xb(context3, b2);
                    p66 p66Var = new p66((byte) 14, context3, this);
                    p66Var.setClipChildren(false);
                    p66Var.addView(gs8Var.h2);
                    p66Var.addView(gwbVar);
                    mb4 mb4Var = gs8Var.i2;
                    view4 = p66Var;
                    if (mb4Var != null) {
                        mb4Var.setStarParticlesView(gs8Var.h2);
                        view4 = p66Var;
                    }
                } else if (i == 2) {
                    int i7 = svb.a7;
                    xja xjaVar = new xja(context3, svb.w0(i7, gs8Var.H0), 0);
                    qwb.h(i7, gs8Var.H0, xjaVar);
                    view4 = xjaVar;
                } else if (i == 3) {
                    view4 = new m82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new fs8(this, context3, gs8Var.H0);
                } else {
                    zsb zsbVar = new zsb(context3, gs8Var.H0);
                    zsbVar.setBackground(true);
                    String M0 = fg6.M0(2131749444, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = svb.Xc;
                    zsbVar.setText(ul.I2(ul.P2(M0, i8, 0, new Runnable(this) { // from class: es8
                        public final /* synthetic */ ry0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            ry0 ry0Var = this.b;
                            switch (b5) {
                                case 0:
                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131743791, null));
                                    break;
                                default:
                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131746458, null));
                                    break;
                            }
                        }
                    }, null), ul.P2(fg6.M0(2131749445, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: es8
                        public final /* synthetic */ ry0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            ry0 ry0Var = this.b;
                            switch (b5) {
                                case 0:
                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131743791, null));
                                    break;
                                default:
                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131746458, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = zsbVar;
                }
                view4.setLayoutParams(new qe9(-1, -2));
                gs8Var.T0(i, view4);
                return new md9(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new vj5(context4);
                } else if (i == 1) {
                    frameLayout = new osb(context4);
                } else if (i == 2) {
                    iub iubVar = new iub(context4);
                    iubVar.setCanDisable(true);
                    frameLayout = iubVar;
                } else {
                    frameLayout = new atb(context4);
                }
                frameLayout.setLayoutParams(new qe9(-1, -2));
                return new md9(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new w95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    z2a z2aVar = new z2a(context5);
                    hma hmaVar = new hma(2, null, context5);
                    z2aVar.a = hmaVar;
                    hmaVar.r.setVisibility(8);
                    z2aVar.addView(hmaVar);
                    frameLayout2 = z2aVar;
                } else {
                    frameLayout2 = new a3a(0, null, viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new qe9(-1, -2));
                return new md9(frameLayout2);
            case 9:
                r3a r3aVar = (r3a) obj;
                return new md9(new q3a(r3aVar, r3aVar.getContext()));
            case 10:
                sy0 sy0Var = new sy0(((m2b) obj).getContext());
                sy0Var.a = 0;
                return new md9(sy0Var);
            case 11:
                d8c d8cVar = new d8c((f8c) obj, viewGroup.getContext());
                d8cVar.setLayoutParams(new qe9(-2, -1));
                return new md9(d8cVar);
            default:
                o4d o4dVar = (o4d) obj;
                return new md9(new j4d(o4dVar.F, o4dVar.c));
        }
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        switch (this.c) {
            case 9:
                r3a r3aVar = (r3a) this.d;
                ArrayList arrayList = r3aVar.r;
                int b = ef9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((q3a) ef9Var.a).a(((o3a) arrayList.get(b)).a.h == r3aVar.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ry0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ef9 ef9Var, int i) {
    }

    private final void G(ef9 ef9Var, int i) {
    }
}
