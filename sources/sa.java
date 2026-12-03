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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        qd qdVar;
        int[] iArr;
        qzc qzcVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                pl.e3(new ie7((fb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                pi1 pi1Var = (pi1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                oi1 oi1Var = (oi1) view;
                pi1Var.b.getClass();
                boolean z2 = RecyclerView.S(view) == pi1Var.e;
                oi1Var.s = z2;
                if (!z) {
                    oi1Var.w.f(z2, true);
                }
                oi1Var.invalidate();
                break;
            case 2:
                cw1 cw1Var = (cw1) this.c;
                boolean z3 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof md2) {
                    md2 md2Var = (md2) view2;
                    if ((md2Var.Z6 && md2Var.b7) != z3 && cw1Var.d8()) {
                        md2Var.Z6 = z3;
                        md2Var.b7 = cw1Var.d8();
                        md2Var.I6 = true;
                        md2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof fm1) {
                    ((fm1) view2).f0 = z3;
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
                x73 x73Var = ob8Var.v0;
                new c41(ta8Var, x73Var).o(z5 ? b41.h : b41.e, x73Var).j();
                break;
            case 5:
                mw8 mw8Var = (mw8) this.c;
                boolean z6 = this.b;
                ProfileActivity profileActivity = mw8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    c41.b0(profileActivity).o(z6 ? b41.h : b41.e, null).j();
                    break;
                }
                break;
            case 6:
                oua ouaVar = (oua) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    c41.b0(ouaVar).Q(R.raw.ic_delete, 36, qf6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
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
                        activity = pl.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        qicVar.a(null);
                        break;
                    } else {
                        if (z8) {
                            qdVar = new qd(3, new x73(), activity);
                            qdVar.q(200L);
                        } else {
                            qdVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        byte b2 = 5;
                        p62 p62Var = new p62(z8, qdVar, qicVar, b2);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(1000.0d * longitude) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (k3d.b == null || !TextUtils.equals(k3d.a, str)) {
                            int[] iArr2 = new int[1];
                            ah7 s1 = ah7.s1(ygc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                            String str2 = s1.n4.E2.f;
                            TLObject c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            h3d h3dVar = new h3d(s1, userArr, latitude, longitude, iArr2, connectionsManager, p62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                go0 go0Var = new go0((Object) iArr2, (Object) s1, (Object) userArr, (Object) h3dVar, (Object) p62Var, (byte) 20);
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, go0Var);
                            } else {
                                iArr = iArr2;
                                h3dVar.run();
                            }
                            qzcVar = new qzc(iArr, connectionsManager, b2);
                        } else {
                            p62Var.a(k3d.b);
                            qzcVar = null;
                        }
                        if (z8 && qzcVar != null) {
                            qdVar.setOnCancelListener(new bt0(qzcVar, (byte) 14));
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
                                            int i = wtb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, wtb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = qf6.M0(2131749293, null);
                                            alertDialog$Builder.j(qf6.M0(2131751117, null), new yg(context, b));
                                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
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
