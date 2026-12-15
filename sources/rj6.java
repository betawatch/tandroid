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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class rj6 extends yh0 {
    public int E;
    public cea F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public db7 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final cyb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public jj6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public rj6(Context context, int i, long j, boolean z, cyb cybVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = ilc.t0;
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
        this.T = cybVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 6) {
            if (ek6.f(this.x).h(this.M) == null && this.G == null) {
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
            ek6.d(location, this.e ? 1 : 0, this);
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
                ek6.d(location, this.d ? 2 : 0, this);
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
        ek6.d(location, 0, this);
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
        db7 db7Var = this.O;
        if (db7Var != null) {
            if (i == 1) {
                return db7Var;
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
        dk6 h = ek6.f(this.x).h(this.M);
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
        long e = ilc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((lj6) this.Q.get(i)).a == e || ((lj6) this.Q.get(i)).b.out) {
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
            tg9 tg9Var = (tg9) frameLayout.getLayoutParams();
            if (tg9Var == null) {
                tg9Var = new tg9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) tg9Var).height = this.E;
            }
            this.d0.setLayoutParams(tg9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(cea ceaVar) {
        String str;
        if (ceaVar != null) {
            byte b = this.L;
            if (b == 8) {
                ceaVar.b(ki6.M0(2131745145, null), !TextUtils.isEmpty(this.I) ? this.I : !TextUtils.isEmpty(this.J) ? this.J : this.R ? ki6.M0(2131748497, null) : ki6.M0(2131743435, null));
                ceaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    ceaVar.b(ki6.M0(2131745245, null), ki6.a0(null, null, 2131754688, ki6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    ceaVar.setHasLocation(true);
                    return;
                } else {
                    ceaVar.b(ki6.M0(2131745245, null), this.b0 ? "" : ki6.M0(2131748497, null));
                    ceaVar.setHasLocation(!this.b0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (TextUtils.isEmpty(this.J)) {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = ki6.M0(2131748497, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = ki6.M0(2131748497, null);
                    }
                }
            } else {
                str = this.J;
            }
            if (this.X) {
                ceaVar.b(ki6.M0(2131753922, null), str);
            } else if (b == 4) {
                ceaVar.b(ki6.M0(2131752170, null), str);
            } else {
                ceaVar.b(ki6.M0(2131745224, null), str);
            }
            ceaVar.setHasLocation(true);
        }
    }

    @Override // lg9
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
                dk6 h = ek6.f(this.x).h(this.M);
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

    @Override // lg9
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
            dk6 h = (b == 2 || b == 1) ? ek6.f(this.x).h(this.M) : null;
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

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            tg9 tg9Var = (tg9) view.getLayoutParams();
            if (tg9Var == null) {
                tg9Var = new tg9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) tg9Var).height = this.E;
            }
            view.setLayoutParams(tg9Var);
            return;
        }
        if (i2 == 1) {
            cea ceaVar = (cea) view;
            cea ceaVar2 = this.F;
            if (ceaVar2 == null || !ceaVar2.isAttachedToWindow()) {
                this.F = ceaVar;
            }
            R(ceaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((yl5) view).setText(ki6.M0(2131748555, null));
            return;
        }
        if (i2 == 6) {
            cea ceaVar3 = (cea) view;
            ceaVar3.setHasLocation(this.G != null);
            int i4 = i + 1;
            ceaVar3.y = i4 < b() && d(i4) == 7;
            ceaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((cea) view).setHasLocation(this.G != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                uj6 uj6Var = (uj6) view;
                if (this.c0) {
                    uj6Var.a(null, 2, i == 1 && this.W != null, false);
                    return;
                } else if (i == 1) {
                    uj6Var.a(this.V, 2, this.W != null, this.U);
                    return;
                } else {
                    uj6Var.a(this.W, 2, false, this.U);
                    return;
                }
            }
            return;
        }
        nta ntaVar = (nta) view;
        if (this.L == 6) {
            ntaVar.b(this.O, this.G, this.b0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.P;
        long j = this.M;
        if (tL_channelLocation != null) {
            TextView textView = ntaVar.f;
            Location location = ntaVar.y;
            mf0 mf0Var = ntaVar.c;
            ntaVar.F = ilc.t0;
            String str = tL_channelLocation.address;
            ntaVar.n = null;
            boolean D = si3.D(j);
            int i5 = ntaVar.F;
            String str2 = "";
            if (D) {
                TLRPC.User X1 = oj7.s1(i5).X1(Long.valueOf(j));
                if (X1 != null) {
                    ntaVar.n = new ad0(0, X1);
                    str2 = wlc.r(X1);
                    mf0Var.g(X1, ntaVar.n);
                }
            } else {
                TLRPC.Chat M0 = oj7.s1(i5).M0(Long.valueOf(-j));
                if (M0 != null) {
                    ad0 ad0Var = new ad0(M0);
                    ntaVar.n = ad0Var;
                    str2 = M0.title;
                    mf0Var.g(M0, ad0Var);
                }
            }
            ntaVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            ntaVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        db7 db7Var = this.O;
        if (db7Var != null) {
            if (i == 1) {
                ntaVar.b(db7Var, this.G, this.b0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        dk6 h = ek6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.Q.size()) {
            return;
        }
        lj6 lj6Var = (lj6) this.Q.get(i6);
        Location location2 = this.G;
        mf0 mf0Var2 = ntaVar.c;
        yva yvaVar = ntaVar.d;
        Location location3 = ntaVar.y;
        ntaVar.x = lj6Var;
        boolean D2 = si3.D(lj6Var.a);
        int i7 = ntaVar.F;
        if (D2) {
            TLRPC.User X12 = oj7.s1(i7).X1(Long.valueOf(lj6Var.a));
            if (X12 != null) {
                ntaVar.n.q(X12);
                yvaVar.l(by2.m(0, X12.first_name, X12.last_name), false);
                mf0Var2.g(X12, ntaVar.n);
            }
        } else {
            TLRPC.Chat M02 = oj7.s1(i7).M0(Long.valueOf(-lj6Var.a));
            if (M02 != null) {
                ntaVar.n.p(M02);
                yvaVar.l(M02.title, false);
                mf0Var2.g(M02, ntaVar.n);
            }
        }
        mq5 a = lj6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = lj6Var.b.edit_date;
        String D3 = ki6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = ntaVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + ki6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            cyb cybVar = this.T;
            if (i == 1) {
                view = new cea(cybVar, context, false, false);
            } else if (i != 2) {
                long j = this.M;
                switch (i) {
                    case 6:
                        cea ceaVar = new cea(cybVar, context, true, false);
                        ceaVar.setDialogId(j);
                        view = ceaVar;
                        break;
                    case 7:
                        cea ceaVar2 = new cea(cybVar, context, true, true);
                        ceaVar2.setDialogId(j);
                        view = ceaVar2;
                        break;
                    case 8:
                        byte b = this.L;
                        view2 = new nta((b == 4 || b == 5 || b == 3) ? 16 : 54, cybVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        fk6 fk6Var = new fk6(context, cybVar);
                        fk6Var.setOnButtonClick(new tg5(this, (byte) 23));
                        view2 = fk6Var;
                        view = view2;
                        break;
                    case 10:
                        View cmaVar = new cma(context, (ss9) null);
                        new lp2(new ColorDrawable(gyb.u0(gyb.U6, cybVar)), gyb.W0(context, R.drawable.greydivider_bottom, gyb.V6)).x = true;
                        view = cmaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        uj6 uj6Var = new uj6(context, cybVar);
                        uj6Var.setAllowTextAnimation(true);
                        view = uj6Var;
                        break;
                    case 13:
                        view = this.Z;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new yl5(context, cybVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new tg9(-1, this.E));
            view = frameLayout;
        }
        return new qf9(view);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        if (hh9Var.f == 1) {
            this.F = (cea) hh9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
