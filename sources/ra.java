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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra implements shc {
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
    @Override // shc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vnc vncVar;
        hd hdVar;
        int[] iArr;
        byte b = 3;
        switch (this.a) {
            case 0:
                gl.d3(new kd7((eb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                bi1 bi1Var = (bi1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                ai1 ai1Var = (ai1) view;
                bi1Var.b.getClass();
                r4 = RecyclerView.S(view) == bi1Var.e;
                ai1Var.s = r4;
                if (!z) {
                    ai1Var.w.f(r4, true);
                }
                ai1Var.invalidate();
                break;
            case 2:
                ov1 ov1Var = (ov1) this.c;
                boolean z2 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof yc2) {
                    yc2 yc2Var = (yc2) view2;
                    if (yc2Var.W6 && yc2Var.Y6) {
                        r4 = true;
                    }
                    if (r4 != z2 && ov1Var.c8()) {
                        yc2Var.W6 = z2;
                        yc2Var.Y6 = ov1Var.c8();
                        yc2Var.F6 = true;
                        yc2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof rl1) {
                    ((rl1) view2).f0 = z2;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z3 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((zpb) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                xa8 xa8Var = (xa8) this.c;
                boolean z4 = this.b;
                ca8 ca8Var = xa8Var.S0;
                d73 d73Var = xa8Var.r0;
                new p31(ca8Var, d73Var).o(z4 ? o31.h : o31.e, d73Var).j();
                break;
            case 5:
                uv8 uv8Var = (uv8) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = uv8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    p31.b0(profileActivity).o(z5 ? o31.h : o31.e, null).j();
                    break;
                }
                break;
            case 6:
                uta utaVar = (uta) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    p31.b0(utaVar).Q(R.raw.ic_delete, 36, ve6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                i2b i2bVar = (i2b) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    nca.B(i2bVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                wnc wncVar = (wnc) this.c;
                boolean z6 = this.b;
                View view4 = (View) obj;
                wncVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof unc) {
                    unc uncVar = (unc) view4;
                    if (z6 && (vncVar = wncVar.E) != null && vncVar.B(S)) {
                        r4 = true;
                    }
                    uncVar.setReordering(r4);
                    break;
                }
                break;
            case 9:
                shc shcVar = (shc) this.c;
                boolean z7 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    shcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = gl.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        shcVar.a(null);
                        break;
                    } else {
                        if (z7) {
                            hdVar = new hd(3, new d73(), activity);
                            hdVar.q(200L);
                        } else {
                            hdVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        b62 b62Var = new b62(z7, (Object) hdVar, (Object) shcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (k2d.b == null || !TextUtils.equals(k2d.a, str)) {
                            int[] iArr2 = new int[1];
                            fg7 s1 = fg7.s1(bgc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bgc.t0);
                            String str2 = s1.l4.D2.f;
                            Object c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            h2d h2dVar = new h2d(s1, userArr, latitude, longitude, iArr2, connectionsManager, b62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new tn0((Object) iArr2, (Object) s1, (Object) userArr, (Object) h2dVar, (Object) b62Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                h2dVar.run();
                            }
                            r3 = new xzc(iArr, connectionsManager, (byte) 4);
                        } else {
                            b62Var.a(k2d.b);
                        }
                        if (z7 && r3 != null) {
                            hdVar.setOnCancelListener(new os0(r3, (byte) 14));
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
                                            int i = ctb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, ctb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = ve6.M0(2131749293, null);
                                            alertDialog$Builder.j(ve6.M0(2131751117, null), new pg(context, b));
                                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            ae4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final shc[] shcVarArr = {raVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: i2d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                shc[] shcVarArr2 = shcVarArr;
                                                shc shcVar2 = shcVarArr2[0];
                                                if (shcVar2 != null) {
                                                    shcVar2.a(location3);
                                                    shcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        ae4.g(e2, true);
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
                a3d a3dVar = (a3d) this.c;
                a3dVar.getMessagesController().m((String) obj, this.b);
                a3dVar.a.g3.O(true);
                break;
        }
    }
}
