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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy implements my2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gy(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // my2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        jv6 jv6Var;
        ImageView imageView;
        oq6 h;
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
                rz0 rz0Var = (rz0) obj2;
                Float f2 = (Float) obj;
                rz0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(k93.f);
                    duration.addUpdateListener(new py0(rz0Var, (byte) 1));
                    duration.addListener(new g0(rz0Var, (byte) 29));
                    duration.start();
                    break;
                }
                break;
            case 2:
                u51 u51Var = (u51) obj2;
                Float f3 = (Float) obj;
                q41 q41Var = u51Var.q;
                if (q41Var != null) {
                    if (!u51Var.e.top) {
                        q41Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((jk9) obj2).d((List) obj);
                break;
            case 4:
                s42 s42Var = ((y42) obj2).g3;
                if (s42Var != null) {
                    s42Var.x0(obj);
                    break;
                }
                break;
            case 5:
                s52 s52Var = (s52) obj2;
                Float f4 = (Float) obj;
                s52Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(k93.f);
                    duration2.addUpdateListener(new av1(s52Var, b2));
                    duration2.addListener(new p01(s52Var, (byte) 18));
                    duration2.start();
                    s52Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                ok2 ok2Var = ((fk2) obj2).b;
                ik2 I0 = ok2Var.I0();
                ArrayList arrayList = ok2Var.I;
                jv6 jv6Var2 = ok2Var.P;
                ArrayList arrayList2 = (jv6Var2 == null || jv6Var2.m() == 0) ? arrayList : ok2Var.K;
                if (jv6Var2 != null) {
                    int m = jv6Var2.m();
                    jv6Var = jv6Var2;
                    break;
                }
                jv6Var = ok2Var.N;
                if (jv6Var.f(user.id) == null) {
                    if (fh2.T(ok2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ok2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = ok2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        jv6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = ok2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        jv6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa((byte) 26));
                }
                ok2Var.L0(I0);
                break;
            case 7:
                tz tzVar = (tz) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (tzVar.a) {
                    case 6:
                        fs8 fs8Var = (fs8) tzVar.d;
                        fs8Var.t0(false);
                        vm8 vm8Var = fs8Var.A1;
                        vm8Var.h(intValue, true);
                        vm8Var.g();
                        fs8Var.setNewColor(intValue);
                        ib6 ib6Var = fs8Var.l1;
                        ib6Var.setSelectedColorIndex(vm8Var.d());
                        ib6Var.getAdapter().f();
                        break;
                    default:
                        ytb ytbVar = (ytb) tzVar.d;
                        ytbVar.C0(false);
                        vm8 vm8Var2 = (vm8) tzVar.c;
                        vm8Var2.h(intValue, true);
                        vm8Var2.g();
                        ytbVar.setNewColor(intValue);
                        ic8 ic8Var = ytbVar.c1;
                        ic8Var.setSelectedColorIndex(vm8Var2.d());
                        ic8Var.getAdapter().f();
                        break;
                }
            case 8:
                ((pq3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                bq6 bq6Var = (bq6) obj2;
                bq6Var.I = (pc5) obj;
                int i2 = cn.B(bq6Var.getThemedColor(d7c.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    bq6Var.l0 = true;
                    bq6Var.I.i(((jxe) a.j()).loadRawResourceStyle(a.b, i2));
                }
                bq6Var.I.n(cn.M(70.0f), 0, cn.M(70.0f), bq6Var.w0());
                if (bq6Var.I != null) {
                    ((xfa) ((pq2) bq6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new qg6(bq6Var, b3)).start();
                    boolean z = bq6Var.X0;
                    pc5 pc5Var = bq6Var.I;
                    float f5 = z ? pc5Var.f() + 4.0f : pc5Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = bq6Var.K0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        wp6 wp6Var = new wp6();
                        if (im3.D(bq6Var.p0)) {
                            wp6Var.c = bq6Var.getMessagesController().b2(Long.valueOf(bq6Var.p0));
                        } else {
                            wp6Var.d = bq6Var.getMessagesController().O0(Long.valueOf(-bq6Var.p0));
                        }
                        wp6Var.a = bq6Var.p0;
                        bq6Var.P0(wp6Var);
                        try {
                            mo4 mo4Var = (mo4) ((jxe) a.j()).onCreateMarkerOptions();
                            ((oy6) mo4Var.b).a = new LatLng(d, d2);
                            Bitmap p0 = bq6Var.p0(wp6Var);
                            if (p0 != null) {
                                ((oy6) mo4Var.b).d = kge.a(p0);
                                oy6 oy6Var = (oy6) mo4Var.b;
                                oy6Var.e = 0.5f;
                                oy6Var.f = 0.8010882f;
                                wp6Var.e = bq6Var.I.a(mo4Var);
                                if (!lvc.D(wp6Var.c)) {
                                    mo4 mo4Var2 = (mo4) ((jxe) a.j()).onCreateMarkerOptions();
                                    ((oy6) mo4Var2.b).a = new LatLng(d, d2);
                                    oy6 oy6Var2 = (oy6) mo4Var2.b;
                                    oy6Var2.r = true;
                                    oy6Var2.d = kge.b(R.drawable.map_pin_circle);
                                    oy6 oy6Var3 = (oy6) mo4Var2.b;
                                    oy6Var3.e = 0.5f;
                                    oy6Var3.f = 0.5f;
                                    wp6Var.f = bq6Var.I.a(mo4Var2);
                                }
                                bq6Var.r0.add(wp6Var);
                                bq6Var.s0.k(wp6Var.a, wp6Var);
                            }
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        bq6Var.I.h(((jxe) a.j()).newCameraUpdateLatLngZoom(wp6Var.e.a(), f5));
                    } else {
                        qh7 qh7Var = bq6Var.M0;
                        if (qh7Var == null) {
                            Location location2 = new Location("network");
                            bq6Var.D0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = bq6Var.L0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                bq6Var.I.h(((jxe) a.j()).newCameraUpdateLatLngZoom(new hw5(geoPoint2.lat, geoPoint2._long), f5));
                                bq6Var.D0.setLatitude(bq6Var.L0.geo_point.lat);
                                bq6Var.D0.setLongitude(bq6Var.L0.geo_point._long);
                                bq6Var.D0.setAccuracy(bq6Var.L0.geo_point.accuracy_radius);
                                bq6Var.T.L(bq6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                bq6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (qh7Var.O3()) {
                            wp6 j0 = bq6Var.j0(bq6Var.M0.k);
                            if (!bq6Var.y0()) {
                                bq6Var.I.h(((jxe) a.j()).newCameraUpdateLatLngZoom(j0.e.a(), f5));
                            }
                        } else {
                            double latitude = bq6Var.D0.getLatitude();
                            double longitude = bq6Var.D0.getLongitude();
                            hw5 hw5Var = new hw5(latitude, longitude);
                            try {
                                pc5 pc5Var2 = bq6Var.I;
                                mo4 mo4Var3 = (mo4) ((jxe) a.j()).onCreateMarkerOptions();
                                ((oy6) mo4Var3.b).a = new LatLng(latitude, longitude);
                                ((oy6) mo4Var3.b).d = kge.b(R.drawable.map_pin2);
                                pc5Var2.a(mo4Var3);
                            } catch (Exception e2) {
                                rk4.g(e2, true);
                            }
                            bq6Var.I.h(((jxe) a.j()).newCameraUpdateLatLngZoom(hw5Var, f5));
                            bq6Var.q0 = false;
                            bq6Var.y0();
                        }
                    }
                    bq6Var.I.g().U0();
                    bq6Var.I.g().W0();
                    bq6Var.I.g().T0();
                    bq6Var.I.l(new jp6(bq6Var, (byte) 7));
                    bq6Var.I.m(new zz1((byte) 10));
                    pc5 pc5Var3 = bq6Var.I;
                    kp6 kp6Var = new kp6(bq6Var, b3);
                    at4 at4Var = pc5Var3.a;
                    w55 w55Var = new w55(kp6Var, b3);
                    at4Var.getClass();
                    try {
                        hxe hxeVar = (hxe) at4Var.b;
                        hwd hwdVar = new hwd(w55Var, (short) 0);
                        Parcel R = hxeVar.R();
                        a8e.c(R, hwdVar);
                        hxeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                bq6Var.C0 = location;
                                bq6Var.M0(location);
                                bq6Var.S0();
                                bq6Var.T0();
                                if (bq6Var.m0 && bq6Var.getParentActivity() != null) {
                                    bq6Var.m0 = false;
                                    bq6Var.n0();
                                }
                                imageView = bq6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = bq6Var.getLocationController().h(bq6Var.p0)) != null && (i = h.f) > 0) {
                                    bq6Var.o0(i);
                                }
                            }
                        }
                        bq6Var.C0 = location;
                        bq6Var.M0(location);
                        bq6Var.S0();
                        bq6Var.T0();
                        if (bq6Var.m0) {
                            bq6Var.m0 = false;
                            bq6Var.n0();
                        }
                        imageView = bq6Var.c;
                        if (imageView != null) {
                            bq6Var.o0(i);
                        }
                    } catch (RemoteException e3) {
                        pod.k(e3);
                        return;
                    }
                }
                cn.g3(new kp6(bq6Var, b2));
                break;
            case 10:
                jq3 jq3Var = (jq3) obj2;
                int i3 = ((bl0) obj).a;
                cn.g3(new ht6(jq3Var, i3 != 0 ? yk0.i(i3) : null, b3));
                break;
            case 11:
                ((ytb) obj2).q0((Integer) obj);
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
                if (view instanceof ae9) {
                    ae9 ae9Var = (ae9) view;
                    ae9Var.setChecked(ae9Var.d == xwa.x1);
                    ae9Var.b();
                    break;
                }
                break;
            case 16:
                nma nmaVar = (nma) obj2;
                if (((bl0) obj).a == 0) {
                    cn.g3(new ema(nmaVar, b4));
                    break;
                }
                break;
            default:
                vwc vwcVar = (vwc) obj2;
                int i5 = ((bl0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : yk0.i(i5);
                rk4.b("StarsController.buy onResult " + z2 + " " + i6);
                cn.g3(new r47((Object) vwcVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
