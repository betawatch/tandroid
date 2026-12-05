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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements fkc {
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
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        kqc kqcVar;
        qd qdVar;
        int[] iArr;
        byte b = 3;
        switch (this.a) {
            case 0:
                pl.e3(new re7((fb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                oi1 oi1Var = (oi1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                ni1 ni1Var = (ni1) view;
                oi1Var.b.getClass();
                r4 = RecyclerView.S(view) == oi1Var.e;
                ni1Var.s = r4;
                if (!z) {
                    ni1Var.w.f(r4, true);
                }
                ni1Var.invalidate();
                break;
            case 2:
                bw1 bw1Var = (bw1) this.c;
                boolean z2 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof ld2) {
                    ld2 ld2Var = (ld2) view2;
                    if (ld2Var.Z6 && ld2Var.b7) {
                        r4 = true;
                    }
                    if (r4 != z2 && bw1Var.d8()) {
                        ld2Var.Z6 = z2;
                        ld2Var.b7 = bw1Var.d8();
                        ld2Var.I6 = true;
                        ld2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof em1) {
                    ((em1) view2).f0 = z2;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z3 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((hsb) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                wc8 wc8Var = (wc8) this.c;
                boolean z4 = this.b;
                dc8 dc8Var = wc8Var.W0;
                w73 w73Var = wc8Var.v0;
                new c41(dc8Var, w73Var).o(z4 ? b41.h : b41.e, w73Var).j();
                break;
            case 5:
                sx8 sx8Var = (sx8) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = sx8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    c41.b0(profileActivity).o(z5 ? b41.h : b41.e, null).j();
                    break;
                }
                break;
            case 6:
                bwa bwaVar = (bwa) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    c41.b0(bwaVar).Q(R.raw.ic_delete, 36, ag6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                o4b o4bVar = (o4b) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    kea.B(o4bVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                lqc lqcVar = (lqc) this.c;
                boolean z6 = this.b;
                View view4 = (View) obj;
                lqcVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof jqc) {
                    jqc jqcVar = (jqc) view4;
                    if (z6 && (kqcVar = lqcVar.E) != null && kqcVar.z(S)) {
                        r4 = true;
                    }
                    jqcVar.setReordering(r4);
                    break;
                }
                break;
            case 9:
                fkc fkcVar = (fkc) this.c;
                boolean z7 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    fkcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = pl.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        fkcVar.a(null);
                        break;
                    } else {
                        if (z7) {
                            qdVar = new qd(3, new w73(), activity);
                            qdVar.q(200L);
                        } else {
                            qdVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        o62 o62Var = new o62(z7, (Object) qdVar, (Object) fkcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (z4d.b == null || !TextUtils.equals(z4d.a, str)) {
                            int[] iArr2 = new int[1];
                            kh7 s1 = kh7.s1(nic.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
                            String str2 = s1.n4.F2.f;
                            Object c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            w4d w4dVar = new w4d(s1, userArr, latitude, longitude, iArr2, connectionsManager, o62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new go0((Object) iArr2, (Object) s1, (Object) userArr, (Object) w4dVar, (Object) o62Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                w4dVar.run();
                            }
                            r3 = new ixc(iArr, connectionsManager, (byte) 16);
                        } else {
                            o62Var.a(z4d.b);
                        }
                        if (z7 && r3 != null) {
                            qdVar.setOnCancelListener(new bt0(r3, (byte) 14));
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
                                            int i = lvb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, lvb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = ag6.M0(2131749293, null);
                                            alertDialog$Builder.j(ag6.M0(2131751117, null), new yg(context, b));
                                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            ef4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final fkc[] fkcVarArr = {saVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: x4d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                fkc[] fkcVarArr2 = fkcVarArr;
                                                fkc fkcVar2 = fkcVarArr2[0];
                                                if (fkcVar2 != null) {
                                                    fkcVar2.a(location3);
                                                    fkcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        ef4.g(e2, true);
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
                p5d p5dVar = (p5d) this.c;
                p5dVar.getMessagesController().m((String) obj, this.b);
                p5dVar.a.g3.O(true);
                break;
        }
    }
}
