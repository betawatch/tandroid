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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx implements dw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046e, code lost:
    
        if (r5 == 0) goto L130;
     */
    @Override // dw2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        kp6 kp6Var;
        ImageView imageView;
        pk6 h;
        int i;
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 3;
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
                by0 by0Var = (by0) obj2;
                Float f2 = (Float) obj;
                by0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(a73.f);
                    duration.addUpdateListener(new zw0(by0Var, (byte) 1));
                    duration.addListener(new h0(by0Var, (byte) 27));
                    duration.start();
                    break;
                }
                break;
            case 2:
                b41 b41Var = (b41) obj2;
                Float f3 = (Float) obj;
                x21 x21Var = b41Var.q;
                if (x21Var != null) {
                    if (!b41Var.e.top) {
                        x21Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((pe9) obj2).d((List) obj);
                break;
            case 4:
                o22 o22Var = ((u22) obj2).d3;
                if (o22Var != null) {
                    o22Var.j0(obj);
                    break;
                }
                break;
            case 5:
                p32 p32Var = (p32) obj2;
                Float f4 = (Float) obj;
                p32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(a73.f);
                    duration2.addUpdateListener(new a02(p32Var, b3));
                    duration2.addListener(new l91((Object) p32Var, (byte) 15));
                    duration2.start();
                    p32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                ji2 ji2Var = ((ai2) obj2).b;
                di2 B0 = ji2Var.B0();
                ArrayList arrayList = ji2Var.F;
                kp6 kp6Var2 = ji2Var.M;
                ArrayList arrayList2 = (kp6Var2 == null || kp6Var2.m() == 0) ? arrayList : ji2Var.H;
                if (kp6Var2 != null) {
                    int m = kp6Var2.m();
                    kp6Var = kp6Var2;
                    break;
                }
                kp6Var = ji2Var.K;
                if (kp6Var.f(user.id) == null) {
                    if (bf2.T(ji2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ji2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = ji2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        kp6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = ji2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        kp6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa(b2));
                }
                ji2Var.E0(B0);
                break;
            case 7:
                oy oyVar = (oy) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (oyVar.a) {
                    case 6:
                        sm8 sm8Var = (sm8) oyVar.d;
                        sm8Var.t0(false);
                        hh8 hh8Var = sm8Var.x1;
                        hh8Var.h(intValue, true);
                        hh8Var.g();
                        sm8Var.setNewColor(intValue);
                        k56 k56Var = sm8Var.i1;
                        k56Var.setSelectedColorIndex(hh8Var.d());
                        k56Var.getAdapter().f();
                        break;
                    default:
                        bnb bnbVar = (bnb) oyVar.d;
                        bnbVar.C0(false);
                        hh8 hh8Var2 = (hh8) oyVar.c;
                        hh8Var2.h(intValue, true);
                        hh8Var2.g();
                        bnbVar.setNewColor(intValue);
                        v68 v68Var = bnbVar.Z0;
                        v68Var.setSelectedColorIndex(hh8Var2.d());
                        v68Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ym3) obj2).S.U4(((Float) obj).floatValue());
                break;
            case 9:
                ck6 ck6Var = (ck6) obj2;
                ck6Var.F = (d75) obj;
                int i2 = bm.B(ck6Var.getThemedColor(p0c.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    ck6Var.i0 = true;
                    ck6Var.F.i(((lif) a.j()).loadRawResourceStyle(a.b, i2));
                }
                ck6Var.F.n(bm.M(70.0f), 0, bm.M(70.0f), ck6Var.p0());
                if (ck6Var.F != null) {
                    ((k9a) ((ko2) ck6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new hg6(ck6Var, b3)).start();
                    boolean z = ck6Var.U0;
                    d75 d75Var = ck6Var.F;
                    float f5 = z ? d75Var.f() + 4.0f : d75Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = ck6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        xj6 xj6Var = new xj6();
                        if (qi3.D(ck6Var.m0)) {
                            xj6Var.c = ck6Var.getMessagesController().Z1(Long.valueOf(ck6Var.m0));
                        } else {
                            xj6Var.d = ck6Var.getMessagesController().M0(Long.valueOf(-ck6Var.m0));
                        }
                        xj6Var.a = ck6Var.m0;
                        ck6Var.I0(xj6Var);
                        try {
                            gm3 gm3Var = (gm3) ((lif) a.j()).onCreateMarkerOptions();
                            ((bt6) gm3Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = ck6Var.i0(xj6Var);
                            if (i0 != null) {
                                ((bt6) gm3Var.b).d = j7e.a(i0);
                                bt6 bt6Var = (bt6) gm3Var.b;
                                bt6Var.e = 0.5f;
                                bt6Var.f = 0.8010882f;
                                xj6Var.e = ck6Var.F.a(gm3Var);
                                if (!moc.D(xj6Var.c)) {
                                    gm3 gm3Var2 = (gm3) ((lif) a.j()).onCreateMarkerOptions();
                                    ((bt6) gm3Var2.b).a = new LatLng(d, d2);
                                    bt6 bt6Var2 = (bt6) gm3Var2.b;
                                    bt6Var2.r = true;
                                    bt6Var2.d = j7e.b(R.drawable.map_pin_circle);
                                    bt6 bt6Var3 = (bt6) gm3Var2.b;
                                    bt6Var3.e = 0.5f;
                                    bt6Var3.f = 0.5f;
                                    xj6Var.f = ck6Var.F.a(gm3Var2);
                                }
                                ck6Var.o0.add(xj6Var);
                                ck6Var.p0.k(xj6Var.a, xj6Var);
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        ck6Var.F.h(((lif) a.j()).newCameraUpdateLatLngZoom(xj6Var.e.a(), f5));
                    } else {
                        fc7 fc7Var = ck6Var.J0;
                        if (fc7Var == null) {
                            Location location2 = new Location("network");
                            ck6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = ck6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                ck6Var.F.h(((lif) a.j()).newCameraUpdateLatLngZoom(new xq5(geoPoint2.lat, geoPoint2._long), f5));
                                ck6Var.A0.setLatitude(ck6Var.I0.geo_point.lat);
                                ck6Var.A0.setLongitude(ck6Var.I0.geo_point._long);
                                ck6Var.A0.setAccuracy(ck6Var.I0.geo_point.accuracy_radius);
                                ck6Var.Q.L(ck6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                ck6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (fc7Var.M3()) {
                            xj6 c0 = ck6Var.c0(ck6Var.J0.k);
                            if (!ck6Var.r0()) {
                                ck6Var.F.h(((lif) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = ck6Var.A0.getLatitude();
                            double longitude = ck6Var.A0.getLongitude();
                            xq5 xq5Var = new xq5(latitude, longitude);
                            try {
                                d75 d75Var2 = ck6Var.F;
                                gm3 gm3Var3 = (gm3) ((lif) a.j()).onCreateMarkerOptions();
                                ((bt6) gm3Var3.b).a = new LatLng(latitude, longitude);
                                ((bt6) gm3Var3.b).d = j7e.b(R.drawable.map_pin2);
                                d75Var2.a(gm3Var3);
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            ck6Var.F.h(((lif) a.j()).newCameraUpdateLatLngZoom(xq5Var, f5));
                            ck6Var.n0 = false;
                            ck6Var.r0();
                        }
                    }
                    ck6Var.F.g().Q0();
                    ck6Var.F.g().R0();
                    ck6Var.F.g().P0();
                    ck6Var.F.l(new kj6(ck6Var, (byte) 7));
                    ck6Var.F.m(new i32((byte) 7));
                    d75 d75Var3 = ck6Var.F;
                    lj6 lj6Var = new lj6(ck6Var, (byte) 6);
                    xq4 xq4Var = d75Var3.a;
                    c45 c45Var = new c45(lj6Var, b3);
                    xq4Var.getClass();
                    try {
                        epe epeVar = (epe) xq4Var.b;
                        wnd wndVar = new wnd(c45Var, (short) 0);
                        Parcel R = epeVar.R();
                        xzd.c(R, wndVar);
                        epeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                ck6Var.z0 = location;
                                ck6Var.F0(location);
                                ck6Var.L0();
                                ck6Var.M0();
                                if (ck6Var.j0 && ck6Var.getParentActivity() != null) {
                                    ck6Var.j0 = false;
                                    ck6Var.g0();
                                }
                                imageView = ck6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = ck6Var.getLocationController().h(ck6Var.m0)) != null && (i = h.f) > 0) {
                                    ck6Var.h0(i);
                                }
                            }
                        }
                        ck6Var.z0 = location;
                        ck6Var.F0(location);
                        ck6Var.L0();
                        ck6Var.M0();
                        if (ck6Var.j0) {
                            ck6Var.j0 = false;
                            ck6Var.g0();
                        }
                        imageView = ck6Var.c;
                        if (imageView != null) {
                            ck6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        hed.f(e3);
                        return;
                    }
                }
                bm.g3(new lj6(ck6Var, (byte) 5));
                break;
            case 10:
                zh3 zh3Var = (zh3) obj2;
                int i3 = ((pj0) obj).a;
                bm.g3(new n86(zh3Var, i3 != 0 ? mj0.i(i3) : null, (byte) 28));
                break;
            case 11:
                ((bnb) obj2).q0((Integer) obj);
                break;
            case 12:
                hh0 hh0Var = (hh0) obj2;
                if (((pj0) obj).a == 0) {
                    bm.g3(hh0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.g7;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.g7;
                for (int i4 = 0; i4 < profileActivity.v2.participants.participants.size(); i4++) {
                    if (profileActivity.v2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.v2.participants.participants.remove(i4);
                        profileActivity.m4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.W((View) obj).a;
                if (view instanceof j89) {
                    j89 j89Var = (j89) view;
                    j89Var.setChecked(j89Var.d == hqa.y1);
                    j89Var.b();
                    break;
                }
                break;
            case 16:
                xfa xfaVar = (xfa) obj2;
                if (((pj0) obj).a == 0) {
                    bm.g3(new ofa(xfaVar, b4));
                    break;
                }
                break;
            default:
                vpc vpcVar = (vpc) obj2;
                int i5 = ((pj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : mj0.i(i5);
                zf4.b("StarsController.buy onResult " + z2 + " " + i6);
                bm.g3(new kz6(vpcVar, z2, i6, b2));
                break;
        }
    }
}
