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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // su2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        fl6 fl6Var;
        ImageView imageView;
        ng6 h;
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
                ix0 ix0Var = (ix0) obj2;
                Float f2 = (Float) obj;
                ix0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(q53.f);
                    duration.addUpdateListener(new gw0(ix0Var, (byte) 1));
                    duration.addListener(new h0(ix0Var, b2));
                    duration.start();
                    break;
                }
                break;
            case 2:
                h31 h31Var = (h31) obj2;
                Float f3 = (Float) obj;
                d21 d21Var = h31Var.q;
                if (d21Var != null) {
                    if (!h31Var.e.top) {
                        d21Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((g89) obj2).d((List) obj);
                break;
            case 4:
                d22 d22Var = ((j22) obj2).d3;
                if (d22Var != null) {
                    d22Var.f0(obj);
                    break;
                }
                break;
            case 5:
                e32 e32Var = (e32) obj2;
                Float f4 = (Float) obj;
                e32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(q53.f);
                    duration2.addUpdateListener(new ts1(e32Var, (byte) 4));
                    duration2.addListener(new n81((Object) e32Var, (byte) 15));
                    duration2.start();
                    e32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                eh2 eh2Var = ((vg2) obj2).b;
                yg2 A0 = eh2Var.A0();
                ArrayList arrayList = eh2Var.F;
                fl6 fl6Var2 = eh2Var.M;
                ArrayList arrayList2 = (fl6Var2 == null || fl6Var2.m() == 0) ? arrayList : eh2Var.H;
                if (fl6Var2 != null) {
                    int m = fl6Var2.m();
                    fl6Var = fl6Var2;
                    break;
                }
                fl6Var = eh2Var.K;
                if (fl6Var.f(user.id) == null) {
                    if (ae2.T(eh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = eh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = eh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        fl6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = eh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        fl6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new sa((byte) 26));
                }
                eh2Var.D0(A0);
                break;
            case 7:
                px pxVar = (px) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (pxVar.a) {
                    case 6:
                        ug8 ug8Var = (ug8) pxVar.d;
                        ug8Var.y0(false);
                        kb8 kb8Var = ug8Var.L1;
                        kb8Var.h(intValue, true);
                        kb8Var.g();
                        ug8Var.setNewColor(intValue);
                        t16 t16Var = ug8Var.w1;
                        t16Var.setSelectedColorIndex(kb8Var.d());
                        t16Var.getAdapter().f();
                        break;
                    default:
                        zfb zfbVar = (zfb) pxVar.d;
                        zfbVar.H0(false);
                        kb8 kb8Var2 = (kb8) pxVar.c;
                        kb8Var2.h(intValue, true);
                        kb8Var2.g();
                        zfbVar.setNewColor(intValue);
                        w08 w08Var = zfbVar.m1;
                        w08Var.setSelectedColorIndex(kb8Var2.d());
                        w08Var.getAdapter().f();
                        break;
                }
            case 8:
                ((jl3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                ag6 ag6Var = (ag6) obj2;
                ag6Var.F = (m35) obj;
                int i2 = gl.B(ag6Var.getThemedColor(etb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    ag6Var.i0 = true;
                    ag6Var.F.i(((r9f) a.j()).loadRawResourceStyle(a.b, i2));
                }
                ag6Var.F.n(gl.M(70.0f), 0, gl.M(70.0f), ag6Var.o0());
                if (ag6Var.F != null) {
                    ((rt) ((dn2) ag6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new ch4(ag6Var, b2)).start();
                    boolean z = ag6Var.U0;
                    m35 m35Var = ag6Var.F;
                    float f5 = z ? m35Var.f() + 4.0f : m35Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = ag6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        vf6 vf6Var = new vf6();
                        if (bh3.D(ag6Var.m0)) {
                            vf6Var.c = ag6Var.getMessagesController().X1(Long.valueOf(ag6Var.m0));
                        } else {
                            vf6Var.d = ag6Var.getMessagesController().M0(Long.valueOf(-ag6Var.m0));
                        }
                        vf6Var.a = ag6Var.m0;
                        ag6Var.H0(vf6Var);
                        try {
                            li4 li4Var = (li4) ((r9f) a.j()).onCreateMarkerOptions();
                            ((jo6) li4Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = ag6Var.i0(vf6Var);
                            if (i0 != null) {
                                ((jo6) li4Var.b).d = xyd.a(i0);
                                jo6 jo6Var = (jo6) li4Var.b;
                                jo6Var.e = 0.5f;
                                jo6Var.f = 0.8010882f;
                                vf6Var.e = ag6Var.F.a(li4Var);
                                if (!rgc.D(vf6Var.c)) {
                                    li4 li4Var2 = (li4) ((r9f) a.j()).onCreateMarkerOptions();
                                    ((jo6) li4Var2.b).a = new LatLng(d, d2);
                                    jo6 jo6Var2 = (jo6) li4Var2.b;
                                    jo6Var2.r = true;
                                    jo6Var2.d = xyd.b(R.drawable.map_pin_circle);
                                    jo6 jo6Var3 = (jo6) li4Var2.b;
                                    jo6Var3.e = 0.5f;
                                    jo6Var3.f = 0.5f;
                                    vf6Var.f = ag6Var.F.a(li4Var2);
                                }
                                ag6Var.o0.add(vf6Var);
                                ag6Var.p0.k(vf6Var.a, vf6Var);
                            }
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        ag6Var.F.h(((r9f) a.j()).newCameraUpdateLatLngZoom(vf6Var.e.a(), f5));
                    } else {
                        z77 z77Var = ag6Var.J0;
                        if (z77Var == null) {
                            Location location2 = new Location("network");
                            ag6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = ag6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                ag6Var.F.h(((r9f) a.j()).newCameraUpdateLatLngZoom(new an5(geoPoint2.lat, geoPoint2._long), f5));
                                ag6Var.A0.setLatitude(ag6Var.I0.geo_point.lat);
                                ag6Var.A0.setLongitude(ag6Var.I0.geo_point._long);
                                ag6Var.A0.setAccuracy(ag6Var.I0.geo_point.accuracy_radius);
                                ag6Var.Q.L(ag6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                ag6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (z77Var.C3()) {
                            vf6 c0 = ag6Var.c0(ag6Var.J0.k);
                            if (!ag6Var.q0()) {
                                ag6Var.F.h(((r9f) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = ag6Var.A0.getLatitude();
                            double longitude = ag6Var.A0.getLongitude();
                            an5 an5Var = new an5(latitude, longitude);
                            try {
                                m35 m35Var2 = ag6Var.F;
                                li4 li4Var3 = (li4) ((r9f) a.j()).onCreateMarkerOptions();
                                ((jo6) li4Var3.b).a = new LatLng(latitude, longitude);
                                ((jo6) li4Var3.b).d = xyd.b(R.drawable.map_pin2);
                                m35Var2.a(li4Var3);
                            } catch (Exception e2) {
                                zd4.g(e2, true);
                            }
                            ag6Var.F.h(((r9f) a.j()).newCameraUpdateLatLngZoom(an5Var, f5));
                            ag6Var.n0 = false;
                            ag6Var.q0();
                        }
                    }
                    ag6Var.F.g().S();
                    ag6Var.F.g().T();
                    ag6Var.F.g().R();
                    ag6Var.F.l(new if6(ag6Var, (byte) 7));
                    ag6Var.F.m(new x22((byte) 7));
                    m35 m35Var3 = ag6Var.F;
                    jf6 jf6Var = new jf6(ag6Var, (byte) 6);
                    zo4 zo4Var = m35Var3.a;
                    t25 t25Var = new t25(jf6Var, b3);
                    zo4Var.getClass();
                    try {
                        lge lgeVar = (lge) zo4Var.b;
                        dfd dfdVar = new dfd(t25Var, (short) 0);
                        Parcel R = lgeVar.R();
                        crd.c(R, dfdVar);
                        lgeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                ag6Var.z0 = location;
                                ag6Var.E0(location);
                                ag6Var.K0();
                                ag6Var.L0();
                                if (ag6Var.j0 && ag6Var.getParentActivity() != null) {
                                    ag6Var.j0 = false;
                                    ag6Var.g0();
                                }
                                imageView = ag6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = ag6Var.getLocationController().h(ag6Var.m0)) != null && (i = h.f) > 0) {
                                    ag6Var.h0(i);
                                }
                            }
                        }
                        ag6Var.z0 = location;
                        ag6Var.E0(location);
                        ag6Var.K0();
                        ag6Var.L0();
                        if (ag6Var.j0) {
                            ag6Var.j0 = false;
                            ag6Var.g0();
                        }
                        imageView = ag6Var.c;
                        if (imageView != null) {
                            ag6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        u5d.k(e3);
                        return;
                    }
                }
                gl.d3(new jf6(ag6Var, (byte) 5));
                break;
            case 10:
                dl3 dl3Var = (dl3) obj2;
                int i3 = ((ri0) obj).a;
                gl.d3(new c96(dl3Var, i3 != 0 ? ni0.i(i3) : null, (byte) 22));
                break;
            case 11:
                ((zfb) obj2).w0((Integer) obj);
                break;
            case 12:
                nw1 nw1Var = (nw1) obj2;
                if (((ri0) obj).a == 0) {
                    gl.d3(nw1Var);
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
                if (view instanceof a29) {
                    a29 a29Var = (a29) view;
                    a29Var.setChecked(a29Var.d == wja.x1);
                    a29Var.b();
                    break;
                }
                break;
            case 16:
                w9a w9aVar = (w9a) obj2;
                if (((ri0) obj).a == 0) {
                    gl.d3(new n9a(w9aVar, b4));
                    break;
                }
                break;
            default:
                ohc ohcVar = (ohc) obj2;
                int i5 = ((ri0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : ni0.i(i5);
                zd4.b("StarsController.buy onResult " + z2 + " " + i6);
                gl.d3(new yu6((Object) ohcVar, z2, (Object) i6, (byte) 23));
                break;
        }
    }
}
