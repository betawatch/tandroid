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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements rfc {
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
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vlc vlcVar;
        ie ieVar;
        int[] iArr;
        byte b = 3;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                hm.c3(new ec7((fb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                ni1 ni1Var = (ni1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                mi1 mi1Var = (mi1) view;
                ni1Var.b.getClass();
                r4 = RecyclerView.S(view) == ni1Var.e;
                mi1Var.s = r4;
                if (!z) {
                    mi1Var.w.f(r4, true);
                }
                mi1Var.invalidate();
                break;
            case 2:
                zv1 zv1Var = (zv1) this.c;
                boolean z2 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof bd2) {
                    bd2 bd2Var = (bd2) view2;
                    if (bd2Var.W6 && bd2Var.Y6) {
                        r4 = true;
                    }
                    if (r4 != z2 && zv1Var.e8()) {
                        bd2Var.W6 = z2;
                        bd2Var.Y6 = zv1Var.e8();
                        bd2Var.F6 = true;
                        bd2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof dm1) {
                    ((dm1) view2).f0 = z2;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z3 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((xnb) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                x88 x88Var = (x88) this.c;
                boolean z4 = this.b;
                c88 c88Var = x88Var.S0;
                f73 f73Var = x88Var.r0;
                new d41(c88Var, f73Var).o(z4 ? c41.h : c41.e, f73Var).j();
                break;
            case 5:
                rt8 rt8Var = (rt8) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = rt8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    d41.b0(profileActivity).o(z5 ? c41.h : c41.e, null).j();
                    break;
                }
                break;
            case 6:
                rra rraVar = (rra) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    d41.b0(rraVar).Q(R.raw.ic_delete, 36, nd6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                e0b e0bVar = (e0b) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    jaa.B(e0bVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                wlc wlcVar = (wlc) this.c;
                boolean z6 = this.b;
                View view4 = (View) obj;
                wlcVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof ulc) {
                    ulc ulcVar = (ulc) view4;
                    if (z6 && (vlcVar = wlcVar.E) != null && vlcVar.z(S)) {
                        r4 = true;
                    }
                    ulcVar.setReordering(r4);
                    break;
                }
                break;
            case 9:
                rfc rfcVar = (rfc) this.c;
                boolean z7 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    rfcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = hm.W(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        rfcVar.a(null);
                        break;
                    } else {
                        if (z7) {
                            ieVar = new ie(3, new f73(), activity);
                            ieVar.q(200L);
                        } else {
                            ieVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        f62 f62Var = new f62(z7, (Object) ieVar, (Object) rfcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (b0d.b == null || !TextUtils.equals(b0d.a, str)) {
                            int[] iArr2 = new int[1];
                            ye7 t1 = ye7.t1(aec.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
                            String str2 = t1.m4.C2.f;
                            Object d2 = t1.d2(str2);
                            TLRPC.User[] userArr = {d2 instanceof TLRPC.User ? (TLRPC.User) d2 : null};
                            yzc yzcVar = new yzc(t1, userArr, latitude, longitude, iArr2, connectionsManager, f62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new io0((Object) iArr2, (Object) t1, (Object) userArr, (Object) yzcVar, (Object) f62Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                yzcVar.run();
                            }
                            r3 = new hzc(iArr, connectionsManager, b2);
                        } else {
                            f62Var.a(b0d.b);
                        }
                        if (z7 && r3 != null) {
                            ieVar.setOnCancelListener(new dt0(r3, (byte) 13));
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
                                            int i = brb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, brb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = nd6.M0(2131749269, null);
                                            alertDialog$Builder.j(nd6.M0(2131751093, null), new qh(context, b));
                                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final rfc[] rfcVarArr = {saVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: zzc
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                rfc[] rfcVarArr2 = rfcVarArr;
                                                rfc rfcVar2 = rfcVarArr2[0];
                                                if (rfcVar2 != null) {
                                                    rfcVar2.a(location3);
                                                    rfcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        fd4.g(e2, true);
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
                q0d q0dVar = (q0d) this.c;
                q0dVar.getMessagesController().m((String) obj, this.b);
                q0dVar.a.g3.O(true);
                break;
        }
    }
}
