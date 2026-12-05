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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class my0 extends sd9 {
    public final /* synthetic */ byte c;
    public final Object d;

    public my0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = ue9Var.f;
                return i == 0 || i == 2;
            case 6:
                return ue9Var.f == 1;
            case 7:
                int b = ue9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = ue9Var.f;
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

    public final e97 E(int i) {
        r2a r2aVar = (r2a) this.d;
        int i2 = r2aVar.w;
        if (i >= i2 && i < r2aVar.x) {
            return (e97) r2aVar.e.get(i - i2);
        }
        int i3 = r2aVar.E;
        if (i < i3 || i >= r2aVar.F) {
            return null;
        }
        return (e97) r2aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((d2b) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // yd9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((bh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((mb4) obj).d.size();
            case 3:
                return ((xk4) obj).f3.size();
            case 4:
                return ((oa7) obj).c.size();
            case 5:
                return ((iw7) obj).h;
            case 6:
                return ((zr8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((r2a) obj).r;
            case 9:
                return ((g3a) obj).r.size();
            case 10:
                return ((d2b) obj).J2.length;
            case 11:
                return ((z7c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // yd9
    public final long c(int i) {
        gw7 gw7Var;
        switch (this.c) {
            case 5:
                iw7 iw7Var = (iw7) this.d;
                int i2 = iw7Var.E;
                if (i < i2 || i >= iw7Var.F) {
                    int i3 = iw7Var.n;
                    gw7Var = (i < i3 || i >= iw7Var.r) ? null : (gw7) iw7Var.a.get(i - i3);
                } else {
                    gw7Var = (gw7) iw7Var.b.get(i - i2);
                }
                if (gw7Var != null) {
                    return gw7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == iw7Var.y) {
                    return 2L;
                }
                if (i == iw7Var.s) {
                    return 3L;
                }
                if (i == iw7Var.w) {
                    return 4L;
                }
                if (i == iw7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // yd9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((kb4) ((mb4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                iw7 iw7Var = (iw7) obj;
                if (i < iw7Var.E || i >= iw7Var.F) {
                    if (i == 0 || i == iw7Var.y) {
                        return 1;
                    }
                    if (i == iw7Var.s) {
                        return 2;
                    }
                    if (i == iw7Var.w || i == iw7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                zr8 zr8Var = (zr8) obj;
                if (i != zr8Var.X1) {
                    if (i >= zr8Var.Y1 && i < zr8Var.Z1) {
                        return zr8Var.V0();
                    }
                    if (i >= zr8Var.a2 && i < zr8Var.b2) {
                        return 1;
                    }
                    if (i == zr8Var.c2) {
                        return 2;
                    }
                    if (i == zr8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == zr8Var.e2) {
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
                r2a r2aVar = (r2a) obj;
                if (i == r2aVar.s || i == r2aVar.y) {
                    return 0;
                }
                e97 E = E(i);
                return (E == null || !E.J3()) ? 1 : 2;
        }
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        e3a e3aVar;
        gw7 gw7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                mb4 mb4Var = (mb4) this.d;
                ArrayList arrayList = mb4Var.d;
                if (((kb4) arrayList.get(i)).a == 1) {
                    lb4 lb4Var = (lb4) ue9Var.a;
                    lb4Var.c.setColorFilter(new PorterDuffColorFilter(mb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    lb4Var.c.setImageDrawable(mb4Var.getContext().getDrawable(((kb4) arrayList.get(i)).b));
                    lb4Var.a.setText(((kb4) arrayList.get(i)).c);
                    lb4Var.b.setText(((kb4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((wk4) ue9Var).v.setData((vk4) ((xk4) this.d).f3.get(i));
                break;
            case 4:
                na7 na7Var = (na7) ue9Var.a;
                oa7 oa7Var = (oa7) this.d;
                na7Var.a((TLObject) oa7Var.c.get(i), ((Integer) oa7Var.b.get(i)).intValue(), false);
                break;
            case 5:
                iw7 iw7Var = (iw7) this.d;
                hvb hvbVar = iw7Var.f;
                int i2 = ue9Var.f;
                View view = ue9Var.a;
                if (i2 == 0) {
                    hw7 hw7Var = (hw7) view;
                    int i3 = iw7Var.E;
                    if (i >= i3 && i < iw7Var.F) {
                        gw7Var = (gw7) iw7Var.b.get(i - i3);
                    }
                    int i4 = iw7Var.n;
                    if (i >= i4 && i < iw7Var.r) {
                        gw7Var = (gw7) iw7Var.a.get(i - i4);
                    }
                    if (gw7Var != null) {
                        boolean z2 = hw7Var.e == gw7Var;
                        boolean z3 = gw7Var == iw7Var.H;
                        boolean z4 = iw7Var.J.get(gw7Var.c) != null;
                        hw7Var.e = gw7Var;
                        hw7Var.a.setText(gw7Var.f);
                        hw7Var.d = i != iw7Var.F - 1;
                        hw7Var.b.a(z3, z2);
                        hw7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    pj5 pj5Var = (pj5) view;
                    if (i != 0) {
                        if (i == iw7Var.y) {
                            pj5Var.setText(ag6.M0(2131743883, null));
                            break;
                        }
                    } else {
                        pj5Var.setText(ag6.M0(2131743805, null));
                        break;
                    }
                } else if (i2 == 2) {
                    c43 c43Var = (c43) view;
                    Drawable drawable = c43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = c43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = lvb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    jwb.x(c43Var, drawable, i5, hvbVar, mode);
                    jwb.x(c43Var, drawable2, lvb.k7, hvbVar, mode);
                    qo2 qo2Var = new qo2(drawable, drawable2);
                    c43Var.a.l(ag6.M0(2131743399, null), false);
                    c43Var.b.setImageDrawable(qo2Var);
                    c43Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = ue9Var.a;
                zr8 zr8Var = (zr8) this.d;
                int i6 = zr8Var.a2;
                if (i >= i6 && i < zr8Var.b2) {
                    ((nr8) view2).a((is8) zr8Var.O1.get(i - i6), i != zr8Var.b2 - 1);
                    break;
                } else if (i >= zr8Var.Y1 && i < zr8Var.Z1) {
                    zr8Var.W0(view2);
                    break;
                }
                break;
            case 7:
                int i7 = ue9Var.f;
                if (i7 != 0) {
                    View view3 = ue9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((tsb) view3).setText(i == 5 ? ag6.M0(2131745658, null) : ag6.M0(2131745661, null));
                            break;
                        } else {
                            bub bubVar = (bub) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        bubVar.c(ag6.M0(2131745668, null), bw9.b0(aqd.g.a()), false, false);
                                        break;
                                    } else {
                                        bubVar.c(ag6.M0(2131745660, null), io9.k(new StringBuilder(), ((tv9) aqd.f.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = ag6.M0(2131745667, null);
                                    sv9 sv9Var = (sv9) aqd.e.a();
                                    bubVar.c(M0, sv9Var == sv9.a ? ag6.M0(2131745666, null) : sv9Var == sv9.b ? ag6.M0(2131745664, null) : ag6.M0(2131745665, null), false, true);
                                    break;
                                }
                            } else {
                                bubVar.c(ag6.M0(2131745657, null), io9.k(new StringBuilder(), ((wv9) aqd.d.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = ag6.M0(2131745662, null);
                        gn0 gn0Var = aqd.h;
                        gn0Var.a();
                        ((hsb) view3).f(M02, gn0Var.d, false);
                        break;
                    }
                } else {
                    ((pj5) ue9Var.a).setText(i == 0 ? ag6.M0(2131745659, null) : ag6.M0(2131745663, null));
                    break;
                }
            case 8:
                r2a r2aVar = (r2a) this.d;
                wj4 wj4Var = r2aVar.K;
                int i8 = ue9Var.f;
                View view4 = ue9Var.a;
                if (i8 != 0) {
                    e97 E = E(i);
                    if (E != null) {
                        boolean z5 = r2aVar.J.A0() && i >= r2aVar.w && i < r2aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                qla qlaVar = (qla) view4;
                                int f1 = qlaVar.getMessage() == null ? 0 : qlaVar.getMessage().f1();
                                qlaVar.f(E, true);
                                int f12 = qlaVar.getMessage().f1();
                                wj4Var.a = e97.B0(qlaVar.getMessage().k);
                                wj4Var.b = f12;
                                qlaVar.e(r2aVar.J.f(wj4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (qlaVar.e0 != z5) {
                                    qlaVar.e0 = z5;
                                    if (!z) {
                                        qlaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    qlaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            o2a o2aVar = (o2a) view4;
                            jwb.h(lvb.d6, null, o2aVar);
                            vla vlaVar = o2aVar.a;
                            int f13 = vlaVar.getMessage() == null ? 0 : vlaVar.getMessage().f1();
                            vlaVar.c(E, true);
                            int f14 = vlaVar.getMessage().f1();
                            wj4Var.a = e97.B0(vlaVar.getMessage().k);
                            wj4Var.b = f14;
                            vlaVar.b(r2aVar.J.f(wj4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (vlaVar.P != z5) {
                                vlaVar.P = z5;
                                if (!z) {
                                    vlaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                vlaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    q95 q95Var = (q95) view4;
                    if (i != r2aVar.s) {
                        if (i == r2aVar.y) {
                            q95Var.b(ag6.M0(2131746036, null), ag6.M0(2131745167, null), new au8(this, (byte) 16));
                            break;
                        }
                    } else {
                        String M03 = ag6.M0(2131751301, null);
                        boolean equals = q95Var.getText().equals(M03);
                        boolean z6 = r2aVar.I;
                        if (!equals) {
                            q95Var.b(M03, z6 ? ag6.M0(2131747107, null) : ag6.M0(2131745724, null), new q2a(this));
                            break;
                        } else {
                            String M04 = z6 ? ag6.M0(2131747107, null) : ag6.M0(2131745724, null);
                            boolean z7 = r2aVar.I;
                            aj ajVar = q95Var.b;
                            ajVar.c(M04, true, z7);
                            ajVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = ue9Var.a;
                g3a g3aVar = (g3a) this.d;
                ArrayList arrayList2 = g3aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    d3a d3aVar = (d3a) arrayList2.get(i);
                    f3a f3aVar = (f3a) view5;
                    nb9 nb9Var = f3aVar.d;
                    boolean z8 = nb9Var == null || !nb9Var.equals(d3aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = d3aVar.a.g();
                        tL_reactionCount.count = d3aVar.b;
                        g3a g3aVar2 = f3aVar.s;
                        e3a e3aVar2 = new e3a(f3aVar, g3aVar2.a, f3aVar, tL_reactionCount, g3aVar2.c);
                        f3aVar.a = e3aVar2;
                        e3aVar2.E.d(pl.M(29.0f), pl.M(100.0f));
                        e3aVar = f3aVar.a;
                        e3aVar.p = true;
                        e3aVar.R = true;
                    } else {
                        e3aVar = f3aVar.a;
                        e3aVar.v = d3aVar.b;
                    }
                    f3aVar.d = d3aVar.a;
                    if (!z8) {
                        e3aVar.e = e3aVar.z;
                    }
                    e3aVar.z = pl.M(44.33f);
                    f3aVar.a.t = !TextUtils.isEmpty(d3aVar.c);
                    e3a e3aVar3 = f3aVar.a;
                    boolean z9 = e3aVar3.t;
                    un unVar = e3aVar3.F;
                    if (z9) {
                        unVar.t(ux3.m(d3aVar.c, unVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (unVar != null) {
                        unVar.t("", !z8, true);
                    }
                    f3aVar.a.getClass();
                    f3aVar.a.E.c(d3aVar.b, !z8);
                    e3a e3aVar4 = f3aVar.a;
                    if (e3aVar4.E != null && (e3aVar4.v > 0 || e3aVar4.t)) {
                        float f = e3aVar4.z;
                        float M = pl.M(f3aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        e3a e3aVar5 = f3aVar.a;
                        e3aVar4.z = (int) (M + e3aVar5.F.d + f);
                        e3aVar4 = e3aVar5;
                    }
                    if (z8) {
                        e3aVar4.e = e3aVar4.z;
                    }
                    e3aVar4.A = pl.M(28.0f);
                    e3a e3aVar6 = f3aVar.a;
                    e3aVar6.o = f3aVar.e;
                    if (f3aVar.r) {
                        e3aVar6.a();
                    }
                    if (!z8) {
                        f3aVar.requestLayout();
                    }
                    ((f3a) view5).a(d3aVar.a.h == g3aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((d2b) this.d).J2;
                int length = (iArr.length - 1) - i;
                ny0 ny0Var = (ny0) ue9Var.a;
                int i9 = iArr[length];
                if (ny0Var.a != i9) {
                    ny0Var.a = i9;
                    ny0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                x7c x7cVar = (x7c) ue9Var.a;
                w7c w7cVar = (w7c) ((z7c) this.d).U.get(i);
                z7c z7cVar = x7cVar.s;
                bf0 bf0Var = x7cVar.a;
                w7c w7cVar2 = x7cVar.e;
                z = w7cVar2 != null && w7cVar2.a == w7cVar.a && Objects.equals(w7cVar2.b, w7cVar.b);
                if (z7cVar.a0 >= 1.0f && z7cVar.k0 == null) {
                    x7cVar.setScaleX(1.0f);
                    x7cVar.setScaleY(1.0f);
                    x7cVar.setAlpha(1.0f);
                }
                x7cVar.e = w7cVar;
                if (!z) {
                    bf0Var.setAnimatedEmojiDrawable(null);
                    x7cVar.h = null;
                    x7cVar.n = 0;
                    if (w7cVar.a != 0) {
                        x7cVar.f = null;
                        bf0Var.setVisibility(0);
                        em emVar = new em(3, z7cVar.a, w7cVar.a);
                        x7cVar.h = emVar;
                        bf0Var.setAnimatedEmojiDrawable(emVar);
                    } else {
                        x7cVar.f = ag6.M0(w7cVar.b.booleanValue() ? 2131743587 : 2131743586, null);
                        bf0Var.setVisibility(8);
                    }
                    x7cVar.setContentDescription(x7cVar.f);
                }
                x7cVar.a(z);
                x7cVar.requestLayout();
                x7cVar.invalidate();
                break;
            default:
                ((c4d) ue9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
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
                return new dd9(((oy0) obj).O1);
            case 1:
                bh3 bh3Var = (bh3) obj;
                if (i == 0) {
                    view = bh3Var.U1;
                } else if (i == 2) {
                    View view5 = bh3Var.V1;
                    ge9 ge9Var = new ge9(-1, -2);
                    int i2 = bh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) ge9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) ge9Var).rightMargin = i2;
                    view5.setLayoutParams(ge9Var);
                    view = view5;
                } else {
                    tsb tsbVar = new tsb(viewGroup.getContext());
                    tsbVar.setFixedSize(12);
                    int i3 = lvb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(lvb.w0(null, i3, false));
                    jwb.x(tsbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    qo2 qo2Var = new qo2(colorDrawable, lvb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, lvb.b7));
                    qo2Var.x = true;
                    tsbVar.setBackgroundDrawable(qo2Var);
                    view = tsbVar;
                }
                return new dd9(view);
            case 2:
                mb4 mb4Var = (mb4) obj;
                hvb hvbVar = mb4Var.a;
                if (i == 0) {
                    view2 = new jb4(mb4Var, mb4Var.getContext());
                } else if (i == 2) {
                    view2 = new cn4(mb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = mb4Var.getContext();
                    lb4 lb4Var = new lb4(context);
                    ImageView imageView = new ImageView(context);
                    lb4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    lb4Var.addView(imageView, j0f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    lb4Var.a = textView;
                    textView.setTypeface(pl.o());
                    jwb.X(textView, lvb.G6, hvbVar);
                    textView.setTextSize(1, 14.0f);
                    lb4Var.addView(textView, j0f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    lb4Var.b = textView2;
                    jwb.X(textView2, lvb.y6, hvbVar);
                    textView2.setTextSize(1, 14.0f);
                    lb4Var.addView(textView2, j0f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = lb4Var;
                }
                return wx6.h(view2, view2, -1, -2);
            case 3:
                uk4 uk4Var = new uk4(viewGroup.getContext(), ((xk4) obj).o2);
                wk4 wk4Var = new wk4(uk4Var);
                wk4Var.v = uk4Var;
                uk4Var.setLayoutParams(new ge9(-2, pl.M(30.0f)));
                return wk4Var;
            case 4:
                na7 na7Var = new na7(viewGroup.getContext());
                na7Var.setLayoutParams(new ge9(-1, pl.M(50.0f)));
                return new dd9(na7Var);
            case 5:
                hvb hvbVar2 = ((iw7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    hw7 hw7Var = new hw7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    hw7Var.b = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    jwb.O(radioButton, lvb.g7, lvb.h7, hvbVar2);
                    boolean z = ag6.a0;
                    hw7Var.addView(radioButton, j0f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    di2 di2Var = new di2(24, hvbVar2, context2);
                    hw7Var.c = di2Var;
                    int i4 = lvb.d6;
                    di2Var.b(-1, i4, lvb.k7);
                    di2Var.setDrawUnchecked(false);
                    di2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ag6.a0;
                    hw7Var.addView(di2Var, j0f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    di2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    hw7Var.a = textView3;
                    jwb.X(textView3, lvb.G6, hvbVar2);
                    xq8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((ag6.a0 ? 5 : 3) | 16);
                    boolean z3 = ag6.a0;
                    hw7Var.addView(textView3, j0f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    jwb.h(i4, hvbVar2, hw7Var);
                    view3 = hw7Var;
                } else if (i == 2) {
                    c43 c43Var = new c43(70, hvbVar2, context2);
                    c43Var.d = (byte) 61;
                    jwb.h(lvb.d6, hvbVar2, c43Var);
                    view3 = c43Var;
                } else if (i != 3) {
                    pj5 pj5Var = new pj5(context2, hvbVar2);
                    jwb.h(lvb.d6, hvbVar2, pj5Var);
                    view3 = pj5Var;
                } else {
                    view3 = new mja(context2, (io9) null);
                }
                return wx6.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                zr8 zr8Var = (zr8) obj;
                View X0 = zr8Var.X0(context3, i);
                if (X0 != null) {
                    return wx6.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    zvb zvbVar = new zvb((byte) 10, context3, this);
                    zr8Var.j2 = zvbVar;
                    zvbVar.setOrientation(1);
                    View view6 = zr8Var.s2;
                    if (view6 == null) {
                        zr8Var.i2 = new ib4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = lvb.Dk;
                        canvas.drawColor(mo2.f(0.5f, lvb.v0(i5, zr8Var.H0), lvb.v0(lvb.h5, zr8Var.H0)));
                        zr8Var.i2.setBackgroundBitmap(createBitmap);
                        zv4 zv4Var = zr8Var.i2.b;
                        zv4Var.z = i5;
                        zv4Var.A = lvb.Ck;
                        zv4Var.b();
                        zvbVar.addView(zr8Var.i2, j0f.r(rt7.p2, rt7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) zr8Var.s2.getParent()).removeView(zr8Var.s2);
                        }
                        zr8Var.U0(zvbVar);
                    }
                    if (zr8Var.E2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        zr8Var.E2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = zr8Var.l2;
                        new PorterDuffColorFilter(num == null ? lvb.v0(lvb.v6, zr8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        zr8Var.F2 = new ya6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            zr8Var.F2[i6] = new a31(context3, zr8Var.H0, (byte) 5);
                            zr8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            zr8Var.F2[i6].setTextSize(1, 16.0f);
                            zr8Var.F2[i6].setTypeface(pl.o());
                            zr8Var.F2[i6].setGravity(1);
                            jwb.X(zr8Var.F2[i6], lvb.G6, zr8Var.H0);
                            jwb.G(zr8Var.F2[i6], lvb.J6, zr8Var.H0);
                            zr8Var.E2.addView(zr8Var.F2[i6], j0f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (zr8Var.E2.getParent() != null) {
                        ((ViewGroup) zr8Var.E2.getParent()).removeView(zr8Var.E2);
                    }
                    zvbVar.addView(zr8Var.E2, j0f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (zr8Var.G2 == null) {
                        ya6 ya6Var = new ya6(zr8Var.getContext(), zr8Var.H0);
                        zr8Var.G2 = ya6Var;
                        ya6Var.setTextSize(1, 14.0f);
                        zr8Var.G2.setGravity(1);
                        jwb.X(zr8Var.G2, lvb.G6, zr8Var.H0);
                        jwb.G(zr8Var.G2, lvb.J6, zr8Var.H0);
                    }
                    if (zr8Var.G2.getParent() != null) {
                        ((ViewGroup) zr8Var.G2.getParent()).removeView(zr8Var.G2);
                    }
                    zvbVar.addView(zr8Var.G2, j0f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    zr8Var.Z0(false);
                    zr8Var.h2 = new vb(context3, b2);
                    k66 k66Var = new k66((byte) 14, context3, this);
                    k66Var.setClipChildren(false);
                    k66Var.addView(zr8Var.h2);
                    k66Var.addView(zvbVar);
                    ib4 ib4Var = zr8Var.i2;
                    view4 = k66Var;
                    if (ib4Var != null) {
                        ib4Var.setStarParticlesView(zr8Var.h2);
                        view4 = k66Var;
                    }
                } else if (i == 2) {
                    int i7 = lvb.a7;
                    mja mjaVar = new mja(context3, lvb.v0(i7, zr8Var.H0), 0);
                    jwb.h(i7, zr8Var.H0, mjaVar);
                    view4 = mjaVar;
                } else if (i == 3) {
                    view4 = new h82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new yr8(this, context3, zr8Var.H0);
                } else {
                    ssb ssbVar = new ssb(context3, zr8Var.H0);
                    ssbVar.setBackground(true);
                    String M0 = ag6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = lvb.Xc;
                    ssbVar.setText(pl.I2(pl.P2(M0, i8, 0, new Runnable(this) { // from class: xr8
                        public final /* synthetic */ my0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            my0 my0Var = this.b;
                            switch (b5) {
                                case 0:
                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131743790, null));
                                    break;
                                default:
                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131746457, null));
                                    break;
                            }
                        }
                    }, null), pl.P2(ag6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: xr8
                        public final /* synthetic */ my0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            my0 my0Var = this.b;
                            switch (b5) {
                                case 0:
                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131743790, null));
                                    break;
                                default:
                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131746457, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = ssbVar;
                }
                view4.setLayoutParams(new ge9(-1, -2));
                zr8Var.T0(i, view4);
                return new dd9(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new pj5(context4);
                } else if (i == 1) {
                    frameLayout = new hsb(context4);
                } else if (i == 2) {
                    bub bubVar = new bub(context4);
                    bubVar.setCanDisable(true);
                    frameLayout = bubVar;
                } else {
                    frameLayout = new tsb(context4);
                }
                frameLayout.setLayoutParams(new ge9(-1, -2));
                return new dd9(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new q95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    o2a o2aVar = new o2a(context5);
                    vla vlaVar = new vla(2, null, context5);
                    o2aVar.a = vlaVar;
                    vlaVar.r.setVisibility(8);
                    o2aVar.addView(vlaVar);
                    frameLayout2 = o2aVar;
                } else {
                    frameLayout2 = new p2a(viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new ge9(-1, -2));
                return new dd9(frameLayout2);
            case 9:
                g3a g3aVar = (g3a) obj;
                return new dd9(new f3a(g3aVar, g3aVar.getContext()));
            case 10:
                ny0 ny0Var = new ny0(((d2b) obj).getContext());
                ny0Var.a = 0;
                return new dd9(ny0Var);
            case 11:
                x7c x7cVar = new x7c((z7c) obj, viewGroup.getContext());
                x7cVar.setLayoutParams(new ge9(-2, -1));
                return new dd9(x7cVar);
            default:
                h4d h4dVar = (h4d) obj;
                return new dd9(new c4d(h4dVar.F, h4dVar.c));
        }
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        switch (this.c) {
            case 9:
                g3a g3aVar = (g3a) this.d;
                ArrayList arrayList = g3aVar.r;
                int b = ue9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((f3a) ue9Var.a).a(((d3a) arrayList.get(b)).a.h == g3aVar.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ my0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ue9 ue9Var, int i) {
    }

    private final void G(ue9 ue9Var, int i) {
    }
}
