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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ly0 extends kc9 {
    public final /* synthetic */ byte c;
    public final Object d;

    public ly0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = od9Var.f;
                return i == 0 || i == 2;
            case 6:
                return od9Var.f == 1;
            case 7:
                int b = od9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = od9Var.f;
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

    public final s87 E(int i) {
        k1a k1aVar = (k1a) this.d;
        int i2 = k1aVar.w;
        if (i >= i2 && i < k1aVar.x) {
            return (s87) k1aVar.e.get(i - i2);
        }
        int i3 = k1aVar.E;
        if (i < i3 || i >= k1aVar.F) {
            return null;
        }
        return (s87) k1aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((p0b) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // rc9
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
                return ((lk4) obj).f3.size();
            case 4:
                return ((ca7) obj).c.size();
            case 5:
                return ((xu7) obj).h;
            case 6:
                return ((pq8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((k1a) obj).r;
            case 9:
                return ((z1a) obj).r.size();
            case 10:
                return ((p0b) obj).J2.length;
            case 11:
                return ((k6c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // rc9
    public final long c(int i) {
        vu7 vu7Var;
        switch (this.c) {
            case 5:
                xu7 xu7Var = (xu7) this.d;
                int i2 = xu7Var.E;
                if (i < i2 || i >= xu7Var.F) {
                    int i3 = xu7Var.n;
                    vu7Var = (i < i3 || i >= xu7Var.r) ? null : (vu7) xu7Var.a.get(i - i3);
                } else {
                    vu7Var = (vu7) xu7Var.b.get(i - i2);
                }
                if (vu7Var != null) {
                    return vu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == xu7Var.y) {
                    return 2L;
                }
                if (i == xu7Var.s) {
                    return 3L;
                }
                if (i == xu7Var.w) {
                    return 4L;
                }
                if (i == xu7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // rc9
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
                xu7 xu7Var = (xu7) obj;
                if (i < xu7Var.E || i >= xu7Var.F) {
                    if (i == 0 || i == xu7Var.y) {
                        return 1;
                    }
                    if (i == xu7Var.s) {
                        return 2;
                    }
                    if (i == xu7Var.w || i == xu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                pq8 pq8Var = (pq8) obj;
                if (i != pq8Var.X1) {
                    if (i >= pq8Var.Y1 && i < pq8Var.Z1) {
                        return pq8Var.V0();
                    }
                    if (i >= pq8Var.a2 && i < pq8Var.b2) {
                        return 1;
                    }
                    if (i == pq8Var.c2) {
                        return 2;
                    }
                    if (i == pq8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == pq8Var.e2) {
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
                k1a k1aVar = (k1a) obj;
                if (i == k1aVar.s || i == k1aVar.y) {
                    return 0;
                }
                s87 E = E(i);
                return (E == null || !E.I3()) ? 1 : 2;
        }
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        boolean z;
        x1a x1aVar;
        vu7 vu7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                mb4 mb4Var = (mb4) this.d;
                ArrayList arrayList = mb4Var.d;
                if (((kb4) arrayList.get(i)).a == 1) {
                    lb4 lb4Var = (lb4) od9Var.a;
                    lb4Var.c.setColorFilter(new PorterDuffColorFilter(mb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    lb4Var.c.setImageDrawable(mb4Var.getContext().getDrawable(((kb4) arrayList.get(i)).b));
                    lb4Var.a.setText(((kb4) arrayList.get(i)).c);
                    lb4Var.b.setText(((kb4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((kk4) od9Var).v.setData((jk4) ((lk4) this.d).f3.get(i));
                break;
            case 4:
                ba7 ba7Var = (ba7) od9Var.a;
                ca7 ca7Var = (ca7) this.d;
                ba7Var.a((TLObject) ca7Var.c.get(i), ((Integer) ca7Var.b.get(i)).intValue(), false);
                break;
            case 5:
                xu7 xu7Var = (xu7) this.d;
                rtb rtbVar = xu7Var.f;
                int i2 = od9Var.f;
                View view = od9Var.a;
                if (i2 == 0) {
                    wu7 wu7Var = (wu7) view;
                    int i3 = xu7Var.E;
                    if (i >= i3 && i < xu7Var.F) {
                        vu7Var = (vu7) xu7Var.b.get(i - i3);
                    }
                    int i4 = xu7Var.n;
                    if (i >= i4 && i < xu7Var.r) {
                        vu7Var = (vu7) xu7Var.a.get(i - i4);
                    }
                    if (vu7Var != null) {
                        boolean z2 = wu7Var.e == vu7Var;
                        boolean z3 = vu7Var == xu7Var.H;
                        boolean z4 = xu7Var.J.get(vu7Var.c) != null;
                        wu7Var.e = vu7Var;
                        wu7Var.a.setText(vu7Var.f);
                        wu7Var.d = i != xu7Var.F - 1;
                        wu7Var.b.a(z3, z2);
                        wu7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    fj5 fj5Var = (fj5) view;
                    if (i != 0) {
                        if (i == xu7Var.y) {
                            fj5Var.setText(of6.M0(2131743928, null));
                            break;
                        }
                    } else {
                        fj5Var.setText(of6.M0(2131743850, null));
                        break;
                    }
                } else if (i2 == 2) {
                    c43 c43Var = (c43) view;
                    Drawable drawable = c43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = c43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = wtb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    uub.x(c43Var, drawable, i5, rtbVar, mode);
                    uub.x(c43Var, drawable2, wtb.k7, rtbVar, mode);
                    po2 po2Var = new po2(drawable, drawable2);
                    c43Var.a.l(of6.M0(2131743444, null), false);
                    c43Var.b.setImageDrawable(po2Var);
                    c43Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = od9Var.a;
                pq8 pq8Var = (pq8) this.d;
                int i6 = pq8Var.a2;
                if (i >= i6 && i < pq8Var.b2) {
                    ((dq8) view2).a((yq8) pq8Var.O1.get(i - i6), i != pq8Var.b2 - 1);
                    break;
                } else if (i >= pq8Var.Y1 && i < pq8Var.Z1) {
                    pq8Var.W0(view2);
                    break;
                }
                break;
            case 7:
                int i7 = od9Var.f;
                if (i7 != 0) {
                    View view3 = od9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((frb) view3).setText(i == 5 ? of6.M0(2131745701, null) : of6.M0(2131745704, null));
                            break;
                        } else {
                            nsb nsbVar = (nsb) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        nsbVar.c(of6.M0(2131745711, null), tu9.b0(kod.g.a()), false, false);
                                        break;
                                    } else {
                                        nsbVar.c(of6.M0(2131745703, null), cn9.l(new StringBuilder(), ((nu9) kod.f.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = of6.M0(2131745710, null);
                                    mu9 mu9Var = (mu9) kod.e.a();
                                    nsbVar.c(M0, mu9Var == mu9.a ? of6.M0(2131745709, null) : mu9Var == mu9.b ? of6.M0(2131745707, null) : of6.M0(2131745708, null), false, true);
                                    break;
                                }
                            } else {
                                nsbVar.c(of6.M0(2131745700, null), cn9.l(new StringBuilder(), ((qu9) kod.d.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = of6.M0(2131745705, null);
                        fn0 fn0Var = kod.h;
                        fn0Var.a();
                        ((tqb) view3).f(M02, fn0Var.d, false);
                        break;
                    }
                } else {
                    ((fj5) od9Var.a).setText(i == 0 ? of6.M0(2131745702, null) : of6.M0(2131745706, null));
                    break;
                }
            case 8:
                k1a k1aVar = (k1a) this.d;
                lj4 lj4Var = k1aVar.K;
                int i8 = od9Var.f;
                View view4 = od9Var.a;
                if (i8 != 0) {
                    s87 E = E(i);
                    if (E != null) {
                        boolean z5 = k1aVar.J.x0() && i >= k1aVar.w && i < k1aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                jka jkaVar = (jka) view4;
                                int e1 = jkaVar.getMessage() == null ? 0 : jkaVar.getMessage().e1();
                                jkaVar.f(E, true);
                                int e12 = jkaVar.getMessage().e1();
                                lj4Var.a = s87.B0(jkaVar.getMessage().k);
                                lj4Var.b = e12;
                                jkaVar.e(k1aVar.J.f(lj4Var), e1 == E.e1());
                                z = e1 == E.e1();
                                if (jkaVar.e0 != z5) {
                                    jkaVar.e0 = z5;
                                    if (!z) {
                                        jkaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    jkaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            h1a h1aVar = (h1a) view4;
                            uub.h(wtb.d6, null, h1aVar);
                            nka nkaVar = h1aVar.a;
                            int e13 = nkaVar.getMessage() == null ? 0 : nkaVar.getMessage().e1();
                            nkaVar.c(E, true);
                            int e14 = nkaVar.getMessage().e1();
                            lj4Var.a = s87.B0(nkaVar.getMessage().k);
                            lj4Var.b = e14;
                            nkaVar.b(k1aVar.J.f(lj4Var), e13 == E.e1());
                            z = e13 == E.e1();
                            if (nkaVar.P != z5) {
                                nkaVar.P = z5;
                                if (!z) {
                                    nkaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                nkaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    g95 g95Var = (g95) view4;
                    if (i != k1aVar.s) {
                        if (i == k1aVar.y) {
                            g95Var.b(of6.M0(2131746076, null), of6.M0(2131745210, null), new ws8(this, (byte) 15));
                            break;
                        }
                    } else {
                        String M03 = of6.M0(2131751301, null);
                        boolean equals = g95Var.getText().equals(M03);
                        boolean z6 = k1aVar.I;
                        if (!equals) {
                            g95Var.b(M03, z6 ? of6.M0(2131747147, null) : of6.M0(2131745767, null), new j1a(this));
                            break;
                        } else {
                            String M04 = z6 ? of6.M0(2131747147, null) : of6.M0(2131745767, null);
                            boolean z7 = k1aVar.I;
                            zi ziVar = g95Var.b;
                            ziVar.c(M04, true, z7);
                            ziVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = od9Var.a;
                z1a z1aVar = (z1a) this.d;
                ArrayList arrayList2 = z1aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    w1a w1aVar = (w1a) arrayList2.get(i);
                    y1a y1aVar = (y1a) view5;
                    ea9 ea9Var = y1aVar.d;
                    boolean z8 = ea9Var == null || !ea9Var.equals(w1aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = w1aVar.a.g();
                        tL_reactionCount.count = w1aVar.b;
                        z1a z1aVar2 = y1aVar.s;
                        x1a x1aVar2 = new x1a(y1aVar, z1aVar2.a, y1aVar, tL_reactionCount, z1aVar2.c);
                        y1aVar.a = x1aVar2;
                        x1aVar2.E.d(ol.M(29.0f), ol.M(100.0f));
                        x1aVar = y1aVar.a;
                        x1aVar.p = true;
                        x1aVar.R = true;
                    } else {
                        x1aVar = y1aVar.a;
                        x1aVar.v = w1aVar.b;
                    }
                    y1aVar.d = w1aVar.a;
                    if (!z8) {
                        x1aVar.e = x1aVar.z;
                    }
                    x1aVar.z = ol.M(44.33f);
                    y1aVar.a.t = !TextUtils.isEmpty(w1aVar.c);
                    x1a x1aVar3 = y1aVar.a;
                    boolean z9 = x1aVar3.t;
                    tn tnVar = x1aVar3.F;
                    if (z9) {
                        tnVar.t(sx3.m(w1aVar.c, tnVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (tnVar != null) {
                        tnVar.t("", !z8, true);
                    }
                    y1aVar.a.getClass();
                    y1aVar.a.E.c(w1aVar.b, !z8);
                    x1a x1aVar4 = y1aVar.a;
                    if (x1aVar4.E != null && (x1aVar4.v > 0 || x1aVar4.t)) {
                        float f = x1aVar4.z;
                        float M = ol.M(y1aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        x1a x1aVar5 = y1aVar.a;
                        x1aVar4.z = (int) (M + x1aVar5.F.d + f);
                        x1aVar4 = x1aVar5;
                    }
                    if (z8) {
                        x1aVar4.e = x1aVar4.z;
                    }
                    x1aVar4.A = ol.M(28.0f);
                    x1a x1aVar6 = y1aVar.a;
                    x1aVar6.o = y1aVar.e;
                    if (y1aVar.r) {
                        x1aVar6.a();
                    }
                    if (!z8) {
                        y1aVar.requestLayout();
                    }
                    ((y1a) view5).a(w1aVar.a.h == z1aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((p0b) this.d).J2;
                int length = (iArr.length - 1) - i;
                my0 my0Var = (my0) od9Var.a;
                int i9 = iArr[length];
                if (my0Var.a != i9) {
                    my0Var.a = i9;
                    my0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                i6c i6cVar = (i6c) od9Var.a;
                h6c h6cVar = (h6c) ((k6c) this.d).U.get(i);
                k6c k6cVar = i6cVar.s;
                af0 af0Var = i6cVar.a;
                h6c h6cVar2 = i6cVar.e;
                z = h6cVar2 != null && h6cVar2.a == h6cVar.a && Objects.equals(h6cVar2.b, h6cVar.b);
                if (k6cVar.a0 >= 1.0f && k6cVar.k0 == null) {
                    i6cVar.setScaleX(1.0f);
                    i6cVar.setScaleY(1.0f);
                    i6cVar.setAlpha(1.0f);
                }
                i6cVar.e = h6cVar;
                if (!z) {
                    af0Var.setAnimatedEmojiDrawable(null);
                    i6cVar.h = null;
                    i6cVar.n = 0;
                    if (h6cVar.a != 0) {
                        i6cVar.f = null;
                        af0Var.setVisibility(0);
                        dm dmVar = new dm(3, k6cVar.a, h6cVar.a);
                        i6cVar.h = dmVar;
                        af0Var.setAnimatedEmojiDrawable(dmVar);
                    } else {
                        i6cVar.f = of6.M0(h6cVar.b.booleanValue() ? 2131743632 : 2131743631, null);
                        af0Var.setVisibility(8);
                    }
                    i6cVar.setContentDescription(i6cVar.f);
                }
                i6cVar.a(z);
                i6cVar.requestLayout();
                i6cVar.invalidate();
                break;
            default:
                ((m2d) od9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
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
                return new vb9(((ny0) obj).O1);
            case 1:
                bh3 bh3Var = (bh3) obj;
                if (i == 0) {
                    view = bh3Var.U1;
                } else if (i == 2) {
                    View view5 = bh3Var.V1;
                    ad9 ad9Var = new ad9(-1, -2);
                    int i2 = bh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) ad9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) ad9Var).rightMargin = i2;
                    view5.setLayoutParams(ad9Var);
                    view = view5;
                } else {
                    frb frbVar = new frb(viewGroup.getContext());
                    frbVar.setFixedSize(12);
                    int i3 = wtb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(wtb.w0(null, i3, false));
                    uub.x(frbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    po2 po2Var = new po2(colorDrawable, wtb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, wtb.b7));
                    po2Var.x = true;
                    frbVar.setBackgroundDrawable(po2Var);
                    view = frbVar;
                }
                return new vb9(view);
            case 2:
                mb4 mb4Var = (mb4) obj;
                rtb rtbVar = mb4Var.a;
                if (i == 0) {
                    view2 = new jb4(mb4Var, mb4Var.getContext());
                } else if (i == 2) {
                    view2 = new sm4(mb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = mb4Var.getContext();
                    lb4 lb4Var = new lb4(context);
                    ImageView imageView = new ImageView(context);
                    lb4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    lb4Var.addView(imageView, sye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    lb4Var.a = textView;
                    textView.setTypeface(ol.o());
                    uub.X(textView, wtb.G6, rtbVar);
                    textView.setTextSize(1, 14.0f);
                    lb4Var.addView(textView, sye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    lb4Var.b = textView2;
                    uub.X(textView2, wtb.y6, rtbVar);
                    textView2.setTextSize(1, 14.0f);
                    lb4Var.addView(textView2, sye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = lb4Var;
                }
                return my6.h(view2, view2, -1, -2);
            case 3:
                ik4 ik4Var = new ik4(viewGroup.getContext(), ((lk4) obj).o2);
                kk4 kk4Var = new kk4(ik4Var);
                kk4Var.v = ik4Var;
                ik4Var.setLayoutParams(new ad9(-2, ol.M(30.0f)));
                return kk4Var;
            case 4:
                ba7 ba7Var = new ba7(viewGroup.getContext());
                ba7Var.setLayoutParams(new ad9(-1, ol.M(50.0f)));
                return new vb9(ba7Var);
            case 5:
                rtb rtbVar2 = ((xu7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    wu7 wu7Var = new wu7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    wu7Var.b = radioButton;
                    radioButton.setSize(ol.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, rtbVar2);
                    boolean z = of6.a0;
                    wu7Var.addView(radioButton, sye.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    di2 di2Var = new di2(24, rtbVar2, context2);
                    wu7Var.c = di2Var;
                    int i4 = wtb.d6;
                    di2Var.b(-1, i4, wtb.k7);
                    di2Var.setDrawUnchecked(false);
                    di2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = of6.a0;
                    wu7Var.addView(di2Var, sye.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    di2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    wu7Var.a = textView3;
                    uub.X(textView3, wtb.G6, rtbVar2);
                    np8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((of6.a0 ? 5 : 3) | 16);
                    boolean z3 = of6.a0;
                    wu7Var.addView(textView3, sye.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    uub.h(i4, rtbVar2, wu7Var);
                    view3 = wu7Var;
                } else if (i == 2) {
                    c43 c43Var = new c43(70, rtbVar2, context2);
                    c43Var.d = (byte) 61;
                    uub.h(wtb.d6, rtbVar2, c43Var);
                    view3 = c43Var;
                } else if (i != 3) {
                    fj5 fj5Var = new fj5(context2, rtbVar2);
                    uub.h(wtb.d6, rtbVar2, fj5Var);
                    view3 = fj5Var;
                } else {
                    view3 = new eia(context2, (cn9) null);
                }
                return my6.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                pq8 pq8Var = (pq8) obj;
                View X0 = pq8Var.X0(context3, i);
                if (X0 != null) {
                    return my6.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    kub kubVar = new kub((byte) 10, context3, this);
                    pq8Var.j2 = kubVar;
                    kubVar.setOrientation(1);
                    View view6 = pq8Var.s2;
                    if (view6 == null) {
                        pq8Var.i2 = new ib4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = wtb.Dk;
                        canvas.drawColor(lo2.f(0.5f, wtb.v0(i5, pq8Var.H0), wtb.v0(wtb.h5, pq8Var.H0)));
                        pq8Var.i2.setBackgroundBitmap(createBitmap);
                        pv4 pv4Var = pq8Var.i2.b;
                        pv4Var.z = i5;
                        pv4Var.A = wtb.Ck;
                        pv4Var.b();
                        kubVar.addView(pq8Var.i2, sye.r(ds7.p2, ds7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) pq8Var.s2.getParent()).removeView(pq8Var.s2);
                        }
                        pq8Var.U0(kubVar);
                    }
                    if (pq8Var.E2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        pq8Var.E2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = pq8Var.l2;
                        new PorterDuffColorFilter(num == null ? wtb.v0(wtb.v6, pq8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        pq8Var.F2 = new ma6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            pq8Var.F2[i6] = new z21(context3, pq8Var.H0, (byte) 5);
                            pq8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            pq8Var.F2[i6].setTextSize(1, 16.0f);
                            pq8Var.F2[i6].setTypeface(ol.o());
                            pq8Var.F2[i6].setGravity(1);
                            uub.X(pq8Var.F2[i6], wtb.G6, pq8Var.H0);
                            uub.G(pq8Var.F2[i6], wtb.J6, pq8Var.H0);
                            pq8Var.E2.addView(pq8Var.F2[i6], sye.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (pq8Var.E2.getParent() != null) {
                        ((ViewGroup) pq8Var.E2.getParent()).removeView(pq8Var.E2);
                    }
                    kubVar.addView(pq8Var.E2, sye.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (pq8Var.G2 == null) {
                        ma6 ma6Var = new ma6(pq8Var.getContext(), pq8Var.H0);
                        pq8Var.G2 = ma6Var;
                        ma6Var.setTextSize(1, 14.0f);
                        pq8Var.G2.setGravity(1);
                        uub.X(pq8Var.G2, wtb.G6, pq8Var.H0);
                        uub.G(pq8Var.G2, wtb.J6, pq8Var.H0);
                    }
                    if (pq8Var.G2.getParent() != null) {
                        ((ViewGroup) pq8Var.G2.getParent()).removeView(pq8Var.G2);
                    }
                    kubVar.addView(pq8Var.G2, sye.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    pq8Var.Z0(false);
                    pq8Var.h2 = new vb(context3, b2);
                    z56 z56Var = new z56((byte) 14, context3, this);
                    z56Var.setClipChildren(false);
                    z56Var.addView(pq8Var.h2);
                    z56Var.addView(kubVar);
                    ib4 ib4Var = pq8Var.i2;
                    view4 = z56Var;
                    if (ib4Var != null) {
                        ib4Var.setStarParticlesView(pq8Var.h2);
                        view4 = z56Var;
                    }
                } else if (i == 2) {
                    int i7 = wtb.a7;
                    eia eiaVar = new eia(context3, wtb.v0(i7, pq8Var.H0), 0);
                    uub.h(i7, pq8Var.H0, eiaVar);
                    view4 = eiaVar;
                } else if (i == 3) {
                    view4 = new h82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new oq8(this, context3, pq8Var.H0);
                } else {
                    erb erbVar = new erb(context3, pq8Var.H0);
                    erbVar.setBackground(true);
                    String M0 = of6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = wtb.Xc;
                    erbVar.setText(ol.H2(ol.O2(M0, i8, 0, new Runnable(this) { // from class: nq8
                        public final /* synthetic */ ly0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            ly0 ly0Var = this.b;
                            switch (b5) {
                                case 0:
                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131743835, null));
                                    break;
                                default:
                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131746497, null));
                                    break;
                            }
                        }
                    }, null), ol.O2(of6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: nq8
                        public final /* synthetic */ ly0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            ly0 ly0Var = this.b;
                            switch (b5) {
                                case 0:
                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131743835, null));
                                    break;
                                default:
                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131746497, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = erbVar;
                }
                view4.setLayoutParams(new ad9(-1, -2));
                pq8Var.T0(i, view4);
                return new vb9(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new fj5(context4);
                } else if (i == 1) {
                    frameLayout = new tqb(context4);
                } else if (i == 2) {
                    nsb nsbVar = new nsb(context4);
                    nsbVar.setCanDisable(true);
                    frameLayout = nsbVar;
                } else {
                    frameLayout = new frb(context4);
                }
                frameLayout.setLayoutParams(new ad9(-1, -2));
                return new vb9(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new g95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    h1a h1aVar = new h1a(context5);
                    nka nkaVar = new nka(2, null, context5);
                    h1aVar.a = nkaVar;
                    nkaVar.r.setVisibility(8);
                    h1aVar.addView(nkaVar);
                    frameLayout2 = h1aVar;
                } else {
                    frameLayout2 = new i1a(viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new ad9(-1, -2));
                return new vb9(frameLayout2);
            case 9:
                z1a z1aVar = (z1a) obj;
                return new vb9(new y1a(z1aVar, z1aVar.getContext()));
            case 10:
                my0 my0Var = new my0(((p0b) obj).getContext());
                my0Var.a = 0;
                return new vb9(my0Var);
            case 11:
                i6c i6cVar = new i6c((k6c) obj, viewGroup.getContext());
                i6cVar.setLayoutParams(new ad9(-2, -1));
                return new vb9(i6cVar);
            default:
                r2d r2dVar = (r2d) obj;
                return new vb9(new m2d(r2dVar.F, r2dVar.c));
        }
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        switch (this.c) {
            case 9:
                z1a z1aVar = (z1a) this.d;
                ArrayList arrayList = z1aVar.r;
                int b = od9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((y1a) od9Var.a).a(((w1a) arrayList.get(b)).a.h == z1aVar.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ly0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(od9 od9Var, int i) {
    }

    private final void G(od9 od9Var, int i) {
    }
}
