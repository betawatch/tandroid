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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ox0 extends k99 {
    public final /* synthetic */ byte c;
    public final Object d;

    public ox0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = na9Var.f;
                return i == 0 || i == 2;
            case 6:
                return na9Var.f == 1;
            case 7:
                int b = na9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = na9Var.f;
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

    public final y57 E(int i) {
        ky9 ky9Var = (ky9) this.d;
        int i2 = ky9Var.w;
        if (i >= i2 && i < ky9Var.x) {
            return (y57) ky9Var.e.get(i - i2);
        }
        int i3 = ky9Var.E;
        if (i < i3 || i >= ky9Var.F) {
            return null;
        }
        return (y57) ky9Var.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((kxa) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // r99
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((mf3) obj).b2.h() ? 3 : 1;
            case 2:
                return ((v94) obj).d.size();
            case 3:
                return ((oi4) obj).f3.size();
            case 4:
                return ((h77) obj).c.size();
            case 5:
                return ((vr7) obj).h;
            case 6:
                return ((on8) obj).a2;
            case 7:
                return 6;
            case 8:
                return ((ky9) obj).r;
            case 9:
                return ((zy9) obj).r.size();
            case 10:
                return ((kxa) obj).N2.length;
            case 11:
                return ((e3c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // r99
    public final long c(int i) {
        tr7 tr7Var;
        switch (this.c) {
            case 5:
                vr7 vr7Var = (vr7) this.d;
                int i2 = vr7Var.E;
                if (i < i2 || i >= vr7Var.F) {
                    int i3 = vr7Var.n;
                    tr7Var = (i < i3 || i >= vr7Var.r) ? null : (tr7) vr7Var.a.get(i - i3);
                } else {
                    tr7Var = (tr7) vr7Var.b.get(i - i2);
                }
                if (tr7Var != null) {
                    return tr7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == vr7Var.y) {
                    return 2L;
                }
                if (i == vr7Var.s) {
                    return 3L;
                }
                if (i == vr7Var.w) {
                    return 4L;
                }
                if (i == vr7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // r99
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((t94) ((v94) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                vr7 vr7Var = (vr7) obj;
                if (i < vr7Var.E || i >= vr7Var.F) {
                    if (i == 0 || i == vr7Var.y) {
                        return 1;
                    }
                    if (i == vr7Var.s) {
                        return 2;
                    }
                    if (i == vr7Var.w || i == vr7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                on8 on8Var = (on8) obj;
                if (i != on8Var.b2) {
                    if (i >= on8Var.c2 && i < on8Var.d2) {
                        return on8Var.b1();
                    }
                    if (i >= on8Var.e2 && i < on8Var.f2) {
                        return 1;
                    }
                    if (i == on8Var.g2) {
                        return 2;
                    }
                    if (i == on8Var.h2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == on8Var.i2) {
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
                ky9 ky9Var = (ky9) obj;
                if (i == ky9Var.s || i == ky9Var.y) {
                    return 0;
                }
                y57 E = E(i);
                return (E == null || !E.I3()) ? 1 : 2;
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        boolean z;
        xy9 xy9Var;
        tr7 tr7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                v94 v94Var = (v94) this.d;
                ArrayList arrayList = v94Var.d;
                if (((t94) arrayList.get(i)).a == 1) {
                    u94 u94Var = (u94) na9Var.a;
                    u94Var.c.setColorFilter(new PorterDuffColorFilter(v94Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    u94Var.c.setImageDrawable(v94Var.getContext().getDrawable(((t94) arrayList.get(i)).b));
                    u94Var.a.setText(((t94) arrayList.get(i)).c);
                    u94Var.b.setText(((t94) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((ni4) na9Var).v.setData((mi4) ((oi4) this.d).f3.get(i));
                break;
            case 4:
                g77 g77Var = (g77) na9Var.a;
                h77 h77Var = (h77) this.d;
                g77Var.a((TLObject) h77Var.c.get(i), ((Integer) h77Var.b.get(i)).intValue(), false);
                break;
            case 5:
                vr7 vr7Var = (vr7) this.d;
                kqb kqbVar = vr7Var.f;
                int i2 = na9Var.f;
                View view = na9Var.a;
                if (i2 == 0) {
                    ur7 ur7Var = (ur7) view;
                    int i3 = vr7Var.E;
                    if (i >= i3 && i < vr7Var.F) {
                        tr7Var = (tr7) vr7Var.b.get(i - i3);
                    }
                    int i4 = vr7Var.n;
                    if (i >= i4 && i < vr7Var.r) {
                        tr7Var = (tr7) vr7Var.a.get(i - i4);
                    }
                    if (tr7Var != null) {
                        boolean z2 = ur7Var.e == tr7Var;
                        boolean z3 = tr7Var == vr7Var.H;
                        boolean z4 = vr7Var.J.get(tr7Var.c) != null;
                        ur7Var.e = tr7Var;
                        ur7Var.a.setText(tr7Var.f);
                        ur7Var.d = i != vr7Var.F - 1;
                        ur7Var.b.a(z3, z2);
                        ur7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    kg5 kg5Var = (kg5) view;
                    if (i != 0) {
                        if (i == vr7Var.y) {
                            kg5Var.setText(sc6.M0(2131743934, null));
                            break;
                        }
                    } else {
                        kg5Var.setText(sc6.M0(2131743856, null));
                        break;
                    }
                } else if (i2 == 2) {
                    o23 o23Var = (o23) view;
                    Drawable drawable = o23Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = o23Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = pqb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    nrb.x(o23Var, drawable, i5, kqbVar, mode);
                    nrb.x(o23Var, drawable2, pqb.k7, kqbVar, mode);
                    in2 in2Var = new in2(drawable, drawable2);
                    o23Var.a.l(sc6.M0(2131743450, null), false);
                    o23Var.b.setImageDrawable(in2Var);
                    o23Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = na9Var.a;
                on8 on8Var = (on8) this.d;
                int i6 = on8Var.e2;
                if (i >= i6 && i < on8Var.f2) {
                    ((bn8) view2).a((xn8) on8Var.S1.get(i - i6), i != on8Var.f2 - 1);
                    break;
                } else if (i >= on8Var.c2 && i < on8Var.d2) {
                    on8Var.c1(view2);
                    break;
                }
                break;
            case 7:
                int i7 = na9Var.f;
                if (i7 != 0) {
                    View view3 = na9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((xnb) view3).setText(i == 5 ? sc6.M0(2131745706, null) : sc6.M0(2131745709, null));
                            break;
                        } else {
                            gpb gpbVar = (gpb) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        gpbVar.c(sc6.M0(2131745716, null), ur9.Z(mkd.g.a()), false, false);
                                        break;
                                    } else {
                                        gpbVar.c(sc6.M0(2131745708, null), ck9.l(new StringBuilder(), ((or9) mkd.f.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = sc6.M0(2131745715, null);
                                    nr9 nr9Var = (nr9) mkd.e.a();
                                    gpbVar.c(M0, nr9Var == nr9.a ? sc6.M0(2131745714, null) : nr9Var == nr9.b ? sc6.M0(2131745712, null) : sc6.M0(2131745713, null), false, true);
                                    break;
                                }
                            } else {
                                gpbVar.c(sc6.M0(2131745705, null), ck9.l(new StringBuilder(), ((rr9) mkd.d.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = sc6.M0(2131745710, null);
                        im0 im0Var = mkd.h;
                        im0Var.a();
                        ((lnb) view3).f(M02, im0Var.d, false);
                        break;
                    }
                } else {
                    ((kg5) na9Var.a).setText(i == 0 ? sc6.M0(2131745707, null) : sc6.M0(2131745711, null));
                    break;
                }
            case 8:
                ky9 ky9Var = (ky9) this.d;
                nh4 nh4Var = ky9Var.K;
                int i8 = na9Var.f;
                View view4 = na9Var.a;
                if (i8 != 0) {
                    y57 E = E(i);
                    if (E != null) {
                        boolean z5 = ky9Var.J.u() && i >= ky9Var.w && i < ky9Var.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                iha ihaVar = (iha) view4;
                                int e1 = ihaVar.getMessage() == null ? 0 : ihaVar.getMessage().e1();
                                ihaVar.f(E, true);
                                int e12 = ihaVar.getMessage().e1();
                                nh4Var.a = y57.B0(ihaVar.getMessage().k);
                                nh4Var.b = e12;
                                ihaVar.e(ky9Var.J.d(nh4Var), e1 == E.e1());
                                z = e1 == E.e1();
                                if (ihaVar.e0 != z5) {
                                    ihaVar.e0 = z5;
                                    if (!z) {
                                        ihaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    ihaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            hy9 hy9Var = (hy9) view4;
                            nrb.h(pqb.d6, null, hy9Var);
                            mha mhaVar = hy9Var.a;
                            int e13 = mhaVar.getMessage() == null ? 0 : mhaVar.getMessage().e1();
                            mhaVar.c(E, true);
                            int e14 = mhaVar.getMessage().e1();
                            nh4Var.a = y57.B0(mhaVar.getMessage().k);
                            nh4Var.b = e14;
                            mhaVar.b(ky9Var.J.d(nh4Var), e13 == E.e1());
                            z = e13 == E.e1();
                            if (mhaVar.P != z5) {
                                mhaVar.P = z5;
                                if (!z) {
                                    mhaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                mhaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    m65 m65Var = (m65) view4;
                    if (i != ky9Var.s) {
                        if (i == ky9Var.y) {
                            m65Var.b(sc6.M0(2131746081, null), sc6.M0(2131745215, null), new up8(this, (byte) 15));
                            break;
                        }
                    } else {
                        String M03 = sc6.M0(2131751301, null);
                        boolean equals = m65Var.getText().equals(M03);
                        boolean z6 = ky9Var.I;
                        if (!equals) {
                            m65Var.b(M03, z6 ? sc6.M0(2131747152, null) : sc6.M0(2131745772, null), new jy9(this));
                            break;
                        } else {
                            String M04 = z6 ? sc6.M0(2131747152, null) : sc6.M0(2131745772, null);
                            boolean z7 = ky9Var.I;
                            ri riVar = m65Var.b;
                            riVar.c(M04, true, z7);
                            riVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = na9Var.a;
                zy9 zy9Var = (zy9) this.d;
                ArrayList arrayList2 = zy9Var.r;
                if (i >= 0 && i < arrayList2.size()) {
                    wy9 wy9Var = (wy9) arrayList2.get(i);
                    yy9 yy9Var = (yy9) view5;
                    e79 e79Var = yy9Var.d;
                    boolean z8 = e79Var == null || !e79Var.equals(wy9Var.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = wy9Var.a.g();
                        tL_reactionCount.count = wy9Var.b;
                        zy9 zy9Var2 = yy9Var.s;
                        xy9 xy9Var2 = new xy9(yy9Var, zy9Var2.a, yy9Var, tL_reactionCount, zy9Var2.c);
                        yy9Var.a = xy9Var2;
                        xy9Var2.E.d(gl.M(29.0f), gl.M(100.0f));
                        xy9Var = yy9Var.a;
                        xy9Var.p = true;
                        xy9Var.R = true;
                    } else {
                        xy9Var = yy9Var.a;
                        xy9Var.v = wy9Var.b;
                    }
                    yy9Var.d = wy9Var.a;
                    if (!z8) {
                        xy9Var.e = xy9Var.z;
                    }
                    xy9Var.z = gl.M(44.33f);
                    yy9Var.a.t = !TextUtils.isEmpty(wy9Var.c);
                    xy9 xy9Var3 = yy9Var.a;
                    boolean z9 = xy9Var3.t;
                    gn gnVar = xy9Var3.F;
                    if (z9) {
                        gnVar.t(yv3.m(wy9Var.c, gnVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (gnVar != null) {
                        gnVar.t("", !z8, true);
                    }
                    yy9Var.a.getClass();
                    yy9Var.a.E.c(wy9Var.b, !z8);
                    xy9 xy9Var4 = yy9Var.a;
                    if (xy9Var4.E != null && (xy9Var4.v > 0 || xy9Var4.t)) {
                        float f = xy9Var4.z;
                        float M = gl.M(yy9Var.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        xy9 xy9Var5 = yy9Var.a;
                        xy9Var4.z = (int) (M + xy9Var5.F.d + f);
                        xy9Var4 = xy9Var5;
                    }
                    if (z8) {
                        xy9Var4.e = xy9Var4.z;
                    }
                    xy9Var4.A = gl.M(28.0f);
                    xy9 xy9Var6 = yy9Var.a;
                    xy9Var6.o = yy9Var.e;
                    if (yy9Var.r) {
                        xy9Var6.a();
                    }
                    if (!z8) {
                        yy9Var.requestLayout();
                    }
                    ((yy9) view5).a(wy9Var.a.h == zy9Var.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((kxa) this.d).N2;
                int length = (iArr.length - 1) - i;
                px0 px0Var = (px0) na9Var.a;
                int i9 = iArr[length];
                if (px0Var.a != i9) {
                    px0Var.a = i9;
                    px0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                c3c c3cVar = (c3c) na9Var.a;
                b3c b3cVar = (b3c) ((e3c) this.d).U.get(i);
                e3c e3cVar = c3cVar.s;
                de0 de0Var = c3cVar.a;
                b3c b3cVar2 = c3cVar.e;
                z = b3cVar2 != null && b3cVar2.a == b3cVar.a && Objects.equals(b3cVar2.b, b3cVar.b);
                if (e3cVar.a0 >= 1.0f && e3cVar.k0 == null) {
                    c3cVar.setScaleX(1.0f);
                    c3cVar.setScaleY(1.0f);
                    c3cVar.setAlpha(1.0f);
                }
                c3cVar.e = b3cVar;
                if (!z) {
                    de0Var.setAnimatedEmojiDrawable(null);
                    c3cVar.h = null;
                    c3cVar.n = 0;
                    if (b3cVar.a != 0) {
                        c3cVar.f = null;
                        de0Var.setVisibility(0);
                        vl vlVar = new vl(3, e3cVar.a, b3cVar.a);
                        c3cVar.h = vlVar;
                        de0Var.setAnimatedEmojiDrawable(vlVar);
                    } else {
                        c3cVar.f = sc6.M0(b3cVar.b.booleanValue() ? 2131743638 : 2131743637, null);
                        de0Var.setVisibility(8);
                    }
                    c3cVar.setContentDescription(c3cVar.f);
                }
                c3cVar.a(z);
                c3cVar.requestLayout();
                c3cVar.invalidate();
                break;
            default:
                ((tyc) na9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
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
                return new v89(((qx0) obj).S1);
            case 1:
                mf3 mf3Var = (mf3) obj;
                if (i == 0) {
                    view = mf3Var.Y1;
                } else if (i == 2) {
                    View view5 = mf3Var.Z1;
                    z99 z99Var = new z99(-1, -2);
                    int i2 = mf3Var.u0;
                    ((ViewGroup.MarginLayoutParams) z99Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) z99Var).rightMargin = i2;
                    view5.setLayoutParams(z99Var);
                    view = view5;
                } else {
                    xnb xnbVar = new xnb(viewGroup.getContext());
                    xnbVar.setFixedSize(12);
                    int i3 = pqb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(pqb.w0(null, i3, false));
                    nrb.x(xnbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    in2 in2Var = new in2(colorDrawable, pqb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, pqb.b7));
                    in2Var.x = true;
                    xnbVar.setBackgroundDrawable(in2Var);
                    view = xnbVar;
                }
                return new v89(view);
            case 2:
                v94 v94Var = (v94) obj;
                kqb kqbVar = v94Var.a;
                if (i == 0) {
                    view2 = new s94(v94Var, v94Var.getContext());
                } else if (i == 2) {
                    view2 = new wk4(v94Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = v94Var.getContext();
                    u94 u94Var = new u94(context);
                    ImageView imageView = new ImageView(context);
                    u94Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    u94Var.addView(imageView, que.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    u94Var.a = textView;
                    textView.setTypeface(gl.o());
                    nrb.X(textView, pqb.G6, kqbVar);
                    textView.setTextSize(1, 14.0f);
                    u94Var.addView(textView, que.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    u94Var.b = textView2;
                    nrb.X(textView2, pqb.y6, kqbVar);
                    textView2.setTextSize(1, 14.0f);
                    u94Var.addView(textView2, que.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = u94Var;
                }
                return uv6.h(view2, view2, -1, -2);
            case 3:
                li4 li4Var = new li4(viewGroup.getContext(), ((oi4) obj).o2);
                ni4 ni4Var = new ni4(li4Var);
                ni4Var.v = li4Var;
                li4Var.setLayoutParams(new z99(-2, gl.M(30.0f)));
                return ni4Var;
            case 4:
                g77 g77Var = new g77(viewGroup.getContext());
                g77Var.setLayoutParams(new z99(-1, gl.M(50.0f)));
                return new v89(g77Var);
            case 5:
                kqb kqbVar2 = ((vr7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    ur7 ur7Var = new ur7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    ur7Var.b = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    nrb.O(radioButton, pqb.g7, pqb.h7, kqbVar2);
                    boolean z = sc6.a0;
                    ur7Var.addView(radioButton, que.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    xg2 xg2Var = new xg2(24, kqbVar2, context2);
                    ur7Var.c = xg2Var;
                    int i4 = pqb.d6;
                    xg2Var.b(-1, i4, pqb.k7);
                    xg2Var.setDrawUnchecked(false);
                    xg2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = sc6.a0;
                    ur7Var.addView(xg2Var, que.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    xg2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    ur7Var.a = textView3;
                    nrb.X(textView3, pqb.G6, kqbVar2);
                    km8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((sc6.a0 ? 5 : 3) | 16);
                    boolean z3 = sc6.a0;
                    ur7Var.addView(textView3, que.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    nrb.h(i4, kqbVar2, ur7Var);
                    view3 = ur7Var;
                } else if (i == 2) {
                    o23 o23Var = new o23(70, kqbVar2, context2);
                    o23Var.d = (byte) 61;
                    nrb.h(pqb.d6, kqbVar2, o23Var);
                    view3 = o23Var;
                } else if (i != 3) {
                    kg5 kg5Var = new kg5(context2, kqbVar2);
                    nrb.h(pqb.d6, kqbVar2, kg5Var);
                    view3 = kg5Var;
                } else {
                    view3 = new efa(context2, (ck9) null);
                }
                return uv6.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                on8 on8Var = (on8) obj;
                View d1 = on8Var.d1(context3, i);
                if (d1 != null) {
                    return uv6.h(d1, d1, -1, -2);
                }
                if (i == 0) {
                    drb drbVar = new drb((byte) 10, context3, this);
                    on8Var.n2 = drbVar;
                    drbVar.setOrientation(1);
                    View view6 = on8Var.w2;
                    if (view6 == null) {
                        on8Var.m2 = new r94(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = pqb.Dk;
                        canvas.drawColor(en2.f(0.5f, pqb.v0(i5, on8Var.J0), pqb.v0(pqb.h5, on8Var.J0)));
                        on8Var.m2.setBackgroundBitmap(createBitmap);
                        vt4 vt4Var = on8Var.m2.b;
                        vt4Var.z = i5;
                        vt4Var.A = pqb.Ck;
                        vt4Var.b();
                        drbVar.addView(on8Var.m2, que.r(ep7.p2, ep7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) on8Var.w2.getParent()).removeView(on8Var.w2);
                        }
                        on8Var.a1(drbVar);
                    }
                    if (on8Var.I2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        on8Var.I2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = on8Var.p2;
                        new PorterDuffColorFilter(num == null ? pqb.v0(pqb.v6, on8Var.J0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        on8Var.J2 = new s76[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            on8Var.J2[i6] = new c21(context3, on8Var.J0, (byte) 5);
                            on8Var.J2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            on8Var.J2[i6].setTextSize(1, 16.0f);
                            on8Var.J2[i6].setTypeface(gl.o());
                            on8Var.J2[i6].setGravity(1);
                            nrb.X(on8Var.J2[i6], pqb.G6, on8Var.J0);
                            nrb.G(on8Var.J2[i6], pqb.J6, on8Var.J0);
                            on8Var.I2.addView(on8Var.J2[i6], que.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (on8Var.I2.getParent() != null) {
                        ((ViewGroup) on8Var.I2.getParent()).removeView(on8Var.I2);
                    }
                    drbVar.addView(on8Var.I2, que.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (on8Var.K2 == null) {
                        s76 s76Var = new s76(on8Var.getContext(), on8Var.J0);
                        on8Var.K2 = s76Var;
                        s76Var.setTextSize(1, 14.0f);
                        on8Var.K2.setGravity(1);
                        nrb.X(on8Var.K2, pqb.G6, on8Var.J0);
                        nrb.G(on8Var.K2, pqb.J6, on8Var.J0);
                    }
                    if (on8Var.K2.getParent() != null) {
                        ((ViewGroup) on8Var.K2.getParent()).removeView(on8Var.K2);
                    }
                    drbVar.addView(on8Var.K2, que.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    on8Var.f1(false);
                    on8Var.l2 = new ub(context3, b2);
                    f36 f36Var = new f36((byte) 14, context3, this);
                    f36Var.setClipChildren(false);
                    f36Var.addView(on8Var.l2);
                    f36Var.addView(drbVar);
                    r94 r94Var = on8Var.m2;
                    view4 = f36Var;
                    if (r94Var != null) {
                        r94Var.setStarParticlesView(on8Var.l2);
                        view4 = f36Var;
                    }
                } else if (i == 2) {
                    int i7 = pqb.a7;
                    efa efaVar = new efa(context3, pqb.v0(i7, on8Var.J0), 0);
                    nrb.h(i7, on8Var.J0, efaVar);
                    view4 = efaVar;
                } else if (i == 3) {
                    view4 = new z62(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new nn8(this, context3, on8Var.J0);
                } else {
                    wnb wnbVar = new wnb(context3, on8Var.J0);
                    wnbVar.setBackground(true);
                    String M0 = sc6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = pqb.Xc;
                    wnbVar.setText(gl.H2(gl.O2(M0, i8, 0, new Runnable(this) { // from class: mn8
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
                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131743841, null));
                                    break;
                                default:
                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131746502, null));
                                    break;
                            }
                        }
                    }, null), gl.O2(sc6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: mn8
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
                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131743841, null));
                                    break;
                                default:
                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131746502, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = wnbVar;
                }
                view4.setLayoutParams(new z99(-1, -2));
                on8Var.Z0(i, view4);
                return new v89(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new kg5(context4);
                } else if (i == 1) {
                    frameLayout = new lnb(context4);
                } else if (i == 2) {
                    gpb gpbVar = new gpb(context4);
                    gpbVar.setCanDisable(true);
                    frameLayout = gpbVar;
                } else {
                    frameLayout = new xnb(context4);
                }
                frameLayout.setLayoutParams(new z99(-1, -2));
                return new v89(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new m65(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    hy9 hy9Var = new hy9(context5);
                    mha mhaVar = new mha(2, null, context5);
                    hy9Var.a = mhaVar;
                    mhaVar.r.setVisibility(8);
                    hy9Var.addView(mhaVar);
                    frameLayout2 = hy9Var;
                } else {
                    frameLayout2 = new iy9(viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new z99(-1, -2));
                return new v89(frameLayout2);
            case 9:
                zy9 zy9Var = (zy9) obj;
                return new v89(new yy9(zy9Var, zy9Var.getContext()));
            case 10:
                px0 px0Var = new px0(((kxa) obj).getContext());
                px0Var.a = 0;
                return new v89(px0Var);
            case 11:
                c3c c3cVar = new c3c((e3c) obj, viewGroup.getContext());
                c3cVar.setLayoutParams(new z99(-2, -1));
                return new v89(c3cVar);
            default:
                yyc yycVar = (yyc) obj;
                return new v89(new tyc(yycVar.F, yycVar.c));
        }
    }

    @Override // r99
    public final void y(na9 na9Var) {
        switch (this.c) {
            case 9:
                zy9 zy9Var = (zy9) this.d;
                ArrayList arrayList = zy9Var.r;
                int b = na9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((yy9) na9Var.a).a(((wy9) arrayList.get(b)).a.h == zy9Var.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ox0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(na9 na9Var, int i) {
    }

    private final void G(na9 na9Var, int i) {
    }
}
