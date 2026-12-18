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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046e, code lost:
    
        if (r5 == 0) goto L130;
     */
    @Override // lx2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        cu6 cu6Var;
        ImageView imageView;
        ip6 h;
        int i;
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 2;
        byte b4 = 4;
        Location location = null;
        byte b5 = 1;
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
                ty0 ty0Var = (ty0) obj2;
                Float f2 = (Float) obj;
                ty0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(i83.f);
                    duration.addUpdateListener(new rx0(ty0Var, (byte) 1));
                    duration.addListener(new g0(ty0Var, (byte) 27));
                    duration.start();
                    break;
                }
                break;
            case 2:
                w41 w41Var = (w41) obj2;
                Float f3 = (Float) obj;
                s31 s31Var = w41Var.q;
                if (s31Var != null) {
                    if (!w41Var.e.top) {
                        s31Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((pj9) obj2).d((List) obj);
                break;
            case 4:
                x32 x32Var = ((d42) obj2).g3;
                if (x32Var != null) {
                    x32Var.w0(obj);
                    break;
                }
                break;
            case 5:
                x42 x42Var = (x42) obj2;
                Float f4 = (Float) obj;
                x42Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(i83.f);
                    duration2.addUpdateListener(new h12(x42Var, b4));
                    duration2.addListener(new fa1((Object) x42Var, (byte) 16));
                    duration2.start();
                    x42Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                mj2 mj2Var = ((dj2) obj2).b;
                gj2 I0 = mj2Var.I0();
                ArrayList arrayList = mj2Var.I;
                cu6 cu6Var2 = mj2Var.P;
                ArrayList arrayList2 = (cu6Var2 == null || cu6Var2.m() == 0) ? arrayList : mj2Var.K;
                if (cu6Var2 != null) {
                    int m = cu6Var2.m();
                    cu6Var = cu6Var2;
                    break;
                }
                cu6Var = mj2Var.N;
                if (cu6Var.f(user.id) == null) {
                    if (dg2.T(mj2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = mj2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = mj2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        cu6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = mj2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        cu6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa(b2));
                }
                mj2Var.L0(I0);
                break;
            case 7:
                ty tyVar = (ty) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (tyVar.a) {
                    case 6:
                        sr8 sr8Var = (sr8) tyVar.d;
                        sr8Var.s0(false);
                        jm8 jm8Var = sr8Var.z1;
                        jm8Var.h(intValue, true);
                        jm8Var.g();
                        sr8Var.setNewColor(intValue);
                        ma6 ma6Var = sr8Var.k1;
                        ma6Var.setSelectedColorIndex(jm8Var.d());
                        ma6Var.getAdapter().f();
                        break;
                    default:
                        vsb vsbVar = (vsb) tyVar.d;
                        vsbVar.C0(false);
                        jm8 jm8Var2 = (jm8) tyVar.c;
                        jm8Var2.h(intValue, true);
                        jm8Var2.g();
                        vsbVar.setNewColor(intValue);
                        sb8 sb8Var = vsbVar.a1;
                        sb8Var.setSelectedColorIndex(jm8Var2.d());
                        sb8Var.getAdapter().f();
                        break;
                }
            case 8:
                ((mp3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                vo6 vo6Var = (vo6) obj2;
                vo6Var.I = (jb5) obj;
                int i2 = cm.B(vo6Var.getThemedColor(j6c.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    vo6Var.l0 = true;
                    vo6Var.I.i(((ewe) a.j()).loadRawResourceStyle(a.b, i2));
                }
                vo6Var.I.n(cm.M(70.0f), 0, cm.M(70.0f), vo6Var.v0());
                if (vo6Var.I != null) {
                    ((gfa) ((pp2) vo6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new yk6(vo6Var, b4)).start();
                    boolean z = vo6Var.X0;
                    jb5 jb5Var = vo6Var.I;
                    float f5 = z ? jb5Var.f() + 4.0f : jb5Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = vo6Var.K0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        qo6 qo6Var = new qo6();
                        if (gl3.D(vo6Var.p0)) {
                            qo6Var.c = vo6Var.getMessagesController().X1(Long.valueOf(vo6Var.p0));
                        } else {
                            qo6Var.d = vo6Var.getMessagesController().M0(Long.valueOf(-vo6Var.p0));
                        }
                        qo6Var.a = vo6Var.p0;
                        vo6Var.P0(qo6Var);
                        try {
                            kn4 kn4Var = (kn4) ((ewe) a.j()).onCreateMarkerOptions();
                            ((tx6) kn4Var.a).a = new LatLng(d, d2);
                            Bitmap p0 = vo6Var.p0(qo6Var);
                            if (p0 != null) {
                                ((tx6) kn4Var.a).d = zee.a(p0);
                                tx6 tx6Var = (tx6) kn4Var.a;
                                tx6Var.e = 0.5f;
                                tx6Var.f = 0.8010882f;
                                qo6Var.e = vo6Var.I.a(kn4Var);
                                if (!muc.D(qo6Var.c)) {
                                    kn4 kn4Var2 = (kn4) ((ewe) a.j()).onCreateMarkerOptions();
                                    ((tx6) kn4Var2.a).a = new LatLng(d, d2);
                                    tx6 tx6Var2 = (tx6) kn4Var2.a;
                                    tx6Var2.r = true;
                                    tx6Var2.d = zee.b(R.drawable.map_pin_circle);
                                    tx6 tx6Var3 = (tx6) kn4Var2.a;
                                    tx6Var3.e = 0.5f;
                                    tx6Var3.f = 0.5f;
                                    qo6Var.f = vo6Var.I.a(kn4Var2);
                                }
                                vo6Var.r0.add(qo6Var);
                                vo6Var.s0.k(qo6Var.a, qo6Var);
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        vo6Var.I.h(((ewe) a.j()).newCameraUpdateLatLngZoom(qo6Var.e.a(), f5));
                    } else {
                        ug7 ug7Var = vo6Var.M0;
                        if (ug7Var == null) {
                            Location location2 = new Location("network");
                            vo6Var.D0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = vo6Var.L0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                vo6Var.I.h(((ewe) a.j()).newCameraUpdateLatLngZoom(new ev5(geoPoint2.lat, geoPoint2._long), f5));
                                vo6Var.D0.setLatitude(vo6Var.L0.geo_point.lat);
                                vo6Var.D0.setLongitude(vo6Var.L0.geo_point._long);
                                vo6Var.D0.setAccuracy(vo6Var.L0.geo_point.accuracy_radius);
                                vo6Var.T.L(vo6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                vo6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (ug7Var.H3()) {
                            qo6 j0 = vo6Var.j0(vo6Var.M0.k);
                            if (!vo6Var.x0()) {
                                vo6Var.I.h(((ewe) a.j()).newCameraUpdateLatLngZoom(j0.e.a(), f5));
                            }
                        } else {
                            double latitude = vo6Var.D0.getLatitude();
                            double longitude = vo6Var.D0.getLongitude();
                            ev5 ev5Var = new ev5(latitude, longitude);
                            try {
                                jb5 jb5Var2 = vo6Var.I;
                                kn4 kn4Var3 = (kn4) ((ewe) a.j()).onCreateMarkerOptions();
                                ((tx6) kn4Var3.a).a = new LatLng(latitude, longitude);
                                ((tx6) kn4Var3.a).d = zee.b(R.drawable.map_pin2);
                                jb5Var2.a(kn4Var3);
                            } catch (Exception e2) {
                                pj4.g(e2, true);
                            }
                            vo6Var.I.h(((ewe) a.j()).newCameraUpdateLatLngZoom(ev5Var, f5));
                            vo6Var.q0 = false;
                            vo6Var.x0();
                        }
                    }
                    vo6Var.I.g().P0();
                    vo6Var.I.g().Q0();
                    vo6Var.I.g().O0();
                    vo6Var.I.l(new do6(vo6Var, (byte) 7));
                    vo6Var.I.m(new dz1((byte) 10));
                    jb5 jb5Var3 = vo6Var.I;
                    eo6 eo6Var = new eo6(vo6Var, (byte) 6);
                    lu4 lu4Var = jb5Var3.a;
                    qa5 qa5Var = new qa5(eo6Var, b3);
                    lu4Var.getClass();
                    try {
                        cwe cweVar = (cwe) lu4Var.b;
                        cvd cvdVar = new cvd(qa5Var, (short) 0);
                        Parcel R = cweVar.R();
                        u6e.c(R, cvdVar);
                        cweVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                vo6Var.C0 = location;
                                vo6Var.M0(location);
                                vo6Var.S0();
                                vo6Var.T0();
                                if (vo6Var.m0 && vo6Var.getParentActivity() != null) {
                                    vo6Var.m0 = false;
                                    vo6Var.n0();
                                }
                                imageView = vo6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = vo6Var.getLocationController().h(vo6Var.p0)) != null && (i = h.f) > 0) {
                                    vo6Var.o0(i);
                                }
                            }
                        }
                        vo6Var.C0 = location;
                        vo6Var.M0(location);
                        vo6Var.S0();
                        vo6Var.T0();
                        if (vo6Var.m0) {
                            vo6Var.m0 = false;
                            vo6Var.n0();
                        }
                        imageView = vo6Var.c;
                        if (imageView != null) {
                            vo6Var.o0(i);
                        }
                    } catch (RemoteException e3) {
                        hpd.i(e3);
                        return;
                    }
                }
                cm.f3(new eo6(vo6Var, (byte) 5));
                break;
            case 10:
                gp3 gp3Var = (gp3) obj2;
                int i3 = ((bk0) obj).a;
                cm.f3(new ps6(gp3Var, i3 != 0 ? yj0.i(i3) : null, b4));
                break;
            case 11:
                ((vsb) obj2).q0((Integer) obj);
                break;
            case 12:
                sh0 sh0Var = (sh0) obj2;
                if (((bk0) obj).a == 0) {
                    cm.f3(sh0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.v7;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.v7;
                for (int i4 = 0; i4 < profileActivity.y2.participants.participants.size(); i4++) {
                    if (profileActivity.y2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.y2.participants.participants.remove(i4);
                        profileActivity.r4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.W((View) obj).a;
                if (view instanceof hd9) {
                    hd9 hd9Var = (hd9) view;
                    hd9Var.setChecked(hd9Var.d == hwa.x1);
                    hd9Var.b();
                    break;
                }
                break;
            case 16:
                wla wlaVar = (wla) obj2;
                if (((bk0) obj).a == 0) {
                    cm.f3(new nla(wlaVar, b5));
                    break;
                }
                break;
            default:
                rvc rvcVar = (rvc) obj2;
                int i5 = ((bk0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : yj0.i(i5);
                pj4.b("StarsController.buy onResult " + z2 + " " + i6);
                cm.f3(new w37(rvcVar, z2, i6, b2));
                break;
        }
    }
}
