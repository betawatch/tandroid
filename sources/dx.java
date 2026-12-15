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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046e, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // fw2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        ro6 ro6Var;
        ImageView imageView;
        yj6 h;
        int i;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 27;
        byte b4 = 2;
        Location location = null;
        byte b5 = 1;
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
                fy0 fy0Var = (fy0) obj2;
                Float f2 = (Float) obj;
                fy0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(f73.f);
                    duration.addUpdateListener(new dx0(fy0Var, (byte) 1));
                    duration.addListener(new h0(fy0Var, b3));
                    duration.start();
                    break;
                }
                break;
            case 2:
                e41 e41Var = (e41) obj2;
                Float f3 = (Float) obj;
                a31 a31Var = e41Var.q;
                if (a31Var != null) {
                    if (!e41Var.e.top) {
                        a31Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((nc9) obj2).d((List) obj);
                break;
            case 4:
                v22 v22Var = ((b32) obj2).d3;
                if (v22Var != null) {
                    v22Var.T0(obj);
                    break;
                }
                break;
            case 5:
                w32 w32Var = (w32) obj2;
                Float f4 = (Float) obj;
                w32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(f73.f);
                    duration2.addUpdateListener(new h02(w32Var, b2));
                    duration2.addListener(new o91((Object) w32Var, (byte) 15));
                    duration2.start();
                    w32Var.e0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                ji2 ji2Var = ((ai2) obj2).b;
                di2 B0 = ji2Var.B0();
                ArrayList arrayList = ji2Var.F;
                ro6 ro6Var2 = ji2Var.M;
                ArrayList arrayList2 = (ro6Var2 == null || ro6Var2.m() == 0) ? arrayList : ji2Var.H;
                if (ro6Var2 != null) {
                    int m = ro6Var2.m();
                    ro6Var = ro6Var2;
                    break;
                }
                ro6Var = ji2Var.K;
                if (ro6Var.f(user.id) == null) {
                    if (bf2.T(ji2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ji2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = ji2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        ro6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = ji2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        ro6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa((byte) 26));
                }
                ji2Var.E0(B0);
                break;
            case 7:
                oy oyVar = (oy) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (oyVar.a) {
                    case 6:
                        vk8 vk8Var = (vk8) oyVar.d;
                        vk8Var.s0(false);
                        nf8 nf8Var = vk8Var.w1;
                        nf8Var.h(intValue, true);
                        nf8Var.g();
                        vk8Var.setNewColor(intValue);
                        c56 c56Var = vk8Var.h1;
                        c56Var.setSelectedColorIndex(nf8Var.d());
                        c56Var.getAdapter().f();
                        break;
                    default:
                        rkb rkbVar = (rkb) oyVar.d;
                        rkbVar.C0(false);
                        nf8 nf8Var2 = (nf8) oyVar.c;
                        nf8Var2.h(intValue, true);
                        nf8Var2.g();
                        rkbVar.setNewColor(intValue);
                        y48 y48Var = rkbVar.X0;
                        y48Var.setSelectedColorIndex(nf8Var2.d());
                        y48Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ym3) obj2).S.U4(((Float) obj).floatValue());
                break;
            case 9:
                lj6 lj6Var = (lj6) obj2;
                lj6Var.F = (q65) obj;
                int i2 = bm.B(lj6Var.getThemedColor(vxb.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    lj6Var.i0 = true;
                    lj6Var.F.i(((oef) a.j()).loadRawResourceStyle(a.b, i2));
                }
                lj6Var.F.n(bm.M(70.0f), 0, bm.M(70.0f), lj6Var.p0());
                if (lj6Var.F != null) {
                    ((j7a) ((mo2) lj6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new qf6(lj6Var, b2)).start();
                    boolean z = lj6Var.U0;
                    q65 q65Var = lj6Var.F;
                    float f5 = z ? q65Var.f() + 4.0f : q65Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = lj6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        gj6 gj6Var = new gj6();
                        if (ri3.D(lj6Var.m0)) {
                            gj6Var.c = lj6Var.getMessagesController().X1(Long.valueOf(lj6Var.m0));
                        } else {
                            gj6Var.d = lj6Var.getMessagesController().M0(Long.valueOf(-lj6Var.m0));
                        }
                        gj6Var.a = lj6Var.m0;
                        lj6Var.I0(gj6Var);
                        try {
                            vl4 vl4Var = (vl4) ((oef) a.j()).onCreateMarkerOptions();
                            ((ur6) vl4Var.b).a = new LatLng(d, d2);
                            Bitmap j0 = lj6Var.j0(gj6Var);
                            if (j0 != null) {
                                ((ur6) vl4Var.b).d = v3e.a(j0);
                                ur6 ur6Var = (ur6) vl4Var.b;
                                ur6Var.e = 0.5f;
                                ur6Var.f = 0.8010882f;
                                gj6Var.e = lj6Var.F.a(vl4Var);
                                if (!klc.D(gj6Var.c)) {
                                    vl4 vl4Var2 = (vl4) ((oef) a.j()).onCreateMarkerOptions();
                                    ((ur6) vl4Var2.b).a = new LatLng(d, d2);
                                    ur6 ur6Var2 = (ur6) vl4Var2.b;
                                    ur6Var2.r = true;
                                    ur6Var2.d = v3e.b(R.drawable.map_pin_circle);
                                    ur6 ur6Var3 = (ur6) vl4Var2.b;
                                    ur6Var3.e = 0.5f;
                                    ur6Var3.f = 0.5f;
                                    gj6Var.f = lj6Var.F.a(vl4Var2);
                                }
                                lj6Var.o0.add(gj6Var);
                                lj6Var.p0.k(gj6Var.a, gj6Var);
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        lj6Var.F.h(((oef) a.j()).newCameraUpdateLatLngZoom(gj6Var.e.a(), f5));
                    } else {
                        xa7 xa7Var = lj6Var.J0;
                        if (xa7Var == null) {
                            Location location2 = new Location("network");
                            lj6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = lj6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                lj6Var.F.h(((oef) a.j()).newCameraUpdateLatLngZoom(new hq5(geoPoint2.lat, geoPoint2._long), f5));
                                lj6Var.A0.setLatitude(lj6Var.I0.geo_point.lat);
                                lj6Var.A0.setLongitude(lj6Var.I0.geo_point._long);
                                lj6Var.A0.setAccuracy(lj6Var.I0.geo_point.accuracy_radius);
                                lj6Var.Q.L(lj6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                lj6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (xa7Var.E3()) {
                            gj6 d0 = lj6Var.d0(lj6Var.J0.k);
                            if (!lj6Var.r0()) {
                                lj6Var.F.h(((oef) a.j()).newCameraUpdateLatLngZoom(d0.e.a(), f5));
                            }
                        } else {
                            double latitude = lj6Var.A0.getLatitude();
                            double longitude = lj6Var.A0.getLongitude();
                            hq5 hq5Var = new hq5(latitude, longitude);
                            try {
                                q65 q65Var2 = lj6Var.F;
                                vl4 vl4Var3 = (vl4) ((oef) a.j()).onCreateMarkerOptions();
                                ((ur6) vl4Var3.b).a = new LatLng(latitude, longitude);
                                ((ur6) vl4Var3.b).d = v3e.b(R.drawable.map_pin2);
                                q65Var2.a(vl4Var3);
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            lj6Var.F.h(((oef) a.j()).newCameraUpdateLatLngZoom(hq5Var, f5));
                            lj6Var.n0 = false;
                            lj6Var.r0();
                        }
                    }
                    lj6Var.F.g().x0();
                    lj6Var.F.g().y0();
                    lj6Var.F.g().w0();
                    lj6Var.F.l(new ti6(lj6Var, (byte) 7));
                    lj6Var.F.m(new p32((byte) 7));
                    q65 q65Var3 = lj6Var.F;
                    ui6 ui6Var = new ui6(lj6Var, (byte) 6);
                    vt4 vt4Var = q65Var3.a;
                    x55 x55Var = new x55(ui6Var, b4);
                    vt4Var.getClass();
                    try {
                        ile ileVar = (ile) vt4Var.b;
                        bkd bkdVar = new bkd(x55Var, (short) 0);
                        Parcel R = ileVar.R();
                        zvd.c(R, bkdVar);
                        ileVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                lj6Var.z0 = location;
                                lj6Var.F0(location);
                                lj6Var.L0();
                                lj6Var.M0();
                                if (lj6Var.j0 && lj6Var.getParentActivity() != null) {
                                    lj6Var.j0 = false;
                                    lj6Var.h0();
                                }
                                imageView = lj6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = lj6Var.getLocationController().h(lj6Var.m0)) != null && (i = h.f) > 0) {
                                    lj6Var.i0(i);
                                }
                            }
                        }
                        lj6Var.z0 = location;
                        lj6Var.F0(location);
                        lj6Var.L0();
                        lj6Var.M0();
                        if (lj6Var.j0) {
                            lj6Var.j0 = false;
                            lj6Var.h0();
                        }
                        imageView = lj6Var.c;
                        if (imageView != null) {
                            lj6Var.i0(i);
                        }
                    } catch (RemoteException e3) {
                        oad.g(e3);
                        return;
                    }
                }
                bm.f3(new ui6(lj6Var, (byte) 5));
                break;
            case 10:
                sm3 sm3Var = (sm3) obj2;
                int i3 = ((qj0) obj).a;
                bm.f3(new x76(sm3Var, i3 != 0 ? mj0.i(i3) : null, b3));
                break;
            case 11:
                ((rkb) obj2).q0((Integer) obj);
                break;
            case 12:
                hh0 hh0Var = (hh0) obj2;
                if (((qj0) obj).a == 0) {
                    bm.f3(hh0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.s7;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.s7;
                for (int i4 = 0; i4 < profileActivity.v2.participants.participants.size(); i4++) {
                    if (profileActivity.v2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.v2.participants.participants.remove(i4);
                        profileActivity.k4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.V((View) obj).a;
                if (view instanceof j69) {
                    j69 j69Var = (j69) view;
                    j69Var.setChecked(j69Var.d == doa.x1);
                    j69Var.b();
                    break;
                }
                break;
            case 16:
                vda vdaVar = (vda) obj2;
                if (((qj0) obj).a == 0) {
                    bm.f3(new mda(vdaVar, b5));
                    break;
                }
                break;
            default:
                jmc jmcVar = (jmc) obj2;
                int i5 = ((qj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : mj0.i(i5);
                zf4.b("StarsController.buy onResult " + z2 + " " + i6);
                bm.f3(new ey6((Object) jmcVar, z2, (Object) i6, (byte) 25));
                break;
        }
    }
}
