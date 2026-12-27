// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.location.Location;
import android.location.LocationManager;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ey(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // fy2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        dv6 dv6Var;
        ImageView imageView;
        iq6 h;
        int i;
        byte b = this.a;
        byte b2 = 5;
        Location location = null;
        byte b3 = 6;
        byte b4 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m mVar = (m) obj2;
                Float f = (Float) obj;
                o oVar = mVar.P;
                if (mVar == oVar.y0[0]) {
                    if (oVar.l0.h0.getCurrentProgress() > f.floatValue()) {
                        oVar.l0.h0.a(false, 0.0f);
                    }
                    oVar.l0.h0.a(true, f.floatValue());
                    break;
                }
                break;
            case 1:
                nz0 nz0Var = (nz0) obj2;
                Float f2 = (Float) obj;
                nz0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(c93.f);
                    duration.addUpdateListener(new ly0(nz0Var, (byte) 1));
                    duration.addListener(new g0(nz0Var, (byte) 29));
                    duration.start();
                    break;
                }
                break;
            case 2:
                p51 p51Var = (p51) obj2;
                Float f3 = (Float) obj;
                l41 l41Var = p51Var.q;
                if (l41Var != null) {
                    if (!p51Var.e.top) {
                        l41Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((ek9) obj2).d((List) obj);
                break;
            case 4:
                m42 m42Var = ((s42) obj2).g3;
                if (m42Var != null) {
                    m42Var.y0(obj);
                    break;
                }
                break;
            case 5:
                m52 m52Var = (m52) obj2;
                Float f4 = (Float) obj;
                m52Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(c93.f);
                    duration2.addUpdateListener(new uu1(m52Var, b2));
                    duration2.addListener(new k01(m52Var, (byte) 18));
                    duration2.start();
                    m52Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                gk2 gk2Var = ((xj2) obj2).b;
                ak2 I0 = gk2Var.I0();
                ArrayList arrayList = gk2Var.I;
                dv6 dv6Var2 = gk2Var.P;
                ArrayList arrayList2 = (dv6Var2 == null || dv6Var2.m() == 0) ? arrayList : gk2Var.K;
                if (dv6Var2 != null) {
                    int m = dv6Var2.m();
                    dv6Var = dv6Var2;
                    break;
                }
                dv6Var = gk2Var.N;
                if (dv6Var.f(user.id) == null) {
                    if (xg2.T(gk2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = gk2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = gk2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        dv6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = gk2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        dv6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa((byte) 26));
                }
                gk2Var.L0(I0);
                break;
            case 7:
                rz rzVar = (rz) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (rzVar.a) {
                    case 6:
                        bs8 bs8Var = (bs8) rzVar.d;
                        bs8Var.t0(false);
                        rm8 rm8Var = bs8Var.A1;
                        rm8Var.h(intValue, true);
                        rm8Var.g();
                        bs8Var.setNewColor(intValue);
                        bb6 bb6Var = bs8Var.l1;
                        bb6Var.setSelectedColorIndex(rm8Var.d());
                        bb6Var.getAdapter().f();
                        break;
                    default:
                        rtb rtbVar = (rtb) rzVar.d;
                        rtbVar.C0(false);
                        rm8 rm8Var2 = (rm8) rzVar.c;
                        rm8Var2.h(intValue, true);
                        rm8Var2.g();
                        rtbVar.setNewColor(intValue);
                        dc8 dc8Var = rtbVar.c1;
                        dc8Var.setSelectedColorIndex(rm8Var2.d());
                        dc8Var.getAdapter().f();
                        break;
                }
            case 8:
                ((jq3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                vp6 vp6Var = (vp6) obj2;
                vp6Var.I = (lc5) obj;
                int i2 = an.B(vp6Var.getThemedColor(fqd.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    vp6Var.l0 = true;
                    vp6Var.I.i(((jgg) a.j()).loadRawResourceStyle(a.b, i2));
                }
                vp6Var.I.n(an.M(70.0f), 0, an.M(70.0f), vp6Var.w0());
                if (vp6Var.I != null) {
                    ((qfa) ((iq2) vp6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new jg6(vp6Var, b3)).start();
                    boolean z = vp6Var.X0;
                    lc5 lc5Var = vp6Var.I;
                    float f5 = z ? lc5Var.f() + 4.0f : lc5Var.e() - 4.0f;
                    u0c u0cVar = vp6Var.K0;
                    if (u0cVar != null) {
                        TLRPC.GeoPoint geoPoint = u0cVar.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        qp6 qp6Var = new qp6();
                        if (cm3.D(vp6Var.p0)) {
                            qp6Var.c = vp6Var.getMessagesController().b2(Long.valueOf(vp6Var.p0));
                        } else {
                            qp6Var.d = vp6Var.getMessagesController().O0(Long.valueOf(-vp6Var.p0));
                        }
                        qp6Var.a = vp6Var.p0;
                        vp6Var.P0(qp6Var);
                        try {
                            gk3 gk3Var = (gk3) ((jgg) a.j()).onCreateMarkerOptions();
                            ((iy6) gk3Var.b).a = new LatLng(d, d2);
                            Bitmap q0 = vp6Var.q0(qp6Var);
                            if (q0 != null) {
                                ((iy6) gk3Var.b).d = pzf.a(q0);
                                iy6 iy6Var = (iy6) gk3Var.b;
                                iy6Var.e = 0.5f;
                                iy6Var.f = 0.8010882f;
                                qp6Var.e = vp6Var.I.a(gk3Var);
                                if (!nee.D(qp6Var.c)) {
                                    gk3 gk3Var2 = (gk3) ((jgg) a.j()).onCreateMarkerOptions();
                                    ((iy6) gk3Var2.b).a = new LatLng(d, d2);
                                    iy6 iy6Var2 = (iy6) gk3Var2.b;
                                    iy6Var2.r = true;
                                    iy6Var2.d = pzf.b(R.drawable.map_pin_circle);
                                    iy6 iy6Var3 = (iy6) gk3Var2.b;
                                    iy6Var3.e = 0.5f;
                                    iy6Var3.f = 0.5f;
                                    qp6Var.f = vp6Var.I.a(gk3Var2);
                                }
                                vp6Var.r0.add(qp6Var);
                                vp6Var.s0.k(qp6Var.a, qp6Var);
                            }
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        vp6Var.I.h(((jgg) a.j()).newCameraUpdateLatLngZoom(qp6Var.e.a(), f5));
                    } else {
                        hh7 hh7Var = vp6Var.M0;
                        if (hh7Var == null) {
                            Location location2 = new Location("network");
                            vp6Var.D0 = location2;
                            u0c u0cVar2 = vp6Var.L0;
                            if (u0cVar2 != null) {
                                TLRPC.GeoPoint geoPoint2 = u0cVar2.geo_point;
                                vp6Var.I.h(((jgg) a.j()).newCameraUpdateLatLngZoom(new aw5(geoPoint2.lat, geoPoint2._long), f5));
                                vp6Var.D0.setLatitude(vp6Var.L0.geo_point.lat);
                                vp6Var.D0.setLongitude(vp6Var.L0.geo_point._long);
                                vp6Var.D0.setAccuracy(vp6Var.L0.geo_point.accuracy_radius);
                                vp6Var.T.L(vp6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                vp6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (hh7Var.O3()) {
                            qp6 k0 = vp6Var.k0(vp6Var.M0.k);
                            if (!vp6Var.y0()) {
                                vp6Var.I.h(((jgg) a.j()).newCameraUpdateLatLngZoom(k0.e.a(), f5));
                            }
                        } else {
                            double latitude = vp6Var.D0.getLatitude();
                            double longitude = vp6Var.D0.getLongitude();
                            aw5 aw5Var = new aw5(latitude, longitude);
                            try {
                                lc5 lc5Var2 = vp6Var.I;
                                gk3 gk3Var3 = (gk3) ((jgg) a.j()).onCreateMarkerOptions();
                                ((iy6) gk3Var3.b).a = new LatLng(latitude, longitude);
                                ((iy6) gk3Var3.b).d = pzf.b(R.drawable.map_pin2);
                                lc5Var2.a(gk3Var3);
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            vp6Var.I.h(((jgg) a.j()).newCameraUpdateLatLngZoom(aw5Var, f5));
                            vp6Var.q0 = false;
                            vp6Var.y0();
                        }
                    }
                    vp6Var.I.g().b0();
                    vp6Var.I.g().c0();
                    vp6Var.I.g().Z();
                    vp6Var.I.l(new dp6(vp6Var, (byte) 7));
                    vp6Var.I.m(new tz1((byte) 10));
                    lc5 lc5Var3 = vp6Var.I;
                    ep6 ep6Var = new ep6(vp6Var, b3);
                    ts4 ts4Var = lc5Var3.a;
                    s55 s55Var = new s55(ep6Var, b3);
                    ts4Var.getClass();
                    try {
                        hgg hggVar = (hgg) ts4Var.b;
                        iff iffVar = new iff(s55Var, (short) 0);
                        Parcel R = hggVar.R();
                        brf.c(R, iffVar);
                        hggVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                vp6Var.C0 = location;
                                vp6Var.M0(location);
                                vp6Var.S0();
                                vp6Var.T0();
                                if (vp6Var.m0 && vp6Var.getParentActivity() != null) {
                                    vp6Var.m0 = false;
                                    vp6Var.o0();
                                }
                                imageView = vp6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = vp6Var.getLocationController().h(vp6Var.p0)) != null && (i = h.f) > 0) {
                                    vp6Var.p0(i);
                                }
                            }
                        }
                        vp6Var.C0 = location;
                        vp6Var.M0(location);
                        vp6Var.S0();
                        vp6Var.T0();
                        if (vp6Var.m0) {
                            vp6Var.m0 = false;
                            vp6Var.o0();
                        }
                        imageView = vp6Var.c;
                        if (imageView != null) {
                            vp6Var.p0(i);
                        }
                    } catch (RemoteException e3) {
                        j9f.j(e3);
                        return;
                    }
                }
                an.h3(new ep6(vp6Var, b2));
                break;
            case 10:
                dq3 dq3Var = (dq3) obj2;
                int i3 = ((yk0) obj).a;
                an.h3(new bt6(dq3Var, i3 != 0 ? vk0.i(i3) : null, b3));
                break;
            case 11:
                ((rtb) obj2).q0((Integer) obj);
                break;
            case 12:
                qi0 qi0Var = (qi0) obj2;
                if (((yk0) obj).a == 0) {
                    an.h3(qi0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.o7;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.o7;
                for (int i4 = 0; i4 < profileActivity.y2.participants.participants.size(); i4++) {
                    if (profileActivity.y2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.y2.participants.participants.remove(i4);
                        profileActivity.w4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.W((View) obj).a;
                if (view instanceof wd9) {
                    wd9 wd9Var = (wd9) view;
                    wd9Var.setChecked(wd9Var.d == pwa.x1);
                    wd9Var.b();
                    break;
                }
                break;
            case 16:
                fma fmaVar = (fma) obj2;
                if (((yk0) obj).a == 0) {
                    an.h3(new wla(fmaVar, b4));
                    break;
                }
                break;
            default:
                xfe xfeVar = (xfe) obj2;
                int i5 = ((yk0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : vk0.i(i5);
                lk4.b("StarsController.buy onResult " + z2 + " " + i6);
                an.h3(new k47((Object) xfeVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
