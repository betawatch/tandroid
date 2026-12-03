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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class my0 extends lc9 {
    public final /* synthetic */ byte c;
    public final Object d;

    public my0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = pd9Var.f;
                return i == 0 || i == 2;
            case 6:
                return pd9Var.f == 1;
            case 7:
                int b = pd9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = pd9Var.f;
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

    public final u87 E(int i) {
        l1a l1aVar = (l1a) this.d;
        int i2 = l1aVar.w;
        if (i >= i2 && i < l1aVar.x) {
            return (u87) l1aVar.e.get(i - i2);
        }
        int i3 = l1aVar.E;
        if (i < i3 || i >= l1aVar.F) {
            return null;
        }
        return (u87) l1aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((q0b) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // sc9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((ch3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((nb4) obj).d.size();
            case 3:
                return ((mk4) obj).f3.size();
            case 4:
                return ((ea7) obj).c.size();
            case 5:
                return ((yu7) obj).h;
            case 6:
                return ((qq8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((l1a) obj).r;
            case 9:
                return ((a2a) obj).r.size();
            case 10:
                return ((q0b) obj).J2.length;
            case 11:
                return ((l6c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // sc9
    public final long c(int i) {
        wu7 wu7Var;
        switch (this.c) {
            case 5:
                yu7 yu7Var = (yu7) this.d;
                int i2 = yu7Var.E;
                if (i < i2 || i >= yu7Var.F) {
                    int i3 = yu7Var.n;
                    wu7Var = (i < i3 || i >= yu7Var.r) ? null : (wu7) yu7Var.a.get(i - i3);
                } else {
                    wu7Var = (wu7) yu7Var.b.get(i - i2);
                }
                if (wu7Var != null) {
                    return wu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == yu7Var.y) {
                    return 2L;
                }
                if (i == yu7Var.s) {
                    return 3L;
                }
                if (i == yu7Var.w) {
                    return 4L;
                }
                if (i == yu7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // sc9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((lb4) ((nb4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                yu7 yu7Var = (yu7) obj;
                if (i < yu7Var.E || i >= yu7Var.F) {
                    if (i == 0 || i == yu7Var.y) {
                        return 1;
                    }
                    if (i == yu7Var.s) {
                        return 2;
                    }
                    if (i == yu7Var.w || i == yu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                qq8 qq8Var = (qq8) obj;
                if (i != qq8Var.X1) {
                    if (i >= qq8Var.Y1 && i < qq8Var.Z1) {
                        return qq8Var.V0();
                    }
                    if (i >= qq8Var.a2 && i < qq8Var.b2) {
                        return 1;
                    }
                    if (i == qq8Var.c2) {
                        return 2;
                    }
                    if (i == qq8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == qq8Var.e2) {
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
                l1a l1aVar = (l1a) obj;
                if (i == l1aVar.s || i == l1aVar.y) {
                    return 0;
                }
                u87 E = E(i);
                return (E == null || !E.J3()) ? 1 : 2;
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        y1a y1aVar;
        wu7 wu7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                nb4 nb4Var = (nb4) this.d;
                ArrayList arrayList = nb4Var.d;
                if (((lb4) arrayList.get(i)).a == 1) {
                    mb4 mb4Var = (mb4) pd9Var.a;
                    mb4Var.c.setColorFilter(new PorterDuffColorFilter(nb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    mb4Var.c.setImageDrawable(nb4Var.getContext().getDrawable(((lb4) arrayList.get(i)).b));
                    mb4Var.a.setText(((lb4) arrayList.get(i)).c);
                    mb4Var.b.setText(((lb4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((lk4) pd9Var).v.setData((kk4) ((mk4) this.d).f3.get(i));
                break;
            case 4:
                da7 da7Var = (da7) pd9Var.a;
                ea7 ea7Var = (ea7) this.d;
                da7Var.a((TLObject) ea7Var.c.get(i), ((Integer) ea7Var.b.get(i)).intValue(), false);
                break;
            case 5:
                yu7 yu7Var = (yu7) this.d;
                stb stbVar = yu7Var.f;
                int i2 = pd9Var.f;
                View view = pd9Var.a;
                if (i2 == 0) {
                    xu7 xu7Var = (xu7) view;
                    int i3 = yu7Var.E;
                    if (i >= i3 && i < yu7Var.F) {
                        wu7Var = (wu7) yu7Var.b.get(i - i3);
                    }
                    int i4 = yu7Var.n;
                    if (i >= i4 && i < yu7Var.r) {
                        wu7Var = (wu7) yu7Var.a.get(i - i4);
                    }
                    if (wu7Var != null) {
                        boolean z2 = xu7Var.e == wu7Var;
                        boolean z3 = wu7Var == yu7Var.H;
                        boolean z4 = yu7Var.J.get(wu7Var.c) != null;
                        xu7Var.e = wu7Var;
                        xu7Var.a.setText(wu7Var.f);
                        xu7Var.d = i != yu7Var.F - 1;
                        xu7Var.b.a(z3, z2);
                        xu7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    hj5 hj5Var = (hj5) view;
                    if (i != 0) {
                        if (i == yu7Var.y) {
                            hj5Var.setText(qf6.M0(2131743926, null));
                            break;
                        }
                    } else {
                        hj5Var.setText(qf6.M0(2131743848, null));
                        break;
                    }
                } else if (i2 == 2) {
                    d43 d43Var = (d43) view;
                    Drawable drawable = d43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = d43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = wtb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    uub.x(d43Var, drawable, i5, stbVar, mode);
                    uub.x(d43Var, drawable2, wtb.k7, stbVar, mode);
                    qo2 qo2Var = new qo2(drawable, drawable2);
                    d43Var.a.l(qf6.M0(2131743442, null), false);
                    d43Var.b.setImageDrawable(qo2Var);
                    d43Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = pd9Var.a;
                qq8 qq8Var = (qq8) this.d;
                int i6 = qq8Var.a2;
                if (i >= i6 && i < qq8Var.b2) {
                    ((eq8) view2).a((zq8) qq8Var.O1.get(i - i6), i != qq8Var.b2 - 1);
                    break;
                } else if (i >= qq8Var.Y1 && i < qq8Var.Z1) {
                    qq8Var.W0(view2);
                    break;
                }
                break;
            case 7:
                int i7 = pd9Var.f;
                if (i7 != 0) {
                    View view3 = pd9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((grb) view3).setText(i == 5 ? qf6.M0(2131745699, null) : qf6.M0(2131745702, null));
                            break;
                        } else {
                            osb osbVar = (osb) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        osbVar.c(qf6.M0(2131745709, null), uu9.b0(kod.g.a()), false, false);
                                        break;
                                    } else {
                                        osbVar.c(qf6.M0(2131745701, null), ep9.k(new StringBuilder(), ((ou9) kod.f.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = qf6.M0(2131745708, null);
                                    nu9 nu9Var = (nu9) kod.e.a();
                                    osbVar.c(M0, nu9Var == nu9.a ? qf6.M0(2131745707, null) : nu9Var == nu9.b ? qf6.M0(2131745705, null) : qf6.M0(2131745706, null), false, true);
                                    break;
                                }
                            } else {
                                osbVar.c(qf6.M0(2131745698, null), ep9.k(new StringBuilder(), ((ru9) kod.d.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = qf6.M0(2131745703, null);
                        gn0 gn0Var = kod.h;
                        gn0Var.a();
                        ((uqb) view3).f(M02, gn0Var.d, false);
                        break;
                    }
                } else {
                    ((hj5) pd9Var.a).setText(i == 0 ? qf6.M0(2131745700, null) : qf6.M0(2131745704, null));
                    break;
                }
            case 8:
                l1a l1aVar = (l1a) this.d;
                mj4 mj4Var = l1aVar.K;
                int i8 = pd9Var.f;
                View view4 = pd9Var.a;
                if (i8 != 0) {
                    u87 E = E(i);
                    if (E != null) {
                        boolean z5 = l1aVar.J.x0() && i >= l1aVar.w && i < l1aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                kka kkaVar = (kka) view4;
                                int f1 = kkaVar.getMessage() == null ? 0 : kkaVar.getMessage().f1();
                                kkaVar.f(E, true);
                                int f12 = kkaVar.getMessage().f1();
                                mj4Var.a = u87.B0(kkaVar.getMessage().k);
                                mj4Var.b = f12;
                                kkaVar.e(l1aVar.J.f(mj4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (kkaVar.e0 != z5) {
                                    kkaVar.e0 = z5;
                                    if (!z) {
                                        kkaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    kkaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            i1a i1aVar = (i1a) view4;
                            uub.h(wtb.d6, null, i1aVar);
                            oka okaVar = i1aVar.a;
                            int f13 = okaVar.getMessage() == null ? 0 : okaVar.getMessage().f1();
                            okaVar.c(E, true);
                            int f14 = okaVar.getMessage().f1();
                            mj4Var.a = u87.B0(okaVar.getMessage().k);
                            mj4Var.b = f14;
                            okaVar.b(l1aVar.J.f(mj4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (okaVar.P != z5) {
                                okaVar.P = z5;
                                if (!z) {
                                    okaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                okaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    i95 i95Var = (i95) view4;
                    if (i != l1aVar.s) {
                        if (i == l1aVar.y) {
                            i95Var.b(qf6.M0(2131746076, null), qf6.M0(2131745208, null), new xs8(this, (byte) 15));
                            break;
                        }
                    } else {
                        String M03 = qf6.M0(2131751301, null);
                        boolean equals = i95Var.getText().equals(M03);
                        boolean z6 = l1aVar.I;
                        if (!equals) {
                            i95Var.b(M03, z6 ? qf6.M0(2131747147, null) : qf6.M0(2131745765, null), new k1a(this));
                            break;
                        } else {
                            String M04 = z6 ? qf6.M0(2131747147, null) : qf6.M0(2131745765, null);
                            boolean z7 = l1aVar.I;
                            aj ajVar = i95Var.b;
                            ajVar.c(M04, true, z7);
                            ajVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = pd9Var.a;
                a2a a2aVar = (a2a) this.d;
                ArrayList arrayList2 = a2aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    x1a x1aVar = (x1a) arrayList2.get(i);
                    z1a z1aVar = (z1a) view5;
                    ga9 ga9Var = z1aVar.d;
                    boolean z8 = ga9Var == null || !ga9Var.equals(x1aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = x1aVar.a.g();
                        tL_reactionCount.count = x1aVar.b;
                        a2a a2aVar2 = z1aVar.s;
                        y1a y1aVar2 = new y1a(z1aVar, a2aVar2.a, z1aVar, tL_reactionCount, a2aVar2.c);
                        z1aVar.a = y1aVar2;
                        y1aVar2.E.d(pl.M(29.0f), pl.M(100.0f));
                        y1aVar = z1aVar.a;
                        y1aVar.p = true;
                        y1aVar.R = true;
                    } else {
                        y1aVar = z1aVar.a;
                        y1aVar.v = x1aVar.b;
                    }
                    z1aVar.d = x1aVar.a;
                    if (!z8) {
                        y1aVar.e = y1aVar.z;
                    }
                    y1aVar.z = pl.M(44.33f);
                    z1aVar.a.t = !TextUtils.isEmpty(x1aVar.c);
                    y1a y1aVar3 = z1aVar.a;
                    boolean z9 = y1aVar3.t;
                    un unVar = y1aVar3.F;
                    if (z9) {
                        unVar.t(tx3.m(x1aVar.c, unVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (unVar != null) {
                        unVar.t("", !z8, true);
                    }
                    z1aVar.a.getClass();
                    z1aVar.a.E.c(x1aVar.b, !z8);
                    y1a y1aVar4 = z1aVar.a;
                    if (y1aVar4.E != null && (y1aVar4.v > 0 || y1aVar4.t)) {
                        float f = y1aVar4.z;
                        float M = pl.M(z1aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        y1a y1aVar5 = z1aVar.a;
                        y1aVar4.z = (int) (M + y1aVar5.F.d + f);
                        y1aVar4 = y1aVar5;
                    }
                    if (z8) {
                        y1aVar4.e = y1aVar4.z;
                    }
                    y1aVar4.A = pl.M(28.0f);
                    y1a y1aVar6 = z1aVar.a;
                    y1aVar6.o = z1aVar.e;
                    if (z1aVar.r) {
                        y1aVar6.a();
                    }
                    if (!z8) {
                        z1aVar.requestLayout();
                    }
                    ((z1a) view5).a(x1aVar.a.h == a2aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((q0b) this.d).J2;
                int length = (iArr.length - 1) - i;
                ny0 ny0Var = (ny0) pd9Var.a;
                int i9 = iArr[length];
                if (ny0Var.a != i9) {
                    ny0Var.a = i9;
                    ny0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                j6c j6cVar = (j6c) pd9Var.a;
                i6c i6cVar = (i6c) ((l6c) this.d).U.get(i);
                l6c l6cVar = j6cVar.s;
                bf0 bf0Var = j6cVar.a;
                i6c i6cVar2 = j6cVar.e;
                z = i6cVar2 != null && i6cVar2.a == i6cVar.a && Objects.equals(i6cVar2.b, i6cVar.b);
                if (l6cVar.a0 >= 1.0f && l6cVar.k0 == null) {
                    j6cVar.setScaleX(1.0f);
                    j6cVar.setScaleY(1.0f);
                    j6cVar.setAlpha(1.0f);
                }
                j6cVar.e = i6cVar;
                if (!z) {
                    bf0Var.setAnimatedEmojiDrawable(null);
                    j6cVar.h = null;
                    j6cVar.n = 0;
                    if (i6cVar.a != 0) {
                        j6cVar.f = null;
                        bf0Var.setVisibility(0);
                        em emVar = new em(3, l6cVar.a, i6cVar.a);
                        j6cVar.h = emVar;
                        bf0Var.setAnimatedEmojiDrawable(emVar);
                    } else {
                        j6cVar.f = qf6.M0(i6cVar.b.booleanValue() ? 2131743630 : 2131743629, null);
                        bf0Var.setVisibility(8);
                    }
                    j6cVar.setContentDescription(j6cVar.f);
                }
                j6cVar.a(z);
                j6cVar.requestLayout();
                j6cVar.invalidate();
                break;
            default:
                ((n2d) pd9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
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
                return new wb9(((oy0) obj).O1);
            case 1:
                ch3 ch3Var = (ch3) obj;
                if (i == 0) {
                    view = ch3Var.U1;
                } else if (i == 2) {
                    View view5 = ch3Var.V1;
                    bd9 bd9Var = new bd9(-1, -2);
                    int i2 = ch3Var.s0;
                    ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin = i2;
                    view5.setLayoutParams(bd9Var);
                    view = view5;
                } else {
                    grb grbVar = new grb(viewGroup.getContext());
                    grbVar.setFixedSize(12);
                    int i3 = wtb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(wtb.w0(null, i3, false));
                    uub.x(grbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    qo2 qo2Var = new qo2(colorDrawable, wtb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, wtb.b7));
                    qo2Var.x = true;
                    grbVar.setBackgroundDrawable(qo2Var);
                    view = grbVar;
                }
                return new wb9(view);
            case 2:
                nb4 nb4Var = (nb4) obj;
                stb stbVar = nb4Var.a;
                if (i == 0) {
                    view2 = new kb4(nb4Var, nb4Var.getContext());
                } else if (i == 2) {
                    view2 = new tm4(nb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = nb4Var.getContext();
                    mb4 mb4Var = new mb4(context);
                    ImageView imageView = new ImageView(context);
                    mb4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    mb4Var.addView(imageView, sye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    mb4Var.a = textView;
                    textView.setTypeface(pl.o());
                    uub.X(textView, wtb.G6, stbVar);
                    textView.setTextSize(1, 14.0f);
                    mb4Var.addView(textView, sye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    mb4Var.b = textView2;
                    uub.X(textView2, wtb.y6, stbVar);
                    textView2.setTextSize(1, 14.0f);
                    mb4Var.addView(textView2, sye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = mb4Var;
                }
                return x07.h(view2, view2, -1, -2);
            case 3:
                jk4 jk4Var = new jk4(viewGroup.getContext(), ((mk4) obj).o2);
                lk4 lk4Var = new lk4(jk4Var);
                lk4Var.v = jk4Var;
                jk4Var.setLayoutParams(new bd9(-2, pl.M(30.0f)));
                return lk4Var;
            case 4:
                da7 da7Var = new da7(viewGroup.getContext());
                da7Var.setLayoutParams(new bd9(-1, pl.M(50.0f)));
                return new wb9(da7Var);
            case 5:
                stb stbVar2 = ((yu7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    xu7 xu7Var = new xu7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    xu7Var.b = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, stbVar2);
                    boolean z = qf6.a0;
                    xu7Var.addView(radioButton, sye.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    ei2 ei2Var = new ei2(24, stbVar2, context2);
                    xu7Var.c = ei2Var;
                    int i4 = wtb.d6;
                    ei2Var.b(-1, i4, wtb.k7);
                    ei2Var.setDrawUnchecked(false);
                    ei2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = qf6.a0;
                    xu7Var.addView(ei2Var, sye.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    ei2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    xu7Var.a = textView3;
                    uub.X(textView3, wtb.G6, stbVar2);
                    op8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((qf6.a0 ? 5 : 3) | 16);
                    boolean z3 = qf6.a0;
                    xu7Var.addView(textView3, sye.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    uub.h(i4, stbVar2, xu7Var);
                    view3 = xu7Var;
                } else if (i == 2) {
                    d43 d43Var = new d43(70, stbVar2, context2);
                    d43Var.d = (byte) 61;
                    uub.h(wtb.d6, stbVar2, d43Var);
                    view3 = d43Var;
                } else if (i != 3) {
                    hj5 hj5Var = new hj5(context2, stbVar2);
                    uub.h(wtb.d6, stbVar2, hj5Var);
                    view3 = hj5Var;
                } else {
                    view3 = new fia(context2, (ep9) null);
                }
                return x07.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                qq8 qq8Var = (qq8) obj;
                View X0 = qq8Var.X0(context3, i);
                if (X0 != null) {
                    return x07.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    kub kubVar = new kub((byte) 10, context3, this);
                    qq8Var.j2 = kubVar;
                    kubVar.setOrientation(1);
                    View view6 = qq8Var.s2;
                    if (view6 == null) {
                        qq8Var.i2 = new jb4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = wtb.Dk;
                        canvas.drawColor(mo2.f(0.5f, wtb.v0(i5, qq8Var.H0), wtb.v0(wtb.h5, qq8Var.H0)));
                        qq8Var.i2.setBackgroundBitmap(createBitmap);
                        rv4 rv4Var = qq8Var.i2.b;
                        rv4Var.z = i5;
                        rv4Var.A = wtb.Ck;
                        rv4Var.b();
                        kubVar.addView(qq8Var.i2, sye.r(es7.p2, es7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) qq8Var.s2.getParent()).removeView(qq8Var.s2);
                        }
                        qq8Var.U0(kubVar);
                    }
                    if (qq8Var.E2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        qq8Var.E2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = qq8Var.l2;
                        new PorterDuffColorFilter(num == null ? wtb.v0(wtb.v6, qq8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        qq8Var.F2 = new oa6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            qq8Var.F2[i6] = new a31(context3, qq8Var.H0, (byte) 5);
                            qq8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            qq8Var.F2[i6].setTextSize(1, 16.0f);
                            qq8Var.F2[i6].setTypeface(pl.o());
                            qq8Var.F2[i6].setGravity(1);
                            uub.X(qq8Var.F2[i6], wtb.G6, qq8Var.H0);
                            uub.G(qq8Var.F2[i6], wtb.J6, qq8Var.H0);
                            qq8Var.E2.addView(qq8Var.F2[i6], sye.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (qq8Var.E2.getParent() != null) {
                        ((ViewGroup) qq8Var.E2.getParent()).removeView(qq8Var.E2);
                    }
                    kubVar.addView(qq8Var.E2, sye.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (qq8Var.G2 == null) {
                        oa6 oa6Var = new oa6(qq8Var.getContext(), qq8Var.H0);
                        qq8Var.G2 = oa6Var;
                        oa6Var.setTextSize(1, 14.0f);
                        qq8Var.G2.setGravity(1);
                        uub.X(qq8Var.G2, wtb.G6, qq8Var.H0);
                        uub.G(qq8Var.G2, wtb.J6, qq8Var.H0);
                    }
                    if (qq8Var.G2.getParent() != null) {
                        ((ViewGroup) qq8Var.G2.getParent()).removeView(qq8Var.G2);
                    }
                    kubVar.addView(qq8Var.G2, sye.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    qq8Var.Z0(false);
                    qq8Var.h2 = new vb(context3, b2);
                    b66 b66Var = new b66((byte) 14, context3, this);
                    b66Var.setClipChildren(false);
                    b66Var.addView(qq8Var.h2);
                    b66Var.addView(kubVar);
                    jb4 jb4Var = qq8Var.i2;
                    view4 = b66Var;
                    if (jb4Var != null) {
                        jb4Var.setStarParticlesView(qq8Var.h2);
                        view4 = b66Var;
                    }
                } else if (i == 2) {
                    int i7 = wtb.a7;
                    fia fiaVar = new fia(context3, wtb.v0(i7, qq8Var.H0), 0);
                    uub.h(i7, qq8Var.H0, fiaVar);
                    view4 = fiaVar;
                } else if (i == 3) {
                    view4 = new i82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new pq8(this, context3, qq8Var.H0);
                } else {
                    frb frbVar = new frb(context3, qq8Var.H0);
                    frbVar.setBackground(true);
                    String M0 = qf6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = wtb.Xc;
                    frbVar.setText(pl.I2(pl.P2(M0, i8, 0, new Runnable(this) { // from class: oq8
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
                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131743833, null));
                                    break;
                                default:
                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131746497, null));
                                    break;
                            }
                        }
                    }, null), pl.P2(qf6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: oq8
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
                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131743833, null));
                                    break;
                                default:
                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131746497, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = frbVar;
                }
                view4.setLayoutParams(new bd9(-1, -2));
                qq8Var.T0(i, view4);
                return new wb9(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new hj5(context4);
                } else if (i == 1) {
                    frameLayout = new uqb(context4);
                } else if (i == 2) {
                    osb osbVar = new osb(context4);
                    osbVar.setCanDisable(true);
                    frameLayout = osbVar;
                } else {
                    frameLayout = new grb(context4);
                }
                frameLayout.setLayoutParams(new bd9(-1, -2));
                return new wb9(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new i95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    i1a i1aVar = new i1a(context5);
                    oka okaVar = new oka(2, null, context5);
                    i1aVar.a = okaVar;
                    okaVar.r.setVisibility(8);
                    i1aVar.addView(okaVar);
                    frameLayout2 = i1aVar;
                } else {
                    frameLayout2 = new j1a(viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new bd9(-1, -2));
                return new wb9(frameLayout2);
            case 9:
                a2a a2aVar = (a2a) obj;
                return new wb9(new z1a(a2aVar, a2aVar.getContext()));
            case 10:
                ny0 ny0Var = new ny0(((q0b) obj).getContext());
                ny0Var.a = 0;
                return new wb9(ny0Var);
            case 11:
                j6c j6cVar = new j6c((l6c) obj, viewGroup.getContext());
                j6cVar.setLayoutParams(new bd9(-2, -1));
                return new wb9(j6cVar);
            default:
                s2d s2dVar = (s2d) obj;
                return new wb9(new n2d(s2dVar.F, s2dVar.c));
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        switch (this.c) {
            case 9:
                a2a a2aVar = (a2a) this.d;
                ArrayList arrayList = a2aVar.r;
                int b = pd9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((z1a) pd9Var.a).a(((x1a) arrayList.get(b)).a.h == a2aVar.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ my0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(pd9 pd9Var, int i) {
    }

    private final void G(pd9 pd9Var, int i) {
    }
}
