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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // yt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        ej6 ej6Var;
        ImageView imageView;
        le6 h;
        int i;
        byte b = this.a;
        byte b2 = 2;
        Location location = null;
        byte b3 = 0;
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
                xw0 xw0Var = (xw0) obj2;
                Float f2 = (Float) obj;
                xw0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(t43.f);
                    duration.addUpdateListener(new vv0(xw0Var, (byte) 1));
                    duration.addListener(new h0(xw0Var, (byte) 25));
                    duration.start();
                    break;
                }
                break;
            case 2:
                w21 w21Var = (w21) obj2;
                Float f3 = (Float) obj;
                s11 s11Var = w21Var.q;
                if (s11Var != null) {
                    if (!w21Var.e.top) {
                        s11Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((w59) obj2).d((List) obj);
                break;
            case 4:
                q12 q12Var = ((s12) obj2).W3;
                if (q12Var != null) {
                    q12Var.e0(obj);
                    break;
                }
                break;
            case 5:
                o22 o22Var = (o22) obj2;
                Float f4 = (Float) obj;
                o22Var.J.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(t43.f);
                    duration2.addUpdateListener(new e22(o22Var, b3));
                    duration2.addListener(new lb1((Object) o22Var, (byte) 14));
                    duration2.start();
                    o22Var.P();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                kg2 kg2Var = ((bg2) obj2).b;
                eg2 z0 = kg2Var.z0();
                ArrayList arrayList = kg2Var.F;
                ej6 ej6Var2 = kg2Var.M;
                ArrayList arrayList2 = (ej6Var2 == null || ej6Var2.m() == 0) ? arrayList : kg2Var.H;
                if (ej6Var2 != null) {
                    int m = ej6Var2.m();
                    ej6Var = ej6Var2;
                    break;
                }
                ej6Var = kg2Var.K;
                if (ej6Var.f(user.id) == null) {
                    if (fd2.T(kg2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = kg2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = kg2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        ej6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = kg2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        ej6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new sa((byte) 26));
                }
                kg2Var.C0(z0);
                break;
            case 7:
                qx qxVar = (qx) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (qxVar.a) {
                    case 6:
                        he8 he8Var = (he8) qxVar.d;
                        he8Var.y0(false);
                        y88 y88Var = he8Var.F1;
                        y88Var.h(intValue, true);
                        y88Var.g();
                        he8Var.setNewColor(intValue);
                        tz5 tz5Var = he8Var.q1;
                        tz5Var.setSelectedColorIndex(y88Var.d());
                        tz5Var.getAdapter().f();
                        break;
                    default:
                        ndb ndbVar = (ndb) qxVar.d;
                        ndbVar.H0(false);
                        y88 y88Var2 = (y88) qxVar.c;
                        y88Var2.h(intValue, true);
                        y88Var2.g();
                        ndbVar.setNewColor(intValue);
                        ky7 ky7Var = ndbVar.g1;
                        ky7Var.setSelectedColorIndex(y88Var2.d());
                        ky7Var.getAdapter().f();
                        break;
                }
            case 8:
                ((pk3) obj2).S.S4(((Float) obj).floatValue());
                break;
            case 9:
                yd6 yd6Var = (yd6) obj2;
                yd6Var.F = (u15) obj;
                int i2 = gl.B(yd6Var.getThemedColor(pqb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    yd6Var.i0 = true;
                    yd6Var.F.i(((w6f) a.j()).loadRawResourceStyle(a.b, i2));
                }
                yd6Var.F.n(gl.M(70.0f), 0, gl.M(70.0f), yd6Var.m0());
                if (yd6Var.F != null) {
                    ((st) ((jm2) yd6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new zh4((Object) yd6Var, (byte) 24)).start();
                    boolean z = yd6Var.U0;
                    u15 u15Var = yd6Var.F;
                    float f5 = z ? u15Var.f() + 4.0f : u15Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = yd6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        td6 td6Var = new td6();
                        if (fg3.D(yd6Var.m0)) {
                            td6Var.c = yd6Var.getMessagesController().X1(Long.valueOf(yd6Var.m0));
                        } else {
                            td6Var.d = yd6Var.getMessagesController().M0(Long.valueOf(-yd6Var.m0));
                        }
                        td6Var.a = yd6Var.m0;
                        yd6Var.G0(td6Var);
                        try {
                            ui4 ui4Var = (ui4) ((w6f) a.j()).onCreateMarkerOptions();
                            ((jm6) ui4Var.b).a = new LatLng(d, d2);
                            Bitmap g0 = yd6Var.g0(td6Var);
                            if (g0 != null) {
                                ((jm6) ui4Var.b).d = rvd.a(g0);
                                jm6 jm6Var = (jm6) ui4Var.b;
                                jm6Var.e = 0.5f;
                                jm6Var.f = 0.8010882f;
                                td6Var.e = yd6Var.F.a(ui4Var);
                                if (!cec.D(td6Var.c)) {
                                    ui4 ui4Var2 = (ui4) ((w6f) a.j()).onCreateMarkerOptions();
                                    ((jm6) ui4Var2.b).a = new LatLng(d, d2);
                                    jm6 jm6Var2 = (jm6) ui4Var2.b;
                                    jm6Var2.r = true;
                                    jm6Var2.d = rvd.b(R.drawable.map_pin_circle);
                                    jm6 jm6Var3 = (jm6) ui4Var2.b;
                                    jm6Var3.e = 0.5f;
                                    jm6Var3.f = 0.5f;
                                    td6Var.f = yd6Var.F.a(ui4Var2);
                                }
                                yd6Var.o0.add(td6Var);
                                yd6Var.p0.k(td6Var.a, td6Var);
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        yd6Var.F.h(((w6f) a.j()).newCameraUpdateLatLngZoom(td6Var.e.a(), f5));
                    } else {
                        y57 y57Var = yd6Var.J0;
                        if (y57Var == null) {
                            Location location2 = new Location("network");
                            yd6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = yd6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                yd6Var.F.h(((w6f) a.j()).newCameraUpdateLatLngZoom(new zk5(geoPoint2.lat, geoPoint2._long), f5));
                                yd6Var.A0.setLatitude(yd6Var.I0.geo_point.lat);
                                yd6Var.A0.setLongitude(yd6Var.I0.geo_point._long);
                                yd6Var.A0.setAccuracy(yd6Var.I0.geo_point.accuracy_radius);
                                yd6Var.Q.L(yd6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                yd6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (y57Var.C3()) {
                            td6 a0 = yd6Var.a0(yd6Var.J0.k);
                            if (!yd6Var.o0()) {
                                yd6Var.F.h(((w6f) a.j()).newCameraUpdateLatLngZoom(a0.e.a(), f5));
                            }
                        } else {
                            double latitude = yd6Var.A0.getLatitude();
                            double longitude = yd6Var.A0.getLongitude();
                            zk5 zk5Var = new zk5(latitude, longitude);
                            try {
                                u15 u15Var2 = yd6Var.F;
                                ui4 ui4Var3 = (ui4) ((w6f) a.j()).onCreateMarkerOptions();
                                ((jm6) ui4Var3.b).a = new LatLng(latitude, longitude);
                                ((jm6) ui4Var3.b).d = rvd.b(R.drawable.map_pin2);
                                u15Var2.a(ui4Var3);
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                            }
                            yd6Var.F.h(((w6f) a.j()).newCameraUpdateLatLngZoom(zk5Var, f5));
                            yd6Var.n0 = false;
                            yd6Var.o0();
                        }
                    }
                    yd6Var.F.g().g0();
                    yd6Var.F.g().h0();
                    yd6Var.F.g().f0();
                    yd6Var.F.l(new gd6(yd6Var, (byte) 7));
                    yd6Var.F.m(new h22((byte) 6));
                    u15 u15Var3 = yd6Var.F;
                    hd6 hd6Var = new hd6(yd6Var, (byte) 6);
                    rn4 rn4Var = u15Var3.a;
                    b15 b15Var = new b15(hd6Var, b2);
                    rn4Var.getClass();
                    try {
                        nde ndeVar = (nde) rn4Var.b;
                        hcd hcdVar = new hcd(b15Var, (short) 0);
                        Parcel R = ndeVar.R();
                        god.c(R, hcdVar);
                        ndeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                yd6Var.z0 = location;
                                yd6Var.D0(location);
                                yd6Var.J0();
                                yd6Var.K0();
                                if (yd6Var.j0 && yd6Var.getParentActivity() != null) {
                                    yd6Var.j0 = false;
                                    yd6Var.e0();
                                }
                                imageView = yd6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = yd6Var.getLocationController().h(yd6Var.m0)) != null && (i = h.f) > 0) {
                                    yd6Var.f0(i);
                                }
                            }
                        }
                        yd6Var.z0 = location;
                        yd6Var.D0(location);
                        yd6Var.J0();
                        yd6Var.K0();
                        if (yd6Var.j0) {
                            yd6Var.j0 = false;
                            yd6Var.e0();
                        }
                        imageView = yd6Var.c;
                        if (imageView != null) {
                            yd6Var.f0(i);
                        }
                    } catch (RemoteException e3) {
                        m6d.i(e3);
                        return;
                    }
                }
                gl.d3(new hd6(yd6Var, (byte) 5));
                break;
            case 10:
                ik3 ik3Var = (ik3) obj2;
                int i3 = ((gi0) obj).a;
                gl.d3(new c76(ik3Var, i3 != 0 ? di0.i(i3) : null, (byte) 22));
                break;
            case 11:
                ((ndb) obj2).w0((Integer) obj);
                break;
            case 12:
                bw1 bw1Var = (bw1) obj2;
                if (((gi0) obj).a == 0) {
                    gl.d3(bw1Var);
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
                        profileActivity.Y3(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof nz8) {
                    nz8 nz8Var = (nz8) view;
                    nz8Var.setChecked(nz8Var.d == kha.x1);
                    nz8Var.b();
                    break;
                }
                break;
            case 16:
                l7a l7aVar = (l7a) obj2;
                if (((gi0) obj).a == 0) {
                    gl.d3(new c7a(l7aVar, r6 ? (byte) 1 : (byte) 0));
                    break;
                }
                break;
            default:
                zec zecVar = (zec) obj2;
                int i5 = ((gi0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : di0.i(i5);
                yc4.b("StarsController.buy onResult " + z2 + " " + i6);
                gl.d3(new zs6((Object) zecVar, z2, (Object) i6, (byte) 23));
                break;
        }
    }
}
