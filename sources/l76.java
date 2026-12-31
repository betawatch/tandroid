// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l76(int i, jxb jxbVar, e eVar, nge ngeVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = jxbVar;
        this.d = eVar;
        this.e = ngeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x055e  */
    /* JADX WARN: Type inference failed for: r7v0, types: [ca4] */
    /* JADX WARN: Type inference failed for: r7v6, types: [a01] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLiteCursor sQLiteCursor;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        int i2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer byteBufferValue2;
        byte b = 2;
        SQLiteCursor sQLiteCursor3 = null;
        ca4 ca4Var = null;
        byte b2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                z76 z76Var = (z76) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i4 = this.b;
                knd kndVar = (knd) this.e;
                rb9 rb9Var = z76Var.m1;
                ArrayList arrayList2 = z76Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = z76Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i5 = 0; i5 < i4; i5++) {
                    arrayList3.add(kndVar.chats.get(i5));
                }
                z76Var.C2 = false;
                z76Var.D2.b(z76Var.h2 + 4);
                int i6 = 0;
                while (true) {
                    if (i6 >= rb9Var.getChildCount()) {
                        i = 0;
                    } else if (rb9Var.getChildAt(i6) instanceof x76) {
                        i = rb9Var.getChildAt(i6).getTop();
                    } else {
                        i6++;
                    }
                }
                z76Var.t1();
                if (z76Var.f2 >= 0 && i != 0) {
                    ((l86) rb9Var.getLayoutManager()).g1(z76Var.f2 + 1, i);
                }
                if (z76Var.G2 == null) {
                    z76Var.G2 = z76.b1(z76Var.b2, z76Var.a);
                }
                int max = Math.max(arrayList3.size(), z76Var.G2.b);
                w76 w76Var = z76Var.r2;
                if (w76Var != null) {
                    w76Var.j(max, false);
                    z76Var.r2.setBagePosition(max / z76Var.G2.c);
                    w76 w76Var2 = z76Var.r2;
                    w76Var2.L = true;
                    w76Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                id6 id6Var = (id6) this.c;
                int i7 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                jxb jxbVar = (jxb) this.e;
                if (id6Var.w) {
                    return;
                }
                if (!id6Var.I && i7 == id6Var.H) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(id6Var.H))) {
                            id6Var.v();
                        } else {
                            id6Var.x();
                        }
                    } else if (tLObject2 instanceof csd) {
                        csd csdVar = (csd) tLObject2;
                        gg7.w1(id6Var.e).o4(csdVar.users, false);
                        gg7.w1(id6Var.e).h4(csdVar.chats, false);
                        id6Var.s = csdVar.call;
                        ws7.f(id6Var.e).k(ws7.H2, Long.valueOf(id6Var.s.id));
                    } else if (jxbVar != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(jxbVar.text)) {
                            qe4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            pm.h3(new gd6(id6Var, (byte) 4));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                            pm.h3(new gd6(id6Var, (byte) 5));
                        }
                    }
                }
                if (id6Var.L) {
                    Runnable runnable = id6Var.M;
                    if (runnable != null) {
                        pm.r(runnable);
                    }
                    gd6 gd6Var = new gd6(id6Var, (byte) 6);
                    id6Var.M = gd6Var;
                    pm.i3(gd6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((rf6) this.c).f((of6) this.d, null, true, this.b, (kd7) this.e);
                return;
            case 3:
                cw6 cw6Var = (cw6) this.c;
                dpd dpdVar = (dpd) this.d;
                String str = (String) this.e;
                int i8 = this.b;
                try {
                    if (dpdVar != null) {
                        SQLitePreparedStatement executeFast = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dpdVar.getObjectSize());
                        dpdVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i8);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = cw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i8);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 4:
                i37 i37Var = (i37) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i9 = this.b;
                yda ydaVar = (yda) this.e;
                oh2 oh2Var = i37Var.b;
                oh2Var.O();
                l07 u = oh2Var.u(iBinder);
                et2 et2Var = u != null ? (et2) ((cu) oh2Var.c).get(u) : null;
                r7 = et2Var != null ? et2Var.b : 0;
                if (r7 != 0) {
                    synchronized (r7.d) {
                        cca ccaVar = (cca) ((cu) r7.e).remove(Integer.valueOf(i9));
                        if (ccaVar != null) {
                            if (ccaVar.r.getClass() == yda.class) {
                                ccaVar.m(ydaVar);
                            } else {
                                log.g("SequencedFutureManager", "Type mismatch, expected " + ccaVar.r.getClass() + ", but was " + yda.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                i37 i37Var2 = (i37) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                e37 e37Var = (e37) this.e;
                int i10 = this.b;
                l07 u2 = i37Var2.b.u(iBinder2);
                if (u2 != null) {
                    e37Var.a(u2, i10);
                    return;
                }
                return;
            case 6:
                ((gg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (wbe) this.d, (jxb) this.e);
                return;
            case 7:
                ((gg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (gbe) this.d, (jxb) this.e);
                return;
            case 8:
                ((gg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (rae) this.d, (jxb) this.e);
                return;
            case 9:
                ((gg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (rbe) this.d, (jxb) this.e);
                return;
            case 10:
                gg7 gg7Var = (gg7) this.c;
                bm6 bm6Var = (bm6) this.d;
                bm6 bm6Var2 = (bm6) this.e;
                int i11 = this.b;
                gg7Var.R1 = false;
                if (bm6Var == null && bm6Var2 == null) {
                    gg7Var.S1 = 0;
                    gg7Var.T1 = null;
                    gg7Var.U1 = null;
                    return;
                }
                gg7Var.S1 = i11;
                gg7Var.T1 = bm6Var;
                gg7Var.U1 = bm6Var2;
                if (gg7Var.V1 != null) {
                    Utilities.d.a(gg7Var.V1);
                    gg7Var.V1 = null;
                }
                if (gg7Var.G(false)) {
                    return;
                }
                gg7Var.V1 = new je7(gg7Var, b);
                Utilities.d.c(gg7Var.V1, Math.abs(gg7Var.getConnectionsManager().getCurrentTime() - gg7Var.S1) * 1000);
                return;
            case 11:
                gg7 gg7Var2 = (gg7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i12 = this.b;
                if7 if7Var = (if7) this.e;
                if (!(tLObject3 instanceof thd)) {
                    if7Var.a = false;
                    return;
                }
                thd thdVar = (thd) tLObject3;
                gg7Var2.h4(thdVar.chats, false);
                gg7Var2.o4(thdVar.users, false);
                SparseArray sparseArray = gg7Var2.i0;
                if7 if7Var2 = new if7();
                if7Var2.a = false;
                if7Var2.b = System.currentTimeMillis();
                if7Var2.c = thdVar;
                sparseArray.put(i12, if7Var2);
                gg7Var2.getNotificationCenter().k(ws7.I5, Integer.valueOf(i12));
                return;
            case 12:
                wi7 wi7Var = (wi7) this.c;
                int i13 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    wi7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i13).stepThis().dispose();
                    sQLiteCursor = wi7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
                    try {
                        try {
                            if (sQLiteCursor.next()) {
                                try {
                                    byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    tLObject = null;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    tLObject = readInt32 == 911761060 ? jld.a(byteBufferValue, readInt32, false) : kld.a(byteBufferValue, readInt32, false);
                                    try {
                                        try {
                                            byteBufferValue.reuse();
                                        } catch (Exception e3) {
                                            e = e3;
                                            try {
                                                wi7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                wi7Var.p(e, true);
                                                requestDelegate.run(tLObject, null);
                                                if (sQLiteCursor != null) {
                                                    sQLiteCursor.dispose();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        requestDelegate.run(tLObject, null);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        requestDelegate.run(tLObject, null);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            }
                            tLObject = null;
                            sQLiteCursor.dispose();
                            requestDelegate.run(tLObject, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        tLObject = null;
                        requestDelegate.run(tLObject, null);
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor = null;
                    tLObject = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                    tLObject = null;
                }
            case 13:
                TLObject tLObject4 = (TLObject) this.c;
                int i14 = this.b;
                j6e j6eVar = (j6e) this.d;
                mr7 mr7Var = (mr7) this.e;
                boolean d = loa.d(flb.b, tLObject4);
                if (d) {
                    ArrayList<Integer> arrayList4 = j6eVar.category_ids;
                    ajd f = ir7.f(i14);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        ir7.e(i14).r(i14);
                    }
                }
                mr7Var.a(Boolean.valueOf(d));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i15 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof pte)) {
                    notificationsCustomSettingsActivity.x0(true);
                    return;
                }
                String M0 = rf6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i15 >= 0 && i15 < arrayList5.size()) {
                    ((dv7) arrayList5.get(i15)).f = M0;
                }
                ((pte) view).c(rf6.M0(2131743027, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                ww0 ww0Var = (ww0) this.d;
                fee feeVar = (fee) this.e;
                int i16 = this.b;
                gw7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (ww0Var != null) {
                    boolean z = ww0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    ww0Var.v("oauth_result_failed", jSONObject);
                }
                if (feeVar == null || TextUtils.isEmpty(feeVar.url)) {
                    return;
                }
                x7e x7eVar = new x7e();
                x7eVar.url = feeVar.url;
                ConnectionsManager.getInstance(i16).sendRequest(x7eVar, null);
                return;
            case 16:
                rua ruaVar = (rua) this.c;
                nxc nxcVar = (nxc) this.d;
                String str4 = (String) this.e;
                int i17 = this.b;
                ruaVar.run();
                mz7.x(nxcVar, rf6.a0(null, null, 2131749373, str4), null);
                String str5 = nxcVar.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                pm.i3(new xv1(i17, 0, 0L, str5, false), mz7.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                tmc tmcVar = (tmc) this.d;
                String str6 = (String) this.e;
                int i18 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131747177, null);
                alertDialog$Builder.a.X = rf6.M0(2131747178, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new po((Object) passkeysActivity, (Object) tmcVar, (Object) str6, i18, (byte) 6));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i19 = this.b;
                jxd jxdVar = (jxd) this.d;
                rjf rjfVar = (rjf) this.e;
                bf bfVar = new bf(3, null, context);
                bfVar.r(500L);
                bfVar.setOnCancelListener(new gp2(i19, ConnectionsManager.getInstance(i19).sendRequestTyped(jxdVar, new mc(r9 ? (byte) 1 : (byte) 0), new cd7(bfVar, rjfVar, (byte) 8)), rjfVar, b2));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                vq5 vq5Var = (vq5) this.d;
                int i20 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.m9;
                try {
                    try {
                        ba4 ba4Var = new ba4(a.b);
                        ba4Var.g(0);
                        ba4Var.f(0);
                        ba4Var.b = false;
                        ca4Var = ba4Var.a();
                        if (ca4Var.c.k()) {
                            oh2 oh2Var2 = new oh2((byte) 15);
                            Bitmap bitmap = vq5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            oh2Var2.d = bitmap;
                            le0 le0Var = (le0) oh2Var2.b;
                            le0Var.a = width;
                            le0Var.b = height;
                            le0Var.c = i20;
                            pm.h3(new pv6((Object) photoViewer, (Object) str7, ca4Var.h(oh2Var2).size() != 0, (byte) 14));
                        } else {
                            if (n21.a) {
                                qe4.d("face detection is not operational");
                            }
                            pm.h3(new ky7((Object) photoViewer, (Object) vq5Var, (Object) str7, (byte) 17));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r7.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    qe4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                ca4Var.d();
                return;
            case 20:
                ah8 ah8Var = (ah8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                bm6 bm6Var3 = (bm6) this.e;
                j41.v(ah8Var.V2.H, null, frameLayout, bm6Var3.m(), bm6Var3.m() == 1 ? ((qub) bm6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                sk.c0(this.b, (jxb) this.c, (e) this.d, (nge) this.e, new Object[0]);
                return;
            case 22:
                ((h59) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                h59 h59Var = (h59) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i21 = this.b;
                h59Var.e5 = false;
                if (h59Var.f5 == null) {
                    h59Var.f5 = bitmap2;
                    h59Var.g5 = iArr2;
                    h59Var.h5 = i21;
                    return;
                }
                return;
            case 24:
                c69 c69Var = (c69) this.c;
                ArrayList arrayList6 = c69Var.b;
                fac facVar = (fac) this.d;
                String str8 = (String) this.e;
                int i22 = this.b;
                int i23 = c69Var.a;
                if ((facVar.flags & TLObject.FLAG_30) != 0) {
                    b69 c = c69Var.c(facVar.quick_reply_shortcut_id);
                    if (c == null) {
                        b69 b69Var = new b69();
                        b69Var.a = facVar.quick_reply_shortcut_id;
                        b69Var.d = facVar.id;
                        z77 z77Var = new z77(i23, facVar, false, true);
                        b69Var.e = z77Var;
                        z77Var.s0(false);
                        if (str8 != null) {
                            b69Var.b = str8;
                            c69Var.a(str8);
                        }
                        b69Var.e.l(i22, str8);
                        b69Var.f = 1;
                        arrayList6.add(b69Var);
                        for (int i24 = 0; i24 < arrayList6.size(); i24++) {
                            ((b69) arrayList6.get(i24)).c = i24;
                        }
                        wi7 c0 = wi7.c0(i23);
                        c0.a.b(new e49(c0, b69Var, (byte) 10));
                        ws7.f(i23).k(ws7.H1, new Object[0]);
                    } else {
                        int i25 = c.d;
                        int i26 = facVar.id;
                        if (i25 == i26) {
                            c.d = i26;
                            z77 z77Var2 = new z77(i23, facVar, false, true);
                            c.e = z77Var2;
                            z77Var2.s0(false);
                            c69Var.l();
                            ws7.f(i23).k(ws7.H1, new Object[0]);
                        } else if ((facVar.flags & 32768) == 0) {
                            c.f++;
                            c69Var.l();
                            ws7.f(i23).k(ws7.H1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i22 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(facVar);
                    wi7.c0(i23).p1(arrayList7, true, true, false, ls3.q(i23).l(), false, 5, facVar.quick_reply_shortcut_id);
                    long e8 = zhf.h(i23).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new z77(i23, facVar, true, true));
                    gg7.w1(i23).E5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                ArrayList arrayList9 = (ArrayList) this.d;
                wi7 wi7Var2 = (wi7) this.c;
                int i27 = this.b;
                f84 f84Var = (f84) this.e;
                HashMap hashMap = new HashMap();
                int size = arrayList9.size();
                while (i2 < size) {
                    int i28 = i2 + 1;
                    Long l = (Long) arrayList9.get(i2);
                    long longValue = l.longValue();
                    hashMap.put(l, null);
                    try {
                        sQLiteCursor2 = wi7Var2.b.queryFinalized("SELECT data, hash FROM star_gift_attributes WHERE id = " + longValue, new Object[0]);
                        try {
                            try {
                                if (sQLiteCursor2.next() && (byteBufferValue2 = sQLiteCursor2.byteBufferValue(0)) != null) {
                                    ArrayList deserialize = Vector.deserialize((InputSerializedData) byteBufferValue2, (Vector.TLDeserializer) new une((byte) 18), false);
                                    byteBufferValue2.reuse();
                                    if (!deserialize.isEmpty()) {
                                        hashMap.put(l, new ih9(deserialize, sQLiteCursor2.longValue(1)));
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteCursor3 = sQLiteCursor2;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            qe4.g(e, true);
                            i2 = sQLiteCursor2 == null ? i28 : 0;
                            sQLiteCursor2.dispose();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        sQLiteCursor2 = null;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    sQLiteCursor2.dispose();
                }
                pm.h3(new l76(i27, arrayList9, hashMap, f84Var));
                return;
            case 26:
                int i29 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.c;
                f84 f84Var2 = (f84) this.e;
                HashMap l2 = kh9.l(i29);
                int size2 = arrayList10.size();
                while (i3 < size2) {
                    Object obj = arrayList10.get(i3);
                    i3++;
                    Long l3 = (Long) obj;
                    l3.getClass();
                    if (!l2.containsKey(l3)) {
                        l2.put(l3, (ih9) hashMap2.get(l3));
                    }
                }
                f84Var2.run();
                return;
            case 27:
                n0a.c(((n0a) this.c).getContext(), this.b, ((k0a) this.d).a.g(), (wue) this.e);
                return;
            case 28:
                t1a t1aVar = (t1a) this.c;
                fac facVar2 = (fac) this.d;
                xod xodVar = (xod) this.e;
                int i30 = this.b;
                gac gacVar = facVar2.action;
                if (gacVar instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = gacVar.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        xodVar.date = 0;
                    }
                }
                t1aVar.getMessagesStorage().h2(facVar2.random_id, 0L, Integer.valueOf(facVar2.id), facVar2.id, xodVar.date, 0, 0);
                pm.h3(new lw8((Object) t1aVar, (Object) facVar2, i30, (byte) 7));
                return;
            default:
                t8d t8dVar = (t8d) this.c;
                ev0 ev0Var = (ev0) this.d;
                int i31 = this.b;
                s8d s8dVar = (s8d) this.e;
                if (t8dVar == null) {
                    ev0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    ega.b(i31, s8dVar, t8dVar, ev0Var);
                    return;
                }
        }
    }

    public /* synthetic */ l76(int i, ArrayList arrayList, HashMap hashMap, f84 f84Var) {
        this.a = (byte) 26;
        this.b = i;
        this.d = arrayList;
        this.c = hashMap;
        this.e = f84Var;
    }

    public /* synthetic */ l76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ l76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ l76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ l76(ArrayList arrayList, wi7 wi7Var, int i, f84 f84Var) {
        this.a = (byte) 25;
        this.d = arrayList;
        this.c = wi7Var;
        this.b = i;
        this.e = f84Var;
    }
}
