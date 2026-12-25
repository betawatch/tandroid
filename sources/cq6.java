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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class cq6 extends kj0 {
    public int H;
    public oma I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public qh7 R;
    public TLRPC.TL_channelLocation S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final z6c W;
    public boolean X;
    public TLRPC.TL_messageMediaVenue Y;
    public TLRPC.TL_messageMediaVenue Z;
    public boolean a0;
    public final boolean b0;
    public up6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public cq6(Context context, int i, long j, boolean z, z6c z6cVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = yuc.w0;
        this.Q = -1;
        this.T = new ArrayList();
        this.X = true;
        this.e0 = false;
        this.f0 = false;
        this.b0 = z3;
        this.y = context;
        this.O = i;
        this.P = j;
        this.V = z;
        this.W = z6cVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 6) {
            if (pq6.f(this.x).h(this.P) == null && this.J == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.K;
        byte b = this.O;
        if (b == 8) {
            if (location == null && (location = this.J) == null) {
                return;
            }
            this.U = true;
            Q();
            pq6.d(location, this.e ? 1 : 0, this);
            return;
        }
        if (b != 4) {
            if (location != null) {
                Location location2 = this.N;
                if (location2 == null || location2.distanceTo(location) > 20.0f) {
                    this.M = null;
                }
                this.U = true;
                Q();
                pq6.d(location, this.d ? 2 : 0, this);
                return;
            }
            return;
        }
        if (location == null && (location = this.J) == null) {
            return;
        }
        Location location3 = this.N;
        if (location3 == null || location3.distanceTo(location) > 100.0f) {
            this.M = null;
        }
        this.U = true;
        Q();
        pq6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.O;
        if (b == 4) {
            if (this.M == null) {
                return null;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
            tL_messageMediaVenue.address = this.M;
            TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
            tL_messageMediaVenue.geo = tL_geoPoint;
            Location location = this.K;
            if (location != null) {
                tL_geoPoint.lat = location.getLatitude();
                tL_messageMediaVenue.geo._long = this.K.getLongitude();
                return tL_messageMediaVenue;
            }
            Location location2 = this.J;
            if (location2 != null) {
                tL_geoPoint.lat = location2.getLatitude();
                tL_messageMediaVenue.geo._long = this.J.getLongitude();
            }
            return tL_messageMediaVenue;
        }
        qh7 qh7Var = this.R;
        if (qh7Var != null) {
            if (i == 1) {
                return qh7Var;
            }
            if (i <= 4 || i >= this.T.size() + 5) {
                return null;
            }
            return this.T.get(i - 5);
        }
        int i2 = 2;
        if (b != 2) {
            return null;
        }
        oq6 h = pq6.f(this.x).h(this.P);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.T.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        this.U = false;
        this.N = location;
        byte b = this.O;
        if (b == 8) {
            this.M = str2;
        } else {
            this.M = str;
        }
        if (b == 7 && this.f0) {
            this.Y = null;
            this.Z = null;
        }
        boolean z = this.Z != null;
        if (b != 7) {
            Q();
            return;
        }
        this.Y = tL_messageMediaVenue;
        this.Z = tL_messageMediaVenue2;
        if (z != (tL_messageMediaVenue2 == null)) {
            m(1, 2);
            return;
        }
        g(1);
        if (this.Z == null) {
            s(2);
        } else {
            i(2);
        }
    }

    public final void L(Location location) {
        this.K = location;
        H();
        Q();
    }

    public final void M(Location location) {
        int i;
        boolean z = this.J == null;
        this.J = location;
        if (this.K == null) {
            H();
        }
        if (z && (i = this.Q) > 0) {
            g(i);
        }
        if (this.R != null) {
            h(1, new Object());
            if (this.T.isEmpty()) {
                return;
            }
            n(2, this.T.size(), new Object());
            return;
        }
        if (this.O != 2) {
            Q();
        } else {
            if (this.T.isEmpty()) {
                return;
            }
            n(2, this.T.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.T = new ArrayList(arrayList);
        long e = yuc.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((wp6) this.T.get(i)).a == e || ((wp6) this.T.get(i)).b.out) {
                this.T.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.e0 == z && this.f0 == z2) {
            return;
        }
        this.e0 = z;
        this.f0 = z2;
        if (z2) {
            this.Y = null;
            this.Z = null;
        }
        f();
    }

    public final void P(int i) {
        this.H = i;
        FrameLayout frameLayout = this.g0;
        if (frameLayout != null) {
            ho9 ho9Var = (ho9) frameLayout.getLayoutParams();
            if (ho9Var == null) {
                ho9Var = new ho9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) ho9Var).height = this.H;
            }
            this.g0.setLayoutParams(ho9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(oma omaVar) {
        String str;
        if (omaVar != null) {
            byte b = this.O;
            if (b == 8) {
                omaVar.b(uo6.M0(2131745067, null), !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? this.M : this.U ? uo6.M0(2131748418, null) : uo6.M0(2131743326, null));
                omaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    omaVar.b(uo6.M0(2131745167, null), uo6.a0(null, null, 2131754688, uo6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    omaVar.setHasLocation(true);
                    return;
                } else {
                    omaVar.b(uo6.M0(2131745167, null), this.e0 ? "" : uo6.M0(2131748418, null));
                    omaVar.setHasLocation(!this.e0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (TextUtils.isEmpty(this.M)) {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = uo6.M0(2131748418, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = uo6.M0(2131748418, null);
                    }
                }
            } else {
                str = this.M;
            }
            if (this.a0) {
                omaVar.b(uo6.M0(2131753890, null), str);
            } else if (b == 4) {
                omaVar.b(uo6.M0(2131752135, null), str);
            } else {
                omaVar.b(uo6.M0(2131745146, null), str);
            }
            omaVar.setHasLocation(true);
        }
    }

    @Override // zn9
    public final int b() {
        byte b = this.O;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.V;
            if (b == 7) {
                r2 = (this.Z != null ? 1 : 0) + 2 + (z ? 1 : 0);
            } else if (this.R != null) {
                if (!this.T.isEmpty()) {
                    r5 = this.T.size() + 3;
                } else if (!this.b0) {
                    r5 = 1;
                }
                r2 = 2 + r5;
            } else if (b == 2) {
                oq6 h = pq6.f(this.x).h(this.P);
                int size = this.T.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    r5 = 1;
                }
                r2 = size + r5;
            } else {
                r2 = (b == 1 ? 3 : 2) + (z ? 1 : 0);
            }
        }
        return (this.c0 == null || !this.d0) ? r2 : r2 + 1;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == b() - 1 && this.c0 != null && this.d0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.O;
        if (b == 6) {
            return 8;
        }
        if (this.V && i == b() - 1) {
            return 11;
        }
        if (b == 5) {
            return 8;
        }
        if (b != 4) {
            oq6 h = (b == 2 || b == 1) ? pq6.f(this.x).h(this.P) : null;
            if (this.R != null) {
                if (this.T.isEmpty()) {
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
                this.Q = i;
                return 6;
            }
            if (b == 2) {
                if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                    if (i != 1) {
                        return 8;
                    }
                    if (h == null || h.d != Integer.MAX_VALUE) {
                        this.Q = i;
                        return 6;
                    }
                }
                return 7;
            }
            if (b == 1 && i == 2) {
                if (h != null) {
                    this.Q = -1;
                    return 7;
                }
                this.Q = i;
                return 6;
            }
            if (b == 7) {
                return 12;
            }
        }
        return 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            ho9 ho9Var = (ho9) view.getLayoutParams();
            if (ho9Var == null) {
                ho9Var = new ho9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) ho9Var).height = this.H;
            }
            view.setLayoutParams(ho9Var);
            return;
        }
        if (i2 == 1) {
            oma omaVar = (oma) view;
            oma omaVar2 = this.I;
            if (omaVar2 == null || !omaVar2.isAttachedToWindow()) {
                this.I = omaVar;
            }
            R(omaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((tr5) view).setText(uo6.M0(2131748476, null));
            return;
        }
        if (i2 == 6) {
            oma omaVar3 = (oma) view;
            omaVar3.setHasLocation(this.J != null);
            int i4 = i + 1;
            omaVar3.y = i4 < b() && d(i4) == 7;
            omaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((oma) view).setHasLocation(this.J != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                fq6 fq6Var = (fq6) view;
                if (this.f0) {
                    fq6Var.a(null, 2, i == 1 && this.Z != null, false);
                    return;
                } else if (i == 1) {
                    fq6Var.a(this.Y, 2, this.Z != null, this.X);
                    return;
                } else {
                    fq6Var.a(this.Z, 2, false, this.X);
                    return;
                }
            }
            return;
        }
        u1b u1bVar = (u1b) view;
        if (this.O == 6) {
            u1bVar.b(this.R, this.J, this.e0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.S;
        long j = this.P;
        if (tL_channelLocation != null) {
            TextView textView = u1bVar.f;
            Location location = u1bVar.y;
            yg0 yg0Var = u1bVar.c;
            u1bVar.I = yuc.w0;
            String str = tL_channelLocation.address;
            u1bVar.n = null;
            boolean D = im3.D(j);
            int i5 = u1bVar.I;
            String str2 = "";
            if (D) {
                TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(j));
                if (b2 != null) {
                    u1bVar.n = new le0(0, b2);
                    str2 = lvc.r(b2);
                    yg0Var.g(b2, u1bVar.n);
                }
            } else {
                TLRPC.Chat O0 = cq7.w1(i5).O0(Long.valueOf(-j));
                if (O0 != null) {
                    le0 le0Var = new le0(O0);
                    u1bVar.n = le0Var;
                    str2 = O0.title;
                    yg0Var.g(O0, le0Var);
                }
            }
            u1bVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            u1bVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        qh7 qh7Var = this.R;
        if (qh7Var != null) {
            if (i == 1) {
                u1bVar.b(qh7Var, this.J, this.e0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        oq6 h = pq6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.T.size()) {
            return;
        }
        wp6 wp6Var = (wp6) this.T.get(i6);
        Location location2 = this.J;
        yg0 yg0Var2 = u1bVar.c;
        q4b q4bVar = u1bVar.d;
        Location location3 = u1bVar.y;
        u1bVar.x = wp6Var;
        boolean D2 = im3.D(wp6Var.a);
        int i7 = u1bVar.I;
        if (D2) {
            TLRPC.User b22 = cq7.w1(i7).b2(Long.valueOf(wp6Var.a));
            if (b22 != null) {
                u1bVar.n.q(b22);
                q4bVar.l(h03.m(0, b22.first_name, b22.last_name), false);
                yg0Var2.g(b22, u1bVar.n);
            }
        } else {
            TLRPC.Chat O02 = cq7.w1(i7).O0(Long.valueOf(-wp6Var.a));
            if (O02 != null) {
                u1bVar.n.p(O02);
                q4bVar.l(O02.title, false);
                yg0Var2.g(O02, u1bVar.n);
            }
        }
        hw5 a = wp6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = wp6Var.b.edit_date;
        String D3 = uo6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = u1bVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + uo6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            z6c z6cVar = this.W;
            if (i == 1) {
                view = new oma(z6cVar, context, false, false);
            } else if (i != 2) {
                long j = this.P;
                switch (i) {
                    case 6:
                        oma omaVar = new oma(z6cVar, context, true, false);
                        omaVar.setDialogId(j);
                        view = omaVar;
                        break;
                    case 7:
                        oma omaVar2 = new oma(z6cVar, context, true, true);
                        omaVar2.setDialogId(j);
                        view = omaVar2;
                        break;
                    case 8:
                        byte b = this.O;
                        view2 = new u1b((b == 4 || b == 5 || b == 3) ? 16 : 54, z6cVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        qq6 qq6Var = new qq6(context, z6cVar);
                        qq6Var.setOnButtonClick(new w75(this, (byte) 26));
                        view2 = qq6Var;
                        view = view2;
                        break;
                    case 10:
                        View quaVar = new qua(context, (hd9) null);
                        new qr2(new ColorDrawable(d7c.u0(d7c.U6, z6cVar)), d7c.Y0(context, R.drawable.greydivider_bottom, d7c.V6)).x = true;
                        view = quaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        fq6 fq6Var = new fq6(context, z6cVar);
                        fq6Var.setAllowTextAnimation(true);
                        view = fq6Var;
                        break;
                    case 13:
                        view = this.c0;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new tr5(context, z6cVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new ho9(-1, this.H));
            view = frameLayout;
        }
        return new en9(view);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        if (vo9Var.f == 1) {
            this.I = (oma) vo9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
