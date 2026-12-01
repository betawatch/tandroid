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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // su2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        gl6 gl6Var;
        ImageView imageView;
        og6 h;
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
                ix0 ix0Var = (ix0) obj2;
                Float f2 = (Float) obj;
                ix0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(q53.f);
                    duration.addUpdateListener(new gw0(ix0Var, (byte) 1));
                    duration.addListener(new h0(ix0Var, b2));
                    duration.start();
                    break;
                }
                break;
            case 2:
                h31 h31Var = (h31) obj2;
                Float f3 = (Float) obj;
                d21 d21Var = h31Var.q;
                if (d21Var != null) {
                    if (!h31Var.e.top) {
                        d21Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((f89) obj2).d((List) obj);
                break;
            case 4:
                d22 d22Var = ((j22) obj2).d3;
                if (d22Var != null) {
                    d22Var.f0(obj);
                    break;
                }
                break;
            case 5:
                e32 e32Var = (e32) obj2;
                Float f4 = (Float) obj;
                e32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(q53.f);
                    duration2.addUpdateListener(new ts1(e32Var, (byte) 4));
                    duration2.addListener(new n81((Object) e32Var, (byte) 15));
                    duration2.start();
                    e32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                eh2 eh2Var = ((vg2) obj2).b;
                yg2 z0 = eh2Var.z0();
                ArrayList arrayList = eh2Var.F;
                gl6 gl6Var2 = eh2Var.M;
                ArrayList arrayList2 = (gl6Var2 == null || gl6Var2.m() == 0) ? arrayList : eh2Var.H;
                if (gl6Var2 != null) {
                    int m = gl6Var2.m();
                    gl6Var = gl6Var2;
                    break;
                }
                gl6Var = eh2Var.K;
                if (gl6Var.f(user.id) == null) {
                    if (ae2.T(eh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = eh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = eh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        gl6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = eh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        gl6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new sa((byte) 26));
                }
                eh2Var.C0(z0);
                break;
            case 7:
                px pxVar = (px) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (pxVar.a) {
                    case 6:
                        tg8 tg8Var = (tg8) pxVar.d;
                        tg8Var.z0(false);
                        jb8 jb8Var = tg8Var.L1;
                        jb8Var.h(intValue, true);
                        jb8Var.g();
                        tg8Var.setNewColor(intValue);
                        u16 u16Var = tg8Var.w1;
                        u16Var.setSelectedColorIndex(jb8Var.d());
                        u16Var.getAdapter().f();
                        break;
                    default:
                        yfb yfbVar = (yfb) pxVar.d;
                        yfbVar.H0(false);
                        jb8 jb8Var2 = (jb8) pxVar.c;
                        jb8Var2.h(intValue, true);
                        jb8Var2.g();
                        yfbVar.setNewColor(intValue);
                        v08 v08Var = yfbVar.m1;
                        v08Var.setSelectedColorIndex(jb8Var2.d());
                        v08Var.getAdapter().f();
                        break;
                }
            case 8:
                ((jl3) obj2).S.S4(((Float) obj).floatValue());
                break;
            case 9:
                bg6 bg6Var = (bg6) obj2;
                bg6Var.F = (n35) obj;
                int i2 = gl.B(bg6Var.getThemedColor(ctb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    bg6Var.i0 = true;
                    bg6Var.F.i(((q9f) a.j()).loadRawResourceStyle(a.b, i2));
                }
                bg6Var.F.n(gl.M(70.0f), 0, gl.M(70.0f), bg6Var.n0());
                if (bg6Var.F != null) {
                    ((rt) ((dn2) bg6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new dh4(bg6Var, b2)).start();
                    boolean z = bg6Var.U0;
                    n35 n35Var = bg6Var.F;
                    float f5 = z ? n35Var.f() + 4.0f : n35Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = bg6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        wf6 wf6Var = new wf6();
                        if (bh3.D(bg6Var.m0)) {
                            wf6Var.c = bg6Var.getMessagesController().X1(Long.valueOf(bg6Var.m0));
                        } else {
                            wf6Var.d = bg6Var.getMessagesController().M0(Long.valueOf(-bg6Var.m0));
                        }
                        wf6Var.a = bg6Var.m0;
                        bg6Var.G0(wf6Var);
                        try {
                            mi4 mi4Var = (mi4) ((q9f) a.j()).onCreateMarkerOptions();
                            ((ko6) mi4Var.b).a = new LatLng(d, d2);
                            Bitmap h0 = bg6Var.h0(wf6Var);
                            if (h0 != null) {
                                ((ko6) mi4Var.b).d = wyd.a(h0);
                                ko6 ko6Var = (ko6) mi4Var.b;
                                ko6Var.e = 0.5f;
                                ko6Var.f = 0.8010882f;
                                wf6Var.e = bg6Var.F.a(mi4Var);
                                if (!ogc.D(wf6Var.c)) {
                                    mi4 mi4Var2 = (mi4) ((q9f) a.j()).onCreateMarkerOptions();
                                    ((ko6) mi4Var2.b).a = new LatLng(d, d2);
                                    ko6 ko6Var2 = (ko6) mi4Var2.b;
                                    ko6Var2.r = true;
                                    ko6Var2.d = wyd.b(R.drawable.map_pin_circle);
                                    ko6 ko6Var3 = (ko6) mi4Var2.b;
                                    ko6Var3.e = 0.5f;
                                    ko6Var3.f = 0.5f;
                                    wf6Var.f = bg6Var.F.a(mi4Var2);
                                }
                                bg6Var.o0.add(wf6Var);
                                bg6Var.p0.k(wf6Var.a, wf6Var);
                            }
                        } catch (Exception e) {
                            ae4.g(e, true);
                        }
                        bg6Var.F.h(((q9f) a.j()).newCameraUpdateLatLngZoom(wf6Var.e.a(), f5));
                    } else {
                        a87 a87Var = bg6Var.J0;
                        if (a87Var == null) {
                            Location location2 = new Location("network");
                            bg6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = bg6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                bg6Var.F.h(((q9f) a.j()).newCameraUpdateLatLngZoom(new bn5(geoPoint2.lat, geoPoint2._long), f5));
                                bg6Var.A0.setLatitude(bg6Var.I0.geo_point.lat);
                                bg6Var.A0.setLongitude(bg6Var.I0.geo_point._long);
                                bg6Var.A0.setAccuracy(bg6Var.I0.geo_point.accuracy_radius);
                                bg6Var.Q.L(bg6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                bg6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (a87Var.C3()) {
                            wf6 b0 = bg6Var.b0(bg6Var.J0.k);
                            if (!bg6Var.p0()) {
                                bg6Var.F.h(((q9f) a.j()).newCameraUpdateLatLngZoom(b0.e.a(), f5));
                            }
                        } else {
                            double latitude = bg6Var.A0.getLatitude();
                            double longitude = bg6Var.A0.getLongitude();
                            bn5 bn5Var = new bn5(latitude, longitude);
                            try {
                                n35 n35Var2 = bg6Var.F;
                                mi4 mi4Var3 = (mi4) ((q9f) a.j()).onCreateMarkerOptions();
                                ((ko6) mi4Var3.b).a = new LatLng(latitude, longitude);
                                ((ko6) mi4Var3.b).d = wyd.b(R.drawable.map_pin2);
                                n35Var2.a(mi4Var3);
                            } catch (Exception e2) {
                                ae4.g(e2, true);
                            }
                            bg6Var.F.h(((q9f) a.j()).newCameraUpdateLatLngZoom(bn5Var, f5));
                            bg6Var.n0 = false;
                            bg6Var.p0();
                        }
                    }
                    bg6Var.F.g().S();
                    bg6Var.F.g().T();
                    bg6Var.F.g().R();
                    bg6Var.F.l(new jf6(bg6Var, (byte) 7));
                    bg6Var.F.m(new x22((byte) 7));
                    n35 n35Var3 = bg6Var.F;
                    kf6 kf6Var = new kf6(bg6Var, (byte) 6);
                    ap4 ap4Var = n35Var3.a;
                    u25 u25Var = new u25(kf6Var, b3);
                    ap4Var.getClass();
                    try {
                        kge kgeVar = (kge) ap4Var.b;
                        cfd cfdVar = new cfd(u25Var, (short) 0);
                        Parcel R = kgeVar.R();
                        brd.c(R, cfdVar);
                        kgeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                bg6Var.z0 = location;
                                bg6Var.D0(location);
                                bg6Var.J0();
                                bg6Var.K0();
                                if (bg6Var.j0 && bg6Var.getParentActivity() != null) {
                                    bg6Var.j0 = false;
                                    bg6Var.f0();
                                }
                                imageView = bg6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = bg6Var.getLocationController().h(bg6Var.m0)) != null && (i = h.f) > 0) {
                                    bg6Var.g0(i);
                                }
                            }
                        }
                        bg6Var.z0 = location;
                        bg6Var.D0(location);
                        bg6Var.J0();
                        bg6Var.K0();
                        if (bg6Var.j0) {
                            bg6Var.j0 = false;
                            bg6Var.f0();
                        }
                        imageView = bg6Var.c;
                        if (imageView != null) {
                            bg6Var.g0(i);
                        }
                    } catch (RemoteException e3) {
                        s5d.k(e3);
                        return;
                    }
                }
                gl.d3(new kf6(bg6Var, (byte) 5));
                break;
            case 10:
                dl3 dl3Var = (dl3) obj2;
                int i3 = ((ri0) obj).a;
                gl.d3(new d96(dl3Var, i3 != 0 ? ni0.i(i3) : null, (byte) 22));
                break;
            case 11:
                ((yfb) obj2).w0((Integer) obj);
                break;
            case 12:
                nw1 nw1Var = (nw1) obj2;
                if (((ri0) obj).a == 0) {
                    gl.d3(nw1Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.Z6;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.Z6;
                for (int i4 = 0; i4 < profileActivity.v2.participants.participants.size(); i4++) {
                    if (profileActivity.v2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.v2.participants.participants.remove(i4);
                        profileActivity.Y3(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof z19) {
                    z19 z19Var = (z19) view;
                    z19Var.setChecked(z19Var.d == vja.x1);
                    z19Var.b();
                    break;
                }
                break;
            case 16:
                v9a v9aVar = (v9a) obj2;
                if (((ri0) obj).a == 0) {
                    gl.d3(new m9a(v9aVar, b4));
                    break;
                }
                break;
            default:
                lhc lhcVar = (lhc) obj2;
                int i5 = ((ri0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : ni0.i(i5);
                ae4.b("StarsController.buy onResult " + z2 + " " + i6);
                gl.d3(new zu6((Object) lhcVar, z2, (Object) i6, (byte) 23));
                break;
        }
    }
}
