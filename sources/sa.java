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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements qic {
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
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        uoc uocVar;
        pd pdVar;
        int[] iArr;
        qzc qzcVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                ol.d3(new de7((fb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                oi1 oi1Var = (oi1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                ni1 ni1Var = (ni1) view;
                oi1Var.b.getClass();
                boolean z2 = RecyclerView.S(view) == oi1Var.e;
                ni1Var.s = z2;
                if (!z) {
                    ni1Var.w.f(z2, true);
                }
                ni1Var.invalidate();
                break;
            case 2:
                bw1 bw1Var = (bw1) this.c;
                boolean z3 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof ld2) {
                    ld2 ld2Var = (ld2) view2;
                    if ((ld2Var.Z6 && ld2Var.b7) != z3 && bw1Var.d8()) {
                        ld2Var.Z6 = z3;
                        ld2Var.b7 = bw1Var.d8();
                        ld2Var.I6 = true;
                        ld2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof em1) {
                    ((em1) view2).f0 = z3;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z4 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((uqb) view3).setChecked(!z4);
                    break;
                }
                break;
            case 4:
                ob8 ob8Var = (ob8) this.c;
                boolean z5 = this.b;
                ta8 ta8Var = ob8Var.W0;
                w73 w73Var = ob8Var.v0;
                new b41(ta8Var, w73Var).o(z5 ? a41.h : a41.e, w73Var).j();
                break;
            case 5:
                mw8 mw8Var = (mw8) this.c;
                boolean z6 = this.b;
                ProfileActivity profileActivity = mw8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    b41.b0(profileActivity).o(z6 ? a41.h : a41.e, null).j();
                    break;
                }
                break;
            case 6:
                oua ouaVar = (oua) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    b41.b0(ouaVar).Q(R.raw.ic_delete, 36, pf6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                c3b c3bVar = (c3b) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    dda.B(c3bVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                voc vocVar = (voc) this.c;
                boolean z7 = this.b;
                View view4 = (View) obj;
                vocVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof toc) {
                    ((toc) view4).setReordering(z7 && (uocVar = vocVar.E) != null && uocVar.B(S));
                    break;
                }
                break;
            case 9:
                qic qicVar = (qic) this.c;
                boolean z8 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    qicVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = ol.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        qicVar.a(null);
                        break;
                    } else {
                        if (z8) {
                            pdVar = new pd(3, new w73(), activity);
                            pdVar.q(200L);
                        } else {
                            pdVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        byte b2 = 5;
                        o62 o62Var = new o62(z8, pdVar, qicVar, b2);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(1000.0d * longitude) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (k3d.b == null || !TextUtils.equals(k3d.a, str)) {
                            int[] iArr2 = new int[1];
                            zg7 s1 = zg7.s1(ygc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                            String str2 = s1.l4.D2.f;
                            TLObject c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            h3d h3dVar = new h3d(s1, userArr, latitude, longitude, iArr2, connectionsManager, o62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                fo0 fo0Var = new fo0((Object) iArr2, (Object) s1, (Object) userArr, (Object) h3dVar, (Object) o62Var, (byte) 20);
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, fo0Var);
                            } else {
                                iArr = iArr2;
                                h3dVar.run();
                            }
                            qzcVar = new qzc(iArr, connectionsManager, b2);
                        } else {
                            o62Var.a(k3d.b);
                            qzcVar = null;
                        }
                        if (z8 && qzcVar != null) {
                            pdVar.setOnCancelListener(new at0(qzcVar, (byte) 14));
                            break;
                        }
                    }
                }
                break;
            case 10:
                sa saVar = (sa) this.c;
                boolean z9 = this.b;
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
                            if (location2 == null && z9) {
                                if (locationManager.isProviderEnabled("gps")) {
                                    Context context = LaunchActivity.H1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i = xtb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, xtb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = pf6.M0(2131749293, null);
                                            alertDialog$Builder.j(pf6.M0(2131751117, null), new xg(context, b));
                                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final qic[] qicVarArr = {saVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: i3d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                qic[] qicVarArr2 = qicVarArr;
                                                qic qicVar2 = qicVarArr2[0];
                                                if (qicVar2 != null) {
                                                    qicVar2.a(location3);
                                                    qicVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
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
                a4d a4dVar = (a4d) this.c;
                a4dVar.getMessagesController().m((String) obj, this.b);
                a4dVar.a.g3.O(true);
                break;
        }
    }
}
