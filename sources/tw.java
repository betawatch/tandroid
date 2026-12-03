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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // mv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        bm6 bm6Var;
        ImageView imageView;
        jh6 h;
        int i;
        byte b = this.a;
        byte b2 = 27;
        byte b3 = 2;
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
                vx0 vx0Var = (vx0) obj2;
                Float f2 = (Float) obj;
                vx0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(k63.f);
                    duration.addUpdateListener(new tw0(vx0Var, (byte) 1));
                    duration.addListener(new h0(vx0Var, b2));
                    duration.start();
                    break;
                }
                break;
            case 2:
                u31 u31Var = (u31) obj2;
                Float f3 = (Float) obj;
                q21 q21Var = u31Var.q;
                if (q21Var != null) {
                    if (!u31Var.e.top) {
                        q21Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((y89) obj2).d((List) obj);
                break;
            case 4:
                r22 r22Var = ((x22) obj2).d3;
                if (r22Var != null) {
                    r22Var.e0(obj);
                    break;
                }
                break;
            case 5:
                s32 s32Var = (s32) obj2;
                Float f4 = (Float) obj;
                s32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(k63.f);
                    duration2.addUpdateListener(new ht1(s32Var, (byte) 4));
                    duration2.addListener(new a91((Object) s32Var, (byte) 15));
                    duration2.start();
                    s32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                sh2 sh2Var = ((jh2) obj2).b;
                mh2 A0 = sh2Var.A0();
                ArrayList arrayList = sh2Var.F;
                bm6 bm6Var2 = sh2Var.M;
                ArrayList arrayList2 = (bm6Var2 == null || bm6Var2.m() == 0) ? arrayList : sh2Var.H;
                if (bm6Var2 != null) {
                    int m = bm6Var2.m();
                    bm6Var = bm6Var2;
                    break;
                }
                bm6Var = sh2Var.K;
                if (bm6Var.f(user.id) == null) {
                    if (oe2.T(sh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = sh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = sh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        bm6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = sh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        bm6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new ta((byte) 26));
                }
                sh2Var.D0(A0);
                break;
            case 7:
                ey eyVar = (ey) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (eyVar.a) {
                    case 6:
                        kh8 kh8Var = (kh8) eyVar.d;
                        kh8Var.A0(false);
                        ac8 ac8Var = kh8Var.P1;
                        ac8Var.h(intValue, true);
                        ac8Var.g();
                        kh8Var.setNewColor(intValue);
                        p26 p26Var = kh8Var.A1;
                        p26Var.setSelectedColorIndex(ac8Var.d());
                        p26Var.getAdapter().f();
                        break;
                    default:
                        sgb sgbVar = (sgb) eyVar.d;
                        sgbVar.J0(false);
                        ac8 ac8Var2 = (ac8) eyVar.c;
                        ac8Var2.h(intValue, true);
                        ac8Var2.g();
                        sgbVar.setNewColor(intValue);
                        m18 m18Var = sgbVar.q1;
                        m18Var.setSelectedColorIndex(ac8Var2.d());
                        m18Var.getAdapter().f();
                        break;
                }
            case 8:
                ((dm3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                wg6 wg6Var = (wg6) obj2;
                wg6Var.F = (i45) obj;
                int i2 = pl.B(wg6Var.getThemedColor(wtb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    wg6Var.i0 = true;
                    wg6Var.F.i(((qaf) a.j()).loadRawResourceStyle(a.b, i2));
                }
                wg6Var.F.n(pl.M(70.0f), 0, pl.M(70.0f), wg6Var.o0());
                if (wg6Var.F != null) {
                    ((fu) ((sn2) wg6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new yh4(wg6Var, b2)).start();
                    boolean z = wg6Var.U0;
                    i45 i45Var = wg6Var.F;
                    float f5 = z ? i45Var.f() + 4.0f : i45Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = wg6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        rg6 rg6Var = new rg6();
                        if (vh3.D(wg6Var.m0)) {
                            rg6Var.c = wg6Var.getMessagesController().X1(Long.valueOf(wg6Var.m0));
                        } else {
                            rg6Var.d = wg6Var.getMessagesController().M0(Long.valueOf(-wg6Var.m0));
                        }
                        rg6Var.a = wg6Var.m0;
                        wg6Var.H0(rg6Var);
                        try {
                            gj4 gj4Var = (gj4) ((qaf) a.j()).onCreateMarkerOptions();
                            ((ep6) gj4Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = wg6Var.i0(rg6Var);
                            if (i0 != null) {
                                ((ep6) gj4Var.b).d = wzd.a(i0);
                                ep6 ep6Var = (ep6) gj4Var.b;
                                ep6Var.e = 0.5f;
                                ep6Var.f = 0.8010882f;
                                rg6Var.e = wg6Var.F.a(gj4Var);
                                if (!mhc.D(rg6Var.c)) {
                                    gj4 gj4Var2 = (gj4) ((qaf) a.j()).onCreateMarkerOptions();
                                    ((ep6) gj4Var2.b).a = new LatLng(d, d2);
                                    ep6 ep6Var2 = (ep6) gj4Var2.b;
                                    ep6Var2.r = true;
                                    ep6Var2.d = wzd.b(R.drawable.map_pin_circle);
                                    ep6 ep6Var3 = (ep6) gj4Var2.b;
                                    ep6Var3.e = 0.5f;
                                    ep6Var3.f = 0.5f;
                                    rg6Var.f = wg6Var.F.a(gj4Var2);
                                }
                                wg6Var.o0.add(rg6Var);
                                wg6Var.p0.k(rg6Var.a, rg6Var);
                            }
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        wg6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(rg6Var.e.a(), f5));
                    } else {
                        u87 u87Var = wg6Var.J0;
                        if (u87Var == null) {
                            Location location2 = new Location("network");
                            wg6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = wg6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                wg6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(new wn5(geoPoint2.lat, geoPoint2._long), f5));
                                wg6Var.A0.setLatitude(wg6Var.I0.geo_point.lat);
                                wg6Var.A0.setLongitude(wg6Var.I0.geo_point._long);
                                wg6Var.A0.setAccuracy(wg6Var.I0.geo_point.accuracy_radius);
                                wg6Var.Q.L(wg6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                wg6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (u87Var.D3()) {
                            rg6 c0 = wg6Var.c0(wg6Var.J0.k);
                            if (!wg6Var.q0()) {
                                wg6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = wg6Var.A0.getLatitude();
                            double longitude = wg6Var.A0.getLongitude();
                            wn5 wn5Var = new wn5(latitude, longitude);
                            try {
                                i45 i45Var2 = wg6Var.F;
                                gj4 gj4Var3 = (gj4) ((qaf) a.j()).onCreateMarkerOptions();
                                ((ep6) gj4Var3.b).a = new LatLng(latitude, longitude);
                                ((ep6) gj4Var3.b).d = wzd.b(R.drawable.map_pin2);
                                i45Var2.a(gj4Var3);
                            } catch (Exception e2) {
                                ve4.g(e2, true);
                            }
                            wg6Var.F.h(((qaf) a.j()).newCameraUpdateLatLngZoom(wn5Var, f5));
                            wg6Var.n0 = false;
                            wg6Var.q0();
                        }
                    }
                    wg6Var.F.g().h0();
                    wg6Var.F.g().i0();
                    wg6Var.F.g().g0();
                    wg6Var.F.l(new eg6(wg6Var, (byte) 7));
                    wg6Var.F.m(new l32((byte) 7));
                    i45 i45Var3 = wg6Var.F;
                    fg6 fg6Var = new fg6(wg6Var, (byte) 6);
                    up4 up4Var = i45Var3.a;
                    p35 p35Var = new p35(fg6Var, b3);
                    up4Var.getClass();
                    try {
                        ihe iheVar = (ihe) up4Var.b;
                        bgd bgdVar = new bgd(p35Var, (short) 0);
                        Parcel R = iheVar.R();
                        bsd.c(R, bgdVar);
                        iheVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                wg6Var.z0 = location;
                                wg6Var.E0(location);
                                wg6Var.K0();
                                wg6Var.L0();
                                if (wg6Var.j0 && wg6Var.getParentActivity() != null) {
                                    wg6Var.j0 = false;
                                    wg6Var.g0();
                                }
                                imageView = wg6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = wg6Var.getLocationController().h(wg6Var.m0)) != null && (i = h.f) > 0) {
                                    wg6Var.h0(i);
                                }
                            }
                        }
                        wg6Var.z0 = location;
                        wg6Var.E0(location);
                        wg6Var.K0();
                        wg6Var.L0();
                        if (wg6Var.j0) {
                            wg6Var.j0 = false;
                            wg6Var.g0();
                        }
                        imageView = wg6Var.c;
                        if (imageView != null) {
                            wg6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        h7d.k(e3);
                        return;
                    }
                }
                pl.e3(new fg6(wg6Var, (byte) 5));
                break;
            case 10:
                xl3 xl3Var = (xl3) obj2;
                int i3 = ((fj0) obj).a;
                pl.e3(new y96(xl3Var, i3 != 0 ? bj0.i(i3) : null, (byte) 22));
                break;
            case 11:
                ((sgb) obj2).y0((Integer) obj);
                break;
            case 12:
                bx1 bx1Var = (bx1) obj2;
                if (((fj0) obj).a == 0) {
                    pl.e3(bx1Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.a7;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.a7;
                for (int i4 = 0; i4 < profileActivity.v2.participants.participants.size(); i4++) {
                    if (profileActivity.v2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.v2.participants.participants.remove(i4);
                        profileActivity.Z3(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof r29) {
                    r29 r29Var = (r29) view;
                    r29Var.setChecked(r29Var.d == mka.w1);
                    r29Var.b();
                    break;
                }
                break;
            case 16:
                laa laaVar = (laa) obj2;
                if (((fj0) obj).a == 0) {
                    pl.e3(new caa(laaVar, b4));
                    break;
                }
                break;
            default:
                jic jicVar = (jic) obj2;
                int i5 = ((fj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : bj0.i(i5);
                ve4.b("StarsController.buy onResult " + z2 + " " + i6);
                pl.e3(new tv6((Object) jicVar, z2, (Object) i6, (byte) 23));
                break;
        }
    }
}
