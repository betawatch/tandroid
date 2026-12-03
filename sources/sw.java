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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // lv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        am6 am6Var;
        ImageView imageView;
        ih6 h;
        int i;
        byte b = this.a;
        byte b2 = 27;
        byte b3 = 2;
        Location location = null;
        byte b4 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m mVar = (m) obj2;
                Float f = (Float) obj;
                o oVar = mVar.M;
                if (mVar == oVar.v0[0]) {
                    if (oVar.i0.e0.getCurrentProgress() > f.floatValue()) {
                        oVar.i0.e0.a(false, 0.0f);
                    }
                    oVar.i0.e0.a(true, f.floatValue());
                    break;
                }
                break;
            case 1:
                ux0 ux0Var = (ux0) obj2;
                Float f2 = (Float) obj;
                ux0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(j63.f);
                    duration.addUpdateListener(new sw0(ux0Var, (byte) 1));
                    duration.addListener(new h0(ux0Var, b2));
                    duration.start();
                    break;
                }
                break;
            case 2:
                t31 t31Var = (t31) obj2;
                Float f3 = (Float) obj;
                p21 p21Var = t31Var.q;
                if (p21Var != null) {
                    if (!t31Var.e.top) {
                        p21Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((y89) obj2).d((List) obj);
                break;
            case 4:
                q22 q22Var = ((w22) obj2).d3;
                if (q22Var != null) {
                    q22Var.e0(obj);
                    break;
                }
                break;
            case 5:
                r32 r32Var = (r32) obj2;
                Float f4 = (Float) obj;
                r32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(j63.f);
                    duration2.addUpdateListener(new gt1(r32Var, (byte) 4));
                    duration2.addListener(new z81((Object) r32Var, (byte) 15));
                    duration2.start();
                    r32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                rh2 rh2Var = ((ih2) obj2).b;
                lh2 A0 = rh2Var.A0();
                ArrayList arrayList = rh2Var.F;
                am6 am6Var2 = rh2Var.M;
                ArrayList arrayList2 = (am6Var2 == null || am6Var2.m() == 0) ? arrayList : rh2Var.H;
                if (am6Var2 != null) {
                    int m = am6Var2.m();
                    am6Var = am6Var2;
                    break;
                }
                am6Var = rh2Var.K;
                if (am6Var.f(user.id) == null) {
                    if (ne2.T(rh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = rh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = rh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        am6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = rh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        am6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new ta((byte) 26));
                }
                rh2Var.D0(A0);
                break;
            case 7:
                dy dyVar = (dy) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (dyVar.a) {
                    case 6:
                        kh8 kh8Var = (kh8) dyVar.d;
                        kh8Var.A0(false);
                        ac8 ac8Var = kh8Var.P1;
                        ac8Var.h(intValue, true);
                        ac8Var.g();
                        kh8Var.setNewColor(intValue);
                        o26 o26Var = kh8Var.A1;
                        o26Var.setSelectedColorIndex(ac8Var.d());
                        o26Var.getAdapter().f();
                        break;
                    default:
                        sgb sgbVar = (sgb) dyVar.d;
                        sgbVar.J0(false);
                        ac8 ac8Var2 = (ac8) dyVar.c;
                        ac8Var2.h(intValue, true);
                        ac8Var2.g();
                        sgbVar.setNewColor(intValue);
                        m18 m18Var = sgbVar.q1;
                        m18Var.setSelectedColorIndex(ac8Var2.d());
                        m18Var.getAdapter().f();
                        break;
                }
            case 8:
                ((cm3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                vg6 vg6Var = (vg6) obj2;
                vg6Var.F = (h45) obj;
                int i2 = ol.B(vg6Var.getThemedColor(xtb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    vg6Var.i0 = true;
                    vg6Var.F.i(((raf) a.j()).loadRawResourceStyle(a.b, i2));
                }
                vg6Var.F.n(ol.M(70.0f), 0, ol.M(70.0f), vg6Var.o0());
                if (vg6Var.F != null) {
                    ((eu) ((rn2) vg6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new yh4(vg6Var, b2)).start();
                    boolean z = vg6Var.U0;
                    h45 h45Var = vg6Var.F;
                    float f5 = z ? h45Var.f() + 4.0f : h45Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = vg6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        qg6 qg6Var = new qg6();
                        if (uh3.D(vg6Var.m0)) {
                            qg6Var.c = vg6Var.getMessagesController().X1(Long.valueOf(vg6Var.m0));
                        } else {
                            qg6Var.d = vg6Var.getMessagesController().M0(Long.valueOf(-vg6Var.m0));
                        }
                        qg6Var.a = vg6Var.m0;
                        vg6Var.H0(qg6Var);
                        try {
                            gj4 gj4Var = (gj4) ((raf) a.j()).onCreateMarkerOptions();
                            ((dp6) gj4Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = vg6Var.i0(qg6Var);
                            if (i0 != null) {
                                ((dp6) gj4Var.b).d = xzd.a(i0);
                                dp6 dp6Var = (dp6) gj4Var.b;
                                dp6Var.e = 0.5f;
                                dp6Var.f = 0.8010882f;
                                qg6Var.e = vg6Var.F.a(gj4Var);
                                if (!mhc.D(qg6Var.c)) {
                                    gj4 gj4Var2 = (gj4) ((raf) a.j()).onCreateMarkerOptions();
                                    ((dp6) gj4Var2.b).a = new LatLng(d, d2);
                                    dp6 dp6Var2 = (dp6) gj4Var2.b;
                                    dp6Var2.r = true;
                                    dp6Var2.d = xzd.b(R.drawable.map_pin_circle);
                                    dp6 dp6Var3 = (dp6) gj4Var2.b;
                                    dp6Var3.e = 0.5f;
                                    dp6Var3.f = 0.5f;
                                    qg6Var.f = vg6Var.F.a(gj4Var2);
                                }
                                vg6Var.o0.add(qg6Var);
                                vg6Var.p0.k(qg6Var.a, qg6Var);
                            }
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        vg6Var.F.h(((raf) a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), f5));
                    } else {
                        t87 t87Var = vg6Var.J0;
                        if (t87Var == null) {
                            Location location2 = new Location("network");
                            vg6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = vg6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                vg6Var.F.h(((raf) a.j()).newCameraUpdateLatLngZoom(new vn5(geoPoint2.lat, geoPoint2._long), f5));
                                vg6Var.A0.setLatitude(vg6Var.I0.geo_point.lat);
                                vg6Var.A0.setLongitude(vg6Var.I0.geo_point._long);
                                vg6Var.A0.setAccuracy(vg6Var.I0.geo_point.accuracy_radius);
                                vg6Var.Q.L(vg6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                vg6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (t87Var.C3()) {
                            qg6 c0 = vg6Var.c0(vg6Var.J0.k);
                            if (!vg6Var.q0()) {
                                vg6Var.F.h(((raf) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = vg6Var.A0.getLatitude();
                            double longitude = vg6Var.A0.getLongitude();
                            vn5 vn5Var = new vn5(latitude, longitude);
                            try {
                                h45 h45Var2 = vg6Var.F;
                                gj4 gj4Var3 = (gj4) ((raf) a.j()).onCreateMarkerOptions();
                                ((dp6) gj4Var3.b).a = new LatLng(latitude, longitude);
                                ((dp6) gj4Var3.b).d = xzd.b(R.drawable.map_pin2);
                                h45Var2.a(gj4Var3);
                            } catch (Exception e2) {
                                ve4.g(e2, true);
                            }
                            vg6Var.F.h(((raf) a.j()).newCameraUpdateLatLngZoom(vn5Var, f5));
                            vg6Var.n0 = false;
                            vg6Var.q0();
                        }
                    }
                    vg6Var.F.g().h0();
                    vg6Var.F.g().i0();
                    vg6Var.F.g().g0();
                    vg6Var.F.l(new dg6(vg6Var, (byte) 7));
                    vg6Var.F.m(new k32((byte) 7));
                    h45 h45Var3 = vg6Var.F;
                    eg6 eg6Var = new eg6(vg6Var, (byte) 6);
                    tp4 tp4Var = h45Var3.a;
                    o35 o35Var = new o35(eg6Var, b3);
                    tp4Var.getClass();
                    try {
                        jhe jheVar = (jhe) tp4Var.b;
                        cgd cgdVar = new cgd(o35Var, (short) 0);
                        Parcel R = jheVar.R();
                        csd.c(R, cgdVar);
                        jheVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                vg6Var.z0 = location;
                                vg6Var.E0(location);
                                vg6Var.K0();
                                vg6Var.L0();
                                if (vg6Var.j0 && vg6Var.getParentActivity() != null) {
                                    vg6Var.j0 = false;
                                    vg6Var.g0();
                                }
                                imageView = vg6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = vg6Var.getLocationController().h(vg6Var.m0)) != null && (i = h.f) > 0) {
                                    vg6Var.h0(i);
                                }
                            }
                        }
                        vg6Var.z0 = location;
                        vg6Var.E0(location);
                        vg6Var.K0();
                        vg6Var.L0();
                        if (vg6Var.j0) {
                            vg6Var.j0 = false;
                            vg6Var.g0();
                        }
                        imageView = vg6Var.c;
                        if (imageView != null) {
                            vg6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        h7d.k(e3);
                        return;
                    }
                }
                ol.d3(new eg6(vg6Var, (byte) 5));
                break;
            case 10:
                wl3 wl3Var = (wl3) obj2;
                int i3 = ((ej0) obj).a;
                ol.d3(new x96(wl3Var, i3 != 0 ? aj0.i(i3) : null, (byte) 22));
                break;
            case 11:
                ((sgb) obj2).y0((Integer) obj);
                break;
            case 12:
                ax1 ax1Var = (ax1) obj2;
                if (((ej0) obj).a == 0) {
                    ol.d3(ax1Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.Z6;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.Z6;
                for (int i4 = 0; i4 < profileActivity.v2.participants.participants.size(); i4++) {
                    if (profileActivity.v2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.v2.participants.participants.remove(i4);
                        profileActivity.Z3(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof r29) {
                    r29 r29Var = (r29) view;
                    r29Var.setChecked(r29Var.d == mka.w1);
                    r29Var.b();
                    break;
                }
                break;
            case 16:
                laa laaVar = (laa) obj2;
                if (((ej0) obj).a == 0) {
                    ol.d3(new caa(laaVar, b4));
                    break;
                }
                break;
            default:
                jic jicVar = (jic) obj2;
                int i5 = ((ej0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : aj0.i(i5);
                ve4.b("StarsController.buy onResult " + z2 + " " + i6);
                ol.d3(new sv6((Object) jicVar, z2, (Object) i6, (byte) 23));
                break;
        }
    }
}
