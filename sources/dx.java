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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        wo6 wo6Var;
        ImageView imageView;
        dk6 h;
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
                ((tc9) obj2).d((List) obj);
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
                wo6 wo6Var2 = ji2Var.M;
                ArrayList arrayList2 = (wo6Var2 == null || wo6Var2.m() == 0) ? arrayList : ji2Var.H;
                if (wo6Var2 != null) {
                    int m = wo6Var2.m();
                    wo6Var = wo6Var2;
                    break;
                }
                wo6Var = ji2Var.K;
                if (wo6Var.f(user.id) == null) {
                    if (bf2.T(ji2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ji2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = ji2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        wo6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = ji2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        wo6Var.k(user.id, tL_chatParticipant);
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
                        bl8 bl8Var = (bl8) oyVar.d;
                        bl8Var.s0(false);
                        tf8 tf8Var = bl8Var.w1;
                        tf8Var.h(intValue, true);
                        tf8Var.g();
                        bl8Var.setNewColor(intValue);
                        h56 h56Var = bl8Var.h1;
                        h56Var.setSelectedColorIndex(tf8Var.d());
                        h56Var.getAdapter().f();
                        break;
                    default:
                        dlb dlbVar = (dlb) oyVar.d;
                        dlbVar.C0(false);
                        tf8 tf8Var2 = (tf8) oyVar.c;
                        tf8Var2.h(intValue, true);
                        tf8Var2.g();
                        dlbVar.setNewColor(intValue);
                        e58 e58Var = dlbVar.X0;
                        e58Var.setSelectedColorIndex(tf8Var2.d());
                        e58Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ym3) obj2).S.U4(((Float) obj).floatValue());
                break;
            case 9:
                qj6 qj6Var = (qj6) obj2;
                qj6Var.F = (v65) obj;
                int i2 = bm.B(qj6Var.getThemedColor(gyb.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    qj6Var.i0 = true;
                    qj6Var.F.i(((cff) a.j()).loadRawResourceStyle(a.b, i2));
                }
                qj6Var.F.n(bm.M(70.0f), 0, bm.M(70.0f), qj6Var.p0());
                if (qj6Var.F != null) {
                    ((p7a) ((mo2) qj6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new vf6(qj6Var, b2)).start();
                    boolean z = qj6Var.U0;
                    v65 v65Var = qj6Var.F;
                    float f5 = z ? v65Var.f() + 4.0f : v65Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = qj6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        lj6 lj6Var = new lj6();
                        if (si3.D(qj6Var.m0)) {
                            lj6Var.c = qj6Var.getMessagesController().X1(Long.valueOf(qj6Var.m0));
                        } else {
                            lj6Var.d = qj6Var.getMessagesController().M0(Long.valueOf(-qj6Var.m0));
                        }
                        lj6Var.a = qj6Var.m0;
                        qj6Var.I0(lj6Var);
                        try {
                            yl4 yl4Var = (yl4) ((cff) a.j()).onCreateMarkerOptions();
                            ((zr6) yl4Var.b).a = new LatLng(d, d2);
                            Bitmap j0 = qj6Var.j0(lj6Var);
                            if (j0 != null) {
                                ((zr6) yl4Var.b).d = j4e.a(j0);
                                zr6 zr6Var = (zr6) yl4Var.b;
                                zr6Var.e = 0.5f;
                                zr6Var.f = 0.8010882f;
                                lj6Var.e = qj6Var.F.a(yl4Var);
                                if (!wlc.D(lj6Var.c)) {
                                    yl4 yl4Var2 = (yl4) ((cff) a.j()).onCreateMarkerOptions();
                                    ((zr6) yl4Var2.b).a = new LatLng(d, d2);
                                    zr6 zr6Var2 = (zr6) yl4Var2.b;
                                    zr6Var2.r = true;
                                    zr6Var2.d = j4e.b(R.drawable.map_pin_circle);
                                    zr6 zr6Var3 = (zr6) yl4Var2.b;
                                    zr6Var3.e = 0.5f;
                                    zr6Var3.f = 0.5f;
                                    lj6Var.f = qj6Var.F.a(yl4Var2);
                                }
                                qj6Var.o0.add(lj6Var);
                                qj6Var.p0.k(lj6Var.a, lj6Var);
                            }
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        qj6Var.F.h(((cff) a.j()).newCameraUpdateLatLngZoom(lj6Var.e.a(), f5));
                    } else {
                        db7 db7Var = qj6Var.J0;
                        if (db7Var == null) {
                            Location location2 = new Location("network");
                            qj6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = qj6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                qj6Var.F.h(((cff) a.j()).newCameraUpdateLatLngZoom(new mq5(geoPoint2.lat, geoPoint2._long), f5));
                                qj6Var.A0.setLatitude(qj6Var.I0.geo_point.lat);
                                qj6Var.A0.setLongitude(qj6Var.I0.geo_point._long);
                                qj6Var.A0.setAccuracy(qj6Var.I0.geo_point.accuracy_radius);
                                qj6Var.Q.L(qj6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                qj6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (db7Var.E3()) {
                            lj6 d0 = qj6Var.d0(qj6Var.J0.k);
                            if (!qj6Var.r0()) {
                                qj6Var.F.h(((cff) a.j()).newCameraUpdateLatLngZoom(d0.e.a(), f5));
                            }
                        } else {
                            double latitude = qj6Var.A0.getLatitude();
                            double longitude = qj6Var.A0.getLongitude();
                            mq5 mq5Var = new mq5(latitude, longitude);
                            try {
                                v65 v65Var2 = qj6Var.F;
                                yl4 yl4Var3 = (yl4) ((cff) a.j()).onCreateMarkerOptions();
                                ((zr6) yl4Var3.b).a = new LatLng(latitude, longitude);
                                ((zr6) yl4Var3.b).d = j4e.b(R.drawable.map_pin2);
                                v65Var2.a(yl4Var3);
                            } catch (Exception e2) {
                                cg4.g(e2, true);
                            }
                            qj6Var.F.h(((cff) a.j()).newCameraUpdateLatLngZoom(mq5Var, f5));
                            qj6Var.n0 = false;
                            qj6Var.r0();
                        }
                    }
                    qj6Var.F.g().x0();
                    qj6Var.F.g().y0();
                    qj6Var.F.g().w0();
                    qj6Var.F.l(new yi6(qj6Var, (byte) 7));
                    qj6Var.F.m(new p32((byte) 7));
                    v65 v65Var3 = qj6Var.F;
                    zi6 zi6Var = new zi6(qj6Var, (byte) 6);
                    yt4 yt4Var = v65Var3.a;
                    c65 c65Var = new c65(zi6Var, b4);
                    yt4Var.getClass();
                    try {
                        wle wleVar = (wle) yt4Var.b;
                        okd okdVar = new okd(c65Var, (short) 0);
                        Parcel R = wleVar.R();
                        nwd.c(R, okdVar);
                        wleVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                qj6Var.z0 = location;
                                qj6Var.F0(location);
                                qj6Var.L0();
                                qj6Var.M0();
                                if (qj6Var.j0 && qj6Var.getParentActivity() != null) {
                                    qj6Var.j0 = false;
                                    qj6Var.h0();
                                }
                                imageView = qj6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = qj6Var.getLocationController().h(qj6Var.m0)) != null && (i = h.f) > 0) {
                                    qj6Var.i0(i);
                                }
                            }
                        }
                        qj6Var.z0 = location;
                        qj6Var.F0(location);
                        qj6Var.L0();
                        qj6Var.M0();
                        if (qj6Var.j0) {
                            qj6Var.j0 = false;
                            qj6Var.h0();
                        }
                        imageView = qj6Var.c;
                        if (imageView != null) {
                            qj6Var.i0(i);
                        }
                    } catch (RemoteException e3) {
                        bbd.g(e3);
                        return;
                    }
                }
                bm.f3(new zi6(qj6Var, (byte) 5));
                break;
            case 10:
                bi3 bi3Var = (bi3) obj2;
                int i3 = ((qj0) obj).a;
                bm.f3(new d86(bi3Var, i3 != 0 ? mj0.i(i3) : null, b3));
                break;
            case 11:
                ((dlb) obj2).q0((Integer) obj);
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
                if (view instanceof p69) {
                    p69 p69Var = (p69) view;
                    p69Var.setChecked(p69Var.d == joa.x1);
                    p69Var.b();
                    break;
                }
                break;
            case 16:
                bea beaVar = (bea) obj2;
                if (((qj0) obj).a == 0) {
                    bm.f3(new sda(beaVar, b5));
                    break;
                }
                break;
            default:
                vmc vmcVar = (vmc) obj2;
                int i5 = ((qj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : mj0.i(i5);
                cg4.b("StarsController.buy onResult " + z2 + " " + i6);
                bm.f3(new ky6((Object) vmcVar, z2, (Object) i6, (byte) 25));
                break;
        }
    }
}
