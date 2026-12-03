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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        zl6 zl6Var;
        ImageView imageView;
        hh6 h;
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
                ((x89) obj2).d((List) obj);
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
                zl6 zl6Var2 = rh2Var.M;
                ArrayList arrayList2 = (zl6Var2 == null || zl6Var2.m() == 0) ? arrayList : rh2Var.H;
                if (zl6Var2 != null) {
                    int m = zl6Var2.m();
                    zl6Var = zl6Var2;
                    break;
                }
                zl6Var = rh2Var.K;
                if (zl6Var.f(user.id) == null) {
                    if (ne2.T(rh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = rh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = rh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        zl6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = rh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        zl6Var.k(user.id, tL_chatParticipant);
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
                        jh8 jh8Var = (jh8) dyVar.d;
                        jh8Var.A0(false);
                        zb8 zb8Var = jh8Var.P1;
                        zb8Var.h(intValue, true);
                        zb8Var.g();
                        jh8Var.setNewColor(intValue);
                        n26 n26Var = jh8Var.A1;
                        n26Var.setSelectedColorIndex(zb8Var.d());
                        n26Var.getAdapter().f();
                        break;
                    default:
                        rgb rgbVar = (rgb) dyVar.d;
                        rgbVar.J0(false);
                        zb8 zb8Var2 = (zb8) dyVar.c;
                        zb8Var2.h(intValue, true);
                        zb8Var2.g();
                        rgbVar.setNewColor(intValue);
                        l18 l18Var = rgbVar.q1;
                        l18Var.setSelectedColorIndex(zb8Var2.d());
                        l18Var.getAdapter().f();
                        break;
                }
            case 8:
                ((cm3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                ug6 ug6Var = (ug6) obj2;
                ug6Var.F = (g45) obj;
                int i2 = ol.B(ug6Var.getThemedColor(wtb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    ug6Var.i0 = true;
                    ug6Var.F.i(((qaf) a.j()).loadRawResourceStyle(a.b, i2));
                }
                ug6Var.F.n(ol.M(70.0f), 0, ol.M(70.0f), ug6Var.o0());
                if (ug6Var.F != null) {
                    ((eu) ((rn2) ug6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new xh4(ug6Var, b2)).start();
                    boolean z = ug6Var.U0;
                    g45 g45Var = ug6Var.F;
                    float f5 = z ? g45Var.f() + 4.0f : g45Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = ug6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        pg6 pg6Var = new pg6();
                        if (uh3.D(ug6Var.m0)) {
                            pg6Var.c = ug6Var.getMessagesController().X1(Long.valueOf(ug6Var.m0));
                        } else {
                            pg6Var.d = ug6Var.getMessagesController().M0(Long.valueOf(-ug6Var.m0));
                        }
                        pg6Var.a = ug6Var.m0;
                        ug6Var.H0(pg6Var);
                        try {
                            fj4 fj4Var = (fj4) ((qaf) a.j()).onCreateMarkerOptions();
                            ((cp6) fj4Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = ug6Var.i0(pg6Var);
                            if (i0 != null) {
                                ((cp6) fj4Var.b).d = wzd.a(i0);
                                cp6 cp6Var = (cp6) fj4Var.b;
                                cp6Var.e = 0.5f;
                                cp6Var.f = 0.8010882f;
                                pg6Var.e = ug6Var.F.a(fj4Var);
                                if (!lhc.D(pg6Var.c)) {
                                    fj4 fj4Var2 = (fj4) ((qaf) a.j()).onCreateMarkerOptions();
                                    ((cp6) fj4Var2.b).a = new LatLng(d, d2);
                                    cp6 cp6Var2 = (cp6) fj4Var2.b;
                                    cp6Var2.r = true;
                                    cp6Var2.d = wzd.b(R.drawable.map_pin_circle);
                                    cp6 cp6Var3 = (cp6) fj4Var2.b;
                                    cp6Var3.e = 0.5f;
                                    cp6Var3.f = 0.5f;
                                    pg6Var.f = ug6Var.F.a(fj4Var2);
                                }
                                ug6Var.o0.add(pg6Var);
                                ug6Var.p0.k(pg6Var.a, pg6Var);
                            }
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                        ug6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(pg6Var.e.a(), f5));
                    } else {
                        s87 s87Var = ug6Var.J0;
                        if (s87Var == null) {
                            Location location2 = new Location("network");
                            ug6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = ug6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                ug6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(new un5(geoPoint2.lat, geoPoint2._long), f5));
                                ug6Var.A0.setLatitude(ug6Var.I0.geo_point.lat);
                                ug6Var.A0.setLongitude(ug6Var.I0.geo_point._long);
                                ug6Var.A0.setAccuracy(ug6Var.I0.geo_point.accuracy_radius);
                                ug6Var.Q.L(ug6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                ug6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (s87Var.C3()) {
                            pg6 c0 = ug6Var.c0(ug6Var.J0.k);
                            if (!ug6Var.q0()) {
                                ug6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = ug6Var.A0.getLatitude();
                            double longitude = ug6Var.A0.getLongitude();
                            un5 un5Var = new un5(latitude, longitude);
                            try {
                                g45 g45Var2 = ug6Var.F;
                                fj4 fj4Var3 = (fj4) ((qaf) a.j()).onCreateMarkerOptions();
                                ((cp6) fj4Var3.b).a = new LatLng(latitude, longitude);
                                ((cp6) fj4Var3.b).d = wzd.b(R.drawable.map_pin2);
                                g45Var2.a(fj4Var3);
                            } catch (Exception e2) {
                                ue4.g(e2, true);
                            }
                            ug6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(un5Var, f5));
                            ug6Var.n0 = false;
                            ug6Var.q0();
                        }
                    }
                    ug6Var.F.g().h0();
                    ug6Var.F.g().i0();
                    ug6Var.F.g().g0();
                    ug6Var.F.l(new cg6(ug6Var, (byte) 7));
                    ug6Var.F.m(new k32((byte) 7));
                    g45 g45Var3 = ug6Var.F;
                    dg6 dg6Var = new dg6(ug6Var, (byte) 6);
                    sp4 sp4Var = g45Var3.a;
                    n35 n35Var = new n35(dg6Var, b3);
                    sp4Var.getClass();
                    try {
                        ihe iheVar = (ihe) sp4Var.b;
                        bgd bgdVar = new bgd(n35Var, (short) 0);
                        Parcel R = iheVar.R();
                        bsd.c(R, bgdVar);
                        iheVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                ug6Var.z0 = location;
                                ug6Var.E0(location);
                                ug6Var.K0();
                                ug6Var.L0();
                                if (ug6Var.j0 && ug6Var.getParentActivity() != null) {
                                    ug6Var.j0 = false;
                                    ug6Var.g0();
                                }
                                imageView = ug6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = ug6Var.getLocationController().h(ug6Var.m0)) != null && (i = h.f) > 0) {
                                    ug6Var.h0(i);
                                }
                            }
                        }
                        ug6Var.z0 = location;
                        ug6Var.E0(location);
                        ug6Var.K0();
                        ug6Var.L0();
                        if (ug6Var.j0) {
                            ug6Var.j0 = false;
                            ug6Var.g0();
                        }
                        imageView = ug6Var.c;
                        if (imageView != null) {
                            ug6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        g7d.k(e3);
                        return;
                    }
                }
                ol.d3(new dg6(ug6Var, (byte) 5));
                break;
            case 10:
                wl3 wl3Var = (wl3) obj2;
                int i3 = ((ej0) obj).a;
                ol.d3(new w96(wl3Var, i3 != 0 ? aj0.i(i3) : null, (byte) 22));
                break;
            case 11:
                ((rgb) obj2).y0((Integer) obj);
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
                if (view instanceof q29) {
                    q29 q29Var = (q29) view;
                    q29Var.setChecked(q29Var.d == lka.w1);
                    q29Var.b();
                    break;
                }
                break;
            case 16:
                kaa kaaVar = (kaa) obj2;
                if (((ej0) obj).a == 0) {
                    ol.d3(new baa(kaaVar, b4));
                    break;
                }
                break;
            default:
                iic iicVar = (iic) obj2;
                int i5 = ((ej0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : aj0.i(i5);
                ue4.b("StarsController.buy onResult " + z2 + " " + i6);
                ol.d3(new rv6((Object) iicVar, z2, (Object) i6, (byte) 23));
                break;
        }
    }
}
