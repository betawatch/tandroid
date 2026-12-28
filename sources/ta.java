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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ta(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        rff rffVar;
        ze zeVar;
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
                nm.h3(new eg7((gb) this.c, (String) obj, this.b, b));
                break;
            case 1:
                aj1 aj1Var = (aj1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                zi1 zi1Var = (zi1) view;
                aj1Var.b.getClass();
                boolean z4 = RecyclerView.U(view) == aj1Var.e;
                zi1Var.s = z4;
                if (!z3) {
                    zi1Var.w.g(z4, true);
                }
                zi1Var.invalidate();
                break;
            case 2:
                yv1 yv1Var = (yv1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof od2) {
                    od2 od2Var = (od2) view2;
                    if (od2Var.e7 && od2Var.g7) {
                        z2 = true;
                    }
                    if (z2 != z5 && yv1Var.o8()) {
                        od2Var.e7 = z5;
                        od2Var.g7 = yv1Var.o8();
                        od2Var.L6 = true;
                        od2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof om1) {
                    ((om1) view2).H = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((xfe) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                bf8 bf8Var = (bf8) this.c;
                boolean z7 = this.b;
                ie8 ie8Var = bf8Var.G0;
                x73 x73Var = bf8Var.f0;
                new u41(ie8Var, x73Var).o(z7 ? t41.h : t41.e, x73Var).j();
                break;
            case 5:
                qz8 qz8Var = (qz8) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = qz8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    u41.b0(profileActivity).o(z8 ? t41.h : t41.e, null).j();
                    break;
                }
                break;
            case 6:
                ol9 ol9Var = (ol9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                dl9 dl9Var = ol9Var.d;
                if (!hashSet.equals(z9 ? ol9Var.A0() : ol9Var.C0())) {
                    ol9Var.O = null;
                    ol9Var.Q = null;
                    if (z9) {
                        dl9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = dl9Var.i;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                rpc rpcVar = (rpc) obj2;
                                if (!hashSet.contains(Long.valueOf(rpcVar.backdrop_id))) {
                                    dl9Var.m.add(Integer.valueOf(rpcVar.backdrop_id));
                                }
                            }
                        }
                    } else {
                        dl9Var.n.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = dl9Var.j;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                xpc xpcVar = (xpc) obj3;
                                TLRPC.Document document = xpcVar.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    dl9Var.n.add(Long.valueOf(xpcVar.document.id));
                                }
                            }
                        }
                    }
                    dl9Var.r();
                    ol9Var.H0();
                    break;
                }
                break;
            case 7:
                xwa xwaVar = (xwa) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    u41.b0(xwaVar).Q(R.raw.ic_delete, 36, ki6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                o5b o5bVar = (o5b) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    vfa.B(o5bVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                sff sffVar = (sff) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                sffVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof qff) {
                    qff qffVar = (qff) view4;
                    if (z10 && (rffVar = sffVar.H) != null && rffVar.l(U)) {
                        z = true;
                    }
                    qffVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                d8f d8fVar = (d8f) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    d8fVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.N1;
                    if (activity == null) {
                        activity = nm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        d8fVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            zeVar = new ze(3, new x73(), activity);
                            zeVar.r(200L);
                        } else {
                            zeVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        m62 m62Var = new m62(z11, (Object) zeVar, (Object) d8fVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (luf.b == null || !TextUtils.equals(luf.a, str)) {
                            int[] iArr2 = new int[1];
                            gj7 w1 = gj7.w1(b6f.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                            String str2 = (String) w1.r4.K2.g;
                            TLObject g2 = w1.g2(str2);
                            qzc[] qzcVarArr = {g2 instanceof qzc ? (qzc) g2 : null};
                            iuf iufVar = new iuf(w1, qzcVarArr, latitude, longitude, iArr2, connectionsManager, m62Var, str);
                            if (qzcVarArr[0] == null) {
                                qtd qtdVar = new qtd();
                                qtdVar.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(qtdVar, new hp0((Object) iArr2, (Object) w1, (Object) qzcVarArr, (Object) iufVar, (Object) m62Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                iufVar.run();
                            }
                            r3 = new qkf(iArr, connectionsManager, (byte) 26);
                        } else {
                            m62Var.a(luf.b);
                        }
                        if (z11 && r3 != null) {
                            zeVar.setOnCancelListener(new vt0(r3, (byte) 15));
                            break;
                        }
                    }
                }
                break;
            case 11:
                ta taVar = (ta) this.c;
                boolean z12 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    taVar.a(null);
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
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i3 = aje.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, aje.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.X = ki6.M0(2131749189, null);
                                            alertDialog$Builder.j(ki6.M0(2131751083, null), new mi(context, b));
                                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final d8f[] d8fVarArr = {taVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: juf
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                d8f[] d8fVarArr2 = d8fVarArr;
                                                d8f d8fVar2 = d8fVarArr2[0];
                                                if (d8fVar2 != null) {
                                                    d8fVar2.a(location3);
                                                    d8fVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        tg4.g(e2, true);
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
                yuf yufVar = (yuf) this.c;
                yufVar.getMessagesController().m((String) obj, this.b);
                yufVar.a.j3.O(true);
                break;
        }
    }
}
