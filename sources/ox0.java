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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ox0 extends qa9 {
    public final /* synthetic */ byte c;
    public final Object d;

    public ox0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = ub9Var.f;
                return i == 0 || i == 2;
            case 6:
                return ub9Var.f == 1;
            case 7:
                int b = ub9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = ub9Var.f;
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

    public final a77 E(int i) {
        rz9 rz9Var = (rz9) this.d;
        int i2 = rz9Var.w;
        if (i >= i2 && i < rz9Var.x) {
            return (a77) rz9Var.e.get(i - i2);
        }
        int i3 = rz9Var.E;
        if (i < i3 || i >= rz9Var.F) {
            return null;
        }
        return (a77) rz9Var.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((sya) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // xa9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((pf3) obj).b2.h() ? 3 : 1;
            case 2:
                return ((x94) obj).d.size();
            case 3:
                return ((vi4) obj).f3.size();
            case 4:
                return ((j87) obj).c.size();
            case 5:
                return ((dt7) obj).h;
            case 6:
                return ((wo8) obj).a2;
            case 7:
                return 6;
            case 8:
                return ((rz9) obj).r;
            case 9:
                return ((g0a) obj).r.size();
            case 10:
                return ((sya) obj).N2.length;
            case 11:
                return ((l4c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // xa9
    public final long c(int i) {
        bt7 bt7Var;
        switch (this.c) {
            case 5:
                dt7 dt7Var = (dt7) this.d;
                int i2 = dt7Var.E;
                if (i < i2 || i >= dt7Var.F) {
                    int i3 = dt7Var.n;
                    bt7Var = (i < i3 || i >= dt7Var.r) ? null : (bt7) dt7Var.a.get(i - i3);
                } else {
                    bt7Var = (bt7) dt7Var.b.get(i - i2);
                }
                if (bt7Var != null) {
                    return bt7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == dt7Var.y) {
                    return 2L;
                }
                if (i == dt7Var.s) {
                    return 3L;
                }
                if (i == dt7Var.w) {
                    return 4L;
                }
                if (i == dt7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // xa9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((v94) ((x94) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                dt7 dt7Var = (dt7) obj;
                if (i < dt7Var.E || i >= dt7Var.F) {
                    if (i == 0 || i == dt7Var.y) {
                        return 1;
                    }
                    if (i == dt7Var.s) {
                        return 2;
                    }
                    if (i == dt7Var.w || i == dt7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                wo8 wo8Var = (wo8) obj;
                if (i != wo8Var.b2) {
                    if (i >= wo8Var.c2 && i < wo8Var.d2) {
                        return wo8Var.b1();
                    }
                    if (i >= wo8Var.e2 && i < wo8Var.f2) {
                        return 1;
                    }
                    if (i == wo8Var.g2) {
                        return 2;
                    }
                    if (i == wo8Var.h2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == wo8Var.i2) {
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
                rz9 rz9Var = (rz9) obj;
                if (i == rz9Var.s || i == rz9Var.y) {
                    return 0;
                }
                a77 E = E(i);
                return (E == null || !E.I3()) ? 1 : 2;
        }
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        e0a e0aVar;
        bt7 bt7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                x94 x94Var = (x94) this.d;
                ArrayList arrayList = x94Var.d;
                if (((v94) arrayList.get(i)).a == 1) {
                    w94 w94Var = (w94) ub9Var.a;
                    w94Var.c.setColorFilter(new PorterDuffColorFilter(x94Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    w94Var.c.setImageDrawable(x94Var.getContext().getDrawable(((v94) arrayList.get(i)).b));
                    w94Var.a.setText(((v94) arrayList.get(i)).c);
                    w94Var.b.setText(((v94) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((ui4) ub9Var).v.setData((ti4) ((vi4) this.d).f3.get(i));
                break;
            case 4:
                i87 i87Var = (i87) ub9Var.a;
                j87 j87Var = (j87) this.d;
                i87Var.a((TLObject) j87Var.c.get(i), ((Integer) j87Var.b.get(i)).intValue(), false);
                break;
            case 5:
                dt7 dt7Var = (dt7) this.d;
                trb trbVar = dt7Var.f;
                int i2 = ub9Var.f;
                View view = ub9Var.a;
                if (i2 == 0) {
                    ct7 ct7Var = (ct7) view;
                    int i3 = dt7Var.E;
                    if (i >= i3 && i < dt7Var.F) {
                        bt7Var = (bt7) dt7Var.b.get(i - i3);
                    }
                    int i4 = dt7Var.n;
                    if (i >= i4 && i < dt7Var.r) {
                        bt7Var = (bt7) dt7Var.a.get(i - i4);
                    }
                    if (bt7Var != null) {
                        boolean z2 = ct7Var.e == bt7Var;
                        boolean z3 = bt7Var == dt7Var.H;
                        boolean z4 = dt7Var.J.get(bt7Var.c) != null;
                        ct7Var.e = bt7Var;
                        ct7Var.a.setText(bt7Var.f);
                        ct7Var.d = i != dt7Var.F - 1;
                        ct7Var.b.a(z3, z2);
                        ct7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    oh5 oh5Var = (oh5) view;
                    if (i != 0) {
                        if (i == dt7Var.y) {
                            oh5Var.setText(xd6.M0(2131743934, null));
                            break;
                        }
                    } else {
                        oh5Var.setText(xd6.M0(2131743856, null));
                        break;
                    }
                } else if (i2 == 2) {
                    p23 p23Var = (p23) view;
                    Drawable drawable = p23Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = p23Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = xrb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    vsb.x(p23Var, drawable, i5, trbVar, mode);
                    vsb.x(p23Var, drawable2, xrb.k7, trbVar, mode);
                    jn2 jn2Var = new jn2(drawable, drawable2);
                    p23Var.a.l(xd6.M0(2131743450, null), false);
                    p23Var.b.setImageDrawable(jn2Var);
                    p23Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = ub9Var.a;
                wo8 wo8Var = (wo8) this.d;
                int i6 = wo8Var.e2;
                if (i >= i6 && i < wo8Var.f2) {
                    ((jo8) view2).a((fp8) wo8Var.S1.get(i - i6), i != wo8Var.f2 - 1);
                    break;
                } else if (i >= wo8Var.c2 && i < wo8Var.d2) {
                    wo8Var.c1(view2);
                    break;
                }
                break;
            case 7:
                int i7 = ub9Var.f;
                if (i7 != 0) {
                    View view3 = ub9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((fpb) view3).setText(i == 5 ? xd6.M0(2131745706, null) : xd6.M0(2131745709, null));
                            break;
                        } else {
                            oqb oqbVar = (oqb) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        oqbVar.c(xd6.M0(2131745716, null), bt9.a0(gmd.g.a()), false, false);
                                        break;
                                    } else {
                                        oqbVar.c(xd6.M0(2131745708, null), jl9.k(new StringBuilder(), ((vs9) gmd.f.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = xd6.M0(2131745715, null);
                                    us9 us9Var = (us9) gmd.e.a();
                                    oqbVar.c(M0, us9Var == us9.a ? xd6.M0(2131745714, null) : us9Var == us9.b ? xd6.M0(2131745712, null) : xd6.M0(2131745713, null), false, true);
                                    break;
                                }
                            } else {
                                oqbVar.c(xd6.M0(2131745705, null), jl9.k(new StringBuilder(), ((ys9) gmd.d.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = xd6.M0(2131745710, null);
                        im0 im0Var = gmd.h;
                        im0Var.a();
                        ((tob) view3).f(M02, im0Var.e, false);
                        break;
                    }
                } else {
                    ((oh5) ub9Var.a).setText(i == 0 ? xd6.M0(2131745707, null) : xd6.M0(2131745711, null));
                    break;
                }
            case 8:
                rz9 rz9Var = (rz9) this.d;
                th4 th4Var = rz9Var.K;
                int i8 = ub9Var.f;
                View view4 = ub9Var.a;
                if (i8 != 0) {
                    a77 E = E(i);
                    if (E != null) {
                        boolean z5 = rz9Var.J.u() && i >= rz9Var.w && i < rz9Var.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                oia oiaVar = (oia) view4;
                                int e1 = oiaVar.getMessage() == null ? 0 : oiaVar.getMessage().e1();
                                oiaVar.f(E, true);
                                int e12 = oiaVar.getMessage().e1();
                                th4Var.a = a77.B0(oiaVar.getMessage().k);
                                th4Var.b = e12;
                                oiaVar.e(rz9Var.J.d(th4Var), e1 == E.e1());
                                z = e1 == E.e1();
                                if (oiaVar.e0 != z5) {
                                    oiaVar.e0 = z5;
                                    if (!z) {
                                        oiaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    oiaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            oz9 oz9Var = (oz9) view4;
                            vsb.h(xrb.d6, null, oz9Var);
                            sia siaVar = oz9Var.a;
                            int e13 = siaVar.getMessage() == null ? 0 : siaVar.getMessage().e1();
                            siaVar.c(E, true);
                            int e14 = siaVar.getMessage().e1();
                            th4Var.a = a77.B0(siaVar.getMessage().k);
                            th4Var.b = e14;
                            siaVar.b(rz9Var.J.d(th4Var), e13 == E.e1());
                            z = e13 == E.e1();
                            if (siaVar.P != z5) {
                                siaVar.P = z5;
                                if (!z) {
                                    siaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                siaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    p75 p75Var = (p75) view4;
                    if (i != rz9Var.s) {
                        if (i == rz9Var.y) {
                            p75Var.b(xd6.M0(2131746081, null), xd6.M0(2131745215, null), new cr8(this, (byte) 15));
                            break;
                        }
                    } else {
                        String M03 = xd6.M0(2131751301, null);
                        boolean equals = p75Var.getText().equals(M03);
                        boolean z6 = rz9Var.I;
                        if (!equals) {
                            p75Var.b(M03, z6 ? xd6.M0(2131747152, null) : xd6.M0(2131745772, null), new qz9(this));
                            break;
                        } else {
                            String M04 = z6 ? xd6.M0(2131747152, null) : xd6.M0(2131745772, null);
                            boolean z7 = rz9Var.I;
                            si siVar = p75Var.b;
                            siVar.c(M04, true, z7);
                            siVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = ub9Var.a;
                g0a g0aVar = (g0a) this.d;
                ArrayList arrayList2 = g0aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    d0a d0aVar = (d0a) arrayList2.get(i);
                    f0a f0aVar = (f0a) view5;
                    k89 k89Var = f0aVar.d;
                    boolean z8 = k89Var == null || !k89Var.equals(d0aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = d0aVar.a.g();
                        tL_reactionCount.count = d0aVar.b;
                        g0a g0aVar2 = f0aVar.s;
                        e0a e0aVar2 = new e0a(f0aVar, g0aVar2.a, f0aVar, tL_reactionCount, g0aVar2.c);
                        f0aVar.a = e0aVar2;
                        e0aVar2.E.d(hl.M(29.0f), hl.M(100.0f));
                        e0aVar = f0aVar.a;
                        e0aVar.p = true;
                        e0aVar.R = true;
                    } else {
                        e0aVar = f0aVar.a;
                        e0aVar.v = d0aVar.b;
                    }
                    f0aVar.d = d0aVar.a;
                    if (!z8) {
                        e0aVar.e = e0aVar.z;
                    }
                    e0aVar.z = hl.M(44.33f);
                    f0aVar.a.t = !TextUtils.isEmpty(d0aVar.c);
                    e0a e0aVar3 = f0aVar.a;
                    boolean z9 = e0aVar3.t;
                    hn hnVar = e0aVar3.F;
                    if (z9) {
                        hnVar.t(bw3.m(d0aVar.c, hnVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (hnVar != null) {
                        hnVar.t("", !z8, true);
                    }
                    f0aVar.a.getClass();
                    f0aVar.a.E.c(d0aVar.b, !z8);
                    e0a e0aVar4 = f0aVar.a;
                    if (e0aVar4.E != null && (e0aVar4.v > 0 || e0aVar4.t)) {
                        float f = e0aVar4.z;
                        float M = hl.M(f0aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        e0a e0aVar5 = f0aVar.a;
                        e0aVar4.z = (int) (M + e0aVar5.F.d + f);
                        e0aVar4 = e0aVar5;
                    }
                    if (z8) {
                        e0aVar4.e = e0aVar4.z;
                    }
                    e0aVar4.A = hl.M(28.0f);
                    e0a e0aVar6 = f0aVar.a;
                    e0aVar6.o = f0aVar.e;
                    if (f0aVar.r) {
                        e0aVar6.a();
                    }
                    if (!z8) {
                        f0aVar.requestLayout();
                    }
                    ((f0a) view5).a(d0aVar.a.h == g0aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((sya) this.d).N2;
                int length = (iArr.length - 1) - i;
                px0 px0Var = (px0) ub9Var.a;
                int i9 = iArr[length];
                if (px0Var.a != i9) {
                    px0Var.a = i9;
                    px0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                j4c j4cVar = (j4c) ub9Var.a;
                i4c i4cVar = (i4c) ((l4c) this.d).U.get(i);
                l4c l4cVar = j4cVar.s;
                de0 de0Var = j4cVar.a;
                i4c i4cVar2 = j4cVar.e;
                z = i4cVar2 != null && i4cVar2.a == i4cVar.a && Objects.equals(i4cVar2.b, i4cVar.b);
                if (l4cVar.a0 >= 1.0f && l4cVar.k0 == null) {
                    j4cVar.setScaleX(1.0f);
                    j4cVar.setScaleY(1.0f);
                    j4cVar.setAlpha(1.0f);
                }
                j4cVar.e = i4cVar;
                if (!z) {
                    de0Var.setAnimatedEmojiDrawable(null);
                    j4cVar.h = null;
                    j4cVar.n = 0;
                    if (i4cVar.a != 0) {
                        j4cVar.f = null;
                        de0Var.setVisibility(0);
                        wl wlVar = new wl(3, l4cVar.a, i4cVar.a);
                        j4cVar.h = wlVar;
                        de0Var.setAnimatedEmojiDrawable(wlVar);
                    } else {
                        j4cVar.f = xd6.M0(i4cVar.b.booleanValue() ? 2131743638 : 2131743637, null);
                        de0Var.setVisibility(8);
                    }
                    j4cVar.setContentDescription(j4cVar.f);
                }
                j4cVar.a(z);
                j4cVar.requestLayout();
                j4cVar.invalidate();
                break;
            default:
                ((k0d) ub9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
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
                return new ba9(((qx0) obj).S1);
            case 1:
                pf3 pf3Var = (pf3) obj;
                if (i == 0) {
                    view = pf3Var.Y1;
                } else if (i == 2) {
                    View view5 = pf3Var.Z1;
                    gb9 gb9Var = new gb9(-1, -2);
                    int i2 = pf3Var.u0;
                    ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin = i2;
                    view5.setLayoutParams(gb9Var);
                    view = view5;
                } else {
                    fpb fpbVar = new fpb(viewGroup.getContext());
                    fpbVar.setFixedSize(12);
                    int i3 = xrb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(xrb.w0(null, i3, false));
                    vsb.x(fpbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    jn2 jn2Var = new jn2(colorDrawable, xrb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, xrb.b7));
                    jn2Var.x = true;
                    fpbVar.setBackgroundDrawable(jn2Var);
                    view = fpbVar;
                }
                return new ba9(view);
            case 2:
                x94 x94Var = (x94) obj;
                trb trbVar = x94Var.a;
                if (i == 0) {
                    view2 = new u94(x94Var, x94Var.getContext());
                } else if (i == 2) {
                    view2 = new bl4(x94Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = x94Var.getContext();
                    w94 w94Var = new w94(context);
                    ImageView imageView = new ImageView(context);
                    w94Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    w94Var.addView(imageView, rwe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    w94Var.a = textView;
                    textView.setTypeface(hl.o());
                    vsb.X(textView, xrb.G6, trbVar);
                    textView.setTextSize(1, 14.0f);
                    w94Var.addView(textView, rwe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    w94Var.b = textView2;
                    vsb.X(textView2, xrb.y6, trbVar);
                    textView2.setTextSize(1, 14.0f);
                    w94Var.addView(textView2, rwe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = w94Var;
                }
                return uv6.h(view2, view2, -1, -2);
            case 3:
                si4 si4Var = new si4(viewGroup.getContext(), ((vi4) obj).o2);
                ui4 ui4Var = new ui4(si4Var);
                ui4Var.v = si4Var;
                si4Var.setLayoutParams(new gb9(-2, hl.M(30.0f)));
                return ui4Var;
            case 4:
                i87 i87Var = new i87(viewGroup.getContext());
                i87Var.setLayoutParams(new gb9(-1, hl.M(50.0f)));
                return new ba9(i87Var);
            case 5:
                trb trbVar2 = ((dt7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    ct7 ct7Var = new ct7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    ct7Var.b = radioButton;
                    radioButton.setSize(hl.M(20.0f));
                    vsb.O(radioButton, xrb.g7, xrb.h7, trbVar2);
                    boolean z = xd6.a0;
                    ct7Var.addView(radioButton, rwe.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    yg2 yg2Var = new yg2(24, trbVar2, context2);
                    ct7Var.c = yg2Var;
                    int i4 = xrb.d6;
                    yg2Var.b(-1, i4, xrb.k7);
                    yg2Var.setDrawUnchecked(false);
                    yg2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = xd6.a0;
                    ct7Var.addView(yg2Var, rwe.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    yg2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    ct7Var.a = textView3;
                    vsb.X(textView3, xrb.G6, trbVar2);
                    tn8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((xd6.a0 ? 5 : 3) | 16);
                    boolean z3 = xd6.a0;
                    ct7Var.addView(textView3, rwe.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    vsb.h(i4, trbVar2, ct7Var);
                    view3 = ct7Var;
                } else if (i == 2) {
                    p23 p23Var = new p23(70, trbVar2, context2);
                    p23Var.d = (byte) 61;
                    vsb.h(xrb.d6, trbVar2, p23Var);
                    view3 = p23Var;
                } else if (i != 3) {
                    oh5 oh5Var = new oh5(context2, trbVar2);
                    vsb.h(xrb.d6, trbVar2, oh5Var);
                    view3 = oh5Var;
                } else {
                    view3 = new kga(context2, (jl9) null);
                }
                return uv6.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                wo8 wo8Var = (wo8) obj;
                View d1 = wo8Var.d1(context3, i);
                if (d1 != null) {
                    return uv6.h(d1, d1, -1, -2);
                }
                if (i == 0) {
                    lsb lsbVar = new lsb((byte) 10, context3, this);
                    wo8Var.n2 = lsbVar;
                    lsbVar.setOrientation(1);
                    View view6 = wo8Var.w2;
                    if (view6 == null) {
                        wo8Var.m2 = new t94(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = xrb.Dk;
                        canvas.drawColor(fn2.f(0.5f, xrb.v0(i5, wo8Var.J0), xrb.v0(xrb.h5, wo8Var.J0)));
                        wo8Var.m2.setBackgroundBitmap(createBitmap);
                        au4 au4Var = wo8Var.m2.b;
                        au4Var.z = i5;
                        au4Var.A = xrb.Ck;
                        au4Var.b();
                        lsbVar.addView(wo8Var.m2, rwe.r(lq7.p2, lq7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) wo8Var.w2.getParent()).removeView(wo8Var.w2);
                        }
                        wo8Var.a1(lsbVar);
                    }
                    if (wo8Var.I2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        wo8Var.I2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = wo8Var.p2;
                        new PorterDuffColorFilter(num == null ? xrb.v0(xrb.v6, wo8Var.J0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        wo8Var.J2 = new v86[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            wo8Var.J2[i6] = new c21(context3, wo8Var.J0, (byte) 5);
                            wo8Var.J2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            wo8Var.J2[i6].setTextSize(1, 16.0f);
                            wo8Var.J2[i6].setTypeface(hl.o());
                            wo8Var.J2[i6].setGravity(1);
                            vsb.X(wo8Var.J2[i6], xrb.G6, wo8Var.J0);
                            vsb.G(wo8Var.J2[i6], xrb.J6, wo8Var.J0);
                            wo8Var.I2.addView(wo8Var.J2[i6], rwe.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (wo8Var.I2.getParent() != null) {
                        ((ViewGroup) wo8Var.I2.getParent()).removeView(wo8Var.I2);
                    }
                    lsbVar.addView(wo8Var.I2, rwe.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (wo8Var.K2 == null) {
                        v86 v86Var = new v86(wo8Var.getContext(), wo8Var.J0);
                        wo8Var.K2 = v86Var;
                        v86Var.setTextSize(1, 14.0f);
                        wo8Var.K2.setGravity(1);
                        vsb.X(wo8Var.K2, xrb.G6, wo8Var.J0);
                        vsb.G(wo8Var.K2, xrb.J6, wo8Var.J0);
                    }
                    if (wo8Var.K2.getParent() != null) {
                        ((ViewGroup) wo8Var.K2.getParent()).removeView(wo8Var.K2);
                    }
                    lsbVar.addView(wo8Var.K2, rwe.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    wo8Var.f1(false);
                    wo8Var.l2 = new vb(context3, b2);
                    i46 i46Var = new i46((byte) 14, context3, this);
                    i46Var.setClipChildren(false);
                    i46Var.addView(wo8Var.l2);
                    i46Var.addView(lsbVar);
                    t94 t94Var = wo8Var.m2;
                    view4 = i46Var;
                    if (t94Var != null) {
                        t94Var.setStarParticlesView(wo8Var.l2);
                        view4 = i46Var;
                    }
                } else if (i == 2) {
                    int i7 = xrb.a7;
                    kga kgaVar = new kga(context3, xrb.v0(i7, wo8Var.J0), 0);
                    vsb.h(i7, wo8Var.J0, kgaVar);
                    view4 = kgaVar;
                } else if (i == 3) {
                    view4 = new a72(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new vo8(this, context3, wo8Var.J0);
                } else {
                    epb epbVar = new epb(context3, wo8Var.J0);
                    epbVar.setBackground(true);
                    String M0 = xd6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = xrb.Xc;
                    epbVar.setText(hl.H2(hl.O2(M0, i8, 0, new Runnable(this) { // from class: uo8
                        public final /* synthetic */ ox0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            ox0 ox0Var = this.b;
                            switch (b5) {
                                case 0:
                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131743841, null));
                                    break;
                                default:
                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131746502, null));
                                    break;
                            }
                        }
                    }, null), hl.O2(xd6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: uo8
                        public final /* synthetic */ ox0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            ox0 ox0Var = this.b;
                            switch (b5) {
                                case 0:
                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131743841, null));
                                    break;
                                default:
                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131746502, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = epbVar;
                }
                view4.setLayoutParams(new gb9(-1, -2));
                wo8Var.Z0(i, view4);
                return new ba9(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new oh5(context4);
                } else if (i == 1) {
                    frameLayout = new tob(context4);
                } else if (i == 2) {
                    oqb oqbVar = new oqb(context4);
                    oqbVar.setCanDisable(true);
                    frameLayout = oqbVar;
                } else {
                    frameLayout = new fpb(context4);
                }
                frameLayout.setLayoutParams(new gb9(-1, -2));
                return new ba9(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new p75(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    oz9 oz9Var = new oz9(context5);
                    sia siaVar = new sia(2, null, context5);
                    oz9Var.a = siaVar;
                    siaVar.r.setVisibility(8);
                    oz9Var.addView(siaVar);
                    frameLayout2 = oz9Var;
                } else {
                    frameLayout2 = new pz9(viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new gb9(-1, -2));
                return new ba9(frameLayout2);
            case 9:
                g0a g0aVar = (g0a) obj;
                return new ba9(new f0a(g0aVar, g0aVar.getContext()));
            case 10:
                px0 px0Var = new px0(((sya) obj).getContext());
                px0Var.a = 0;
                return new ba9(px0Var);
            case 11:
                j4c j4cVar = new j4c((l4c) obj, viewGroup.getContext());
                j4cVar.setLayoutParams(new gb9(-2, -1));
                return new ba9(j4cVar);
            default:
                p0d p0dVar = (p0d) obj;
                return new ba9(new k0d(p0dVar.F, p0dVar.c));
        }
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        switch (this.c) {
            case 9:
                g0a g0aVar = (g0a) this.d;
                ArrayList arrayList = g0aVar.r;
                int b = ub9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((f0a) ub9Var.a).a(((d0a) arrayList.get(b)).a.h == g0aVar.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ox0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ub9 ub9Var, int i) {
    }

    private final void G(ub9 ub9Var, int i) {
    }
}
