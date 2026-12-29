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
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ta(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ojf ojfVar;
        ze zeVar;
        int[] iArr;
        byte b = 3;
        switch (this.a) {
            case 0:
                nm.h3(new lh7((gb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                bj1 bj1Var = (bj1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                aj1 aj1Var = (aj1) view;
                bj1Var.b.getClass();
                r4 = RecyclerView.U(view) == bj1Var.e;
                aj1Var.s = r4;
                if (!z) {
                    aj1Var.w.g(r4, true);
                }
                aj1Var.invalidate();
                break;
            case 2:
                yv1 yv1Var = (yv1) this.c;
                boolean z2 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof pd2) {
                    pd2 pd2Var = (pd2) view2;
                    if (pd2Var.e7 && pd2Var.g7) {
                        r4 = true;
                    }
                    if (r4 != z2 && yv1Var.o8()) {
                        pd2Var.e7 = z2;
                        pd2Var.g7 = yv1Var.o8();
                        pd2Var.L6 = true;
                        pd2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof pm1) {
                    ((pm1) view2).H = z2;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z3 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((tie) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                tg8 tg8Var = (tg8) this.c;
                boolean z4 = this.b;
                ag8 ag8Var = tg8Var.G0;
                y73 y73Var = tg8Var.f0;
                new v41(ag8Var, y73Var).o(z4 ? u41.h : u41.e, y73Var).j();
                break;
            case 5:
                h19 h19Var = (h19) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = h19Var.b;
                if (profileActivity.getParentActivity() != null) {
                    v41.b0(profileActivity).o(z5 ? u41.h : u41.e, null).j();
                    break;
                }
                break;
            case 6:
                hn9 hn9Var = (hn9) this.c;
                boolean z6 = this.b;
                HashSet hashSet = (HashSet) obj;
                xm9 xm9Var = hn9Var.d;
                if (!hashSet.equals(z6 ? hn9Var.z0() : new HashSet(hn9Var.d.o))) {
                    hn9Var.O = null;
                    if (z6) {
                        xm9Var.n.clear();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            xm9Var.n.add(Integer.valueOf((int) ((Long) it.next()).longValue()));
                        }
                    } else {
                        xm9Var.o.clear();
                        xm9Var.o.addAll(hashSet);
                    }
                    xm9Var.s();
                    hn9Var.E0();
                    break;
                }
                break;
            case 7:
                sya syaVar = (sya) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    v41.b0(syaVar).Q(R.raw.ic_delete, 36, fj6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                h7b h7bVar = (h7b) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    oha.B(h7bVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                pjf pjfVar = (pjf) this.c;
                boolean z7 = this.b;
                View view4 = (View) obj;
                pjfVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof njf) {
                    njf njfVar = (njf) view4;
                    if (z7 && (ojfVar = pjfVar.H) != null && ojfVar.l(U)) {
                        r4 = true;
                    }
                    njfVar.setReordering(r4);
                    break;
                }
                break;
            case 10:
                ubf ubfVar = (ubf) this.c;
                boolean z8 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    ubfVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.N1;
                    if (activity == null) {
                        activity = nm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        ubfVar.a(null);
                        break;
                    } else {
                        if (z8) {
                            zeVar = new ze(3, new y73(), activity);
                            zeVar.r(200L);
                        } else {
                            zeVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        n62 n62Var = new n62(z8, (Object) zeVar, (Object) ubfVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (iyf.b == null || !TextUtils.equals(iyf.a, str)) {
                            int[] iArr2 = new int[1];
                            mk7 w1 = mk7.w1(t9f.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
                            String str2 = (String) w1.r4.M2.g;
                            Object g2 = w1.g2(str2);
                            k2d[] k2dVarArr = {g2 instanceof k2d ? (k2d) g2 : null};
                            fyf fyfVar = new fyf(w1, k2dVarArr, latitude, longitude, iArr2, connectionsManager, n62Var, str);
                            if (k2dVarArr[0] == null) {
                                lwd lwdVar = new lwd();
                                lwdVar.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(lwdVar, new hp0((Object) iArr2, (Object) w1, (Object) k2dVarArr, (Object) fyfVar, (Object) n62Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                fyfVar.run();
                            }
                            r3 = new jxf(iArr, connectionsManager);
                        } else {
                            n62Var.a(iyf.b);
                        }
                        if (z8 && r3 != null) {
                            zeVar.setOnCancelListener(new vt0(r3, (byte) 15));
                            break;
                        }
                    }
                }
                break;
            case 11:
                ta taVar = (ta) this.c;
                boolean z9 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    taVar.a(null);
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
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i = yle.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, yle.v0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.X = fj6.M0(2131749189, null);
                                            alertDialog$Builder.j(fj6.M0(2131751083, null), new mi(context, b));
                                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final ubf[] ubfVarArr = {taVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: gyf
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                ubf[] ubfVarArr2 = ubfVarArr;
                                                ubf ubfVar2 = ubfVarArr2[0];
                                                if (ubfVar2 != null) {
                                                    ubfVar2.a(location3);
                                                    ubfVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        ug4.g(e2, true);
                                        taVar.a(null);
                                        return;
                                    }
                                }
                            }
                            taVar.a(location2);
                            break;
                        }
                    }
                    if (location2 == null) {
                        if (locationManager.isProviderEnabled("gps")) {
                        }
                    }
                    taVar.a(location2);
                }
            default:
                vyf vyfVar = (vyf) this.c;
                vyfVar.getMessagesController().m((String) obj, this.b);
                vyfVar.a.j3.O(true);
                break;
        }
    }
}
