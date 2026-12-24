// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class dk6 extends yh0 {
    public int E;
    public yfa F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public fc7 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final k0c T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public vj6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public dk6(Context context, int i, long j, boolean z, k0c k0cVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = znc.t0;
        this.N = -1;
        this.Q = new ArrayList();
        this.U = true;
        this.b0 = false;
        this.c0 = false;
        this.Y = z3;
        this.y = context;
        this.L = i;
        this.M = j;
        this.S = z;
        this.T = k0cVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 6) {
            if (qk6.f(this.x).h(this.M) == null && this.G == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.H;
        byte b = this.L;
        if (b == 8) {
            if (location == null && (location = this.G) == null) {
                return;
            }
            this.R = true;
            Q();
            qk6.d(location, this.e ? 1 : 0, this);
            return;
        }
        if (b != 4) {
            if (location != null) {
                Location location2 = this.K;
                if (location2 == null || location2.distanceTo(location) > 20.0f) {
                    this.J = null;
                }
                this.R = true;
                Q();
                qk6.d(location, this.d ? 2 : 0, this);
                return;
            }
            return;
        }
        if (location == null && (location = this.G) == null) {
            return;
        }
        Location location3 = this.K;
        if (location3 == null || location3.distanceTo(location) > 100.0f) {
            this.J = null;
        }
        this.R = true;
        Q();
        qk6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.L;
        if (b == 4) {
            if (this.J == null) {
                return null;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
            tL_messageMediaVenue.address = this.J;
            TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
            tL_messageMediaVenue.geo = tL_geoPoint;
            Location location = this.H;
            if (location != null) {
                tL_geoPoint.lat = location.getLatitude();
                tL_messageMediaVenue.geo._long = this.H.getLongitude();
                return tL_messageMediaVenue;
            }
            Location location2 = this.G;
            if (location2 != null) {
                tL_geoPoint.lat = location2.getLatitude();
                tL_messageMediaVenue.geo._long = this.G.getLongitude();
            }
            return tL_messageMediaVenue;
        }
        fc7 fc7Var = this.O;
        if (fc7Var != null) {
            if (i == 1) {
                return fc7Var;
            }
            if (i <= 4 || i >= this.Q.size() + 5) {
                return null;
            }
            return this.Q.get(i - 5);
        }
        int i2 = 2;
        if (b != 2) {
            return null;
        }
        pk6 h = qk6.f(this.x).h(this.M);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.Q.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        this.R = false;
        this.K = location;
        byte b = this.L;
        if (b == 8) {
            this.J = str2;
        } else {
            this.J = str;
        }
        if (b == 7 && this.c0) {
            this.V = null;
            this.W = null;
        }
        boolean z = this.W != null;
        if (b != 7) {
            Q();
            return;
        }
        this.V = tL_messageMediaVenue;
        this.W = tL_messageMediaVenue2;
        if (z != (tL_messageMediaVenue2 == null)) {
            m(1, 2);
            return;
        }
        g(1);
        if (this.W == null) {
            s(2);
        } else {
            i(2);
        }
    }

    public final void L(Location location) {
        this.H = location;
        H();
        Q();
    }

    public final void M(Location location) {
        int i;
        boolean z = this.G == null;
        this.G = location;
        if (this.H == null) {
            H();
        }
        if (z && (i = this.N) > 0) {
            g(i);
        }
        if (this.O != null) {
            h(1, new Object());
            if (this.Q.isEmpty()) {
                return;
            }
            n(2, this.Q.size(), new Object());
            return;
        }
        if (this.L != 2) {
            Q();
        } else {
            if (this.Q.isEmpty()) {
                return;
            }
            n(2, this.Q.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.Q = new ArrayList(arrayList);
        long e = znc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((xj6) this.Q.get(i)).a == e || ((xj6) this.Q.get(i)).b.out) {
                this.Q.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.b0 == z && this.c0 == z2) {
            return;
        }
        this.b0 = z;
        this.c0 = z2;
        if (z2) {
            this.V = null;
            this.W = null;
        }
        f();
    }

    public final void P(int i) {
        this.E = i;
        FrameLayout frameLayout = this.d0;
        if (frameLayout != null) {
            oi9 oi9Var = (oi9) frameLayout.getLayoutParams();
            if (oi9Var == null) {
                oi9Var = new oi9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) oi9Var).height = this.E;
            }
            this.d0.setLayoutParams(oi9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(yfa yfaVar) {
        String str;
        if (yfaVar != null) {
            byte b = this.L;
            if (b == 8) {
                yfaVar.b(wi6.M0(2131745095, null), !TextUtils.isEmpty(this.I) ? this.I : !TextUtils.isEmpty(this.J) ? this.J : this.R ? wi6.M0(2131748448, null) : wi6.M0(2131743354, null));
                yfaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    yfaVar.b(wi6.M0(2131745195, null), wi6.a0(null, null, 2131754688, wi6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    yfaVar.setHasLocation(true);
                    return;
                } else {
                    yfaVar.b(wi6.M0(2131745195, null), this.b0 ? "" : wi6.M0(2131748448, null));
                    yfaVar.setHasLocation(!this.b0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (TextUtils.isEmpty(this.J)) {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = wi6.M0(2131748448, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = wi6.M0(2131748448, null);
                    }
                }
            } else {
                str = this.J;
            }
            if (this.X) {
                yfaVar.b(wi6.M0(2131753922, null), str);
            } else if (b == 4) {
                yfaVar.b(wi6.M0(2131752167, null), str);
            } else {
                yfaVar.b(wi6.M0(2131745174, null), str);
            }
            yfaVar.setHasLocation(true);
        }
    }

    @Override // gi9
    public final int b() {
        byte b = this.L;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.S;
            if (b == 7) {
                r2 = (this.W != null ? 1 : 0) + 2 + (z ? 1 : 0);
            } else if (this.O != null) {
                if (!this.Q.isEmpty()) {
                    r5 = this.Q.size() + 3;
                } else if (!this.Y) {
                    r5 = 1;
                }
                r2 = 2 + r5;
            } else if (b == 2) {
                pk6 h = qk6.f(this.x).h(this.M);
                int size = this.Q.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    r5 = 1;
                }
                r2 = size + r5;
            } else {
                r2 = (b == 1 ? 3 : 2) + (z ? 1 : 0);
            }
        }
        return (this.Z == null || !this.a0) ? r2 : r2 + 1;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == b() - 1 && this.Z != null && this.a0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.L;
        if (b == 6) {
            return 8;
        }
        if (this.S && i == b() - 1) {
            return 11;
        }
        if (b == 5) {
            return 8;
        }
        if (b != 4) {
            pk6 h = (b == 2 || b == 1) ? qk6.f(this.x).h(this.M) : null;
            if (this.O != null) {
                if (this.Q.isEmpty()) {
                    return i == 2 ? 9 : 8;
                }
                if (i == 2) {
                    return 10;
                }
                if (i == 3) {
                    return 2;
                }
                if (i != 4) {
                    return 8;
                }
                this.N = i;
                return 6;
            }
            if (b == 2) {
                if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                    if (i != 1) {
                        return 8;
                    }
                    if (h == null || h.d != Integer.MAX_VALUE) {
                        this.N = i;
                        return 6;
                    }
                }
                return 7;
            }
            if (b == 1 && i == 2) {
                if (h != null) {
                    this.N = -1;
                    return 7;
                }
                this.N = i;
                return 6;
            }
            if (b == 7) {
                return 12;
            }
        }
        return 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            oi9 oi9Var = (oi9) view.getLayoutParams();
            if (oi9Var == null) {
                oi9Var = new oi9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) oi9Var).height = this.E;
            }
            view.setLayoutParams(oi9Var);
            return;
        }
        if (i2 == 1) {
            yfa yfaVar = (yfa) view;
            yfa yfaVar2 = this.F;
            if (yfaVar2 == null || !yfaVar2.isAttachedToWindow()) {
                this.F = yfaVar;
            }
            R(yfaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((jm5) view).setText(wi6.M0(2131748506, null));
            return;
        }
        if (i2 == 6) {
            yfa yfaVar3 = (yfa) view;
            yfaVar3.setHasLocation(this.G != null);
            int i4 = i + 1;
            yfaVar3.y = i4 < b() && d(i4) == 7;
            yfaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((yfa) view).setHasLocation(this.G != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                gk6 gk6Var = (gk6) view;
                if (this.c0) {
                    gk6Var.a(null, 2, i == 1 && this.W != null, false);
                    return;
                } else if (i == 1) {
                    gk6Var.a(this.V, 2, this.W != null, this.U);
                    return;
                } else {
                    gk6Var.a(this.W, 2, false, this.U);
                    return;
                }
            }
            return;
        }
        eva evaVar = (eva) view;
        if (this.L == 6) {
            evaVar.b(this.O, this.G, this.b0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.P;
        long j = this.M;
        if (tL_channelLocation != null) {
            TextView textView = evaVar.f;
            Location location = evaVar.y;
            mf0 mf0Var = evaVar.c;
            evaVar.F = znc.t0;
            String str = tL_channelLocation.address;
            evaVar.n = null;
            boolean D = qi3.D(j);
            int i5 = evaVar.F;
            String str2 = "";
            if (D) {
                TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(j));
                if (Z1 != null) {
                    evaVar.n = new ad0(0, Z1);
                    str2 = moc.r(Z1);
                    mf0Var.g(Z1, evaVar.n);
                }
            } else {
                TLRPC.Chat M0 = pk7.u1(i5).M0(Long.valueOf(-j));
                if (M0 != null) {
                    ad0 ad0Var = new ad0(M0);
                    evaVar.n = ad0Var;
                    str2 = M0.title;
                    mf0Var.g(M0, ad0Var);
                }
            }
            evaVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            evaVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        fc7 fc7Var = this.O;
        if (fc7Var != null) {
            if (i == 1) {
                evaVar.b(fc7Var, this.G, this.b0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        pk6 h = qk6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.Q.size()) {
            return;
        }
        xj6 xj6Var = (xj6) this.Q.get(i6);
        Location location2 = this.G;
        mf0 mf0Var2 = evaVar.c;
        xxa xxaVar = evaVar.d;
        Location location3 = evaVar.y;
        evaVar.x = xj6Var;
        boolean D2 = qi3.D(xj6Var.a);
        int i7 = evaVar.F;
        if (D2) {
            TLRPC.User Z12 = pk7.u1(i7).Z1(Long.valueOf(xj6Var.a));
            if (Z12 != null) {
                evaVar.n.q(Z12);
                xxaVar.l(yx2.m(0, Z12.first_name, Z12.last_name), false);
                mf0Var2.g(Z12, evaVar.n);
            }
        } else {
            TLRPC.Chat M02 = pk7.u1(i7).M0(Long.valueOf(-xj6Var.a));
            if (M02 != null) {
                evaVar.n.p(M02);
                xxaVar.l(M02.title, false);
                mf0Var2.g(M02, evaVar.n);
            }
        }
        xq5 a = xj6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = xj6Var.b.edit_date;
        String D3 = wi6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = evaVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + wi6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            k0c k0cVar = this.T;
            if (i == 1) {
                view = new yfa(k0cVar, context, false, false);
            } else if (i != 2) {
                long j = this.M;
                switch (i) {
                    case 6:
                        yfa yfaVar = new yfa(k0cVar, context, true, false);
                        yfaVar.setDialogId(j);
                        view = yfaVar;
                        break;
                    case 7:
                        yfa yfaVar2 = new yfa(k0cVar, context, true, true);
                        yfaVar2.setDialogId(j);
                        view = yfaVar2;
                        break;
                    case 8:
                        byte b = this.L;
                        view2 = new eva((b == 4 || b == 5 || b == 3) ? 16 : 54, k0cVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        rk6 rk6Var = new rk6(context, k0cVar);
                        rk6Var.setOnButtonClick(new uf5(this, (byte) 24));
                        view2 = rk6Var;
                        view = view2;
                        break;
                    case 10:
                        View aoaVar = new aoa(context, (nu9) null);
                        new jp2(new ColorDrawable(p0c.u0(p0c.U6, k0cVar)), p0c.X0(context, R.drawable.greydivider_bottom, p0c.V6)).x = true;
                        view = aoaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        gk6 gk6Var = new gk6(context, k0cVar);
                        gk6Var.setAllowTextAnimation(true);
                        view = gk6Var;
                        break;
                    case 13:
                        view = this.Z;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new jm5(context, k0cVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new oi9(-1, this.E));
            view = frameLayout;
        }
        return new lh9(view);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        if (cj9Var.f == 1) {
            this.F = (yfa) cj9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
