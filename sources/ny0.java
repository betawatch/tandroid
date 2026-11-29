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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ny0 extends t99 {
    public final /* synthetic */ byte c;
    public final Object d;

    public ny0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = xa9Var.f;
                return i == 0 || i == 2;
            case 6:
                return xa9Var.f == 1;
            case 7:
                int b = xa9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = xa9Var.f;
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

    public final s67 E(int i) {
        sy9 sy9Var = (sy9) this.d;
        int i2 = sy9Var.w;
        if (i >= i2 && i < sy9Var.x) {
            return (s67) sy9Var.e.get(i - i2);
        }
        int i3 = sy9Var.E;
        if (i < i3 || i >= sy9Var.F) {
            return null;
        }
        return (s67) sy9Var.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((sxa) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // aa9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((mg3) obj).b2.h() ? 3 : 1;
            case 2:
                return ((pa4) obj).d.size();
            case 3:
                return ((xi4) obj).f3.size();
            case 4:
                return ((b87) obj).c.size();
            case 5:
                return ((gs7) obj).h;
            case 6:
                return ((wn8) obj).a2;
            case 7:
                return 6;
            case 8:
                return ((sy9) obj).r;
            case 9:
                return ((iz9) obj).r.size();
            case 10:
                return ((sxa) obj).N2.length;
            case 11:
                return ((o3c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // aa9
    public final long c(int i) {
        es7 es7Var;
        switch (this.c) {
            case 5:
                gs7 gs7Var = (gs7) this.d;
                int i2 = gs7Var.E;
                if (i < i2 || i >= gs7Var.F) {
                    int i3 = gs7Var.n;
                    es7Var = (i < i3 || i >= gs7Var.r) ? null : (es7) gs7Var.a.get(i - i3);
                } else {
                    es7Var = (es7) gs7Var.b.get(i - i2);
                }
                if (es7Var != null) {
                    return es7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == gs7Var.y) {
                    return 2L;
                }
                if (i == gs7Var.s) {
                    return 3L;
                }
                if (i == gs7Var.w) {
                    return 4L;
                }
                if (i == gs7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // aa9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((na4) ((pa4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                gs7 gs7Var = (gs7) obj;
                if (i < gs7Var.E || i >= gs7Var.F) {
                    if (i == 0 || i == gs7Var.y) {
                        return 1;
                    }
                    if (i == gs7Var.s) {
                        return 2;
                    }
                    if (i == gs7Var.w || i == gs7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                wn8 wn8Var = (wn8) obj;
                if (i != wn8Var.b2) {
                    if (i >= wn8Var.c2 && i < wn8Var.d2) {
                        return wn8Var.b1();
                    }
                    if (i >= wn8Var.e2 && i < wn8Var.f2) {
                        return 1;
                    }
                    if (i == wn8Var.g2) {
                        return 2;
                    }
                    if (i == wn8Var.h2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == wn8Var.i2) {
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
                sy9 sy9Var = (sy9) obj;
                if (i == sy9Var.s || i == sy9Var.y) {
                    return 0;
                }
                s67 E = E(i);
                return (E == null || !E.I3()) ? 1 : 2;
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        gz9 gz9Var;
        es7 es7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                pa4 pa4Var = (pa4) this.d;
                ArrayList arrayList = pa4Var.d;
                if (((na4) arrayList.get(i)).a == 1) {
                    oa4 oa4Var = (oa4) xa9Var.a;
                    oa4Var.c.setColorFilter(new PorterDuffColorFilter(pa4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    oa4Var.c.setImageDrawable(pa4Var.getContext().getDrawable(((na4) arrayList.get(i)).b));
                    oa4Var.a.setText(((na4) arrayList.get(i)).c);
                    oa4Var.b.setText(((na4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((wi4) xa9Var).v.setData((vi4) ((xi4) this.d).f3.get(i));
                break;
            case 4:
                a87 a87Var = (a87) xa9Var.a;
                b87 b87Var = (b87) this.d;
                a87Var.a((TLObject) b87Var.c.get(i), ((Integer) b87Var.b.get(i)).intValue(), false);
                break;
            case 5:
                gs7 gs7Var = (gs7) this.d;
                wqb wqbVar = gs7Var.f;
                int i2 = xa9Var.f;
                View view = xa9Var.a;
                if (i2 == 0) {
                    fs7 fs7Var = (fs7) view;
                    int i3 = gs7Var.E;
                    if (i >= i3 && i < gs7Var.F) {
                        es7Var = (es7) gs7Var.b.get(i - i3);
                    }
                    int i4 = gs7Var.n;
                    if (i >= i4 && i < gs7Var.r) {
                        es7Var = (es7) gs7Var.a.get(i - i4);
                    }
                    if (es7Var != null) {
                        boolean z2 = fs7Var.e == es7Var;
                        boolean z3 = es7Var == gs7Var.H;
                        boolean z4 = gs7Var.J.get(es7Var.c) != null;
                        fs7Var.e = es7Var;
                        fs7Var.a.setText(es7Var.f);
                        fs7Var.d = i != gs7Var.F - 1;
                        fs7Var.b.a(z3, z2);
                        fs7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    fh5 fh5Var = (fh5) view;
                    if (i != 0) {
                        if (i == gs7Var.y) {
                            fh5Var.setText(nd6.M0(2131743910, null));
                            break;
                        }
                    } else {
                        fh5Var.setText(nd6.M0(2131743832, null));
                        break;
                    }
                } else if (i2 == 2) {
                    l33 l33Var = (l33) view;
                    Drawable drawable = l33Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = l33Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = brb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    asb.x(l33Var, drawable, i5, wqbVar, mode);
                    asb.x(l33Var, drawable2, brb.k7, wqbVar, mode);
                    go2 go2Var = new go2(drawable, drawable2);
                    l33Var.a.l(nd6.M0(2131743426, null), false);
                    l33Var.b.setImageDrawable(go2Var);
                    l33Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = xa9Var.a;
                wn8 wn8Var = (wn8) this.d;
                int i6 = wn8Var.e2;
                if (i >= i6 && i < wn8Var.f2) {
                    ((kn8) view2).a((fo8) wn8Var.S1.get(i - i6), i != wn8Var.f2 - 1);
                    break;
                } else if (i >= wn8Var.c2 && i < wn8Var.d2) {
                    wn8Var.c1(view2);
                    break;
                }
                break;
            case 7:
                int i7 = xa9Var.f;
                if (i7 != 0) {
                    View view3 = xa9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((job) view3).setText(i == 5 ? nd6.M0(2131745682, null) : nd6.M0(2131745685, null));
                            break;
                        } else {
                            rpb rpbVar = (rpb) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        rpbVar.c(nd6.M0(2131745692, null), cs9.b0(zkd.g.a()), false, false);
                                        break;
                                    } else {
                                        rpbVar.c(nd6.M0(2131745684, null), mk9.l(new StringBuilder(), ((wr9) zkd.f.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = nd6.M0(2131745691, null);
                                    vr9 vr9Var = (vr9) zkd.e.a();
                                    rpbVar.c(M0, vr9Var == vr9.a ? nd6.M0(2131745690, null) : vr9Var == vr9.b ? nd6.M0(2131745688, null) : nd6.M0(2131745689, null), false, true);
                                    break;
                                }
                            } else {
                                rpbVar.c(nd6.M0(2131745681, null), mk9.l(new StringBuilder(), ((zr9) zkd.d.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = nd6.M0(2131745686, null);
                        in0 in0Var = zkd.h;
                        in0Var.a();
                        ((xnb) view3).f(M02, in0Var.e, false);
                        break;
                    }
                } else {
                    ((fh5) xa9Var.a).setText(i == 0 ? nd6.M0(2131745683, null) : nd6.M0(2131745687, null));
                    break;
                }
            case 8:
                sy9 sy9Var = (sy9) this.d;
                wh4 wh4Var = sy9Var.K;
                int i8 = xa9Var.f;
                View view4 = xa9Var.a;
                if (i8 != 0) {
                    s67 E = E(i);
                    if (E != null) {
                        boolean z5 = sy9Var.J.u() && i >= sy9Var.w && i < sy9Var.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                pha phaVar = (pha) view4;
                                int e1 = phaVar.getMessage() == null ? 0 : phaVar.getMessage().e1();
                                phaVar.f(E, true);
                                int e12 = phaVar.getMessage().e1();
                                wh4Var.a = s67.B0(phaVar.getMessage().k);
                                wh4Var.b = e12;
                                phaVar.e(sy9Var.J.d(wh4Var), e1 == E.e1());
                                z = e1 == E.e1();
                                if (phaVar.e0 != z5) {
                                    phaVar.e0 = z5;
                                    if (!z) {
                                        phaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    phaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            py9 py9Var = (py9) view4;
                            asb.h(brb.d6, null, py9Var);
                            tha thaVar = py9Var.a;
                            int e13 = thaVar.getMessage() == null ? 0 : thaVar.getMessage().e1();
                            thaVar.c(E, true);
                            int e14 = thaVar.getMessage().e1();
                            wh4Var.a = s67.B0(thaVar.getMessage().k);
                            wh4Var.b = e14;
                            thaVar.b(sy9Var.J.d(wh4Var), e13 == E.e1());
                            z = e13 == E.e1();
                            if (thaVar.P != z5) {
                                thaVar.P = z5;
                                if (!z) {
                                    thaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                thaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    h75 h75Var = (h75) view4;
                    if (i != sy9Var.s) {
                        if (i == sy9Var.y) {
                            h75Var.b(nd6.M0(2131746057, null), nd6.M0(2131745191, null), new uo8(this, (byte) 18));
                            break;
                        }
                    } else {
                        String M03 = nd6.M0(2131751277, null);
                        boolean equals = h75Var.getText().equals(M03);
                        boolean z6 = sy9Var.I;
                        if (!equals) {
                            h75Var.b(M03, z6 ? nd6.M0(2131747128, null) : nd6.M0(2131745748, null), new ry9(this));
                            break;
                        } else {
                            String M04 = z6 ? nd6.M0(2131747128, null) : nd6.M0(2131745748, null);
                            boolean z7 = sy9Var.I;
                            sj sjVar = h75Var.b;
                            sjVar.c(M04, true, z7);
                            sjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = xa9Var.a;
                iz9 iz9Var = (iz9) this.d;
                ArrayList arrayList2 = iz9Var.r;
                if (i >= 0 && i < arrayList2.size()) {
                    fz9 fz9Var = (fz9) arrayList2.get(i);
                    hz9 hz9Var = (hz9) view5;
                    l79 l79Var = hz9Var.d;
                    boolean z8 = l79Var == null || !l79Var.equals(fz9Var.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = fz9Var.a.g();
                        tL_reactionCount.count = fz9Var.b;
                        iz9 iz9Var2 = hz9Var.s;
                        gz9 gz9Var2 = new gz9(hz9Var, iz9Var2.a, hz9Var, tL_reactionCount, iz9Var2.c);
                        hz9Var.a = gz9Var2;
                        gz9Var2.E.d(hm.L(29.0f), hm.L(100.0f));
                        gz9Var = hz9Var.a;
                        gz9Var.p = true;
                        gz9Var.R = true;
                    } else {
                        gz9Var = hz9Var.a;
                        gz9Var.v = fz9Var.b;
                    }
                    hz9Var.d = fz9Var.a;
                    if (!z8) {
                        gz9Var.e = gz9Var.z;
                    }
                    gz9Var.z = hm.L(44.33f);
                    hz9Var.a.t = !TextUtils.isEmpty(fz9Var.c);
                    gz9 gz9Var3 = hz9Var.a;
                    boolean z9 = gz9Var3.t;
                    io ioVar = gz9Var3.F;
                    if (z9) {
                        ioVar.t(uw3.m(fz9Var.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z8, true);
                    }
                    hz9Var.a.getClass();
                    hz9Var.a.E.c(fz9Var.b, !z8);
                    gz9 gz9Var4 = hz9Var.a;
                    if (gz9Var4.E != null && (gz9Var4.v > 0 || gz9Var4.t)) {
                        float f = gz9Var4.z;
                        float L = hm.L(hz9Var.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        gz9 gz9Var5 = hz9Var.a;
                        gz9Var4.z = (int) (L + gz9Var5.F.d + f);
                        gz9Var4 = gz9Var5;
                    }
                    if (z8) {
                        gz9Var4.e = gz9Var4.z;
                    }
                    gz9Var4.A = hm.L(28.0f);
                    gz9 gz9Var6 = hz9Var.a;
                    gz9Var6.o = hz9Var.e;
                    if (hz9Var.r) {
                        gz9Var6.a();
                    }
                    if (!z8) {
                        hz9Var.requestLayout();
                    }
                    ((hz9) view5).a(fz9Var.a.h == iz9Var.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((sxa) this.d).N2;
                int length = (iArr.length - 1) - i;
                oy0 oy0Var = (oy0) xa9Var.a;
                int i9 = iArr[length];
                if (oy0Var.a != i9) {
                    oy0Var.a = i9;
                    oy0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                m3c m3cVar = (m3c) xa9Var.a;
                l3c l3cVar = (l3c) ((o3c) this.d).U.get(i);
                o3c o3cVar = m3cVar.s;
                df0 df0Var = m3cVar.a;
                l3c l3cVar2 = m3cVar.e;
                z = l3cVar2 != null && l3cVar2.a == l3cVar.a && Objects.equals(l3cVar2.b, l3cVar.b);
                if (o3cVar.a0 >= 1.0f && o3cVar.k0 == null) {
                    m3cVar.setScaleX(1.0f);
                    m3cVar.setScaleY(1.0f);
                    m3cVar.setAlpha(1.0f);
                }
                m3cVar.e = l3cVar;
                if (!z) {
                    df0Var.setAnimatedEmojiDrawable(null);
                    m3cVar.h = null;
                    m3cVar.n = 0;
                    if (l3cVar.a != 0) {
                        m3cVar.f = null;
                        df0Var.setVisibility(0);
                        wm wmVar = new wm(3, o3cVar.a, l3cVar.a);
                        m3cVar.h = wmVar;
                        df0Var.setAnimatedEmojiDrawable(wmVar);
                    } else {
                        m3cVar.f = nd6.M0(l3cVar.b.booleanValue() ? 2131743614 : 2131743613, null);
                        df0Var.setVisibility(8);
                    }
                    m3cVar.setContentDescription(m3cVar.f);
                }
                m3cVar.a(z);
                m3cVar.requestLayout();
                m3cVar.invalidate();
                break;
            default:
                ((dzc) xa9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new e99(((py0) obj).S1);
            case 1:
                mg3 mg3Var = (mg3) obj;
                if (i == 0) {
                    view = mg3Var.Y1;
                } else if (i == 2) {
                    View view5 = mg3Var.Z1;
                    ja9 ja9Var = new ja9(-1, -2);
                    int i2 = mg3Var.u0;
                    ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin = i2;
                    view5.setLayoutParams(ja9Var);
                    view = view5;
                } else {
                    job jobVar = new job(viewGroup.getContext());
                    jobVar.setFixedSize(12);
                    int i3 = brb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(brb.w0(null, i3, false));
                    asb.x(jobVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    go2 go2Var = new go2(colorDrawable, brb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, brb.b7));
                    go2Var.x = true;
                    jobVar.setBackgroundDrawable(go2Var);
                    view = jobVar;
                }
                return new e99(view);
            case 2:
                pa4 pa4Var = (pa4) obj;
                wqb wqbVar = pa4Var.a;
                if (i == 0) {
                    view2 = new ma4(pa4Var, pa4Var.getContext());
                } else if (i == 2) {
                    view2 = new el4(pa4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = pa4Var.getContext();
                    oa4 oa4Var = new oa4(context);
                    ImageView imageView = new ImageView(context);
                    oa4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    oa4Var.addView(imageView, dve.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    oa4Var.a = textView;
                    textView.setTypeface(hm.o());
                    asb.X(textView, brb.G6, wqbVar);
                    textView.setTextSize(1, 14.0f);
                    oa4Var.addView(textView, dve.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    oa4Var.b = textView2;
                    asb.X(textView2, brb.y6, wqbVar);
                    textView2.setTextSize(1, 14.0f);
                    oa4Var.addView(textView2, dve.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = oa4Var;
                }
                return ow6.h(view2, view2, -1, -2);
            case 3:
                ui4 ui4Var = new ui4(viewGroup.getContext(), ((xi4) obj).o2);
                wi4 wi4Var = new wi4(ui4Var);
                wi4Var.v = ui4Var;
                ui4Var.setLayoutParams(new ja9(-2, hm.L(30.0f)));
                return wi4Var;
            case 4:
                a87 a87Var = new a87(viewGroup.getContext());
                a87Var.setLayoutParams(new ja9(-1, hm.L(50.0f)));
                return new e99(a87Var);
            case 5:
                wqb wqbVar2 = ((gs7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    fs7 fs7Var = new fs7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    fs7Var.b = radioButton;
                    radioButton.setSize(hm.L(20.0f));
                    asb.O(radioButton, brb.g7, brb.h7, wqbVar2);
                    boolean z = nd6.a0;
                    fs7Var.addView(radioButton, dve.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    vh2 vh2Var = new vh2(24, wqbVar2, context2);
                    fs7Var.c = vh2Var;
                    int i4 = brb.d6;
                    vh2Var.b(-1, i4, brb.k7);
                    vh2Var.setDrawUnchecked(false);
                    vh2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = nd6.a0;
                    fs7Var.addView(vh2Var, dve.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    vh2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    fs7Var.a = textView3;
                    asb.X(textView3, brb.G6, wqbVar2);
                    um8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((nd6.a0 ? 5 : 3) | 16);
                    boolean z3 = nd6.a0;
                    fs7Var.addView(textView3, dve.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    asb.h(i4, wqbVar2, fs7Var);
                    view3 = fs7Var;
                } else if (i == 2) {
                    l33 l33Var = new l33(70, wqbVar2, context2);
                    l33Var.d = (byte) 61;
                    asb.h(brb.d6, wqbVar2, l33Var);
                    view3 = l33Var;
                } else if (i != 3) {
                    fh5 fh5Var = new fh5(context2, wqbVar2);
                    asb.h(brb.d6, wqbVar2, fh5Var);
                    view3 = fh5Var;
                } else {
                    view3 = new kfa(context2, (mk9) null);
                }
                return ow6.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                wn8 wn8Var = (wn8) obj;
                View d1 = wn8Var.d1(context3, i);
                if (d1 != null) {
                    return ow6.h(d1, d1, -1, -2);
                }
                if (i == 0) {
                    qrb qrbVar = new qrb((byte) 10, context3, this);
                    wn8Var.n2 = qrbVar;
                    qrbVar.setOrientation(1);
                    View view6 = wn8Var.w2;
                    if (view6 == null) {
                        wn8Var.m2 = new la4(context3, b3, b4, b2);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = brb.Dk;
                        canvas.drawColor(co2.f(0.5f, brb.v0(i5, wn8Var.J0), brb.v0(brb.h5, wn8Var.J0)));
                        wn8Var.m2.setBackgroundBitmap(createBitmap);
                        au4 au4Var = wn8Var.m2.b;
                        au4Var.z = i5;
                        au4Var.A = brb.Ck;
                        au4Var.b();
                        qrbVar.addView(wn8Var.m2, dve.r(op7.p2, op7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) wn8Var.w2.getParent()).removeView(wn8Var.w2);
                        }
                        wn8Var.a1(qrbVar);
                    }
                    if (wn8Var.I2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        wn8Var.I2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = wn8Var.p2;
                        new PorterDuffColorFilter(num == null ? brb.v0(brb.v6, wn8Var.J0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        wn8Var.J2 = new n86[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            wn8Var.J2[i6] = new b31(context3, wn8Var.J0, (byte) 6);
                            wn8Var.J2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            wn8Var.J2[i6].setTextSize(1, 16.0f);
                            wn8Var.J2[i6].setTypeface(hm.o());
                            wn8Var.J2[i6].setGravity(1);
                            asb.X(wn8Var.J2[i6], brb.G6, wn8Var.J0);
                            asb.G(wn8Var.J2[i6], brb.J6, wn8Var.J0);
                            wn8Var.I2.addView(wn8Var.J2[i6], dve.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (wn8Var.I2.getParent() != null) {
                        ((ViewGroup) wn8Var.I2.getParent()).removeView(wn8Var.I2);
                    }
                    qrbVar.addView(wn8Var.I2, dve.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (wn8Var.K2 == null) {
                        n86 n86Var = new n86(wn8Var.getContext(), wn8Var.J0);
                        wn8Var.K2 = n86Var;
                        n86Var.setTextSize(1, 14.0f);
                        wn8Var.K2.setGravity(1);
                        asb.X(wn8Var.K2, brb.G6, wn8Var.J0);
                        asb.G(wn8Var.K2, brb.J6, wn8Var.J0);
                    }
                    if (wn8Var.K2.getParent() != null) {
                        ((ViewGroup) wn8Var.K2.getParent()).removeView(wn8Var.K2);
                    }
                    qrbVar.addView(wn8Var.K2, dve.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    wn8Var.f1(false);
                    wn8Var.l2 = new vb(context3, (byte) 5);
                    a46 a46Var = new a46((byte) 14, context3, this);
                    a46Var.setClipChildren(false);
                    a46Var.addView(wn8Var.l2);
                    a46Var.addView(qrbVar);
                    la4 la4Var = wn8Var.m2;
                    view4 = a46Var;
                    if (la4Var != null) {
                        la4Var.setStarParticlesView(wn8Var.l2);
                        view4 = a46Var;
                    }
                } else if (i == 2) {
                    int i7 = brb.a7;
                    kfa kfaVar = new kfa(context3, brb.v0(i7, wn8Var.J0), 0);
                    asb.h(i7, wn8Var.J0, kfaVar);
                    view4 = kfaVar;
                } else if (i == 3) {
                    view4 = new w72(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new vn8(this, context3, wn8Var.J0);
                } else {
                    iob iobVar = new iob(context3, wn8Var.J0);
                    iobVar.setBackground(true);
                    String M0 = nd6.M0(2131749419, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = brb.Xc;
                    iobVar.setText(hm.G2(hm.N2(M0, i8, 0, new Runnable(this) { // from class: un8
                        public final /* synthetic */ ny0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            ny0 ny0Var = this.b;
                            switch (b5) {
                                case 0:
                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131743817, null));
                                    break;
                                default:
                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131746478, null));
                                    break;
                            }
                        }
                    }, null), hm.N2(nd6.M0(2131749420, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: un8
                        public final /* synthetic */ ny0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            ny0 ny0Var = this.b;
                            switch (b5) {
                                case 0:
                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131743817, null));
                                    break;
                                default:
                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131746478, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = iobVar;
                }
                view4.setLayoutParams(new ja9(-1, -2));
                wn8Var.Z0(i, view4);
                return new e99(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new fh5(context4);
                } else if (i == 1) {
                    frameLayout = new xnb(context4);
                } else if (i == 2) {
                    rpb rpbVar = new rpb(context4);
                    rpbVar.setCanDisable(true);
                    frameLayout = rpbVar;
                } else {
                    frameLayout = new job(context4);
                }
                frameLayout.setLayoutParams(new ja9(-1, -2));
                return new e99(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new h75(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    py9 py9Var = new py9(context5);
                    tha thaVar = new tha(2, null, context5);
                    py9Var.a = thaVar;
                    thaVar.r.setVisibility(8);
                    py9Var.addView(thaVar);
                    frameLayout2 = py9Var;
                } else {
                    frameLayout2 = new qy9(viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new ja9(-1, -2));
                return new e99(frameLayout2);
            case 9:
                iz9 iz9Var = (iz9) obj;
                return new e99(new hz9(iz9Var, iz9Var.getContext()));
            case 10:
                oy0 oy0Var = new oy0(((sxa) obj).getContext());
                oy0Var.a = 0;
                return new e99(oy0Var);
            case 11:
                m3c m3cVar = new m3c((o3c) obj, viewGroup.getContext());
                m3cVar.setLayoutParams(new ja9(-2, -1));
                return new e99(m3cVar);
            default:
                izc izcVar = (izc) obj;
                return new e99(new dzc(izcVar.F, izcVar.c));
        }
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        switch (this.c) {
            case 9:
                iz9 iz9Var = (iz9) this.d;
                ArrayList arrayList = iz9Var.r;
                int b = xa9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((hz9) xa9Var.a).a(((fz9) arrayList.get(b)).a.h == iz9Var.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ny0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(xa9 xa9Var, int i) {
    }

    private final void G(xa9 xa9Var, int i) {
    }
}
