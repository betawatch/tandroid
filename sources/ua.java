// default package

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarTimeZone;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ua(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        rqc rqcVar;
        wd wdVar;
        int[] iArr;
        byte b = 3;
        switch (this.a) {
            case 0:
                ul.e3(new we7((hb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                ui1 ui1Var = (ui1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                ti1 ti1Var = (ti1) view;
                ui1Var.b.getClass();
                r4 = RecyclerView.S(view) == ui1Var.e;
                ti1Var.s = r4;
                if (!z) {
                    ti1Var.w.f(r4, true);
                }
                ti1Var.invalidate();
                break;
            case 2:
                gw1 gw1Var = (gw1) this.c;
                boolean z2 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof qd2) {
                    qd2 qd2Var = (qd2) view2;
                    if (qd2Var.Y6 && qd2Var.a7) {
                        r4 = true;
                    }
                    if (r4 != z2 && gw1Var.d8()) {
                        qd2Var.Y6 = z2;
                        qd2Var.a7 = gw1Var.d8();
                        qd2Var.H6 = true;
                        qd2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof km1) {
                    ((km1) view2).e0 = z2;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z3 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((osb) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                dd8 dd8Var = (dd8) this.c;
                boolean z4 = this.b;
                kc8 kc8Var = dd8Var.C0;
                b83 b83Var = dd8Var.b0;
                new h41(kc8Var, b83Var).o(z4 ? g41.h : g41.e, b83Var).j();
                break;
            case 5:
                cy8 cy8Var = (cy8) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = cy8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    h41.b0(profileActivity).o(z5 ? g41.h : g41.e, null).j();
                    break;
                }
                break;
            case 6:
                jwa jwaVar = (jwa) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    h41.b0(jwaVar).Q(R.raw.ic_delete, 36, fg6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                x4b x4bVar = (x4b) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    vea.B(x4bVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                sqc sqcVar = (sqc) this.c;
                boolean z6 = this.b;
                View view4 = (View) obj;
                sqcVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof qqc) {
                    qqc qqcVar = (qqc) view4;
                    if (z6 && (rqcVar = sqcVar.E) != null && rqcVar.v(S)) {
                        r4 = true;
                    }
                    qqcVar.setReordering(r4);
                    break;
                }
                break;
            case 9:
                mkc mkcVar = (mkc) this.c;
                boolean z7 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    mkcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = ul.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        mkcVar.a(null);
                        break;
                    } else {
                        if (z7) {
                            wdVar = new wd(3, new b83(), activity);
                            wdVar.t(200L);
                        } else {
                            wdVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        t62 t62Var = new t62(z7, (Object) wdVar, (Object) mkcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (g5d.b == null || !TextUtils.equals(g5d.a, str)) {
                            int[] iArr2 = new int[1];
                            qh7 s1 = qh7.s1(uic.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
                            String str2 = s1.n4.F2.f;
                            Object c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            d5d d5dVar = new d5d(s1, userArr, latitude, longitude, iArr2, connectionsManager, t62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new lo0((Object) iArr2, (Object) s1, (Object) userArr, (Object) d5dVar, (Object) t62Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                d5dVar.run();
                            }
                            r3 = new pxc(iArr, connectionsManager, (byte) 16);
                        } else {
                            t62Var.a(g5d.b);
                        }
                        if (z7 && r3 != null) {
                            wdVar.setOnCancelListener(new gt0(r3, (byte) 14));
                            break;
                        }
                    }
                }
                break;
            case 10:
                ua uaVar = (ua) this.c;
                boolean z8 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    uaVar.a(null);
                    break;
                } else {
                    final LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    List<String> providers = locationManager.getProviders(true);
                    Location location2 = null;
                    for (int size = providers.size() - 1; size >= 0; size--) {
                        location2 = locationManager.getLastKnownLocation(providers.get(size));
                        if (location2 != null) {
                            if (location2 == null && z8) {
                                if (locationManager.isProviderEnabled("gps")) {
                                    Context context = LaunchActivity.H1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i = svb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, svb.x0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = fg6.M0(2131749294, null);
                                            alertDialog$Builder.j(fg6.M0(2131751118, null), new eh(context, b));
                                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final mkc[] mkcVarArr = {uaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: e5d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                mkc[] mkcVarArr2 = mkcVarArr;
                                                mkc mkcVar2 = mkcVarArr2[0];
                                                if (mkcVar2 != null) {
                                                    mkcVar2.a(location3);
                                                    mkcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        if4.g(e2, true);
                                        uaVar.a(null);
                                        return;
                                    }
                                }
                            }
                            uaVar.a(location2);
                            break;
                        }
                    }
                    if (location2 == null) {
                        if (locationManager.isProviderEnabled("gps")) {
                        }
                    }
                    uaVar.a(location2);
                }
            default:
                w5d w5dVar = (w5d) this.c;
                w5dVar.getMessagesController().m((String) obj, this.b);
                w5dVar.a.h3.O(true);
                break;
        }
    }
}
