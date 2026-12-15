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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        to6 to6Var;
        ImageView imageView;
        ak6 h;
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
                ((qc9) obj2).d((List) obj);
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
                to6 to6Var2 = ji2Var.M;
                ArrayList arrayList2 = (to6Var2 == null || to6Var2.m() == 0) ? arrayList : ji2Var.H;
                if (to6Var2 != null) {
                    int m = to6Var2.m();
                    to6Var = to6Var2;
                    break;
                }
                to6Var = ji2Var.K;
                if (to6Var.f(user.id) == null) {
                    if (bf2.T(ji2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ji2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = ji2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        to6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = ji2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        to6Var.k(user.id, tL_chatParticipant);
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
                        yk8 yk8Var = (yk8) oyVar.d;
                        yk8Var.s0(false);
                        qf8 qf8Var = yk8Var.w1;
                        qf8Var.h(intValue, true);
                        qf8Var.g();
                        yk8Var.setNewColor(intValue);
                        e56 e56Var = yk8Var.h1;
                        e56Var.setSelectedColorIndex(qf8Var.d());
                        e56Var.getAdapter().f();
                        break;
                    default:
                        ykb ykbVar = (ykb) oyVar.d;
                        ykbVar.C0(false);
                        qf8 qf8Var2 = (qf8) oyVar.c;
                        qf8Var2.h(intValue, true);
                        qf8Var2.g();
                        ykbVar.setNewColor(intValue);
                        b58 b58Var = ykbVar.X0;
                        b58Var.setSelectedColorIndex(qf8Var2.d());
                        b58Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ym3) obj2).S.U4(((Float) obj).floatValue());
                break;
            case 9:
                nj6 nj6Var = (nj6) obj2;
                nj6Var.F = (s65) obj;
                int i2 = bm.B(nj6Var.getThemedColor(cyb.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    nj6Var.i0 = true;
                    nj6Var.F.i(((yef) a.j()).loadRawResourceStyle(a.b, i2));
                }
                nj6Var.F.n(bm.M(70.0f), 0, bm.M(70.0f), nj6Var.p0());
                if (nj6Var.F != null) {
                    ((m7a) ((mo2) nj6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new sf6(nj6Var, b2)).start();
                    boolean z = nj6Var.U0;
                    s65 s65Var = nj6Var.F;
                    float f5 = z ? s65Var.f() + 4.0f : s65Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = nj6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        ij6 ij6Var = new ij6();
                        if (si3.D(nj6Var.m0)) {
                            ij6Var.c = nj6Var.getMessagesController().X1(Long.valueOf(nj6Var.m0));
                        } else {
                            ij6Var.d = nj6Var.getMessagesController().M0(Long.valueOf(-nj6Var.m0));
                        }
                        ij6Var.a = nj6Var.m0;
                        nj6Var.I0(ij6Var);
                        try {
                            xl4 xl4Var = (xl4) ((yef) a.j()).onCreateMarkerOptions();
                            ((wr6) xl4Var.b).a = new LatLng(d, d2);
                            Bitmap j0 = nj6Var.j0(ij6Var);
                            if (j0 != null) {
                                ((wr6) xl4Var.b).d = f4e.a(j0);
                                wr6 wr6Var = (wr6) xl4Var.b;
                                wr6Var.e = 0.5f;
                                wr6Var.f = 0.8010882f;
                                ij6Var.e = nj6Var.F.a(xl4Var);
                                if (!rlc.D(ij6Var.c)) {
                                    xl4 xl4Var2 = (xl4) ((yef) a.j()).onCreateMarkerOptions();
                                    ((wr6) xl4Var2.b).a = new LatLng(d, d2);
                                    wr6 wr6Var2 = (wr6) xl4Var2.b;
                                    wr6Var2.r = true;
                                    wr6Var2.d = f4e.b(R.drawable.map_pin_circle);
                                    wr6 wr6Var3 = (wr6) xl4Var2.b;
                                    wr6Var3.e = 0.5f;
                                    wr6Var3.f = 0.5f;
                                    ij6Var.f = nj6Var.F.a(xl4Var2);
                                }
                                nj6Var.o0.add(ij6Var);
                                nj6Var.p0.k(ij6Var.a, ij6Var);
                            }
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        nj6Var.F.h(((yef) a.j()).newCameraUpdateLatLngZoom(ij6Var.e.a(), f5));
                    } else {
                        ab7 ab7Var = nj6Var.J0;
                        if (ab7Var == null) {
                            Location location2 = new Location("network");
                            nj6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = nj6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                nj6Var.F.h(((yef) a.j()).newCameraUpdateLatLngZoom(new jq5(geoPoint2.lat, geoPoint2._long), f5));
                                nj6Var.A0.setLatitude(nj6Var.I0.geo_point.lat);
                                nj6Var.A0.setLongitude(nj6Var.I0.geo_point._long);
                                nj6Var.A0.setAccuracy(nj6Var.I0.geo_point.accuracy_radius);
                                nj6Var.Q.L(nj6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                nj6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (ab7Var.E3()) {
                            ij6 d0 = nj6Var.d0(nj6Var.J0.k);
                            if (!nj6Var.r0()) {
                                nj6Var.F.h(((yef) a.j()).newCameraUpdateLatLngZoom(d0.e.a(), f5));
                            }
                        } else {
                            double latitude = nj6Var.A0.getLatitude();
                            double longitude = nj6Var.A0.getLongitude();
                            jq5 jq5Var = new jq5(latitude, longitude);
                            try {
                                s65 s65Var2 = nj6Var.F;
                                xl4 xl4Var3 = (xl4) ((yef) a.j()).onCreateMarkerOptions();
                                ((wr6) xl4Var3.b).a = new LatLng(latitude, longitude);
                                ((wr6) xl4Var3.b).d = f4e.b(R.drawable.map_pin2);
                                s65Var2.a(xl4Var3);
                            } catch (Exception e2) {
                                bg4.g(e2, true);
                            }
                            nj6Var.F.h(((yef) a.j()).newCameraUpdateLatLngZoom(jq5Var, f5));
                            nj6Var.n0 = false;
                            nj6Var.r0();
                        }
                    }
                    nj6Var.F.g().x0();
                    nj6Var.F.g().y0();
                    nj6Var.F.g().w0();
                    nj6Var.F.l(new vi6(nj6Var, (byte) 7));
                    nj6Var.F.m(new p32((byte) 7));
                    s65 s65Var3 = nj6Var.F;
                    wi6 wi6Var = new wi6(nj6Var, (byte) 6);
                    xt4 xt4Var = s65Var3.a;
                    z55 z55Var = new z55(wi6Var, b4);
                    xt4Var.getClass();
                    try {
                        sle sleVar = (sle) xt4Var.b;
                        kkd kkdVar = new kkd(z55Var, (short) 0);
                        Parcel R = sleVar.R();
                        jwd.c(R, kkdVar);
                        sleVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                nj6Var.z0 = location;
                                nj6Var.F0(location);
                                nj6Var.L0();
                                nj6Var.M0();
                                if (nj6Var.j0 && nj6Var.getParentActivity() != null) {
                                    nj6Var.j0 = false;
                                    nj6Var.h0();
                                }
                                imageView = nj6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = nj6Var.getLocationController().h(nj6Var.m0)) != null && (i = h.f) > 0) {
                                    nj6Var.i0(i);
                                }
                            }
                        }
                        nj6Var.z0 = location;
                        nj6Var.F0(location);
                        nj6Var.L0();
                        nj6Var.M0();
                        if (nj6Var.j0) {
                            nj6Var.j0 = false;
                            nj6Var.h0();
                        }
                        imageView = nj6Var.c;
                        if (imageView != null) {
                            nj6Var.i0(i);
                        }
                    } catch (RemoteException e3) {
                        xad.g(e3);
                        return;
                    }
                }
                bm.f3(new wi6(nj6Var, (byte) 5));
                break;
            case 10:
                bi3 bi3Var = (bi3) obj2;
                int i3 = ((qj0) obj).a;
                bm.f3(new z76(bi3Var, i3 != 0 ? mj0.i(i3) : null, b3));
                break;
            case 11:
                ((ykb) obj2).q0((Integer) obj);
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
                if (view instanceof m69) {
                    m69 m69Var = (m69) view;
                    m69Var.setChecked(m69Var.d == goa.x1);
                    m69Var.b();
                    break;
                }
                break;
            case 16:
                yda ydaVar = (yda) obj2;
                if (((qj0) obj).a == 0) {
                    bm.f3(new pda(ydaVar, b5));
                    break;
                }
                break;
            default:
                qmc qmcVar = (qmc) obj2;
                int i5 = ((qj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : mj0.i(i5);
                bg4.b("StarsController.buy onResult " + z2 + " " + i6);
                bm.f3(new hy6((Object) qmcVar, z2, (Object) i6, (byte) 25));
                break;
        }
    }
}
