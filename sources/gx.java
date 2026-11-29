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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx implements uu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // uu2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        zj6 zj6Var;
        ImageView imageView;
        gf6 h;
        int i;
        byte b = this.a;
        byte b2 = 23;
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
                wx0 wx0Var = (wx0) obj2;
                Float f2 = (Float) obj;
                wx0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(r53.f);
                    duration.addUpdateListener(new uw0(wx0Var, (byte) 1));
                    duration.addListener(new h0(wx0Var, (byte) 27));
                    duration.start();
                    break;
                }
                break;
            case 2:
                v31 v31Var = (v31) obj2;
                Float f3 = (Float) obj;
                r21 r21Var = v31Var.q;
                if (r21Var != null) {
                    if (!v31Var.e.top) {
                        r21Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((e69) obj2).d((List) obj);
                break;
            case 4:
                m22 m22Var = ((o22) obj2).W3;
                if (m22Var != null) {
                    m22Var.v0(obj);
                    break;
                }
                break;
            case 5:
                k32 k32Var = (k32) obj2;
                Float f4 = (Float) obj;
                k32Var.J.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(r53.f);
                    duration2.addUpdateListener(new a32(k32Var, b3));
                    duration2.addListener(new c91((Object) k32Var, (byte) 16));
                    duration2.start();
                    k32Var.P();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                hh2 hh2Var = ((yg2) obj2).b;
                bh2 A0 = hh2Var.A0();
                ArrayList arrayList = hh2Var.F;
                zj6 zj6Var2 = hh2Var.M;
                ArrayList arrayList2 = (zj6Var2 == null || zj6Var2.m() == 0) ? arrayList : hh2Var.H;
                if (zj6Var2 != null) {
                    int m = zj6Var2.m();
                    zj6Var = zj6Var2;
                    break;
                }
                zj6Var = hh2Var.K;
                if (zj6Var.f(user.id) == null) {
                    if (de2.T(hh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = hh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = hh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        zj6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = hh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        zj6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new ta((byte) 26));
                }
                hh2Var.D0(A0);
                break;
            case 7:
                ry ryVar = (ry) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (ryVar.a) {
                    case 6:
                        re8 re8Var = (re8) ryVar.d;
                        re8Var.y0(false);
                        j98 j98Var = re8Var.L1;
                        j98Var.h(intValue, true);
                        j98Var.g();
                        re8Var.setNewColor(intValue);
                        o06 o06Var = re8Var.w1;
                        o06Var.setSelectedColorIndex(j98Var.d());
                        o06Var.getAdapter().f();
                        break;
                    default:
                        wdb wdbVar = (wdb) ryVar.d;
                        wdbVar.H0(false);
                        j98 j98Var2 = (j98) ryVar.c;
                        j98Var2.h(intValue, true);
                        j98Var2.g();
                        wdbVar.setNewColor(intValue);
                        vy7 vy7Var = wdbVar.m1;
                        vy7Var.setSelectedColorIndex(j98Var2.d());
                        vy7Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ml3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                te6 te6Var = (te6) obj2;
                te6Var.F = (p25) obj;
                int i2 = hm.B(te6Var.getThemedColor(brb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    te6Var.i0 = true;
                    te6Var.F.i(((i7f) a.j()).loadRawResourceStyle(a.b, i2));
                }
                te6Var.F.n(hm.L(70.0f), 0, hm.L(70.0f), te6Var.o0());
                byte b4 = 5;
                if (te6Var.F != null) {
                    ((su) ((hn2) te6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new ah4(te6Var, (byte) 25)).start();
                    boolean z = te6Var.U0;
                    p25 p25Var = te6Var.F;
                    float f5 = z ? p25Var.f() + 4.0f : p25Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = te6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        oe6 oe6Var = new oe6();
                        if (fh3.D(te6Var.m0)) {
                            oe6Var.c = te6Var.getMessagesController().Y1(Long.valueOf(te6Var.m0));
                        } else {
                            oe6Var.d = te6Var.getMessagesController().N0(Long.valueOf(-te6Var.m0));
                        }
                        oe6Var.a = te6Var.m0;
                        te6Var.H0(oe6Var);
                        try {
                            tk3 tk3Var = (tk3) ((i7f) a.j()).onCreateMarkerOptions();
                            ((dn6) tk3Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = te6Var.i0(oe6Var);
                            if (i0 != null) {
                                ((dn6) tk3Var.b).d = gwd.a(i0);
                                dn6 dn6Var = (dn6) tk3Var.b;
                                dn6Var.e = 0.5f;
                                dn6Var.f = 0.8010882f;
                                oe6Var.e = te6Var.F.a(tk3Var);
                                if (!nec.D(oe6Var.c)) {
                                    tk3 tk3Var2 = (tk3) ((i7f) a.j()).onCreateMarkerOptions();
                                    ((dn6) tk3Var2.b).a = new LatLng(d, d2);
                                    dn6 dn6Var2 = (dn6) tk3Var2.b;
                                    dn6Var2.r = true;
                                    dn6Var2.d = gwd.b(R.drawable.map_pin_circle);
                                    dn6 dn6Var3 = (dn6) tk3Var2.b;
                                    dn6Var3.e = 0.5f;
                                    dn6Var3.f = 0.5f;
                                    oe6Var.f = te6Var.F.a(tk3Var2);
                                }
                                te6Var.o0.add(oe6Var);
                                te6Var.p0.k(oe6Var.a, oe6Var);
                            }
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        te6Var.F.h(((i7f) a.j()).newCameraUpdateLatLngZoom(oe6Var.e.a(), f5));
                    } else {
                        s67 s67Var = te6Var.J0;
                        if (s67Var == null) {
                            Location location2 = new Location("network");
                            te6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = te6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                te6Var.F.h(((i7f) a.j()).newCameraUpdateLatLngZoom(new ul5(geoPoint2.lat, geoPoint2._long), f5));
                                te6Var.A0.setLatitude(te6Var.I0.geo_point.lat);
                                te6Var.A0.setLongitude(te6Var.I0.geo_point._long);
                                te6Var.A0.setAccuracy(te6Var.I0.geo_point.accuracy_radius);
                                te6Var.Q.L(te6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                te6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (s67Var.C3()) {
                            oe6 c0 = te6Var.c0(te6Var.J0.k);
                            if (!te6Var.q0()) {
                                te6Var.F.h(((i7f) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = te6Var.A0.getLatitude();
                            double longitude = te6Var.A0.getLongitude();
                            ul5 ul5Var = new ul5(latitude, longitude);
                            try {
                                p25 p25Var2 = te6Var.F;
                                tk3 tk3Var3 = (tk3) ((i7f) a.j()).onCreateMarkerOptions();
                                ((dn6) tk3Var3.b).a = new LatLng(latitude, longitude);
                                ((dn6) tk3Var3.b).d = gwd.b(R.drawable.map_pin2);
                                p25Var2.a(tk3Var3);
                            } catch (Exception e2) {
                                fd4.g(e2, true);
                            }
                            te6Var.F.h(((i7f) a.j()).newCameraUpdateLatLngZoom(ul5Var, f5));
                            te6Var.n0 = false;
                            te6Var.q0();
                        }
                    }
                    te6Var.F.g().Z();
                    te6Var.F.g().a0();
                    te6Var.F.g().Y();
                    te6Var.F.l(new be6(te6Var, (byte) 7));
                    te6Var.F.m(new d32((byte) 7));
                    p25 p25Var3 = te6Var.F;
                    ce6 ce6Var = new ce6(te6Var, (byte) 6);
                    do4 do4Var = p25Var3.a;
                    ux4 ux4Var = new ux4(ce6Var, b4);
                    do4Var.getClass();
                    try {
                        bee beeVar = (bee) do4Var.b;
                        tcd tcdVar = new tcd(ux4Var, (short) 0);
                        Parcel R = beeVar.R();
                        sod.c(R, tcdVar);
                        beeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                te6Var.z0 = location;
                                te6Var.E0(location);
                                te6Var.K0();
                                te6Var.L0();
                                if (te6Var.j0 && te6Var.getParentActivity() != null) {
                                    te6Var.j0 = false;
                                    te6Var.g0();
                                }
                                imageView = te6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = te6Var.getLocationController().h(te6Var.m0)) != null && (i = h.f) > 0) {
                                    te6Var.h0(i);
                                }
                            }
                        }
                        te6Var.z0 = location;
                        te6Var.E0(location);
                        te6Var.K0();
                        te6Var.L0();
                        if (te6Var.j0) {
                            te6Var.j0 = false;
                            te6Var.g0();
                        }
                        imageView = te6Var.c;
                        if (imageView != null) {
                            te6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        w3d.k(e3);
                        return;
                    }
                }
                hm.c3(new ce6(te6Var, b4));
                break;
            case 10:
                gl3 gl3Var = (gl3) obj2;
                int i3 = ((gj0) obj).a;
                hm.c3(new x56(gl3Var, i3 != 0 ? dj0.i(i3) : null, b2));
                break;
            case 11:
                ((wdb) obj2).w0((Integer) obj);
                break;
            case 12:
                bx1 bx1Var = (bx1) obj2;
                if (((gj0) obj).a == 0) {
                    hm.c3(bx1Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.e7;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.e7;
                for (int i4 = 0; i4 < profileActivity.v2.participants.participants.size(); i4++) {
                    if (profileActivity.v2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.v2.participants.participants.remove(i4);
                        profileActivity.c4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof wz8) {
                    wz8 wz8Var = (wz8) view;
                    wz8Var.setChecked(wz8Var.d == rha.x1);
                    wz8Var.b();
                    break;
                }
                break;
            case 16:
                s7a s7aVar = (s7a) obj2;
                if (((gj0) obj).a == 0) {
                    hm.c3(new j7a(s7aVar, r7 ? (byte) 1 : (byte) 0));
                    break;
                }
                break;
            default:
                kfc kfcVar = (kfc) obj2;
                int i5 = ((gj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : dj0.i(i5);
                fd4.b("StarsController.buy onResult " + z2 + " " + i6);
                hm.c3(new tt6(kfcVar, z2, i6, b2));
                break;
        }
    }
}
