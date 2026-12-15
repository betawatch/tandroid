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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        uo6 uo6Var;
        ImageView imageView;
        bk6 h;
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
                ((rc9) obj2).d((List) obj);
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
                uo6 uo6Var2 = ji2Var.M;
                ArrayList arrayList2 = (uo6Var2 == null || uo6Var2.m() == 0) ? arrayList : ji2Var.H;
                if (uo6Var2 != null) {
                    int m = uo6Var2.m();
                    uo6Var = uo6Var2;
                    break;
                }
                uo6Var = ji2Var.K;
                if (uo6Var.f(user.id) == null) {
                    if (bf2.T(ji2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ji2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = ji2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        uo6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = ji2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        uo6Var.k(user.id, tL_chatParticipant);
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
                        zk8 zk8Var = (zk8) oyVar.d;
                        zk8Var.s0(false);
                        rf8 rf8Var = zk8Var.w1;
                        rf8Var.h(intValue, true);
                        rf8Var.g();
                        zk8Var.setNewColor(intValue);
                        f56 f56Var = zk8Var.h1;
                        f56Var.setSelectedColorIndex(rf8Var.d());
                        f56Var.getAdapter().f();
                        break;
                    default:
                        blb blbVar = (blb) oyVar.d;
                        blbVar.C0(false);
                        rf8 rf8Var2 = (rf8) oyVar.c;
                        rf8Var2.h(intValue, true);
                        rf8Var2.g();
                        blbVar.setNewColor(intValue);
                        c58 c58Var = blbVar.X0;
                        c58Var.setSelectedColorIndex(rf8Var2.d());
                        c58Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ym3) obj2).S.U4(((Float) obj).floatValue());
                break;
            case 9:
                oj6 oj6Var = (oj6) obj2;
                oj6Var.F = (t65) obj;
                int i2 = bm.B(oj6Var.getThemedColor(eyb.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    oj6Var.i0 = true;
                    oj6Var.F.i(((aff) a.j()).loadRawResourceStyle(a.b, i2));
                }
                oj6Var.F.n(bm.M(70.0f), 0, bm.M(70.0f), oj6Var.p0());
                if (oj6Var.F != null) {
                    ((n7a) ((mo2) oj6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new tf6(oj6Var, b2)).start();
                    boolean z = oj6Var.U0;
                    t65 t65Var = oj6Var.F;
                    float f5 = z ? t65Var.f() + 4.0f : t65Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = oj6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        jj6 jj6Var = new jj6();
                        if (si3.D(oj6Var.m0)) {
                            jj6Var.c = oj6Var.getMessagesController().X1(Long.valueOf(oj6Var.m0));
                        } else {
                            jj6Var.d = oj6Var.getMessagesController().M0(Long.valueOf(-oj6Var.m0));
                        }
                        jj6Var.a = oj6Var.m0;
                        oj6Var.I0(jj6Var);
                        try {
                            yl4 yl4Var = (yl4) ((aff) a.j()).onCreateMarkerOptions();
                            ((xr6) yl4Var.b).a = new LatLng(d, d2);
                            Bitmap j0 = oj6Var.j0(jj6Var);
                            if (j0 != null) {
                                ((xr6) yl4Var.b).d = h4e.a(j0);
                                xr6 xr6Var = (xr6) yl4Var.b;
                                xr6Var.e = 0.5f;
                                xr6Var.f = 0.8010882f;
                                jj6Var.e = oj6Var.F.a(yl4Var);
                                if (!tlc.D(jj6Var.c)) {
                                    yl4 yl4Var2 = (yl4) ((aff) a.j()).onCreateMarkerOptions();
                                    ((xr6) yl4Var2.b).a = new LatLng(d, d2);
                                    xr6 xr6Var2 = (xr6) yl4Var2.b;
                                    xr6Var2.r = true;
                                    xr6Var2.d = h4e.b(R.drawable.map_pin_circle);
                                    xr6 xr6Var3 = (xr6) yl4Var2.b;
                                    xr6Var3.e = 0.5f;
                                    xr6Var3.f = 0.5f;
                                    jj6Var.f = oj6Var.F.a(yl4Var2);
                                }
                                oj6Var.o0.add(jj6Var);
                                oj6Var.p0.k(jj6Var.a, jj6Var);
                            }
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        oj6Var.F.h(((aff) a.j()).newCameraUpdateLatLngZoom(jj6Var.e.a(), f5));
                    } else {
                        bb7 bb7Var = oj6Var.J0;
                        if (bb7Var == null) {
                            Location location2 = new Location("network");
                            oj6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = oj6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                oj6Var.F.h(((aff) a.j()).newCameraUpdateLatLngZoom(new kq5(geoPoint2.lat, geoPoint2._long), f5));
                                oj6Var.A0.setLatitude(oj6Var.I0.geo_point.lat);
                                oj6Var.A0.setLongitude(oj6Var.I0.geo_point._long);
                                oj6Var.A0.setAccuracy(oj6Var.I0.geo_point.accuracy_radius);
                                oj6Var.Q.L(oj6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                oj6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (bb7Var.E3()) {
                            jj6 d0 = oj6Var.d0(oj6Var.J0.k);
                            if (!oj6Var.r0()) {
                                oj6Var.F.h(((aff) a.j()).newCameraUpdateLatLngZoom(d0.e.a(), f5));
                            }
                        } else {
                            double latitude = oj6Var.A0.getLatitude();
                            double longitude = oj6Var.A0.getLongitude();
                            kq5 kq5Var = new kq5(latitude, longitude);
                            try {
                                t65 t65Var2 = oj6Var.F;
                                yl4 yl4Var3 = (yl4) ((aff) a.j()).onCreateMarkerOptions();
                                ((xr6) yl4Var3.b).a = new LatLng(latitude, longitude);
                                ((xr6) yl4Var3.b).d = h4e.b(R.drawable.map_pin2);
                                t65Var2.a(yl4Var3);
                            } catch (Exception e2) {
                                cg4.g(e2, true);
                            }
                            oj6Var.F.h(((aff) a.j()).newCameraUpdateLatLngZoom(kq5Var, f5));
                            oj6Var.n0 = false;
                            oj6Var.r0();
                        }
                    }
                    oj6Var.F.g().x0();
                    oj6Var.F.g().y0();
                    oj6Var.F.g().w0();
                    oj6Var.F.l(new wi6(oj6Var, (byte) 7));
                    oj6Var.F.m(new p32((byte) 7));
                    t65 t65Var3 = oj6Var.F;
                    xi6 xi6Var = new xi6(oj6Var, (byte) 6);
                    yt4 yt4Var = t65Var3.a;
                    a65 a65Var = new a65(xi6Var, b4);
                    yt4Var.getClass();
                    try {
                        ule uleVar = (ule) yt4Var.b;
                        mkd mkdVar = new mkd(a65Var, (short) 0);
                        Parcel R = uleVar.R();
                        lwd.c(R, mkdVar);
                        uleVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                oj6Var.z0 = location;
                                oj6Var.F0(location);
                                oj6Var.L0();
                                oj6Var.M0();
                                if (oj6Var.j0 && oj6Var.getParentActivity() != null) {
                                    oj6Var.j0 = false;
                                    oj6Var.h0();
                                }
                                imageView = oj6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = oj6Var.getLocationController().h(oj6Var.m0)) != null && (i = h.f) > 0) {
                                    oj6Var.i0(i);
                                }
                            }
                        }
                        oj6Var.z0 = location;
                        oj6Var.F0(location);
                        oj6Var.L0();
                        oj6Var.M0();
                        if (oj6Var.j0) {
                            oj6Var.j0 = false;
                            oj6Var.h0();
                        }
                        imageView = oj6Var.c;
                        if (imageView != null) {
                            oj6Var.i0(i);
                        }
                    } catch (RemoteException e3) {
                        zad.g(e3);
                        return;
                    }
                }
                bm.f3(new xi6(oj6Var, (byte) 5));
                break;
            case 10:
                bi3 bi3Var = (bi3) obj2;
                int i3 = ((qj0) obj).a;
                bm.f3(new a86(bi3Var, i3 != 0 ? mj0.i(i3) : null, b3));
                break;
            case 11:
                ((blb) obj2).q0((Integer) obj);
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
                if (view instanceof n69) {
                    n69 n69Var = (n69) view;
                    n69Var.setChecked(n69Var.d == hoa.x1);
                    n69Var.b();
                    break;
                }
                break;
            case 16:
                zda zdaVar = (zda) obj2;
                if (((qj0) obj).a == 0) {
                    bm.f3(new qda(zdaVar, b5));
                    break;
                }
                break;
            default:
                smc smcVar = (smc) obj2;
                int i5 = ((qj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : mj0.i(i5);
                cg4.b("StarsController.buy onResult " + z2 + " " + i6);
                bm.f3(new iy6((Object) smcVar, z2, (Object) i6, (byte) 25));
                break;
        }
    }
}
