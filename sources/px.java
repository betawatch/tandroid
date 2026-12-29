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
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class px implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ px(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // pv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        sp6 sp6Var;
        ImageView imageView;
        yk6 h;
        int i;
        byte b = this.a;
        byte b2 = 5;
        Location location = null;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                k kVar = (k) obj2;
                Float f = (Float) obj;
                l lVar = kVar.P;
                if (kVar == lVar.y0[0]) {
                    if (lVar.l0.h0.getCurrentProgress() > f.floatValue()) {
                        lVar.l0.h0.a(false, 0.0f);
                    }
                    lVar.l0.h0.a(true, f.floatValue());
                    break;
                }
                break;
            case 1:
                ny0 ny0Var = (ny0) obj2;
                Float f2 = (Float) obj;
                ny0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(i63.f);
                    duration.addUpdateListener(new lx0(ny0Var, (byte) 1));
                    duration.addListener(new g0(ny0Var, (byte) 28));
                    duration.start();
                    break;
                }
                break;
            case 2:
                o41 o41Var = (o41) obj2;
                Float f3 = (Float) obj;
                l31 l31Var = o41Var.q;
                if (l31Var != null) {
                    if (!o41Var.e.top) {
                        l31Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((vd9) obj2).d((List) obj);
                break;
            case 4:
                q22 q22Var = ((w22) obj2).g3;
                if (q22Var != null) {
                    q22Var.K0(obj);
                    break;
                }
                break;
            case 5:
                q32 q32Var = (q32) obj2;
                Float f4 = (Float) obj;
                q32Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(i63.f);
                    duration2.addUpdateListener(new jt1(q32Var, b2));
                    duration2.addListener(new sz0(q32Var, (byte) 17));
                    duration2.start();
                    q32Var.e0();
                    break;
                }
                break;
            case 6:
                k2d k2dVar = (k2d) obj;
                vh2 vh2Var = ((nh2) obj2).b;
                ph2 I0 = vh2Var.I0();
                ArrayList arrayList = vh2Var.I;
                sp6 sp6Var2 = vh2Var.P;
                ArrayList arrayList2 = (sp6Var2 == null || sp6Var2.m() == 0) ? arrayList : vh2Var.K;
                if (sp6Var2 != null) {
                    int m = sp6Var2.m();
                    sp6Var = sp6Var2;
                    break;
                }
                sp6Var = vh2Var.N;
                if (sp6Var.f(k2dVar.id) == null) {
                    if (qe2.T(vh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = vh2Var.getUserConfig().e();
                        llc llcVar = new llc();
                        tL_channelParticipant.peer = llcVar;
                        llcVar.user_id = k2dVar.id;
                        tL_channelParticipant.date = vh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        sp6Var.k(k2dVar.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = k2dVar.id;
                        tL_chatParticipant.inviter_id = vh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        sp6Var.k(k2dVar.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new ua((byte) 26));
                }
                vh2Var.L0(I0);
                break;
            case 7:
                cz czVar = (cz) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (czVar.a) {
                    case 6:
                        jm8 jm8Var = (jm8) czVar.d;
                        jm8Var.s0(false);
                        fh8 fh8Var = jm8Var.A1;
                        fh8Var.h(intValue, true);
                        fh8Var.g();
                        jm8Var.setNewColor(intValue);
                        h56 h56Var = jm8Var.l1;
                        h56Var.setSelectedColorIndex(fh8Var.d());
                        h56Var.getAdapter().f();
                        break;
                    default:
                        wkb wkbVar = (wkb) czVar.d;
                        wkbVar.C0(false);
                        fh8 fh8Var2 = (fh8) czVar.c;
                        fh8Var2.h(intValue, true);
                        fh8Var2.g();
                        wkbVar.setNewColor(intValue);
                        b78 b78Var = wkbVar.c1;
                        b78Var.setSelectedColorIndex(fh8Var2.d());
                        b78Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ln3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                lk6 lk6Var = (lk6) obj2;
                lk6Var.I = (k85) obj;
                int i2 = nm.B(lk6Var.getThemedColor(yle.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    lk6Var.l0 = true;
                    lk6Var.I.i(((jbi) a.j()).loadRawResourceStyle(a.b, i2));
                }
                lk6Var.I.n(nm.M(70.0f), 0, nm.M(70.0f), lk6Var.w0());
                if (lk6Var.I != null) {
                    byte b4 = 6;
                    ((p8a) ((vn2) lk6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new na6(lk6Var, b4)).start();
                    boolean z = lk6Var.X0;
                    k85 k85Var = lk6Var.I;
                    float f5 = z ? k85Var.f() + 4.0f : k85Var.e() - 4.0f;
                    rwb rwbVar = lk6Var.K0;
                    if (rwbVar != null) {
                        k3c k3cVar = rwbVar.geo_point;
                        double d = k3cVar.lat;
                        double d2 = k3cVar._long;
                        gk6 gk6Var = new gk6();
                        if (gj3.D(lk6Var.p0)) {
                            gk6Var.c = lk6Var.getMessagesController().b2(Long.valueOf(lk6Var.p0));
                        } else {
                            gk6Var.d = lk6Var.getMessagesController().O0(Long.valueOf(-lk6Var.p0));
                        }
                        gk6Var.a = lk6Var.p0;
                        lk6Var.P0(gk6Var);
                        try {
                            cf3 cf3Var = (cf3) ((jbi) a.j()).onCreateMarkerOptions();
                            ((ft6) cf3Var.b).a = new LatLng(d, d2);
                            Bitmap q0 = lk6Var.q0(gk6Var);
                            if (q0 != null) {
                                ((ft6) cf3Var.b).d = tvg.a(q0);
                                ft6 ft6Var = (ft6) cf3Var.b;
                                ft6Var.e = 0.5f;
                                ft6Var.f = 0.8010882f;
                                gk6Var.e = lk6Var.I.a(cf3Var);
                                if (!faf.D(gk6Var.c)) {
                                    cf3 cf3Var2 = (cf3) ((jbi) a.j()).onCreateMarkerOptions();
                                    ((ft6) cf3Var2.b).a = new LatLng(d, d2);
                                    ft6 ft6Var2 = (ft6) cf3Var2.b;
                                    ft6Var2.r = true;
                                    ft6Var2.d = tvg.b(R.drawable.map_pin_circle);
                                    ft6 ft6Var3 = (ft6) cf3Var2.b;
                                    ft6Var3.e = 0.5f;
                                    ft6Var3.f = 0.5f;
                                    gk6Var.f = lk6Var.I.a(cf3Var2);
                                }
                                lk6Var.r0.add(gk6Var);
                                lk6Var.s0.k(gk6Var.a, gk6Var);
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        lk6Var.I.h(((jbi) a.j()).newCameraUpdateLatLngZoom(gk6Var.e.a(), f5));
                    } else {
                        dc7 dc7Var = lk6Var.M0;
                        if (dc7Var == null) {
                            Location location2 = new Location("network");
                            lk6Var.D0 = location2;
                            rwb rwbVar2 = lk6Var.L0;
                            if (rwbVar2 != null) {
                                k3c k3cVar2 = rwbVar2.geo_point;
                                lk6Var.I.h(((jbi) a.j()).newCameraUpdateLatLngZoom(new pq5(k3cVar2.lat, k3cVar2._long), f5));
                                lk6Var.D0.setLatitude(lk6Var.L0.geo_point.lat);
                                lk6Var.D0.setLongitude(lk6Var.L0.geo_point._long);
                                lk6Var.D0.setAccuracy(lk6Var.L0.geo_point.accuracy_radius);
                                lk6Var.T.L(lk6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                lk6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (dc7Var.Q3()) {
                            gk6 k0 = lk6Var.k0(lk6Var.M0.k);
                            if (!lk6Var.y0()) {
                                lk6Var.I.h(((jbi) a.j()).newCameraUpdateLatLngZoom(k0.e.a(), f5));
                            }
                        } else {
                            double latitude = lk6Var.D0.getLatitude();
                            double longitude = lk6Var.D0.getLongitude();
                            pq5 pq5Var = new pq5(latitude, longitude);
                            try {
                                k85 k85Var2 = lk6Var.I;
                                cf3 cf3Var3 = (cf3) ((jbi) a.j()).onCreateMarkerOptions();
                                ((ft6) cf3Var3.b).a = new LatLng(latitude, longitude);
                                ((ft6) cf3Var3.b).d = tvg.b(R.drawable.map_pin2);
                                k85Var2.a(cf3Var3);
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                            lk6Var.I.h(((jbi) a.j()).newCameraUpdateLatLngZoom(pq5Var, f5));
                            lk6Var.q0 = false;
                            lk6Var.y0();
                        }
                    }
                    lk6Var.I.g().B0();
                    lk6Var.I.g().C0();
                    lk6Var.I.g().y0();
                    lk6Var.I.l(new uj6(lk6Var, (byte) 7));
                    lk6Var.I.m(new ay1((byte) 10));
                    k85 k85Var3 = lk6Var.I;
                    vj6 vj6Var = new vj6(lk6Var, b4);
                    kf4 kf4Var = k85Var3.a;
                    t15 t15Var = new t15(vj6Var, b4);
                    kf4Var.getClass();
                    try {
                        ybh ybhVar = (ybh) kf4Var.b;
                        xag xagVar = new xag(t15Var, (short) 0);
                        Parcel R = ybhVar.R();
                        smg.c(R, xagVar);
                        ybhVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                lk6Var.C0 = location;
                                lk6Var.M0(location);
                                lk6Var.S0();
                                lk6Var.T0();
                                if (lk6Var.m0 && lk6Var.getParentActivity() != null) {
                                    lk6Var.m0 = false;
                                    lk6Var.o0();
                                }
                                imageView = lk6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = lk6Var.getLocationController().h(lk6Var.p0)) != null && (i = h.f) > 0) {
                                    lk6Var.p0(i);
                                }
                            }
                        }
                        lk6Var.C0 = location;
                        lk6Var.M0(location);
                        lk6Var.S0();
                        lk6Var.T0();
                        if (lk6Var.m0) {
                            lk6Var.m0 = false;
                            lk6Var.o0();
                        }
                        imageView = lk6Var.c;
                        if (imageView != null) {
                            lk6Var.p0(i);
                        }
                    } catch (RemoteException e3) {
                        i3g.k(e3);
                        return;
                    }
                }
                nm.h3(new vj6(lk6Var, b2));
                break;
            case 10:
                fn3 fn3Var = (fn3) obj2;
                int i3 = ((fk0) obj).a;
                nm.h3(new dn6((Object) fn3Var, (Object) (i3 != 0 ? ck0.i(i3) : null), (byte) 8));
                break;
            case 11:
                ((wkb) obj2).q0((Integer) obj);
                break;
            case 12:
                xh0 xh0Var = (xh0) obj2;
                if (((fk0) obj).a == 0) {
                    nm.h3(xh0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.o7;
                ((ArrayList) obj2).add((k2d) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                k2d k2dVar2 = (k2d) obj;
                RectF rectF2 = ProfileActivity.o7;
                for (int i4 = 0; i4 < profileActivity.y2.participants.participants.size(); i4++) {
                    if (profileActivity.y2.participants.participants.get(i4).user_id == k2dVar2.id) {
                        profileActivity.y2.participants.participants.remove(i4);
                        profileActivity.w4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.W((View) obj).a;
                if (view instanceof p79) {
                    p79 p79Var = (p79) view;
                    p79Var.setChecked(p79Var.d == apa.x1);
                    p79Var.b();
                    break;
                }
                break;
            case 16:
                xea xeaVar = (xea) obj2;
                if (((fk0) obj).a == 0) {
                    nm.h3(new oea(xeaVar, b3));
                    break;
                }
                break;
            default:
                nbf nbfVar = (nbf) obj2;
                int i5 = ((fk0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : ck0.i(i5);
                ug4.b("StarsController.buy onResult " + z2 + " " + i6);
                nm.h3(new kz6((Object) nbfVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
