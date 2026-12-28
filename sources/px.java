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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ px(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // ov2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        xo6 xo6Var;
        ImageView imageView;
        dk6 h;
        int i;
        byte b = this.a;
        byte b2 = 5;
        Location location = null;
        byte b3 = 6;
        byte b4 = 1;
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
                ny0 ny0Var = (ny0) obj2;
                Float f2 = (Float) obj;
                ny0Var.I.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(h63.f);
                    duration.addUpdateListener(new lx0(ny0Var, (byte) 1));
                    duration.addListener(new g0(ny0Var, (byte) 28));
                    duration.start();
                    break;
                }
                break;
            case 2:
                n41 n41Var = (n41) obj2;
                Float f3 = (Float) obj;
                k31 k31Var = n41Var.q;
                if (k31Var != null) {
                    if (!n41Var.e.top) {
                        k31Var.b(r14.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((dc9) obj2).d((List) obj);
                break;
            case 4:
                p22 p22Var = ((v22) obj2).g3;
                if (p22Var != null) {
                    p22Var.K0(obj);
                    break;
                }
                break;
            case 5:
                p32 p32Var = (p32) obj2;
                Float f4 = (Float) obj;
                p32Var.W.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(h63.f);
                    duration2.addUpdateListener(new ht1(p32Var, b2));
                    duration2.addListener(new sz0(p32Var, (byte) 17));
                    duration2.start();
                    p32Var.e0();
                    break;
                }
                break;
            case 6:
                qzc qzcVar = (qzc) obj;
                uh2 uh2Var = ((mh2) obj2).b;
                oh2 I0 = uh2Var.I0();
                ArrayList arrayList = uh2Var.I;
                xo6 xo6Var2 = uh2Var.P;
                ArrayList arrayList2 = (xo6Var2 == null || xo6Var2.m() == 0) ? arrayList : uh2Var.K;
                if (xo6Var2 != null) {
                    int m = xo6Var2.m();
                    xo6Var = xo6Var2;
                    break;
                }
                xo6Var = uh2Var.N;
                if (xo6Var.f(qzcVar.id) == null) {
                    if (pe2.T(uh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = uh2Var.getUserConfig().e();
                        tic ticVar = new tic();
                        tL_channelParticipant.peer = ticVar;
                        ticVar.user_id = qzcVar.id;
                        tL_channelParticipant.date = uh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        xo6Var.k(qzcVar.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = qzcVar.id;
                        tL_chatParticipant.inviter_id = uh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        xo6Var.k(qzcVar.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new ua((byte) 26));
                }
                uh2Var.L0(I0);
                break;
            case 7:
                cz czVar = (cz) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (czVar.a) {
                    case 6:
                        rk8 rk8Var = (rk8) czVar.d;
                        rk8Var.s0(false);
                        nf8 nf8Var = rk8Var.A1;
                        nf8Var.h(intValue, true);
                        nf8Var.g();
                        rk8Var.setNewColor(intValue);
                        g56 g56Var = rk8Var.l1;
                        g56Var.setSelectedColorIndex(nf8Var.d());
                        g56Var.getAdapter().f();
                        break;
                    default:
                        bjb bjbVar = (bjb) czVar.d;
                        bjbVar.C0(false);
                        nf8 nf8Var2 = (nf8) czVar.c;
                        nf8Var2.h(intValue, true);
                        nf8Var2.g();
                        bjbVar.setNewColor(intValue);
                        j58 j58Var = bjbVar.c1;
                        j58Var.setSelectedColorIndex(nf8Var2.d());
                        j58Var.getAdapter().f();
                        break;
                }
            case 8:
                ((kn3) obj2).V.b5(((Float) obj).floatValue());
                break;
            case 9:
                qj6 qj6Var = (qj6) obj2;
                qj6Var.I = (j85) obj;
                int i2 = nm.B(qj6Var.getThemedColor(aje.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    qj6Var.l0 = true;
                    qj6Var.I.i(((q7i) a.j()).loadRawResourceStyle(a.b, i2));
                }
                qj6Var.I.n(nm.M(70.0f), 0, nm.M(70.0f), qj6Var.w0());
                if (qj6Var.I != null) {
                    ((u6a) ((un2) qj6Var.K).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new ja6(qj6Var, b3)).start();
                    boolean z = qj6Var.X0;
                    j85 j85Var = qj6Var.I;
                    float f5 = z ? j85Var.f() + 4.0f : j85Var.e() - 4.0f;
                    jub jubVar = qj6Var.K0;
                    if (jubVar != null) {
                        t0c t0cVar = jubVar.geo_point;
                        double d = t0cVar.lat;
                        double d2 = t0cVar._long;
                        lj6 lj6Var = new lj6();
                        if (fj3.D(qj6Var.p0)) {
                            lj6Var.c = qj6Var.getMessagesController().b2(Long.valueOf(qj6Var.p0));
                        } else {
                            lj6Var.d = qj6Var.getMessagesController().O0(Long.valueOf(-qj6Var.p0));
                        }
                        lj6Var.a = qj6Var.p0;
                        qj6Var.P0(lj6Var);
                        try {
                            bf3 bf3Var = (bf3) ((q7i) a.j()).onCreateMarkerOptions();
                            ((yr6) bf3Var.b).a = new LatLng(d, d2);
                            Bitmap q0 = qj6Var.q0(lj6Var);
                            if (q0 != null) {
                                ((yr6) bf3Var.b).d = zrg.a(q0);
                                yr6 yr6Var = (yr6) bf3Var.b;
                                yr6Var.e = 0.5f;
                                yr6Var.f = 0.8010882f;
                                lj6Var.e = qj6Var.I.a(bf3Var);
                                if (!n6f.D(lj6Var.c)) {
                                    bf3 bf3Var2 = (bf3) ((q7i) a.j()).onCreateMarkerOptions();
                                    ((yr6) bf3Var2.b).a = new LatLng(d, d2);
                                    yr6 yr6Var2 = (yr6) bf3Var2.b;
                                    yr6Var2.r = true;
                                    yr6Var2.d = zrg.b(R.drawable.map_pin_circle);
                                    yr6 yr6Var3 = (yr6) bf3Var2.b;
                                    yr6Var3.e = 0.5f;
                                    yr6Var3.f = 0.5f;
                                    lj6Var.f = qj6Var.I.a(bf3Var2);
                                }
                                qj6Var.r0.add(lj6Var);
                                qj6Var.s0.k(lj6Var.a, lj6Var);
                            }
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        qj6Var.I.h(((q7i) a.j()).newCameraUpdateLatLngZoom(lj6Var.e.a(), f5));
                    } else {
                        xa7 xa7Var = qj6Var.M0;
                        if (xa7Var == null) {
                            Location location2 = new Location("network");
                            qj6Var.D0 = location2;
                            jub jubVar2 = qj6Var.L0;
                            if (jubVar2 != null) {
                                t0c t0cVar2 = jubVar2.geo_point;
                                qj6Var.I.h(((q7i) a.j()).newCameraUpdateLatLngZoom(new nq5(t0cVar2.lat, t0cVar2._long), f5));
                                qj6Var.D0.setLatitude(qj6Var.L0.geo_point.lat);
                                qj6Var.D0.setLongitude(qj6Var.L0.geo_point._long);
                                qj6Var.D0.setAccuracy(qj6Var.L0.geo_point.accuracy_radius);
                                qj6Var.T.L(qj6Var.D0);
                            } else {
                                location2.setLatitude(20.659322d);
                                qj6Var.D0.setLongitude(-11.40625d);
                            }
                        } else if (xa7Var.P3()) {
                            lj6 k0 = qj6Var.k0(qj6Var.M0.k);
                            if (!qj6Var.y0()) {
                                qj6Var.I.h(((q7i) a.j()).newCameraUpdateLatLngZoom(k0.e.a(), f5));
                            }
                        } else {
                            double latitude = qj6Var.D0.getLatitude();
                            double longitude = qj6Var.D0.getLongitude();
                            nq5 nq5Var = new nq5(latitude, longitude);
                            try {
                                j85 j85Var2 = qj6Var.I;
                                bf3 bf3Var3 = (bf3) ((q7i) a.j()).onCreateMarkerOptions();
                                ((yr6) bf3Var3.b).a = new LatLng(latitude, longitude);
                                ((yr6) bf3Var3.b).d = zrg.b(R.drawable.map_pin2);
                                j85Var2.a(bf3Var3);
                            } catch (Exception e2) {
                                tg4.g(e2, true);
                            }
                            qj6Var.I.h(((q7i) a.j()).newCameraUpdateLatLngZoom(nq5Var, f5));
                            qj6Var.q0 = false;
                            qj6Var.y0();
                        }
                    }
                    qj6Var.I.g().A0();
                    qj6Var.I.g().B0();
                    qj6Var.I.g().z0();
                    qj6Var.I.l(new zi6(qj6Var, (byte) 7));
                    qj6Var.I.m(new zx1((byte) 10));
                    j85 j85Var3 = qj6Var.I;
                    aj6 aj6Var = new aj6(qj6Var, b3);
                    jf4 jf4Var = j85Var3.a;
                    s15 s15Var = new s15(aj6Var, b3);
                    jf4Var.getClass();
                    try {
                        e8h e8hVar = (e8h) jf4Var.b;
                        d7g d7gVar = new d7g(s15Var, (short) 0);
                        Parcel R = e8hVar.R();
                        yig.c(R, d7gVar);
                        e8hVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                qj6Var.C0 = location;
                                qj6Var.M0(location);
                                qj6Var.S0();
                                qj6Var.T0();
                                if (qj6Var.m0 && qj6Var.getParentActivity() != null) {
                                    qj6Var.m0 = false;
                                    qj6Var.o0();
                                }
                                imageView = qj6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = qj6Var.getLocationController().h(qj6Var.p0)) != null && (i = h.f) > 0) {
                                    qj6Var.p0(i);
                                }
                            }
                        }
                        qj6Var.C0 = location;
                        qj6Var.M0(location);
                        qj6Var.S0();
                        qj6Var.T0();
                        if (qj6Var.m0) {
                            qj6Var.m0 = false;
                            qj6Var.o0();
                        }
                        imageView = qj6Var.c;
                        if (imageView != null) {
                            qj6Var.p0(i);
                        }
                    } catch (RemoteException e3) {
                        i1g.i(e3);
                        return;
                    }
                }
                nm.h3(new aj6(qj6Var, b2));
                break;
            case 10:
                en3 en3Var = (en3) obj2;
                int i3 = ((fk0) obj).a;
                nm.h3(new vm6(en3Var, i3 != 0 ? ck0.i(i3) : null, b3));
                break;
            case 11:
                ((bjb) obj2).q0((Integer) obj);
                break;
            case 12:
                xh0 xh0Var = (xh0) obj2;
                if (((fk0) obj).a == 0) {
                    nm.h3(xh0Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.o7;
                ((ArrayList) obj2).add((qzc) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                qzc qzcVar2 = (qzc) obj;
                RectF rectF2 = ProfileActivity.o7;
                for (int i4 = 0; i4 < profileActivity.y2.participants.participants.size(); i4++) {
                    if (profileActivity.y2.participants.participants.get(i4).user_id == qzcVar2.id) {
                        profileActivity.y2.participants.participants.remove(i4);
                        profileActivity.w4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.W((View) obj).a;
                if (view instanceof w59) {
                    w59 w59Var = (w59) view;
                    w59Var.setChecked(w59Var.d == fna.x1);
                    w59Var.b();
                    break;
                }
                break;
            case 16:
                dda ddaVar = (dda) obj2;
                if (((fk0) obj).a == 0) {
                    nm.h3(new uca(ddaVar, b4));
                    break;
                }
                break;
            default:
                w7f w7fVar = (w7f) obj2;
                int i5 = ((fk0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : ck0.i(i5);
                tg4.b("StarsController.buy onResult " + z2 + " " + i6);
                nm.h3(new dy6((Object) w7fVar, z2, (Object) i6, (byte) 27));
                break;
        }
    }
}
