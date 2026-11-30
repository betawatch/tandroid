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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ra(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        klc klcVar;
        hd hdVar;
        int[] iArr;
        byte b = 3;
        switch (this.a) {
            case 0:
                gl.d3(new hb7((eb) this.c, (String) obj, this.b, b));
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
                if (view2 instanceof ec2) {
                    ec2 ec2Var = (ec2) view2;
                    if (ec2Var.W6 && ec2Var.Y6) {
                        r4 = true;
                    }
                    if (r4 != z2 && cv1Var.d8()) {
                        ec2Var.W6 = z2;
                        ec2Var.Y6 = cv1Var.d8();
                        ec2Var.F6 = true;
                        ec2Var.forceLayout();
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
                    ((lnb) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                m88 m88Var = (m88) this.c;
                boolean z4 = this.b;
                s78 s78Var = m88Var.M0;
                g63 g63Var = m88Var.l0;
                new e31(s78Var, g63Var).o(z4 ? d31.h : d31.e, g63Var).j();
                break;
            case 5:
                it8 it8Var = (it8) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = it8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    e31.b0(profileActivity).o(z5 ? d31.h : d31.e, null).j();
                    break;
                }
                break;
            case 6:
                ira iraVar = (ira) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    e31.b0(iraVar).Q(R.raw.ic_delete, 36, sc6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                wza wzaVar = (wza) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    eaa.B(wzaVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                llc llcVar = (llc) this.c;
                boolean z6 = this.b;
                View view4 = (View) obj;
                llcVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof jlc) {
                    jlc jlcVar = (jlc) view4;
                    if (z6 && (klcVar = llcVar.E) != null && klcVar.A(S)) {
                        r4 = true;
                    }
                    jlcVar.setReordering(r4);
                    break;
                }
                break;
            case 9:
                gfc gfcVar = (gfc) this.c;
                boolean z7 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    gfcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = gl.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        gfcVar.a(null);
                        break;
                    } else {
                        if (z7) {
                            hdVar = new hd(3, new g63(), activity);
                            hdVar.q(200L);
                        } else {
                            hdVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        k52 k52Var = new k52(z7, (Object) hdVar, (Object) gfcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (rzc.b == null || !TextUtils.equals(rzc.a, str)) {
                            int[] iArr2 = new int[1];
                            ce7 s1 = ce7.s1(pdc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
                            String str2 = s1.l4.C2.f;
                            Object c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            ozc ozcVar = new ozc(s1, userArr, latitude, longitude, iArr2, connectionsManager, k52Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new in0((Object) iArr2, (Object) s1, (Object) userArr, (Object) ozcVar, (Object) k52Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                ozcVar.run();
                            }
                            r3 = new ryc(iArr, connectionsManager);
                        } else {
                            k52Var.a(rzc.b);
                        }
                        if (z7 && r3 != null) {
                            hdVar.setOnCancelListener(new cs0(r3, (byte) 13));
                            break;
                        }
                    }
                }
                break;
            case 10:
                ra raVar = (ra) this.c;
                boolean z8 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    raVar.a(null);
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
                                            int i = pqb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, pqb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = sc6.M0(2131749293, null);
                                            alertDialog$Builder.j(sc6.M0(2131751117, null), new pg(context, b));
                                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final gfc[] gfcVarArr = {raVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: pzc
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                gfc[] gfcVarArr2 = gfcVarArr;
                                                gfc gfcVar2 = gfcVarArr2[0];
                                                if (gfcVar2 != null) {
                                                    gfcVar2.a(location3);
                                                    gfcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        yc4.g(e2, true);
                                        raVar.a(null);
                                        return;
                                    }
                                }
                            }
                            raVar.a(location2);
                            break;
                        }
                    }
                    if (location2 == null) {
                        if (locationManager.isProviderEnabled("gps")) {
                        }
                    }
                    raVar.a(location2);
                }
            default:
                f0d f0dVar = (f0d) this.c;
                f0dVar.getMessagesController().m((String) obj, this.b);
                f0dVar.a.g3.O(true);
                break;
        }
    }
}
