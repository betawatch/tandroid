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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046e, code lost:
    
        if (r5 == 0) goto L130;
     */
    @Override // vv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        wn6 wn6Var;
        ImageView imageView;
        dj6 h;
        int i;
        byte b = this.a;
        byte b2 = 27;
        byte b3 = 26;
        byte b4 = 5;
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
                    duration.setInterpolator(t63.f);
                    duration.addUpdateListener(new dx0(fy0Var, (byte) 1));
                    duration.addListener(new h0(fy0Var, b2));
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
                ((vb9) obj2).d((List) obj);
                break;
            case 4:
                z22 z22Var = ((f32) obj2).d3;
                if (z22Var != null) {
                    z22Var.K(obj);
                    break;
                }
                break;
            case 5:
                a42 a42Var = (a42) obj2;
                Float f4 = (Float) obj;
                a42Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(t63.f);
                    duration2.addUpdateListener(new eq1(a42Var, b4));
                    duration2.addListener(new l91((Object) a42Var, (byte) 15));
                    duration2.start();
                    a42Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                ai2 ai2Var = ((rh2) obj2).b;
                uh2 A0 = ai2Var.A0();
                ArrayList arrayList = ai2Var.F;
                wn6 wn6Var2 = ai2Var.M;
                ArrayList arrayList2 = (wn6Var2 == null || wn6Var2.m() == 0) ? arrayList : ai2Var.H;
                if (wn6Var2 != null) {
                    int m = wn6Var2.m();
                    wn6Var = wn6Var2;
                    break;
                }
                wn6Var = ai2Var.K;
                if (wn6Var.f(user.id) == null) {
                    if (we2.T(ai2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ai2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = ai2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        wn6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = ai2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        wn6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa(b3));
                }
                ai2Var.D0(A0);
                break;
            case 7:
                oy oyVar = (oy) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (oyVar.a) {
                    case 6:
                        ek8 ek8Var = (ek8) oyVar.d;
                        ek8Var.s0(false);
                        ue8 ue8Var = ek8Var.v1;
                        ue8Var.h(intValue, true);
                        ue8Var.g();
                        ek8Var.setNewColor(intValue);
                        j46 j46Var = ek8Var.g1;
                        j46Var.setSelectedColorIndex(ue8Var.d());
                        j46Var.getAdapter().f();
                        break;
                    default:
                        kjb kjbVar = (kjb) oyVar.d;
                        kjbVar.C0(false);
                        ue8 ue8Var2 = (ue8) oyVar.c;
                        ue8Var2.h(intValue, true);
                        ue8Var2.g();
                        kjbVar.setNewColor(intValue);
                        h48 h48Var = kjbVar.W0;
                        h48Var.setSelectedColorIndex(ue8Var2.d());
                        h48Var.getAdapter().f();
                        break;
                }
            case 8:
                ((mm3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                qi6 qi6Var = (qi6) obj2;
                qi6Var.F = (a65) obj;
                int i2 = bm.B(qi6Var.getThemedColor(nwb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    qi6Var.i0 = true;
                    qi6Var.F.i(((edf) a.j()).loadRawResourceStyle(a.b, i2));
                }
                qi6Var.F.n(bm.M(70.0f), 0, bm.M(70.0f), qi6Var.o0());
                if (qi6Var.F != null) {
                    ((pu) ((ao2) qi6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new oe6(qi6Var, b4)).start();
                    boolean z = qi6Var.U0;
                    a65 a65Var = qi6Var.F;
                    float f5 = z ? a65Var.f() + 4.0f : a65Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = qi6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        li6 li6Var = new li6();
                        if (gi3.D(qi6Var.m0)) {
                            li6Var.c = qi6Var.getMessagesController().X1(Long.valueOf(qi6Var.m0));
                        } else {
                            li6Var.d = qi6Var.getMessagesController().M0(Long.valueOf(-qi6Var.m0));
                        }
                        li6Var.a = qi6Var.m0;
                        qi6Var.H0(li6Var);
                        try {
                            so4 so4Var = (so4) ((edf) a.j()).onCreateMarkerOptions();
                            ((br6) so4Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = qi6Var.i0(li6Var);
                            if (i0 != null) {
                                ((br6) so4Var.b).d = k2e.a(i0);
                                br6 br6Var = (br6) so4Var.b;
                                br6Var.e = 0.5f;
                                br6Var.f = 0.8010882f;
                                li6Var.e = qi6Var.F.a(so4Var);
                                if (!bkc.D(li6Var.c)) {
                                    so4 so4Var2 = (so4) ((edf) a.j()).onCreateMarkerOptions();
                                    ((br6) so4Var2.b).a = new LatLng(d, d2);
                                    br6 br6Var2 = (br6) so4Var2.b;
                                    br6Var2.r = true;
                                    br6Var2.d = k2e.b(R.drawable.map_pin_circle);
                                    br6 br6Var3 = (br6) so4Var2.b;
                                    br6Var3.e = 0.5f;
                                    br6Var3.f = 0.5f;
                                    li6Var.f = qi6Var.F.a(so4Var2);
                                }
                                qi6Var.o0.add(li6Var);
                                qi6Var.p0.k(li6Var.a, li6Var);
                            }
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        qi6Var.F.h(((edf) a.j()).newCameraUpdateLatLngZoom(li6Var.e.a(), f5));
                    } else {
                        pa7 pa7Var = qi6Var.J0;
                        if (pa7Var == null) {
                            Location location2 = new Location("network");
                            qi6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = qi6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                qi6Var.F.h(((edf) a.j()).newCameraUpdateLatLngZoom(new np5(geoPoint2.lat, geoPoint2._long), f5));
                                qi6Var.A0.setLatitude(qi6Var.I0.geo_point.lat);
                                qi6Var.A0.setLongitude(qi6Var.I0.geo_point._long);
                                qi6Var.A0.setAccuracy(qi6Var.I0.geo_point.accuracy_radius);
                                qi6Var.Q.L(qi6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                qi6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (pa7Var.D3()) {
                            li6 c0 = qi6Var.c0(qi6Var.J0.k);
                            if (!qi6Var.q0()) {
                                qi6Var.F.h(((edf) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = qi6Var.A0.getLatitude();
                            double longitude = qi6Var.A0.getLongitude();
                            np5 np5Var = new np5(latitude, longitude);
                            try {
                                a65 a65Var2 = qi6Var.F;
                                so4 so4Var3 = (so4) ((edf) a.j()).onCreateMarkerOptions();
                                ((br6) so4Var3.b).a = new LatLng(latitude, longitude);
                                ((br6) so4Var3.b).d = k2e.b(R.drawable.map_pin2);
                                a65Var2.a(so4Var3);
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                            }
                            qi6Var.F.h(((edf) a.j()).newCameraUpdateLatLngZoom(np5Var, f5));
                            qi6Var.n0 = false;
                            qi6Var.q0();
                        }
                    }
                    qi6Var.F.g().o0();
                    qi6Var.F.g().p0();
                    qi6Var.F.g().n0();
                    qi6Var.F.l(new yh6(qi6Var, (byte) 7));
                    qi6Var.F.m(new t32((byte) 7));
                    a65 a65Var3 = qi6Var.F;
                    zh6 zh6Var = new zh6(qi6Var, (byte) 6);
                    kt4 kt4Var = a65Var3.a;
                    c35 c35Var = new c35((Object) zh6Var, (byte) 3);
                    kt4Var.getClass();
                    try {
                        wje wjeVar = (wje) kt4Var.b;
                        pid pidVar = new pid(c35Var, (short) 0);
                        Parcel R = wjeVar.R();
                        oud.c(R, pidVar);
                        wjeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                qi6Var.z0 = location;
                                qi6Var.E0(location);
                                qi6Var.K0();
                                qi6Var.L0();
                                if (qi6Var.j0 && qi6Var.getParentActivity() != null) {
                                    qi6Var.j0 = false;
                                    qi6Var.g0();
                                }
                                imageView = qi6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = qi6Var.getLocationController().h(qi6Var.m0)) != null && (i = h.f) > 0) {
                                    qi6Var.h0(i);
                                }
                            }
                        }
                        qi6Var.z0 = location;
                        qi6Var.E0(location);
                        qi6Var.K0();
                        qi6Var.L0();
                        if (qi6Var.j0) {
                            qi6Var.j0 = false;
                            qi6Var.g0();
                        }
                        imageView = qi6Var.c;
                        if (imageView != null) {
                            qi6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        c9d.j(e3);
                        return;
                    }
                }
                bm.f3(new zh6(qi6Var, b4));
                break;
            case 10:
                gm3 gm3Var = (gm3) obj2;
                int i3 = ((pj0) obj).a;
                bm.f3(new g76(gm3Var, i3 != 0 ? lj0.i(i3) : null, b2));
                break;
            case 11:
                ((kjb) obj2).q0((Integer) obj);
                break;
            case 12:
                jx1 jx1Var = (jx1) obj2;
                if (((pj0) obj).a == 0) {
                    bm.f3(jx1Var);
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
                        profileActivity.j4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof s59) {
                    s59 s59Var = (s59) view;
                    s59Var.setChecked(s59Var.d == bna.w1);
                    s59Var.b();
                    break;
                }
                break;
            case 16:
                yca ycaVar = (yca) obj2;
                if (((pj0) obj).a == 0) {
                    bm.f3(new pca(ycaVar, b5));
                    break;
                }
                break;
            default:
                zkc zkcVar = (zkc) obj2;
                int i5 = ((pj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : lj0.i(i5);
                mf4.b("StarsController.buy onResult " + z2 + " " + i6);
                bm.f3(new ox6(zkcVar, z2, i6, b3));
                break;
        }
    }
}
