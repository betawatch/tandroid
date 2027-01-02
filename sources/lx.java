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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046f, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // dt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        xj6 xj6Var;
        ImageView imageView;
        cf6 h;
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
                xx0 xx0Var = (xx0) obj2;
                Float f2 = (Float) obj;
                xx0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(q33.f);
                    duration.addUpdateListener(new ww0(xx0Var, (byte) 1));
                    duration.addListener(new g0(xx0Var, (byte) 28));
                    duration.start();
                    break;
                }
                break;
            case 2:
                w31 w31Var = (w31) obj2;
                Float f3 = (Float) obj;
                u21 u21Var = w31Var.q;
                if (u21Var != null) {
                    if (!w31Var.e.top) {
                        u21Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((w49) obj2).d((List) obj);
                break;
            case 4:
                z02 z02Var = ((f12) obj2).g3;
                if (z02Var != null) {
                    z02Var.k1(obj);
                    break;
                }
                break;
            case 5:
                z12 z12Var = (z12) obj2;
                Float f4 = (Float) obj;
                z12Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(q33.f);
                    duration2.addUpdateListener(new ds1(z12Var, b2));
                    duration2.addListener(new cz0(z12Var, (byte) 17));
                    duration2.start();
                    z12Var.d0();
                    break;
                }
                break;
            case 6:
                w8d w8dVar = (w8d) obj;
                nf2 nf2Var = ((ff2) obj2).b;
                hf2 I0 = nf2Var.I0();
                ArrayList arrayList = nf2Var.I;
                xj6 xj6Var2 = nf2Var.P;
                ArrayList arrayList2 = (xj6Var2 == null || xj6Var2.m() == 0) ? arrayList : nf2Var.K;
                if (xj6Var2 != null) {
                    int m = xj6Var2.m();
                    xj6Var = xj6Var2;
                    break;
                }
                xj6Var = nf2Var.N;
                if (xj6Var.f(w8dVar.id) == null) {
                    if (lc2.T(nf2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = nf2Var.getUserConfig().e();
                        umc umcVar = new umc();
                        tL_channelParticipant.peer = umcVar;
                        umcVar.user_id = w8dVar.id;
                        tL_channelParticipant.date = nf2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        xj6Var.k(w8dVar.id, tL_channelParticipant);
                    } else {
                        rnb rnbVar = new rnb();
                        rnbVar.user_id = w8dVar.id;
                        rnbVar.inviter_id = nf2Var.getUserConfig().e();
                        arrayList2.add(0, rnbVar);
                        xj6Var.k(w8dVar.id, rnbVar);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new wa((byte) 26));
                }
                nf2Var.L0(I0);
                break;
            case 7:
                xy xyVar = (xy) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (xyVar.a) {
                    case 8:
                        ue8 ue8Var = (ue8) xyVar.d;
                        ue8Var.s0(false);
                        r98 r98Var = ue8Var.A1;
                        r98Var.h(intValue, true);
                        r98Var.g();
                        ue8Var.setNewColor(intValue);
                        uz5 uz5Var = ue8Var.l1;
                        uz5Var.setSelectedColorIndex(r98Var.d());
                        uz5Var.getAdapter().f();
                        break;
                    default:
                        j8b j8bVar = (j8b) xyVar.d;
                        j8bVar.C0(false);
                        r98 r98Var2 = (r98) xyVar.c;
                        r98Var2.h(intValue, true);
                        r98Var2.g();
                        j8bVar.setNewColor(intValue);
                        b08 b08Var = j8bVar.c1;
                        b08Var.setSelectedColorIndex(r98Var2.d());
                        b08Var.getAdapter().f();
                        break;
                }
            case 8:
                ((ok3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                qe6 qe6Var = (qe6) obj2;
                qe6Var.I = (t35) obj;
                int i2 = pm.B(qe6Var.getThemedColor(eve.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    qe6Var.l0 = true;
                    qe6Var.I.i(((qii) a.j()).loadRawResourceStyle(a.b, i2));
                }
                qe6Var.I.n(pm.M(70.0f), 0, pm.M(70.0f), qe6Var.w0());
                if (qe6Var.I != null) {
                    byte b4 = 6;
                    ((ey9) ((ll2) qe6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new x46(qe6Var, b4)).start();
                    boolean z = qe6Var.X0;
                    t35 t35Var = qe6Var.I;
                    float f5 = z ? t35Var.f() + 4.0f : t35Var.e() - 4.0f;
                    zkb zkbVar = qe6Var.K0;
                    if (zkbVar != null) {
                        dwb dwbVar = zkbVar.geo_point;
                        double d = dwbVar.lat;
                        double d2 = dwbVar._long;
                        le6 le6Var = new le6();
                        if (pth.D(qe6Var.p0)) {
                            le6Var.c = qe6Var.getMessagesController().b2(Long.valueOf(qe6Var.p0));
                        } else {
                            le6Var.d = qe6Var.getMessagesController().O0(Long.valueOf(-qe6Var.p0));
                        }
                        le6Var.a = qe6Var.p0;
                        qe6Var.P0(le6Var);
                        try {
                            ya3 ya3Var = (ya3) ((qii) a.j()).onCreateMarkerOptions();
                            ((en6) ya3Var.b).a = new LatLng(d, d2);
                            Bitmap p0 = qe6Var.p0(le6Var);
                            if (p0 != null) {
                                ((en6) ya3Var.b).d = g3h.a(p0);
                                en6 en6Var = (en6) ya3Var.b;
                                en6Var.e = 0.5f;
                                en6Var.f = 0.8010882f;
                                le6Var.e = qe6Var.I.a(ya3Var);
                                if (!hif.D(le6Var.c)) {
                                    ya3 ya3Var2 = (ya3) ((qii) a.j()).onCreateMarkerOptions();
                                    ((en6) ya3Var2.b).a = new LatLng(d, d2);
                                    en6 en6Var2 = (en6) ya3Var2.b;
                                    en6Var2.r = true;
                                    en6Var2.d = g3h.b(R.drawable.map_pin_circle);
                                    en6 en6Var3 = (en6) ya3Var2.b;
                                    en6Var3.e = 0.5f;
                                    en6Var3.f = 0.5f;
                                    le6Var.f = qe6Var.I.a(ya3Var2);
                                }
                                qe6Var.r0.add(le6Var);
                                qe6Var.s0.k(le6Var.a, le6Var);
                            }
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        qe6Var.I.h(((qii) a.j()).newCameraUpdateLatLngZoom(le6Var.e.a(), f5));
                    } else {
                        n57 n57Var = qe6Var.M0;
                        if (n57Var == null) {
                            Location location2 = new Location("network");
                            qe6Var.D0 = location2;
                            zkb zkbVar2 = qe6Var.L0;
                            if (zkbVar2 != null) {
                                dwb dwbVar2 = zkbVar2.geo_point;
                                qe6Var.I.h(((qii) a.j()).newCameraUpdateLatLngZoom(new ll5(dwbVar2.lat, dwbVar2._long), f5));
                                qe6Var.D0.setLatitude(qe6Var.L0.geo_point.lat);
                                qe6Var.D0.setLongitude(qe6Var.L0.geo_point._long);
                                qe6Var.D0.setAccuracy(qe6Var.L0.geo_point.accuracy_radius);
                                qe6Var.T.L(qe6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                qe6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (n57Var.Q3()) {
                            le6 i0 = qe6Var.i0(qe6Var.M0.k);
                            if (!qe6Var.y0()) {
                                qe6Var.I.h(((qii) a.j()).newCameraUpdateLatLngZoom(i0.e.a(), f5));
                            }
                        } else {
                            double latitude = qe6Var.D0.getLatitude();
                            double longitude = qe6Var.D0.getLongitude();
                            ll5 ll5Var = new ll5(latitude, longitude);
                            try {
                                t35 t35Var2 = qe6Var.I;
                                ya3 ya3Var3 = (ya3) ((qii) a.j()).onCreateMarkerOptions();
                                ((en6) ya3Var3.b).a = new LatLng(latitude, longitude);
                                ((en6) ya3Var3.b).d = g3h.b(R.drawable.map_pin2);
                                t35Var2.a(ya3Var3);
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                            qe6Var.I.h(((qii) a.j()).newCameraUpdateLatLngZoom(ll5Var, f5));
                            qe6Var.q0 = false;
                            qe6Var.y0();
                        }
                    }
                    qe6Var.I.g().j0();
                    qe6Var.I.g().k0();
                    qe6Var.I.g().i0();
                    qe6Var.I.l(new be6(qe6Var, (byte) 7));
                    qe6Var.I.m(new nw1((byte) 10));
                    t35 t35Var3 = qe6Var.I;
                    ce6 ce6Var = new ce6(qe6Var, b4);
                    nf3 nf3Var = t35Var3.a;
                    ix4 ix4Var = new ix4(ce6Var, b4);
                    nf3Var.getClass();
                    try {
                        fjh fjhVar = (fjh) nf3Var.b;
                        hig higVar = new hig(ix4Var, (short) 0);
                        Parcel R = fjhVar.R();
                        aug.c(R, higVar);
                        fjhVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                qe6Var.C0 = location;
                                qe6Var.M0(location);
                                qe6Var.S0();
                                qe6Var.T0();
                                if (qe6Var.m0 && qe6Var.getParentActivity() != null) {
                                    qe6Var.m0 = false;
                                    qe6Var.m0();
                                }
                                imageView = qe6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = qe6Var.getLocationController().h(qe6Var.p0)) != null && (i = h.f) > 0) {
                                    qe6Var.n0(i);
                                }
                            }
                        }
                        qe6Var.C0 = location;
                        qe6Var.M0(location);
                        qe6Var.S0();
                        qe6Var.T0();
                        if (qe6Var.m0) {
                            qe6Var.m0 = false;
                            qe6Var.m0();
                        }
                        imageView = qe6Var.c;
                        if (imageView != null) {
                            qe6Var.n0(i);
                        }
                    } catch (RemoteException e3) {
                        tag.k(e3);
                        return;
                    }
                }
                pm.h3(new ce6(qe6Var, b2));
                break;
            case 10:
                ik3 ik3Var = (ik3) obj2;
                int i3 = ((yj0) obj).a;
                pm.h3(new hh6((Object) ik3Var, (Object) (i3 != 0 ? vj0.i(i3) : null), (byte) 8));
                break;
            case 11:
                ((j8b) obj2).q0((Integer) obj);
                break;
            case 12:
                qh0 qh0Var = (qh0) obj2;
                if (((yj0) obj).a == 0) {
                    pm.h3(qh0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.o7;
                ((ArrayList) obj2).add((w8d) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                w8d w8dVar2 = (w8d) obj;
                RectF rectF2 = ProfileActivity.o7;
                for (int i4 = 0; i4 < profileActivity.y2.participants.participants.size(); i4++) {
                    if (profileActivity.y2.participants.participants.get(i4).user_id == w8dVar2.id) {
                        profileActivity.y2.participants.participants.remove(i4);
                        profileActivity.w4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.W((View) obj).a;
                if (view instanceof xy8) {
                    xy8 xy8Var = (xy8) view;
                    xy8Var.setChecked(xy8Var.d == yda.x1);
                    xy8Var.b();
                    break;
                }
                break;
            case 16:
                h4a h4aVar = (h4a) obj2;
                if (((yj0) obj).a == 0) {
                    pm.h3(new a4a(h4aVar, b3));
                    break;
                }
                break;
            default:
                qjf qjfVar = (qjf) obj2;
                int i5 = ((yj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : vj0.i(i5);
                xc4.b("StarsController.buy onResult " + z2 + " " + i6);
                pm.h3(new pq6((Object) qjfVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
