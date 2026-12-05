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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046b, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // lv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        lm6 lm6Var;
        ImageView imageView;
        th6 h;
        int i;
        byte b = this.a;
        byte b2 = 24;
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
                    duration.setInterpolator(j63.f);
                    duration.addUpdateListener(new tw0(vx0Var, (byte) 1));
                    duration.addListener(new h0(vx0Var, (byte) 27));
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
                ((ga9) obj2).d((List) obj);
                break;
            case 4:
                q22 q22Var = ((w22) obj2).d3;
                if (q22Var != null) {
                    q22Var.e0(obj);
                    break;
                }
                break;
            case 5:
                r32 r32Var = (r32) obj2;
                Float f4 = (Float) obj;
                r32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(j63.f);
                    duration2.addUpdateListener(new gt1(r32Var, (byte) 4));
                    duration2.addListener(new a91((Object) r32Var, (byte) 15));
                    duration2.start();
                    r32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                rh2 rh2Var = ((ih2) obj2).b;
                lh2 A0 = rh2Var.A0();
                ArrayList arrayList = rh2Var.F;
                lm6 lm6Var2 = rh2Var.M;
                ArrayList arrayList2 = (lm6Var2 == null || lm6Var2.m() == 0) ? arrayList : rh2Var.H;
                if (lm6Var2 != null) {
                    int m = lm6Var2.m();
                    lm6Var = lm6Var2;
                    break;
                }
                lm6Var = rh2Var.K;
                if (lm6Var.f(user.id) == null) {
                    if (ne2.T(rh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = rh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = rh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        lm6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = rh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        lm6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new ta((byte) 26));
                }
                rh2Var.D0(A0);
                break;
            case 7:
                ey eyVar = (ey) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (eyVar.a) {
                    case 6:
                        ri8 ri8Var = (ri8) eyVar.d;
                        ri8Var.A0(false);
                        id8 id8Var = ri8Var.P1;
                        id8Var.h(intValue, true);
                        id8Var.g();
                        ri8Var.setNewColor(intValue);
                        y26 y26Var = ri8Var.A1;
                        y26Var.setSelectedColorIndex(id8Var.d());
                        y26Var.getAdapter().f();
                        break;
                    default:
                        fib fibVar = (fib) eyVar.d;
                        fibVar.J0(false);
                        id8 id8Var2 = (id8) eyVar.c;
                        id8Var2.h(intValue, true);
                        id8Var2.g();
                        fibVar.setNewColor(intValue);
                        t28 t28Var = fibVar.q1;
                        t28Var.setSelectedColorIndex(id8Var2.d());
                        t28Var.getAdapter().f();
                        break;
                }
            case 8:
                ((cm3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                gh6 gh6Var = (gh6) obj2;
                gh6Var.F = (q45) obj;
                int i2 = pl.B(gh6Var.getThemedColor(lvb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    gh6Var.i0 = true;
                    gh6Var.F.i(((fcf) a.j()).loadRawResourceStyle(a.b, i2));
                }
                gh6Var.F.n(pl.M(70.0f), 0, pl.M(70.0f), gh6Var.o0());
                if (gh6Var.F != null) {
                    ((fu) ((rn2) gh6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new pd6(gh6Var, b4)).start();
                    boolean z = gh6Var.U0;
                    q45 q45Var = gh6Var.F;
                    float f5 = z ? q45Var.f() + 4.0f : q45Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = gh6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        bh6 bh6Var = new bh6();
                        if (uh3.D(gh6Var.m0)) {
                            bh6Var.c = gh6Var.getMessagesController().X1(Long.valueOf(gh6Var.m0));
                        } else {
                            bh6Var.d = gh6Var.getMessagesController().M0(Long.valueOf(-gh6Var.m0));
                        }
                        bh6Var.a = gh6Var.m0;
                        gh6Var.H0(bh6Var);
                        try {
                            qj4 qj4Var = (qj4) ((fcf) a.j()).onCreateMarkerOptions();
                            ((op6) qj4Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = gh6Var.i0(bh6Var);
                            if (i0 != null) {
                                ((op6) qj4Var.b).d = m1e.a(i0);
                                op6 op6Var = (op6) qj4Var.b;
                                op6Var.e = 0.5f;
                                op6Var.f = 0.8010882f;
                                bh6Var.e = gh6Var.F.a(qj4Var);
                                if (!bjc.D(bh6Var.c)) {
                                    qj4 qj4Var2 = (qj4) ((fcf) a.j()).onCreateMarkerOptions();
                                    ((op6) qj4Var2.b).a = new LatLng(d, d2);
                                    op6 op6Var2 = (op6) qj4Var2.b;
                                    op6Var2.r = true;
                                    op6Var2.d = m1e.b(R.drawable.map_pin_circle);
                                    op6 op6Var3 = (op6) qj4Var2.b;
                                    op6Var3.e = 0.5f;
                                    op6Var3.f = 0.5f;
                                    bh6Var.f = gh6Var.F.a(qj4Var2);
                                }
                                gh6Var.o0.add(bh6Var);
                                gh6Var.p0.k(bh6Var.a, bh6Var);
                            }
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        gh6Var.F.h(((fcf) a.j()).newCameraUpdateLatLngZoom(bh6Var.e.a(), f5));
                    } else {
                        e97 e97Var = gh6Var.J0;
                        if (e97Var == null) {
                            Location location2 = new Location("network");
                            gh6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = gh6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                gh6Var.F.h(((fcf) a.j()).newCameraUpdateLatLngZoom(new do5(geoPoint2.lat, geoPoint2._long), f5));
                                gh6Var.A0.setLatitude(gh6Var.I0.geo_point.lat);
                                gh6Var.A0.setLongitude(gh6Var.I0.geo_point._long);
                                gh6Var.A0.setAccuracy(gh6Var.I0.geo_point.accuracy_radius);
                                gh6Var.Q.L(gh6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                gh6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (e97Var.D3()) {
                            bh6 c0 = gh6Var.c0(gh6Var.J0.k);
                            if (!gh6Var.q0()) {
                                gh6Var.F.h(((fcf) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = gh6Var.A0.getLatitude();
                            double longitude = gh6Var.A0.getLongitude();
                            do5 do5Var = new do5(latitude, longitude);
                            try {
                                q45 q45Var2 = gh6Var.F;
                                qj4 qj4Var3 = (qj4) ((fcf) a.j()).onCreateMarkerOptions();
                                ((op6) qj4Var3.b).a = new LatLng(latitude, longitude);
                                ((op6) qj4Var3.b).d = m1e.b(R.drawable.map_pin2);
                                q45Var2.a(qj4Var3);
                            } catch (Exception e2) {
                                ef4.g(e2, true);
                            }
                            gh6Var.F.h(((fcf) a.j()).newCameraUpdateLatLngZoom(do5Var, f5));
                            gh6Var.n0 = false;
                            gh6Var.q0();
                        }
                    }
                    gh6Var.F.g().Z();
                    gh6Var.F.g().a0();
                    gh6Var.F.g().Y();
                    gh6Var.F.l(new og6(gh6Var, (byte) 7));
                    gh6Var.F.m(new k32((byte) 7));
                    q45 q45Var3 = gh6Var.F;
                    pg6 pg6Var = new pg6(gh6Var, (byte) 6);
                    cq4 cq4Var = q45Var3.a;
                    x35 x35Var = new x35(pg6Var, b3);
                    cq4Var.getClass();
                    try {
                        yie yieVar = (yie) cq4Var.b;
                        qhd qhdVar = new qhd(x35Var, (short) 0);
                        Parcel R = yieVar.R();
                        rtd.c(R, qhdVar);
                        yieVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                gh6Var.z0 = location;
                                gh6Var.E0(location);
                                gh6Var.K0();
                                gh6Var.L0();
                                if (gh6Var.j0 && gh6Var.getParentActivity() != null) {
                                    gh6Var.j0 = false;
                                    gh6Var.g0();
                                }
                                imageView = gh6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = gh6Var.getLocationController().h(gh6Var.m0)) != null && (i = h.f) > 0) {
                                    gh6Var.h0(i);
                                }
                            }
                        }
                        gh6Var.z0 = location;
                        gh6Var.E0(location);
                        gh6Var.K0();
                        gh6Var.L0();
                        if (gh6Var.j0) {
                            gh6Var.j0 = false;
                            gh6Var.g0();
                        }
                        imageView = gh6Var.c;
                        if (imageView != null) {
                            gh6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        b8d.j(e3);
                        return;
                    }
                }
                pl.e3(new pg6(gh6Var, (byte) 5));
                break;
            case 10:
                wl3 wl3Var = (wl3) obj2;
                int i3 = ((fj0) obj).a;
                pl.e3(new e86(wl3Var, i3 != 0 ? bj0.i(i3) : null, b2));
                break;
            case 11:
                ((fib) obj2).y0((Integer) obj);
                break;
            case 12:
                ax1 ax1Var = (ax1) obj2;
                if (((fj0) obj).a == 0) {
                    pl.e3(ax1Var);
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
                if (view instanceof z39) {
                    z39 z39Var = (z39) view;
                    z39Var.setChecked(z39Var.d == tla.w1);
                    z39Var.b();
                    break;
                }
                break;
            case 16:
                tba tbaVar = (tba) obj2;
                if (((fj0) obj).a == 0) {
                    pl.e3(new kba(tbaVar, b4));
                    break;
                }
                break;
            default:
                yjc yjcVar = (yjc) obj2;
                int i5 = ((fj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : bj0.i(i5);
                ef4.b("StarsController.buy onResult " + z2 + " " + i6);
                pl.e3(new dw6(yjcVar, z2, i6, b2));
                break;
        }
    }
}
