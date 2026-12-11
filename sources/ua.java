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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ua(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        arc arcVar;
        ce ceVar;
        int[] iArr;
        byte b = 3;
        r4 = false;
        r4 = false;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        r4 = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                am.f3(new pf7((hb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                wi1 wi1Var = (wi1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                vi1 vi1Var = (vi1) view;
                wi1Var.b.getClass();
                boolean z4 = RecyclerView.S(view) == wi1Var.e;
                vi1Var.s = z4;
                if (!z3) {
                    vi1Var.w.f(z4, true);
                }
                vi1Var.invalidate();
                break;
            case 2:
                hw1 hw1Var = (hw1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof td2) {
                    td2 td2Var = (td2) view2;
                    if (td2Var.Y6 && td2Var.a7) {
                        z2 = true;
                    }
                    if (z2 != z5 && hw1Var.e8()) {
                        td2Var.Y6 = z5;
                        td2Var.a7 = hw1Var.e8();
                        td2Var.H6 = true;
                        td2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof mm1) {
                    ((mm1) view2).e0 = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((ftb) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                zd8 zd8Var = (zd8) this.c;
                boolean z7 = this.b;
                fd8 fd8Var = zd8Var.C0;
                e83 e83Var = zd8Var.b0;
                new m41(fd8Var, e83Var).o(z7 ? l41.h : l41.e, e83Var).j();
                break;
            case 5:
                zy8 zy8Var = (zy8) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = zy8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    m41.b0(profileActivity).o(z8 ? l41.h : l41.e, null).j();
                    break;
                }
                break;
            case 6:
                bl9 bl9Var = (bl9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                sk9 sk9Var = bl9Var.d;
                if (!hashSet.equals(z9 ? bl9Var.v0() : bl9Var.x0())) {
                    bl9Var.K = null;
                    bl9Var.M = null;
                    if (z9) {
                        sk9Var.l.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = sk9Var.h;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    sk9Var.l.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        sk9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = sk9Var.i;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    sk9Var.m.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    sk9Var.q();
                    bl9Var.C0();
                    break;
                }
                break;
            case 7:
                zwa zwaVar = (zwa) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    m41.b0(zwaVar).Q(R.raw.ic_delete, 36, jh6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                o5b o5bVar = (o5b) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    ifa.B(o5bVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                brc brcVar = (brc) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                brcVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof zqc) {
                    zqc zqcVar = (zqc) view4;
                    if (z10 && (arcVar = brcVar.E) != null && arcVar.t(S)) {
                        z = true;
                    }
                    zqcVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                xkc xkcVar = (xkc) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    xkcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.I1;
                    if (activity == null) {
                        activity = am.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        xkcVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            ceVar = new ce(3, new e83(), activity);
                            ceVar.r(200L);
                        } else {
                            ceVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        u62 u62Var = new u62(z11, (Object) ceVar, (Object) xkcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (r5d.b == null || !TextUtils.equals(r5d.a, str)) {
                            int[] iArr2 = new int[1];
                            li7 s1 = li7.s1(djc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
                            String str2 = s1.n4.E2.f;
                            TLObject c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            o5d o5dVar = new o5d(s1, userArr, latitude, longitude, iArr2, connectionsManager, u62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new ro0((Object) iArr2, (Object) s1, (Object) userArr, (Object) o5dVar, (Object) u62Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                o5dVar.run();
                            }
                            r3 = new xvc(iArr, connectionsManager, (byte) 26);
                        } else {
                            u62Var.a(r5d.b);
                        }
                        if (z11 && r3 != null) {
                            ceVar.setOnCancelListener(new lt0(r3, (byte) 14));
                            break;
                        }
                    }
                }
                break;
            case 11:
                ua uaVar = (ua) this.c;
                boolean z12 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    uaVar.a(null);
                    break;
                } else {
                    final LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    List<String> providers = locationManager.getProviders(true);
                    Location location2 = null;
                    for (int size3 = providers.size() - 1; size3 >= 0; size3--) {
                        location2 = locationManager.getLastKnownLocation(providers.get(size3));
                        if (location2 != null) {
                            if (location2 == null && z12) {
                                if (locationManager.isProviderEnabled("gps")) {
                                    Context context = LaunchActivity.I1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i3 = jwb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, jwb.x0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.U = jh6.M0(2131749277, null);
                                            alertDialog$Builder.j(jh6.M0(2131751119, null), new jh(context, b));
                                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final xkc[] xkcVarArr = {uaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: p5d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                xkc[] xkcVarArr2 = xkcVarArr;
                                                xkc xkcVar2 = xkcVarArr2[0];
                                                if (xkcVar2 != null) {
                                                    xkcVar2.a(location3);
                                                    xkcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        lf4.g(e2, true);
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
                f6d f6dVar = (f6d) this.c;
                f6dVar.getMessagesController().m((String) obj, this.b);
                f6dVar.a.h3.O(true);
                break;
        }
    }
}
