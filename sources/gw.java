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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // yt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        ik6 ik6Var;
        ImageView imageView;
        qf6 h;
        int i;
        byte b = this.a;
        byte b2 = 23;
        Location location = null;
        byte b3 = 1;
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
                    duration.setInterpolator(v43.f);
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
                        s11Var.b(r12.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((c79) obj2).d((List) obj);
                break;
            case 4:
                q12 q12Var = ((s12) obj2).W3;
                if (q12Var != null) {
                    q12Var.v0(obj);
                    break;
                }
                break;
            case 5:
                o22 o22Var = (o22) obj2;
                Float f4 = (Float) obj;
                o22Var.J.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(v43.f);
                    duration2.addUpdateListener(new e22(o22Var, r7 ? (byte) 1 : (byte) 0));
                    duration2.addListener(new lb1((Object) o22Var, (byte) 14));
                    duration2.start();
                    o22Var.P();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                lg2 lg2Var = ((cg2) obj2).b;
                fg2 z0 = lg2Var.z0();
                ArrayList arrayList = lg2Var.F;
                ik6 ik6Var2 = lg2Var.M;
                ArrayList arrayList2 = (ik6Var2 == null || ik6Var2.m() == 0) ? arrayList : lg2Var.H;
                if (ik6Var2 != null) {
                    int m = ik6Var2.m();
                    ik6Var = ik6Var2;
                    break;
                }
                ik6Var = lg2Var.K;
                if (ik6Var.f(user.id) == null) {
                    if (gd2.T(lg2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = lg2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = lg2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        ik6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = lg2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        ik6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new ta((byte) 26));
                }
                lg2Var.C0(z0);
                break;
            case 7:
                qx qxVar = (qx) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (qxVar.a) {
                    case 6:
                        pf8 pf8Var = (pf8) qxVar.d;
                        pf8Var.y0(false);
                        fa8 fa8Var = pf8Var.L1;
                        fa8Var.h(intValue, true);
                        fa8Var.g();
                        pf8Var.setNewColor(intValue);
                        w06 w06Var = pf8Var.w1;
                        w06Var.setSelectedColorIndex(fa8Var.d());
                        w06Var.getAdapter().f();
                        break;
                    default:
                        ueb uebVar = (ueb) qxVar.d;
                        uebVar.H0(false);
                        fa8 fa8Var2 = (fa8) qxVar.c;
                        fa8Var2.h(intValue, true);
                        fa8Var2.g();
                        uebVar.setNewColor(intValue);
                        rz7 rz7Var = uebVar.m1;
                        rz7Var.setSelectedColorIndex(fa8Var2.d());
                        rz7Var.getAdapter().f();
                        break;
                }
            case 8:
                ((rk3) obj2).S.S4(((Float) obj).floatValue());
                break;
            case 9:
                df6 df6Var = (df6) obj2;
                df6Var.F = (p25) obj;
                int i2 = hl.B(df6Var.getThemedColor(xrb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    df6Var.i0 = true;
                    df6Var.F.i(((o8f) a.j()).loadRawResourceStyle(a.b, i2));
                }
                df6Var.F.n(hl.M(70.0f), 0, hl.M(70.0f), df6Var.n0());
                if (df6Var.F != null) {
                    ((st) ((km2) df6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new gi4((Object) df6Var, (byte) 24)).start();
                    boolean z = df6Var.U0;
                    p25 p25Var = df6Var.F;
                    float f5 = z ? p25Var.f() + 4.0f : p25Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = df6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        ye6 ye6Var = new ye6();
                        if (ig3.D(df6Var.m0)) {
                            ye6Var.c = df6Var.getMessagesController().X1(Long.valueOf(df6Var.m0));
                        } else {
                            ye6Var.d = df6Var.getMessagesController().M0(Long.valueOf(-df6Var.m0));
                        }
                        ye6Var.a = df6Var.m0;
                        df6Var.G0(ye6Var);
                        try {
                            yj3 yj3Var = (yj3) ((o8f) a.j()).onCreateMarkerOptions();
                            ((mn6) yj3Var.b).a = new LatLng(d, d2);
                            Bitmap h0 = df6Var.h0(ye6Var);
                            if (h0 != null) {
                                ((mn6) yj3Var.b).d = txd.a(h0);
                                mn6 mn6Var = (mn6) yj3Var.b;
                                mn6Var.e = 0.5f;
                                mn6Var.f = 0.8010882f;
                                ye6Var.e = df6Var.F.a(yj3Var);
                                if (!jfc.D(ye6Var.c)) {
                                    yj3 yj3Var2 = (yj3) ((o8f) a.j()).onCreateMarkerOptions();
                                    ((mn6) yj3Var2.b).a = new LatLng(d, d2);
                                    mn6 mn6Var2 = (mn6) yj3Var2.b;
                                    mn6Var2.r = true;
                                    mn6Var2.d = txd.b(R.drawable.map_pin_circle);
                                    mn6 mn6Var3 = (mn6) yj3Var2.b;
                                    mn6Var3.e = 0.5f;
                                    mn6Var3.f = 0.5f;
                                    ye6Var.f = df6Var.F.a(yj3Var2);
                                }
                                df6Var.o0.add(ye6Var);
                                df6Var.p0.k(ye6Var.a, ye6Var);
                            }
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        df6Var.F.h(((o8f) a.j()).newCameraUpdateLatLngZoom(ye6Var.e.a(), f5));
                    } else {
                        a77 a77Var = df6Var.J0;
                        if (a77Var == null) {
                            Location location2 = new Location("network");
                            df6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = df6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                df6Var.F.h(((o8f) a.j()).newCameraUpdateLatLngZoom(new dm5(geoPoint2.lat, geoPoint2._long), f5));
                                df6Var.A0.setLatitude(df6Var.I0.geo_point.lat);
                                df6Var.A0.setLongitude(df6Var.I0.geo_point._long);
                                df6Var.A0.setAccuracy(df6Var.I0.geo_point.accuracy_radius);
                                df6Var.Q.L(df6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                df6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (a77Var.C3()) {
                            ye6 b0 = df6Var.b0(df6Var.J0.k);
                            if (!df6Var.p0()) {
                                df6Var.F.h(((o8f) a.j()).newCameraUpdateLatLngZoom(b0.e.a(), f5));
                            }
                        } else {
                            double latitude = df6Var.A0.getLatitude();
                            double longitude = df6Var.A0.getLongitude();
                            dm5 dm5Var = new dm5(latitude, longitude);
                            try {
                                p25 p25Var2 = df6Var.F;
                                yj3 yj3Var3 = (yj3) ((o8f) a.j()).onCreateMarkerOptions();
                                ((mn6) yj3Var3.b).a = new LatLng(latitude, longitude);
                                ((mn6) yj3Var3.b).d = txd.b(R.drawable.map_pin2);
                                p25Var2.a(yj3Var3);
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                            df6Var.F.h(((o8f) a.j()).newCameraUpdateLatLngZoom(dm5Var, f5));
                            df6Var.n0 = false;
                            df6Var.p0();
                        }
                    }
                    df6Var.F.g().Z();
                    df6Var.F.g().a0();
                    df6Var.F.g().Y();
                    df6Var.F.l(new le6(df6Var, (byte) 7));
                    df6Var.F.m(new h22((byte) 7));
                    p25 p25Var3 = df6Var.F;
                    me6 me6Var = new me6(df6Var, (byte) 6);
                    wn4 wn4Var = p25Var3.a;
                    n25 n25Var = new n25(me6Var, b3);
                    wn4Var.getClass();
                    try {
                        hfe hfeVar = (hfe) wn4Var.b;
                        zdd zddVar = new zdd(n25Var, (short) 0);
                        Parcel R = hfeVar.R();
                        ypd.c(R, zddVar);
                        hfeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                df6Var.z0 = location;
                                df6Var.D0(location);
                                df6Var.J0();
                                df6Var.K0();
                                if (df6Var.j0 && df6Var.getParentActivity() != null) {
                                    df6Var.j0 = false;
                                    df6Var.f0();
                                }
                                imageView = df6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = df6Var.getLocationController().h(df6Var.m0)) != null && (i = h.f) > 0) {
                                    df6Var.g0(i);
                                }
                            }
                        }
                        df6Var.z0 = location;
                        df6Var.D0(location);
                        df6Var.J0();
                        df6Var.K0();
                        if (df6Var.j0) {
                            df6Var.j0 = false;
                            df6Var.f0();
                        }
                        imageView = df6Var.c;
                        if (imageView != null) {
                            df6Var.g0(i);
                        }
                    } catch (RemoteException e3) {
                        p4d.k(e3);
                        return;
                    }
                }
                hl.d3(new me6(df6Var, (byte) 5));
                break;
            case 10:
                lk3 lk3Var = (lk3) obj2;
                int i3 = ((gi0) obj).a;
                hl.d3(new f66(lk3Var, i3 != 0 ? di0.i(i3) : null, b2));
                break;
            case 11:
                ((ueb) obj2).w0((Integer) obj);
                break;
            case 12:
                bw1 bw1Var = (bw1) obj2;
                if (((gi0) obj).a == 0) {
                    hl.d3(bw1Var);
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
                if (view instanceof w09) {
                    w09 w09Var = (w09) view;
                    w09Var.setChecked(w09Var.d == qia.x1);
                    w09Var.b();
                    break;
                }
                break;
            case 16:
                s8a s8aVar = (s8a) obj2;
                if (((gi0) obj).a == 0) {
                    hl.d3(new j8a(s8aVar, b3));
                    break;
                }
                break;
            default:
                ggc ggcVar = (ggc) obj2;
                int i5 = ((gi0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : di0.i(i5);
                ed4.b("StarsController.buy onResult " + z2 + " " + i6);
                hl.d3(new bu6(ggcVar, z2, i6, b2));
                break;
        }
    }
}
