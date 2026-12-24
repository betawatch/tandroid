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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gy(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // oy2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        mv6 mv6Var;
        ImageView imageView;
        rq6 h;
        int i;
        byte b = this.a;
        byte b2 = 6;
        Location location = null;
        byte b3 = 5;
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
                sz0 sz0Var = (sz0) obj2;
                Float f2 = (Float) obj;
                sz0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(m93.f);
                    duration.addUpdateListener(new qy0(sz0Var, (byte) 1));
                    duration.addListener(new g0(sz0Var, (byte) 29));
                    duration.start();
                    break;
                }
                break;
            case 2:
                w51 w51Var = (w51) obj2;
                Float f3 = (Float) obj;
                s41 s41Var = w51Var.q;
                if (s41Var != null) {
                    if (!w51Var.e.top) {
                        s41Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((jl9) obj2).d((List) obj);
                break;
            case 4:
                u42 u42Var = ((a52) obj2).g3;
                if (u42Var != null) {
                    u42Var.y0(obj);
                    break;
                }
                break;
            case 5:
                u52 u52Var = (u52) obj2;
                Float f4 = (Float) obj;
                u52Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(m93.f);
                    duration2.addUpdateListener(new cv1(u52Var, b3));
                    duration2.addListener(new q01(u52Var, (byte) 18));
                    duration2.start();
                    u52Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                qk2 qk2Var = ((hk2) obj2).b;
                kk2 I0 = qk2Var.I0();
                ArrayList arrayList = qk2Var.I;
                mv6 mv6Var2 = qk2Var.P;
                ArrayList arrayList2 = (mv6Var2 == null || mv6Var2.m() == 0) ? arrayList : qk2Var.K;
                if (mv6Var2 != null) {
                    int m = mv6Var2.m();
                    mv6Var = mv6Var2;
                    break;
                }
                mv6Var = qk2Var.N;
                if (mv6Var.f(user.id) == null) {
                    if (hh2.T(qk2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = qk2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = qk2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        mv6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = qk2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        mv6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa((byte) 26));
                }
                qk2Var.L0(I0);
                break;
            case 7:
                tz tzVar = (tz) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (tzVar.a) {
                    case 6:
                        ft8 ft8Var = (ft8) tzVar.d;
                        ft8Var.s0(false);
                        vn8 vn8Var = ft8Var.A1;
                        vn8Var.h(intValue, true);
                        vn8Var.g();
                        ft8Var.setNewColor(intValue);
                        lb6 lb6Var = ft8Var.l1;
                        lb6Var.setSelectedColorIndex(vn8Var.d());
                        lb6Var.getAdapter().f();
                        break;
                    default:
                        xub xubVar = (xub) tzVar.d;
                        xubVar.C0(false);
                        vn8 vn8Var2 = (vn8) tzVar.c;
                        vn8Var2.h(intValue, true);
                        vn8Var2.g();
                        xubVar.setNewColor(intValue);
                        id8 id8Var = xubVar.c1;
                        id8Var.setSelectedColorIndex(vn8Var2.d());
                        id8Var.getAdapter().f();
                        break;
                }
            case 8:
                ((rq3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                eq6 eq6Var = (eq6) obj2;
                eq6Var.I = (sc5) obj;
                int i2 = cn.B(eq6Var.getThemedColor(l8c.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    eq6Var.l0 = true;
                    eq6Var.I.i(((sye) a.j()).loadRawResourceStyle(a.b, i2));
                }
                eq6Var.I.n(cn.M(70.0f), 0, cn.M(70.0f), eq6Var.w0());
                if (eq6Var.I != null) {
                    ((wga) ((rq2) eq6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new bm6(eq6Var, b3)).start();
                    boolean z = eq6Var.X0;
                    sc5 sc5Var = eq6Var.I;
                    float f5 = z ? sc5Var.f() + 4.0f : sc5Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = eq6Var.K0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        zp6 zp6Var = new zp6();
                        if (km3.D(eq6Var.p0)) {
                            zp6Var.c = eq6Var.getMessagesController().a2(Long.valueOf(eq6Var.p0));
                        } else {
                            zp6Var.d = eq6Var.getMessagesController().N0(Long.valueOf(-eq6Var.p0));
                        }
                        zp6Var.a = eq6Var.p0;
                        eq6Var.P0(zp6Var);
                        try {
                            oo4 oo4Var = (oo4) ((sye) a.j()).onCreateMarkerOptions();
                            ((dz6) oo4Var.b).a = new LatLng(d, d2);
                            Bitmap p0 = eq6Var.p0(zp6Var);
                            if (p0 != null) {
                                ((dz6) oo4Var.b).d = phe.a(p0);
                                dz6 dz6Var = (dz6) oo4Var.b;
                                dz6Var.e = 0.5f;
                                dz6Var.f = 0.8010882f;
                                zp6Var.e = eq6Var.I.a(oo4Var);
                                if (!uwc.D(zp6Var.c)) {
                                    oo4 oo4Var2 = (oo4) ((sye) a.j()).onCreateMarkerOptions();
                                    ((dz6) oo4Var2.b).a = new LatLng(d, d2);
                                    dz6 dz6Var2 = (dz6) oo4Var2.b;
                                    dz6Var2.r = true;
                                    dz6Var2.d = phe.b(R.drawable.map_pin_circle);
                                    dz6 dz6Var3 = (dz6) oo4Var2.b;
                                    dz6Var3.e = 0.5f;
                                    dz6Var3.f = 0.5f;
                                    zp6Var.f = eq6Var.I.a(oo4Var2);
                                }
                                eq6Var.r0.add(zp6Var);
                                eq6Var.s0.k(zp6Var.a, zp6Var);
                            }
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        eq6Var.I.h(((sye) a.j()).newCameraUpdateLatLngZoom(zp6Var.e.a(), f5));
                    } else {
                        fi7 fi7Var = eq6Var.M0;
                        if (fi7Var == null) {
                            Location location2 = new Location("network");
                            eq6Var.D0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = eq6Var.L0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                eq6Var.I.h(((sye) a.j()).newCameraUpdateLatLngZoom(new lw5(geoPoint2.lat, geoPoint2._long), f5));
                                eq6Var.D0.setLatitude(eq6Var.L0.geo_point.lat);
                                eq6Var.D0.setLongitude(eq6Var.L0.geo_point._long);
                                eq6Var.D0.setAccuracy(eq6Var.L0.geo_point.accuracy_radius);
                                eq6Var.T.L(eq6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                eq6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (fi7Var.O3()) {
                            zp6 j0 = eq6Var.j0(eq6Var.M0.k);
                            if (!eq6Var.y0()) {
                                eq6Var.I.h(((sye) a.j()).newCameraUpdateLatLngZoom(j0.e.a(), f5));
                            }
                        } else {
                            double latitude = eq6Var.D0.getLatitude();
                            double longitude = eq6Var.D0.getLongitude();
                            lw5 lw5Var = new lw5(latitude, longitude);
                            try {
                                sc5 sc5Var2 = eq6Var.I;
                                oo4 oo4Var3 = (oo4) ((sye) a.j()).onCreateMarkerOptions();
                                ((dz6) oo4Var3.b).a = new LatLng(latitude, longitude);
                                ((dz6) oo4Var3.b).d = phe.b(R.drawable.map_pin2);
                                sc5Var2.a(oo4Var3);
                            } catch (Exception e2) {
                                tk4.g(e2, true);
                            }
                            eq6Var.I.h(((sye) a.j()).newCameraUpdateLatLngZoom(lw5Var, f5));
                            eq6Var.q0 = false;
                            eq6Var.y0();
                        }
                    }
                    eq6Var.I.g().U0();
                    eq6Var.I.g().V0();
                    eq6Var.I.g().T0();
                    eq6Var.I.l(new mp6(eq6Var, (byte) 7));
                    eq6Var.I.m(new b02((byte) 10));
                    sc5 sc5Var3 = eq6Var.I;
                    np6 np6Var = new np6(eq6Var, b2);
                    ct4 ct4Var = sc5Var3.a;
                    g75 g75Var = new g75(np6Var, b3);
                    ct4Var.getClass();
                    try {
                        qye qyeVar = (qye) ct4Var.b;
                        qxd qxdVar = new qxd(g75Var, (short) 0);
                        Parcel R = qyeVar.R();
                        j9e.c(R, qxdVar);
                        qyeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                eq6Var.C0 = location;
                                eq6Var.M0(location);
                                eq6Var.S0();
                                eq6Var.T0();
                                if (eq6Var.m0 && eq6Var.getParentActivity() != null) {
                                    eq6Var.m0 = false;
                                    eq6Var.n0();
                                }
                                imageView = eq6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = eq6Var.getLocationController().h(eq6Var.p0)) != null && (i = h.f) > 0) {
                                    eq6Var.o0(i);
                                }
                            }
                        }
                        eq6Var.C0 = location;
                        eq6Var.M0(location);
                        eq6Var.S0();
                        eq6Var.T0();
                        if (eq6Var.m0) {
                            eq6Var.m0 = false;
                            eq6Var.n0();
                        }
                        imageView = eq6Var.c;
                        if (imageView != null) {
                            eq6Var.o0(i);
                        }
                    } catch (RemoteException e3) {
                        uod.k(e3);
                        return;
                    }
                }
                cn.g3(new np6(eq6Var, b3));
                break;
            case 10:
                lq3 lq3Var = (lq3) obj2;
                int i3 = ((bl0) obj).a;
                cn.g3(new kt6(lq3Var, i3 != 0 ? yk0.i(i3) : null, b2));
                break;
            case 11:
                ((xub) obj2).q0((Integer) obj);
                break;
            case 12:
                ti0 ti0Var = (ti0) obj2;
                if (((bl0) obj).a == 0) {
                    cn.g3(ti0Var);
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
                if (view instanceof ze9) {
                    ze9 ze9Var = (ze9) view;
                    ze9Var.setChecked(ze9Var.d == yxa.x1);
                    ze9Var.b();
                    break;
                }
                break;
            case 16:
                nna nnaVar = (nna) obj2;
                if (((bl0) obj).a == 0) {
                    cn.g3(new ena(nnaVar, b4));
                    break;
                }
                break;
            default:
                dyc dycVar = (dyc) obj2;
                int i5 = ((bl0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : yk0.i(i5);
                tk4.b("StarsController.buy onResult " + z2 + " " + i6);
                cn.g3(new f57((Object) dycVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
