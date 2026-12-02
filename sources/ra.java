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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra implements vhc {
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
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        znc zncVar;
        hd hdVar;
        int[] iArr;
        vyc vycVar;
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
                boolean z2 = RecyclerView.S(view) == bi1Var.e;
                ai1Var.s = z2;
                if (!z) {
                    ai1Var.w.f(z2, true);
                }
                ai1Var.invalidate();
                break;
            case 2:
                ov1 ov1Var = (ov1) this.c;
                boolean z3 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof yc2) {
                    yc2 yc2Var = (yc2) view2;
                    if ((yc2Var.W6 && yc2Var.Y6) != z3 && ov1Var.d8()) {
                        yc2Var.W6 = z3;
                        yc2Var.Y6 = ov1Var.d8();
                        yc2Var.F6 = true;
                        yc2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof rl1) {
                    ((rl1) view2).f0 = z3;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z4 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((bqb) view3).setChecked(!z4);
                    break;
                }
                break;
            case 4:
                ya8 ya8Var = (ya8) this.c;
                boolean z5 = this.b;
                da8 da8Var = ya8Var.S0;
                d73 d73Var = ya8Var.r0;
                new p31(da8Var, d73Var).o(z5 ? o31.h : o31.e, d73Var).j();
                break;
            case 5:
                vv8 vv8Var = (vv8) this.c;
                boolean z6 = this.b;
                ProfileActivity profileActivity = vv8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    p31.b0(profileActivity).o(z6 ? o31.h : o31.e, null).j();
                    break;
                }
                break;
            case 6:
                vta vtaVar = (vta) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    p31.b0(vtaVar).Q(R.raw.ic_delete, 36, ue6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 7:
                j2b j2bVar = (j2b) this.c;
                HashSet hashSet = (HashSet) obj;
                if (this.b) {
                    oca.B(j2bVar.a).g(new ArrayList(hashSet));
                    break;
                }
                break;
            case 8:
                aoc aocVar = (aoc) this.c;
                boolean z7 = this.b;
                View view4 = (View) obj;
                aocVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof ync) {
                    ((ync) view4).setReordering(z7 && (zncVar = aocVar.E) != null && zncVar.B(S));
                    break;
                }
                break;
            case 9:
                vhc vhcVar = (vhc) this.c;
                boolean z8 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    vhcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = gl.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        vhcVar.a(null);
                        break;
                    } else {
                        if (z8) {
                            hdVar = new hd(3, new d73(), activity);
                            hdVar.q(200L);
                        } else {
                            hdVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        byte b2 = 5;
                        b62 b62Var = new b62(z8, hdVar, vhcVar, b2);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(1000.0d * longitude) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (l2d.b == null || !TextUtils.equals(l2d.a, str)) {
                            int[] iArr2 = new int[1];
                            fg7 s1 = fg7.s1(dgc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dgc.t0);
                            String str2 = s1.l4.D2.f;
                            TLObject c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            i2d i2dVar = new i2d(s1, userArr, latitude, longitude, iArr2, connectionsManager, b62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                tn0 tn0Var = new tn0((Object) iArr2, (Object) s1, (Object) userArr, (Object) i2dVar, (Object) b62Var, (byte) 20);
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, tn0Var);
                            } else {
                                iArr = iArr2;
                                i2dVar.run();
                            }
                            vycVar = new vyc(iArr, connectionsManager, b2);
                        } else {
                            b62Var.a(l2d.b);
                            vycVar = null;
                        }
                        if (z8 && vycVar != null) {
                            hdVar.setOnCancelListener(new os0(vycVar, (byte) 14));
                            break;
                        }
                    }
                }
                break;
            case 10:
                ra raVar = (ra) this.c;
                boolean z9 = this.b;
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
                            if (location2 == null && z9) {
                                if (locationManager.isProviderEnabled("gps")) {
                                    Context context = LaunchActivity.H1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i = etb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, etb.w0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.U = ue6.M0(2131749293, null);
                                            alertDialog$Builder.j(ue6.M0(2131751117, null), new pg(context, b));
                                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final vhc[] vhcVarArr = {raVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: j2d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                vhc[] vhcVarArr2 = vhcVarArr;
                                                vhc vhcVar2 = vhcVarArr2[0];
                                                if (vhcVar2 != null) {
                                                    vhcVar2.a(location3);
                                                    vhcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        zd4.g(e2, true);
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
                b3d b3dVar = (b3d) this.c;
                b3dVar.getMessagesController().m((String) obj, this.b);
                b3dVar.a.g3.O(true);
                break;
        }
    }
}
