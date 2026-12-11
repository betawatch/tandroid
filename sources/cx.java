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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx implements tv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046e, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // tv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        vn6 vn6Var;
        ImageView imageView;
        cj6 h;
        int i;
        byte b = this.a;
        byte b2 = 3;
        Location location = null;
        byte b3 = 1;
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
                    duration.setInterpolator(r63.f);
                    duration.addUpdateListener(new dx0(fy0Var, (byte) 1));
                    duration.addListener(new h0(fy0Var, (byte) 27));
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
                ((mb9) obj2).d((List) obj);
                break;
            case 4:
                v22 v22Var = ((b32) obj2).d3;
                if (v22Var != null) {
                    v22Var.o0(obj);
                    break;
                }
                break;
            case 5:
                w32 w32Var = (w32) obj2;
                Float f4 = (Float) obj;
                w32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(r63.f);
                    duration2.addUpdateListener(new h02(w32Var, b2));
                    duration2.addListener(new l91((Object) w32Var, (byte) 15));
                    duration2.start();
                    w32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                zh2 zh2Var = ((qh2) obj2).b;
                th2 B0 = zh2Var.B0();
                ArrayList arrayList = zh2Var.F;
                vn6 vn6Var2 = zh2Var.M;
                ArrayList arrayList2 = (vn6Var2 == null || vn6Var2.m() == 0) ? arrayList : zh2Var.H;
                if (vn6Var2 != null) {
                    int m = vn6Var2.m();
                    vn6Var = vn6Var2;
                    break;
                }
                vn6Var = zh2Var.K;
                if (vn6Var.f(user.id) == null) {
                    if (ve2.T(zh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = zh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = zh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        vn6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = zh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        vn6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new va((byte) 26));
                }
                zh2Var.E0(B0);
                break;
            case 7:
                ny nyVar = (ny) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (nyVar.a) {
                    case 6:
                        vj8 vj8Var = (vj8) nyVar.d;
                        vj8Var.s0(false);
                        le8 le8Var = vj8Var.v1;
                        le8Var.h(intValue, true);
                        le8Var.g();
                        vj8Var.setNewColor(intValue);
                        g46 g46Var = vj8Var.g1;
                        g46Var.setSelectedColorIndex(le8Var.d());
                        g46Var.getAdapter().f();
                        break;
                    default:
                        fjb fjbVar = (fjb) nyVar.d;
                        fjbVar.C0(false);
                        le8 le8Var2 = (le8) nyVar.c;
                        le8Var2.h(intValue, true);
                        le8Var2.g();
                        fjbVar.setNewColor(intValue);
                        v38 v38Var = fjbVar.W0;
                        v38Var.setSelectedColorIndex(le8Var2.d());
                        v38Var.getAdapter().f();
                        break;
                }
            case 8:
                ((lm3) obj2).S.U4(((Float) obj).floatValue());
                break;
            case 9:
                pi6 pi6Var = (pi6) obj2;
                pi6Var.F = (a65) obj;
                int i2 = am.B(pi6Var.getThemedColor(jwb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    pi6Var.i0 = true;
                    pi6Var.F.i(((wcf) a.j()).loadRawResourceStyle(a.b, i2));
                }
                pi6Var.F.n(am.M(70.0f), 0, am.M(70.0f), pi6Var.p0());
                if (pi6Var.F != null) {
                    ((f6a) ((ao2) pi6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new ue6(pi6Var, b2)).start();
                    boolean z = pi6Var.U0;
                    a65 a65Var = pi6Var.F;
                    float f5 = z ? a65Var.f() + 4.0f : a65Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = pi6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        ki6 ki6Var = new ki6();
                        if (fi3.D(pi6Var.m0)) {
                            ki6Var.c = pi6Var.getMessagesController().X1(Long.valueOf(pi6Var.m0));
                        } else {
                            ki6Var.d = pi6Var.getMessagesController().M0(Long.valueOf(-pi6Var.m0));
                        }
                        ki6Var.a = pi6Var.m0;
                        pi6Var.I0(ki6Var);
                        try {
                            fj4 fj4Var = (fj4) ((wcf) a.j()).onCreateMarkerOptions();
                            ((ar6) fj4Var.b).a = new LatLng(d, d2);
                            Bitmap j0 = pi6Var.j0(ki6Var);
                            if (j0 != null) {
                                ((ar6) fj4Var.b).d = d2e.a(j0);
                                ar6 ar6Var = (ar6) fj4Var.b;
                                ar6Var.e = 0.5f;
                                ar6Var.f = 0.8010882f;
                                ki6Var.e = pi6Var.F.a(fj4Var);
                                if (!rjc.D(ki6Var.c)) {
                                    fj4 fj4Var2 = (fj4) ((wcf) a.j()).onCreateMarkerOptions();
                                    ((ar6) fj4Var2.b).a = new LatLng(d, d2);
                                    ar6 ar6Var2 = (ar6) fj4Var2.b;
                                    ar6Var2.r = true;
                                    ar6Var2.d = d2e.b(R.drawable.map_pin_circle);
                                    ar6 ar6Var3 = (ar6) fj4Var2.b;
                                    ar6Var3.e = 0.5f;
                                    ar6Var3.f = 0.5f;
                                    ki6Var.f = pi6Var.F.a(fj4Var2);
                                }
                                pi6Var.o0.add(ki6Var);
                                pi6Var.p0.k(ki6Var.a, ki6Var);
                            }
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        pi6Var.F.h(((wcf) a.j()).newCameraUpdateLatLngZoom(ki6Var.e.a(), f5));
                    } else {
                        ca7 ca7Var = pi6Var.J0;
                        if (ca7Var == null) {
                            Location location2 = new Location("network");
                            pi6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = pi6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                pi6Var.F.h(((wcf) a.j()).newCameraUpdateLatLngZoom(new mp5(geoPoint2.lat, geoPoint2._long), f5));
                                pi6Var.A0.setLatitude(pi6Var.I0.geo_point.lat);
                                pi6Var.A0.setLongitude(pi6Var.I0.geo_point._long);
                                pi6Var.A0.setAccuracy(pi6Var.I0.geo_point.accuracy_radius);
                                pi6Var.Q.L(pi6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                pi6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (ca7Var.D3()) {
                            ki6 d0 = pi6Var.d0(pi6Var.J0.k);
                            if (!pi6Var.r0()) {
                                pi6Var.F.h(((wcf) a.j()).newCameraUpdateLatLngZoom(d0.e.a(), f5));
                            }
                        } else {
                            double latitude = pi6Var.A0.getLatitude();
                            double longitude = pi6Var.A0.getLongitude();
                            mp5 mp5Var = new mp5(latitude, longitude);
                            try {
                                a65 a65Var2 = pi6Var.F;
                                fj4 fj4Var3 = (fj4) ((wcf) a.j()).onCreateMarkerOptions();
                                ((ar6) fj4Var3.b).a = new LatLng(latitude, longitude);
                                ((ar6) fj4Var3.b).d = d2e.b(R.drawable.map_pin2);
                                a65Var2.a(fj4Var3);
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                            }
                            pi6Var.F.h(((wcf) a.j()).newCameraUpdateLatLngZoom(mp5Var, f5));
                            pi6Var.n0 = false;
                            pi6Var.r0();
                        }
                    }
                    pi6Var.F.g().i0();
                    pi6Var.F.g().j0();
                    pi6Var.F.g().g0();
                    pi6Var.F.l(new xh6(pi6Var, (byte) 7));
                    pi6Var.F.m(new p32((byte) 7));
                    a65 a65Var3 = pi6Var.F;
                    yh6 yh6Var = new yh6(pi6Var, (byte) 6);
                    it4 it4Var = a65Var3.a;
                    c35 c35Var = new c35(yh6Var, b2);
                    it4Var.getClass();
                    try {
                        pje pjeVar = (pje) it4Var.b;
                        hid hidVar = new hid(c35Var, (short) 0);
                        Parcel R = pjeVar.R();
                        iud.c(R, hidVar);
                        pjeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                pi6Var.z0 = location;
                                pi6Var.F0(location);
                                pi6Var.L0();
                                pi6Var.M0();
                                if (pi6Var.j0 && pi6Var.getParentActivity() != null) {
                                    pi6Var.j0 = false;
                                    pi6Var.h0();
                                }
                                imageView = pi6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = pi6Var.getLocationController().h(pi6Var.m0)) != null && (i = h.f) > 0) {
                                    pi6Var.i0(i);
                                }
                            }
                        }
                        pi6Var.z0 = location;
                        pi6Var.F0(location);
                        pi6Var.L0();
                        pi6Var.M0();
                        if (pi6Var.j0) {
                            pi6Var.j0 = false;
                            pi6Var.h0();
                        }
                        imageView = pi6Var.c;
                        if (imageView != null) {
                            pi6Var.i0(i);
                        }
                    } catch (RemoteException e3) {
                        t8d.j(e3);
                        return;
                    }
                }
                am.f3(new yh6(pi6Var, (byte) 5));
                break;
            case 10:
                fm3 fm3Var = (fm3) obj2;
                int i3 = ((qj0) obj).a;
                am.f3(new b76(fm3Var, i3 != 0 ? mj0.i(i3) : null, (byte) 28));
                break;
            case 11:
                ((fjb) obj2).q0((Integer) obj);
                break;
            case 12:
                hh0 hh0Var = (hh0) obj2;
                if (((qj0) obj).a == 0) {
                    am.f3(hh0Var);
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
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof i59) {
                    i59 i59Var = (i59) view;
                    i59Var.setChecked(i59Var.d == uma.w1);
                    i59Var.b();
                    break;
                }
                break;
            case 16:
                rca rcaVar = (rca) obj2;
                if (((qj0) obj).a == 0) {
                    am.f3(new ica(rcaVar, b3));
                    break;
                }
                break;
            default:
                qkc qkcVar = (qkc) obj2;
                int i5 = ((qj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : mj0.i(i5);
                lf4.b("StarsController.buy onResult " + z2 + " " + i6);
                am.f3(new jx6((Object) qkcVar, z2, (Object) i6, (byte) 25));
                break;
        }
    }
}
