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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ey(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // gy2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        fv6 fv6Var;
        ImageView imageView;
        kq6 h;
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
                    duration.setInterpolator(d93.f);
                    duration.addUpdateListener(new ly0(nz0Var, (byte) 1));
                    duration.addListener(new g0(nz0Var, (byte) 29));
                    duration.start();
                    break;
                }
                break;
            case 2:
                q51 q51Var = (q51) obj2;
                Float f3 = (Float) obj;
                m41 m41Var = q51Var.q;
                if (m41Var != null) {
                    if (!q51Var.e.top) {
                        m41Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((dl9) obj2).d((List) obj);
                break;
            case 4:
                n42 n42Var = ((t42) obj2).g3;
                if (n42Var != null) {
                    n42Var.z0(obj);
                    break;
                }
                break;
            case 5:
                n52 n52Var = (n52) obj2;
                Float f4 = (Float) obj;
                n52Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(d93.f);
                    duration2.addUpdateListener(new vu1(n52Var, b2));
                    duration2.addListener(new k01(n52Var, (byte) 18));
                    duration2.start();
                    n52Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                hk2 hk2Var = ((yj2) obj2).b;
                bk2 I0 = hk2Var.I0();
                ArrayList arrayList = hk2Var.I;
                fv6 fv6Var2 = hk2Var.P;
                ArrayList arrayList2 = (fv6Var2 == null || fv6Var2.m() == 0) ? arrayList : hk2Var.K;
                if (fv6Var2 != null) {
                    int m = fv6Var2.m();
                    fv6Var = fv6Var2;
                    break;
                }
                fv6Var = hk2Var.N;
                if (fv6Var.f(user.id) == null) {
                    if (yg2.T(hk2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = hk2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = hk2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        fv6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = hk2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        fv6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa((byte) 26));
                }
                hk2Var.L0(I0);
                break;
            case 7:
                rz rzVar = (rz) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (rzVar.a) {
                    case 6:
                        bt8 bt8Var = (bt8) rzVar.d;
                        bt8Var.t0(false);
                        rn8 rn8Var = bt8Var.A1;
                        rn8Var.h(intValue, true);
                        rn8Var.g();
                        bt8Var.setNewColor(intValue);
                        db6 db6Var = bt8Var.l1;
                        db6Var.setSelectedColorIndex(rn8Var.d());
                        db6Var.getAdapter().f();
                        break;
                    default:
                        qub qubVar = (qub) rzVar.d;
                        qubVar.C0(false);
                        rn8 rn8Var2 = (rn8) rzVar.c;
                        rn8Var2.h(intValue, true);
                        rn8Var2.g();
                        qubVar.setNewColor(intValue);
                        dd8 dd8Var = qubVar.c1;
                        dd8Var.setSelectedColorIndex(rn8Var2.d());
                        dd8Var.getAdapter().f();
                        break;
                }
            case 8:
                ((kq3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                xp6 xp6Var = (xp6) obj2;
                xp6Var.I = (mc5) obj;
                int i2 = an.B(xp6Var.getThemedColor(ord.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    xp6Var.l0 = true;
                    xp6Var.I.i(((yhg) a.j()).loadRawResourceStyle(a.b, i2));
                }
                xp6Var.I.n(an.M(70.0f), 0, an.M(70.0f), xp6Var.w0());
                if (xp6Var.I != null) {
                    ((pga) ((jq2) xp6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new lg6(xp6Var, b3)).start();
                    boolean z = xp6Var.X0;
                    mc5 mc5Var = xp6Var.I;
                    float f5 = z ? mc5Var.f() + 4.0f : mc5Var.e() - 4.0f;
                    b2c b2cVar = xp6Var.K0;
                    if (b2cVar != null) {
                        TLRPC.GeoPoint geoPoint = b2cVar.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        sp6 sp6Var = new sp6();
                        if (dm3.D(xp6Var.p0)) {
                            sp6Var.c = xp6Var.getMessagesController().b2(Long.valueOf(xp6Var.p0));
                        } else {
                            sp6Var.d = xp6Var.getMessagesController().O0(Long.valueOf(-xp6Var.p0));
                        }
                        sp6Var.a = xp6Var.p0;
                        xp6Var.P0(sp6Var);
                        try {
                            hk3 hk3Var = (hk3) ((yhg) a.j()).onCreateMarkerOptions();
                            ((wy6) hk3Var.b).a = new LatLng(d, d2);
                            Bitmap q0 = xp6Var.q0(sp6Var);
                            if (q0 != null) {
                                ((wy6) hk3Var.b).d = z0g.a(q0);
                                wy6 wy6Var = (wy6) hk3Var.b;
                                wy6Var.e = 0.5f;
                                wy6Var.f = 0.8010882f;
                                sp6Var.e = xp6Var.I.a(hk3Var);
                                if (!zfe.D(sp6Var.c)) {
                                    hk3 hk3Var2 = (hk3) ((yhg) a.j()).onCreateMarkerOptions();
                                    ((wy6) hk3Var2.b).a = new LatLng(d, d2);
                                    wy6 wy6Var2 = (wy6) hk3Var2.b;
                                    wy6Var2.r = true;
                                    wy6Var2.d = z0g.b(R.drawable.map_pin_circle);
                                    wy6 wy6Var3 = (wy6) hk3Var2.b;
                                    wy6Var3.e = 0.5f;
                                    wy6Var3.f = 0.5f;
                                    sp6Var.f = xp6Var.I.a(hk3Var2);
                                }
                                xp6Var.r0.add(sp6Var);
                                xp6Var.s0.k(sp6Var.a, sp6Var);
                            }
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        xp6Var.I.h(((yhg) a.j()).newCameraUpdateLatLngZoom(sp6Var.e.a(), f5));
                    } else {
                        vh7 vh7Var = xp6Var.M0;
                        if (vh7Var == null) {
                            Location location2 = new Location("network");
                            xp6Var.D0 = location2;
                            b2c b2cVar2 = xp6Var.L0;
                            if (b2cVar2 != null) {
                                TLRPC.GeoPoint geoPoint2 = b2cVar2.geo_point;
                                xp6Var.I.h(((yhg) a.j()).newCameraUpdateLatLngZoom(new cw5(geoPoint2.lat, geoPoint2._long), f5));
                                xp6Var.D0.setLatitude(xp6Var.L0.geo_point.lat);
                                xp6Var.D0.setLongitude(xp6Var.L0.geo_point._long);
                                xp6Var.D0.setAccuracy(xp6Var.L0.geo_point.accuracy_radius);
                                xp6Var.T.L(xp6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                xp6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (vh7Var.O3()) {
                            sp6 k0 = xp6Var.k0(xp6Var.M0.k);
                            if (!xp6Var.y0()) {
                                xp6Var.I.h(((yhg) a.j()).newCameraUpdateLatLngZoom(k0.e.a(), f5));
                            }
                        } else {
                            double latitude = xp6Var.D0.getLatitude();
                            double longitude = xp6Var.D0.getLongitude();
                            cw5 cw5Var = new cw5(latitude, longitude);
                            try {
                                mc5 mc5Var2 = xp6Var.I;
                                hk3 hk3Var3 = (hk3) ((yhg) a.j()).onCreateMarkerOptions();
                                ((wy6) hk3Var3.b).a = new LatLng(latitude, longitude);
                                ((wy6) hk3Var3.b).d = z0g.b(R.drawable.map_pin2);
                                mc5Var2.a(hk3Var3);
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                            xp6Var.I.h(((yhg) a.j()).newCameraUpdateLatLngZoom(cw5Var, f5));
                            xp6Var.q0 = false;
                            xp6Var.y0();
                        }
                    }
                    xp6Var.I.g().b0();
                    xp6Var.I.g().c0();
                    xp6Var.I.g().Z();
                    xp6Var.I.l(new fp6(xp6Var, (byte) 7));
                    xp6Var.I.m(new uz1((byte) 10));
                    mc5 mc5Var3 = xp6Var.I;
                    gp6 gp6Var = new gp6(xp6Var, b3);
                    us4 us4Var = mc5Var3.a;
                    t55 t55Var = new t55(gp6Var, b3);
                    us4Var.getClass();
                    try {
                        whg whgVar = (whg) us4Var.b;
                        xgf xgfVar = new xgf(t55Var, (short) 0);
                        Parcel R = whgVar.R();
                        qsf.c(R, xgfVar);
                        whgVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                xp6Var.C0 = location;
                                xp6Var.M0(location);
                                xp6Var.S0();
                                xp6Var.T0();
                                if (xp6Var.m0 && xp6Var.getParentActivity() != null) {
                                    xp6Var.m0 = false;
                                    xp6Var.o0();
                                }
                                imageView = xp6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = xp6Var.getLocationController().h(xp6Var.p0)) != null && (i = h.f) > 0) {
                                    xp6Var.p0(i);
                                }
                            }
                        }
                        xp6Var.C0 = location;
                        xp6Var.M0(location);
                        xp6Var.S0();
                        xp6Var.T0();
                        if (xp6Var.m0) {
                            xp6Var.m0 = false;
                            xp6Var.o0();
                        }
                        imageView = xp6Var.c;
                        if (imageView != null) {
                            xp6Var.p0(i);
                        }
                    } catch (RemoteException e3) {
                        yaf.j(e3);
                        return;
                    }
                }
                an.h3(new gp6(xp6Var, b2));
                break;
            case 10:
                eq3 eq3Var = (eq3) obj2;
                int i3 = ((yk0) obj).a;
                an.h3(new dt6(eq3Var, i3 != 0 ? vk0.i(i3) : null, b3));
                break;
            case 11:
                ((qub) obj2).q0((Integer) obj);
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
                if (view instanceof we9) {
                    we9 we9Var = (we9) view;
                    we9Var.setChecked(we9Var.d == pxa.x1);
                    we9Var.b();
                    break;
                }
                break;
            case 16:
                fna fnaVar = (fna) obj2;
                if (((yk0) obj).a == 0) {
                    an.h3(new wma(fnaVar, b4));
                    break;
                }
                break;
            default:
                jhe jheVar = (jhe) obj2;
                int i5 = ((yk0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : vk0.i(i5);
                mk4.b("StarsController.buy onResult " + z2 + " " + i6);
                an.h3(new y47((Object) jheVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
