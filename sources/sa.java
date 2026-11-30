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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sa(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        smc smcVar;
        id idVar;
        int[] iArr;
        byte b = 3;
        switch (this.a) {
            case 0:
                hl.d3(new jc7((fb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                ph1 ph1Var = (ph1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                oh1 oh1Var = (oh1) view;
                ph1Var.b.getClass();
                r4 = RecyclerView.S(view) == ph1Var.e;
                oh1Var.s = r4;
                if (!z) {
                    oh1Var.w.f(r4, true);
                }
                oh1Var.invalidate();
                break;
            case 2:
                cv1 cv1Var = (cv1) this.c;
                boolean z2 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof fc2) {
                    fc2 fc2Var = (fc2) view2;
                    if (fc2Var.W6 && fc2Var.Y6) {
                        r4 = true;
                    }
                    if (r4 != z2 && cv1Var.c8()) {
                        fc2Var.W6 = z2;
                        fc2Var.Y6 = cv1Var.c8();
                        fc2Var.F6 = true;
                        fc2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof fl1) {
                    ((fl1) view2).f0 = z2;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z3 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((tob) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                t98 t98Var = (t98) this.c;
                boolean z4 = this.b;
                z88 z88Var = t98Var.S0;
                j63 j63Var = t98Var.r0;
                new e31(z88Var, j63Var).o(z4 ? d31.h : d31.e, j63Var).j();
                break;
            case 5:
                ru8 ru8Var = (ru8) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = ru8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    e31.b0(profileActivity).o(z5 ? d31.h : d31.e, null).j();
                    break;
                }
                break;
            case 6:
                qsa qsaVar = (qsa) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    e31.b0(qsaVar).Q(R.raw.ic_delete, 36, xd6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                e1b e1bVar = (e1b) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    kba.B(e1bVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                tmc tmcVar = (tmc) this.c;
                boolean z6 = this.b;
                View view4 = (View) obj;
                tmcVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof rmc) {
                    rmc rmcVar = (rmc) view4;
                    if (z6 && (smcVar = tmcVar.E) != null && smcVar.z(S)) {
                        r4 = true;
                    }
                    rmcVar.setReordering(r4);
                    break;
                }
                break;
            case 9:
                ngc ngcVar = (ngc) this.c;
                boolean z7 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    ngcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = hl.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        ngcVar.a(null);
                        break;
                    } else {
                        if (z7) {
                            idVar = new id(3, new j63(), activity);
                            idVar.q(200L);
                        } else {
                            idVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        j52 j52Var = new j52(z7, (Object) idVar, (Object) ngcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (h1d.b == null || !TextUtils.equals(h1d.a, str)) {
                            int[] iArr2 = new int[1];
                            ef7 s1 = ef7.s1(wec.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
                            String str2 = s1.l4.D2.f;
                            Object c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            e1d e1dVar = new e1d(s1, userArr, latitude, longitude, iArr2, connectionsManager, j52Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new in0((Object) iArr2, (Object) s1, (Object) userArr, (Object) e1dVar, (Object) j52Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                e1dVar.run();
                            }
                            r3 = new uyc(iArr, connectionsManager, (byte) 4);
                        } else {
                            j52Var.a(h1d.b);
                        }
                        if (z7 && r3 != null) {
                            idVar.setOnCancelListener(new cs0(r3, (byte) 13));
                            break;
                        }
                    }
                }
                break;
            case 10:
                sa saVar = (sa) this.c;
                boolean z8 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    saVar.a(null);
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
                                            int i = xrb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, xrb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = xd6.M0(2131749293, null);
                                            alertDialog$Builder.j(xd6.M0(2131751117, null), new qg(context, b));
                                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final ngc[] ngcVarArr = {saVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: f1d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                ngc[] ngcVarArr2 = ngcVarArr;
                                                ngc ngcVar2 = ngcVarArr2[0];
                                                if (ngcVar2 != null) {
                                                    ngcVar2.a(location3);
                                                    ngcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        ed4.g(e2, true);
                                        saVar.a(null);
                                        return;
                                    }
                                }
                            }
                            saVar.a(location2);
                            break;
                        }
                    }
                    if (location2 == null) {
                        if (locationManager.isProviderEnabled("gps")) {
                        }
                    }
                    saVar.a(location2);
                }
            default:
                x1d x1dVar = (x1d) this.c;
                x1dVar.getMessagesController().m((String) obj, this.b);
                x1dVar.a.g3.O(true);
                break;
        }
    }
}
