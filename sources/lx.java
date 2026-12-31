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
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // au2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        bm6 bm6Var;
        ImageView imageView;
        hh6 h;
        int i;
        byte b = this.a;
        byte b2 = 5;
        Location location = null;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                k kVar = (k) obj2;
                Float f = (Float) obj;
                l lVar = kVar.P;
                if (kVar == lVar.y0[0]) {
                    if (lVar.l0.h0.getCurrentProgress() > f.floatValue()) {
                        lVar.l0.h0.a(false, 0.0f);
                    }
                    lVar.l0.h0.a(true, f.floatValue());
                    break;
                }
                break;
            case 1:
                cy0 cy0Var = (cy0) obj2;
                Float f2 = (Float) obj;
                cy0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(t43.f);
                    duration.addUpdateListener(new ax0(cy0Var, (byte) 1));
                    duration.addListener(new g0(cy0Var, (byte) 28));
                    duration.start();
                    break;
                }
                break;
            case 2:
                c41 c41Var = (c41) obj2;
                Float f3 = (Float) obj;
                z21 z21Var = c41Var.q;
                if (z21Var != null) {
                    if (!c41Var.e.top) {
                        z21Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((k89) obj2).d((List) obj);
                break;
            case 4:
                m12 m12Var = ((s12) obj2).g3;
                if (m12Var != null) {
                    m12Var.I0(obj);
                    break;
                }
                break;
            case 5:
                m22 m22Var = (m22) obj2;
                Float f4 = (Float) obj;
                m22Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(t43.f);
                    duration2.addUpdateListener(new ls1(m22Var, b2));
                    duration2.addListener(new hz0(m22Var, (byte) 17));
                    duration2.start();
                    m22Var.d0();
                    break;
                }
                break;
            case 6:
                s8d s8dVar = (s8d) obj;
                ig2 ig2Var = ((ag2) obj2).b;
                cg2 I0 = ig2Var.I0();
                ArrayList arrayList = ig2Var.I;
                bm6 bm6Var2 = ig2Var.P;
                ArrayList arrayList2 = (bm6Var2 == null || bm6Var2.m() == 0) ? arrayList : ig2Var.K;
                if (bm6Var2 != null) {
                    int m = bm6Var2.m();
                    bm6Var = bm6Var2;
                    break;
                }
                bm6Var = ig2Var.N;
                if (bm6Var.f(s8dVar.id) == null) {
                    if (gd2.T(ig2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = ig2Var.getUserConfig().e();
                        wnc wncVar = new wnc();
                        tL_channelParticipant.peer = wncVar;
                        wncVar.user_id = s8dVar.id;
                        tL_channelParticipant.date = ig2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        bm6Var.k(s8dVar.id, tL_channelParticipant);
                    } else {
                        lsb lsbVar = new lsb();
                        lsbVar.user_id = s8dVar.id;
                        lsbVar.inviter_id = ig2Var.getUserConfig().e();
                        arrayList2.add(0, lsbVar);
                        bm6Var.k(s8dVar.id, lsbVar);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa((byte) 26));
                }
                ig2Var.L0(I0);
                break;
            case 7:
                yy yyVar = (yy) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (yyVar.a) {
                    case 7:
                        oh8 oh8Var = (oh8) yyVar.d;
                        oh8Var.s0(false);
                        jc8 jc8Var = oh8Var.A1;
                        jc8Var.h(intValue, true);
                        jc8Var.g();
                        oh8Var.setNewColor(intValue);
                        w16 w16Var = oh8Var.l1;
                        w16Var.setSelectedColorIndex(jc8Var.d());
                        w16Var.getAdapter().f();
                        break;
                    default:
                        sdb sdbVar = (sdb) yyVar.d;
                        sdbVar.C0(false);
                        jc8 jc8Var2 = (jc8) yyVar.c;
                        jc8Var2.h(intValue, true);
                        jc8Var2.g();
                        sdbVar.setNewColor(intValue);
                        r28 r28Var = sdbVar.c1;
                        r28Var.setSelectedColorIndex(jc8Var2.d());
                        r28Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ul3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                vg6 vg6Var = (vg6) obj2;
                vg6Var.I = (p55) obj;
                int i2 = pm.B(vg6Var.getThemedColor(ave.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    vg6Var.l0 = true;
                    vg6Var.I.i(((wii) a.j()).loadRawResourceStyle(a.b, i2));
                }
                vg6Var.I.n(pm.M(70.0f), 0, pm.M(70.0f), vg6Var.v0());
                if (vg6Var.I != null) {
                    byte b4 = 6;
                    ((o2a) ((hm2) vg6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new c76(vg6Var, b4)).start();
                    boolean z = vg6Var.X0;
                    p55 p55Var = vg6Var.I;
                    float f5 = z ? p55Var.f() + 4.0f : p55Var.e() - 4.0f;
                    ypb ypbVar = vg6Var.K0;
                    if (ypbVar != null) {
                        lyb lybVar = ypbVar.geo_point;
                        double d = lybVar.lat;
                        double d2 = lybVar._long;
                        qg6 qg6Var = new qg6();
                        if (nth.D(vg6Var.p0)) {
                            qg6Var.c = vg6Var.getMessagesController().b2(Long.valueOf(vg6Var.p0));
                        } else {
                            qg6Var.d = vg6Var.getMessagesController().O0(Long.valueOf(-vg6Var.p0));
                        }
                        qg6Var.a = vg6Var.p0;
                        vg6Var.P0(qg6Var);
                        try {
                            lh3 lh3Var = (lh3) ((wii) a.j()).onCreateMarkerOptions();
                            ((kp6) lh3Var.b).a = new LatLng(d, d2);
                            Bitmap p0 = vg6Var.p0(qg6Var);
                            if (p0 != null) {
                                ((kp6) lh3Var.b).d = n3h.a(p0);
                                kp6 kp6Var = (kp6) lh3Var.b;
                                kp6Var.e = 0.5f;
                                kp6Var.f = 0.8010882f;
                                qg6Var.e = vg6Var.I.a(lh3Var);
                                if (!iif.D(qg6Var.c)) {
                                    lh3 lh3Var2 = (lh3) ((wii) a.j()).onCreateMarkerOptions();
                                    ((kp6) lh3Var2.b).a = new LatLng(d, d2);
                                    kp6 kp6Var2 = (kp6) lh3Var2.b;
                                    kp6Var2.r = true;
                                    kp6Var2.d = n3h.b(R.drawable.map_pin_circle);
                                    kp6 kp6Var3 = (kp6) lh3Var2.b;
                                    kp6Var3.e = 0.5f;
                                    kp6Var3.f = 0.5f;
                                    qg6Var.f = vg6Var.I.a(lh3Var2);
                                }
                                vg6Var.r0.add(qg6Var);
                                vg6Var.s0.k(qg6Var.a, qg6Var);
                            }
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        vg6Var.I.h(((wii) a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), f5));
                    } else {
                        z77 z77Var = vg6Var.M0;
                        if (z77Var == null) {
                            Location location2 = new Location("network");
                            vg6Var.D0 = location2;
                            ypb ypbVar2 = vg6Var.L0;
                            if (ypbVar2 != null) {
                                lyb lybVar2 = ypbVar2.geo_point;
                                vg6Var.I.h(((wii) a.j()).newCameraUpdateLatLngZoom(new jn5(lybVar2.lat, lybVar2._long), f5));
                                vg6Var.D0.setLatitude(vg6Var.L0.geo_point.lat);
                                vg6Var.D0.setLongitude(vg6Var.L0.geo_point._long);
                                vg6Var.D0.setAccuracy(vg6Var.L0.geo_point.accuracy_radius);
                                vg6Var.T.L(vg6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                vg6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (z77Var.Q3()) {
                            qg6 j0 = vg6Var.j0(vg6Var.M0.k);
                            if (!vg6Var.x0()) {
                                vg6Var.I.h(((wii) a.j()).newCameraUpdateLatLngZoom(j0.e.a(), f5));
                            }
                        } else {
                            double latitude = vg6Var.D0.getLatitude();
                            double longitude = vg6Var.D0.getLongitude();
                            jn5 jn5Var = new jn5(latitude, longitude);
                            try {
                                p55 p55Var2 = vg6Var.I;
                                lh3 lh3Var3 = (lh3) ((wii) a.j()).onCreateMarkerOptions();
                                ((kp6) lh3Var3.b).a = new LatLng(latitude, longitude);
                                ((kp6) lh3Var3.b).d = n3h.b(R.drawable.map_pin2);
                                p55Var2.a(lh3Var3);
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                            vg6Var.I.h(((wii) a.j()).newCameraUpdateLatLngZoom(jn5Var, f5));
                            vg6Var.q0 = false;
                            vg6Var.x0();
                        }
                    }
                    vg6Var.I.g().E();
                    vg6Var.I.g().F();
                    vg6Var.I.g().D();
                    vg6Var.I.l(new gg6(vg6Var, (byte) 7));
                    vg6Var.I.m(new zw1((byte) 10));
                    p55 p55Var3 = vg6Var.I;
                    hg6 hg6Var = new hg6(vg6Var, b4);
                    nw3 nw3Var = p55Var3.a;
                    dz4 dz4Var = new dz4(hg6Var, b4);
                    nw3Var.getClass();
                    try {
                        mjh mjhVar = (mjh) nw3Var.b;
                        nig nigVar = new nig(dz4Var, (short) 0);
                        Parcel R = mjhVar.R();
                        hug.c(R, nigVar);
                        mjhVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                vg6Var.C0 = location;
                                vg6Var.M0(location);
                                vg6Var.S0();
                                vg6Var.T0();
                                if (vg6Var.m0 && vg6Var.getParentActivity() != null) {
                                    vg6Var.m0 = false;
                                    vg6Var.n0();
                                }
                                imageView = vg6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = vg6Var.getLocationController().h(vg6Var.p0)) != null && (i = h.f) > 0) {
                                    vg6Var.o0(i);
                                }
                            }
                        }
                        vg6Var.C0 = location;
                        vg6Var.M0(location);
                        vg6Var.S0();
                        vg6Var.T0();
                        if (vg6Var.m0) {
                            vg6Var.m0 = false;
                            vg6Var.n0();
                        }
                        imageView = vg6Var.c;
                        if (imageView != null) {
                            vg6Var.o0(i);
                        }
                    } catch (RemoteException e3) {
                        scg.j(e3);
                        return;
                    }
                }
                pm.h3(new hg6(vg6Var, b2));
                break;
            case 10:
                ol3 ol3Var = (ol3) obj2;
                int i3 = ((zj0) obj).a;
                pm.h3(new mj6((Object) ol3Var, (Object) (i3 != 0 ? wj0.i(i3) : null), (byte) 8));
                break;
            case 11:
                ((sdb) obj2).q0((Integer) obj);
                break;
            case 12:
                rh0 rh0Var = (rh0) obj2;
                if (((zj0) obj).a == 0) {
                    pm.h3(rh0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.o7;
                ((ArrayList) obj2).add((s8d) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                s8d s8dVar2 = (s8d) obj;
                RectF rectF2 = ProfileActivity.o7;
                for (int i4 = 0; i4 < profileActivity.y2.participants.participants.size(); i4++) {
                    if (profileActivity.y2.participants.participants.get(i4).user_id == s8dVar2.id) {
                        profileActivity.y2.participants.participants.remove(i4);
                        profileActivity.w4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.W((View) obj).a;
                if (view instanceof g29) {
                    g29 g29Var = (g29) view;
                    g29Var.setChecked(g29Var.d == oia.x1);
                    g29Var.b();
                    break;
                }
                break;
            case 16:
                t8a t8aVar = (t8a) obj2;
                if (((zj0) obj).a == 0) {
                    pm.h3(new m8a(t8aVar, b3));
                    break;
                }
                break;
            default:
                rjf rjfVar = (rjf) obj2;
                int i5 = ((zj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : wj0.i(i5);
                qe4.b("StarsController.buy onResult " + z2 + " " + i6);
                pm.h3(new pv6((Object) rjfVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
