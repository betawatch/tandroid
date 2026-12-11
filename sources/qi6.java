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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class qi6 extends yh0 {
    public int E;
    public sca F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public ca7 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final ewb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public ii6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public qi6(Context context, int i, long j, boolean z, ewb ewbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = djc.t0;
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
        this.T = ewbVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 6) {
            if (dj6.f(this.x).h(this.M) == null && this.G == null) {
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
            dj6.d(location, this.e ? 1 : 0, this);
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
                dj6.d(location, this.d ? 2 : 0, this);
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
        dj6.d(location, 0, this);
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
        ca7 ca7Var = this.O;
        if (ca7Var != null) {
            if (i == 1) {
                return ca7Var;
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
        cj6 h = dj6.f(this.x).h(this.M);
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
            r(2);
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
        long e = djc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((ki6) this.Q.get(i)).a == e || ((ki6) this.Q.get(i)).b.out) {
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
            lf9 lf9Var = (lf9) frameLayout.getLayoutParams();
            if (lf9Var == null) {
                lf9Var = new lf9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) lf9Var).height = this.E;
            }
            this.d0.setLayoutParams(lf9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(sca scaVar) {
        String str;
        if (scaVar != null) {
            byte b = this.L;
            if (b == 8) {
                scaVar.b(jh6.M0(2131745161, null), !TextUtils.isEmpty(this.I) ? this.I : !TextUtils.isEmpty(this.J) ? this.J : this.R ? jh6.M0(2131748506, null) : jh6.M0(2131743451, null));
                scaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    scaVar.b(jh6.M0(2131745261, null), jh6.a0(null, null, 2131754688, jh6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    scaVar.setHasLocation(true);
                    return;
                } else {
                    scaVar.b(jh6.M0(2131745261, null), this.b0 ? "" : jh6.M0(2131748506, null));
                    scaVar.setHasLocation(!this.b0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (TextUtils.isEmpty(this.J)) {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = jh6.M0(2131748506, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = jh6.M0(2131748506, null);
                    }
                }
            } else {
                str = this.J;
            }
            if (this.X) {
                scaVar.b(jh6.M0(2131753922, null), str);
            } else if (b == 4) {
                scaVar.b(jh6.M0(2131752170, null), str);
            } else {
                scaVar.b(jh6.M0(2131745240, null), str);
            }
            scaVar.setHasLocation(true);
        }
    }

    @Override // df9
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
                cj6 h = dj6.f(this.x).h(this.M);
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

    @Override // df9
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
            cj6 h = (b == 2 || b == 1) ? dj6.f(this.x).h(this.M) : null;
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

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            lf9 lf9Var = (lf9) view.getLayoutParams();
            if (lf9Var == null) {
                lf9Var = new lf9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) lf9Var).height = this.E;
            }
            view.setLayoutParams(lf9Var);
            return;
        }
        if (i2 == 1) {
            sca scaVar = (sca) view;
            sca scaVar2 = this.F;
            if (scaVar2 == null || !scaVar2.isAttachedToWindow()) {
                this.F = scaVar;
            }
            R(scaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((yk5) view).setText(jh6.M0(2131748564, null));
            return;
        }
        if (i2 == 6) {
            sca scaVar3 = (sca) view;
            scaVar3.setHasLocation(this.G != null);
            int i4 = i + 1;
            scaVar3.y = i4 < b() && d(i4) == 7;
            scaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((sca) view).setHasLocation(this.G != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                ti6 ti6Var = (ti6) view;
                if (this.c0) {
                    ti6Var.a(null, 2, i == 1 && this.W != null, false);
                    return;
                } else if (i == 1) {
                    ti6Var.a(this.V, 2, this.W != null, this.U);
                    return;
                } else {
                    ti6Var.a(this.W, 2, false, this.U);
                    return;
                }
            }
            return;
        }
        yra yraVar = (yra) view;
        if (this.L == 6) {
            yraVar.b(this.O, this.G, this.b0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.P;
        long j = this.M;
        if (tL_channelLocation != null) {
            TextView textView = yraVar.f;
            Location location = yraVar.y;
            lf0 lf0Var = yraVar.c;
            yraVar.F = djc.t0;
            String str = tL_channelLocation.address;
            yraVar.n = null;
            boolean D = fi3.D(j);
            int i5 = yraVar.F;
            String str2 = "";
            if (D) {
                TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(j));
                if (X1 != null) {
                    yraVar.n = new zc0(0, X1);
                    str2 = rjc.r(X1);
                    lf0Var.g(X1, yraVar.n);
                }
            } else {
                TLRPC.Chat M0 = li7.s1(i5).M0(Long.valueOf(-j));
                if (M0 != null) {
                    zc0 zc0Var = new zc0(M0);
                    yraVar.n = zc0Var;
                    str2 = M0.title;
                    lf0Var.g(M0, zc0Var);
                }
            }
            yraVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            yraVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        ca7 ca7Var = this.O;
        if (ca7Var != null) {
            if (i == 1) {
                yraVar.b(ca7Var, this.G, this.b0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        cj6 h = dj6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.Q.size()) {
            return;
        }
        ki6 ki6Var = (ki6) this.Q.get(i6);
        Location location2 = this.G;
        lf0 lf0Var2 = yraVar.c;
        kua kuaVar = yraVar.d;
        Location location3 = yraVar.y;
        yraVar.x = ki6Var;
        boolean D2 = fi3.D(ki6Var.a);
        int i7 = yraVar.F;
        if (D2) {
            TLRPC.User X12 = li7.s1(i7).X1(Long.valueOf(ki6Var.a));
            if (X12 != null) {
                yraVar.n.q(X12);
                kuaVar.l(px2.m(0, X12.first_name, X12.last_name), false);
                lf0Var2.g(X12, yraVar.n);
            }
        } else {
            TLRPC.Chat M02 = li7.s1(i7).M0(Long.valueOf(-ki6Var.a));
            if (M02 != null) {
                yraVar.n.p(M02);
                kuaVar.l(M02.title, false);
                lf0Var2.g(M02, yraVar.n);
            }
        }
        mp5 a = ki6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = ki6Var.b.edit_date;
        String D3 = jh6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = yraVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + jh6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            ewb ewbVar = this.T;
            if (i == 1) {
                view = new sca(ewbVar, context, false, false);
            } else if (i != 2) {
                long j = this.M;
                switch (i) {
                    case 6:
                        sca scaVar = new sca(ewbVar, context, true, false);
                        scaVar.setDialogId(j);
                        view = scaVar;
                        break;
                    case 7:
                        sca scaVar2 = new sca(ewbVar, context, true, true);
                        scaVar2.setDialogId(j);
                        view = scaVar2;
                        break;
                    case 8:
                        byte b = this.L;
                        view2 = new yra((b == 4 || b == 5 || b == 3) ? 16 : 54, ewbVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        ej6 ej6Var = new ej6(context, ewbVar);
                        ej6Var.setOnButtonClick(new tf5(this, (byte) 23));
                        view2 = ej6Var;
                        view = view2;
                        break;
                    case 10:
                        View mkaVar = new mka(context, (gp9) null);
                        new zo2(new ColorDrawable(jwb.w0(jwb.a7, ewbVar)), jwb.X0(context, R.drawable.greydivider_bottom, jwb.b7)).x = true;
                        view = mkaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        ti6 ti6Var = new ti6(context, ewbVar);
                        ti6Var.setAllowTextAnimation(true);
                        view = ti6Var;
                        break;
                    case 13:
                        view = this.Z;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new yk5(context, ewbVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new lf9(-1, this.E));
            view = frameLayout;
        }
        return new ie9(view);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        if (zf9Var.f == 1) {
            this.F = (sca) zf9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
