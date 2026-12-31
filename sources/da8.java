// default package

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
import com.google.android.gms.tasks.OnSuccessListener;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class da8 implements NativeLifecycleLock.NativeCallable, ui7, dl3, re9, v42, te, aw9, def, zeb, xq5, cwf, ni7, m11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ da8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // dl3
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        vxe vxeVar = (vxe) this.b;
        ve2 ve2Var = (ve2) this.c;
        ibd ibdVar = (ibd) this.d;
        vq5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = ve2Var.b;
        if (drawable instanceof vk7) {
            vk7 vk7Var = (vk7) drawable;
            jbd jbdVar = ibdVar.settings;
            vk7Var.v((jbdVar == null || jbdVar.intensity >= 0) ? 100 : -100, vxe.f(bitmap));
            vk7Var.w(vxeVar.P);
            vxeVar.invalidate();
        }
    }

    @Override // ui7
    public final void a(String str) {
        sb8 sb8Var = (sb8) this.b;
        e0d e0dVar = (e0d) this.c;
        j63 j63Var = (j63) this.d;
        xb8 xb8Var = sb8Var.x;
        xb8Var.getStoriesController().q(xb8Var.f1, str, new av6((Object) sb8Var, (Object) e0dVar, (Object) j63Var, (byte) 7));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // aw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        cw9 cw9Var;
        ci6 ci6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        ci6 ci6Var2 = ci6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                cw9 cw9Var2 = (cw9) obj4;
                ob0 ob0Var = (ob0) obj3;
                r44 r44Var = ob0Var.c;
                String str = ob0Var.a;
                qc0 qc0Var = (qc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = cw9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * cw9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                pb0 pb0Var = cw9Var2.d;
                if (simpleQueryForLong >= pb0Var.a) {
                    cw9Var2.f(1L, ci6Var2, str);
                    return -1L;
                }
                Long b2 = cw9.b(sQLiteDatabase, qc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", qc0Var.a);
                    contentValues.put("priority", Integer.valueOf(yr8.a(qc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = qc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = pb0Var.e;
                byte[] bArr2 = r44Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ob0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ob0Var.e));
                contentValues2.put("payload_encoding", r44Var.a.a);
                contentValues2.put("code", ob0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", ob0Var.g);
                contentValues2.put("pseudonymous_id", ob0Var.h);
                contentValues2.put("experiment_ids_clear_blob", ob0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", ob0Var.j);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int ceil = (int) Math.ceil(bArr2.length / i8);
                    for (int i9 = 1; i9 <= ceil; i9++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i9 - 1) * i8, Math.min(i9 * i8, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i9));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(ob0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                cw9 cw9Var3 = (cw9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                qc0 qc0Var2 = (qc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    nb0 nb0Var = new nb0();
                    nb0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        scg.i("Null transportName");
                        return null;
                    }
                    nb0Var.a = string;
                    nb0Var.f = Long.valueOf(cursor2.getLong(i5));
                    nb0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        nb0Var.e = new r44(string2 == null ? cw9.f : new y44(string2), cursor2.getBlob(5));
                        cw9Var = cw9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        y44 y44Var = string3 == null ? cw9.f : new y44(string3);
                        Cursor query = cw9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int i11 = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList2.add(blob);
                                i11 += blob.length;
                            }
                            byte[] bArr3 = new byte[i11];
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                cw9 cw9Var4 = cw9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    cw9Var3 = cw9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            cw9Var = cw9Var3;
                            query.close();
                            nb0Var.e = new r44(y44Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        nb0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        nb0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        nb0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        nb0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        nb0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new dc0(j, qc0Var2, nb0Var.b()));
                    cw9Var3 = cw9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                cw9 cw9Var5 = (cw9) obj4;
                HashMap hashMap = (HashMap) obj3;
                sca scaVar = (sca) obj2;
                ArrayList arrayList3 = (ArrayList) scaVar.d;
                Cursor cursor3 = (Cursor) obj;
                cw9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    ci6 ci6Var3 = ci6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            ci6Var3 = ci6.c;
                        } else if (i14 == 2) {
                            ci6Var = ci6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new di6(j2, ci6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            ci6Var3 = ci6.e;
                        } else if (i14 == i3) {
                            ci6Var3 = ci6.f;
                        } else if (i14 == i2) {
                            ci6Var3 = ci6.h;
                        } else if (i14 == i) {
                            ci6Var3 = ci6.n;
                        } else {
                            b3i.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    ci6Var = ci6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new di6(j22, ci6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = fi6.c;
                    arrayList3.add(new fi6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long a = cw9Var5.b.a();
                SQLiteDatabase a2 = cw9Var5.a();
                a2.beginTransaction();
                try {
                    Cursor rawQuery = a2.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        tye tyeVar = new tye(rawQuery.getLong(0), a);
                        rawQuery.close();
                        a2.setTransactionSuccessful();
                        a2.endTransaction();
                        scaVar.c = tyeVar;
                        scaVar.e = new u45(new t7b(cw9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * cw9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), pb0.f.a));
                        scaVar.b = (String) cw9Var5.e.get();
                        return new pj2((tye) scaVar.c, DesugarCollections.unmodifiableList(arrayList3), (u45) scaVar.e, (String) scaVar.b);
                    } catch (Throwable th3) {
                        rawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    a2.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // cwf
    public final void b(dwf dwfVar) {
        mtf mtfVar = (mtf) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        ewf ewfVar = (ewf) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            pm.r(mtfVar.V0);
            mtfVar.U0 = false;
            if (mtfVar.z0.isTouchExplorationEnabled()) {
                dwfVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? rf6.M0(2131754726, null) : rf6.M0(2131754725, null));
            }
            ewfVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // v42
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        zk9 zk9Var = (zk9) this.b;
        hm0 hm0Var = (hm0) this.c;
        s12 s12Var = (s12) this.d;
        if (mfcVar == null || mfcVar.geo == null) {
            return;
        }
        dl9 dl9Var = zk9Var.T.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        elc elcVar = (elc) hm0Var.b;
        elcVar.geo = mfcVar.geo;
        elcVar.zoom = 15;
        if (elcVar.w <= 0 || elcVar.h <= 0) {
            elcVar.w = 600;
            elcVar.h = 400;
        }
        dl9 dl9Var2 = zk9Var.T.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        s12Var.V(true);
        zk9Var.T.post(new hk9(zk9Var, hm0Var, (byte) 0));
    }

    @Override // re9
    public final void call() {
        n41 n41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    n41Var = null;
                } else {
                    try {
                        n41Var = new n41(obj2);
                    } catch (a51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(n41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new n41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (a51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // zeb
    public final void d(Canvas canvas, RectF rectF, float f) {
        wla wlaVar = (wla) this.b;
        ya9 ya9Var = (ya9) this.c;
        int[] iArr = (int[]) this.d;
        wlaVar.d(canvas, rectF, f);
        wlaVar.g(canvas, rectF, f);
        if (wlaVar.h) {
            wlaVar.c(canvas, rectF, f);
        } else {
            wlaVar.f(canvas, rectF, f);
        }
        if (ya9Var != null && ya9Var.e0 && ya9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            ya9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // def
    public final void f(t0c t0cVar) {
        ((y5a) this.b).U0((s8d) this.c, t0cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // m11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ed2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        hm2 hm2Var = (hm2) this.b;
        k61 k61Var = (k61) this.c;
        int[] iArr = (int[]) this.d;
        qe4.b("wear-auth: /answer delivered to " + ((String) hm2Var.e));
        int i = 0;
        k61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) hm2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            wue resourceProvider = T != null ? T.getResourceProvider() : null;
            sy0 sy0Var = s5g.c;
            if (sy0Var != null) {
                sy0Var.dismiss();
                s5g.c = null;
            }
            sy0 g = dd8.g(1, resourceProvider, context, false);
            r5g r5gVar = new r5g(context);
            g.Q = r5gVar;
            LinearLayout j = dd8.j(context, 1);
            r5gVar.addView(j, g2i.e(-1, -1, ws7.D1));
            TextView b = nci.b(context, 20.0f, ave.d5, true, resourceProvider);
            dd8.o(b, 17, null, 2131742256);
            j.addView(b, g2i.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                sx3 f = wx3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                ws7.i(imageView);
                int M = pm.M(80.0f);
                int i3 = ave.xi;
                ShapeDrawable I = ave.I(M, ave.q1(0.15f, ave.u0(i3, resourceProvider)));
                xve K = bwe.K(0.15f, i3);
                imageView.setBackground(I);
                bwe.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, g2i.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, g2i.t(-2, -2, 49, 32, 12, 32, 12));
            k61 i4 = loa.i(24, resourceProvider, context, true);
            i4.setText(rf6.M0(2131742255, null));
            j.addView(i4, g2i.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = ave.U6;
            g.p0(i5);
            g.F(i5);
            s5g.c = g;
            g.show();
            i4.setOnClickListener(new ag((Object) i4, i2, (Object) g, (byte) 23));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te
    public final void q(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                wm9 wm9Var = (wm9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (wm9Var.a) {
                        case 0:
                            lm9 lm9Var = wm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            lm9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            lm9 lm9Var2 = wm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            lm9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                je8 je8Var = (je8) obj2;
                ykb ykbVar = (ykb) obj;
                rxd rxdVar = new rxd();
                rxdVar.hash = ykbVar.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ((SessionsActivity) je8Var.b)).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(rxdVar, new pa7(je8Var, ykbVar, (byte) 25));
                ((jb1) ((ps) obj3).e).dismiss();
                break;
            case 13:
                tla tlaVar = (tla) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((f8b) obj2).F(arrayList);
                j41.b0(tlaVar.k1).Q(R.raw.ic_delete, 36, rf6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                tlaVar.E(false);
                break;
            case 16:
                ((tcb) obj3).B0((rcb) obj2, (Runnable) obj, true);
                break;
            case 17:
                c0 c0Var = (c0) obj3;
                if (ave.i0(((d0) obj2).d, (yue) obj, true)) {
                    ave.s1(false, false);
                    ave.K1(ave.I, c0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                j2g j2gVar = (j2g) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                e6i.a(cVar.a, new vb((byte) 7), null, null, null, new eq0(cVar, new b2g(j2gVar, (j2gVar.getParentLayout() == null || j2gVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) j2gVar.getParentLayout().getFragmentStack().get(j2gVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new k44((u65) null, (x65) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                t11 h = bfVar.h(i, true, true);
                h.d();
                g2g g2gVar = new g2g((j2g) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p((Object) cVar2, (Object) g2gVar, obj, (byte) 18));
                break;
            default:
                e3g e3gVar = (e3g) obj3;
                h42 h42Var = (h42) obj2;
                bh2 bh2Var = (bh2) obj;
                e3gVar.getClass();
                if (h42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = h42Var.getText().toString().trim();
                    e3gVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    e3gVar.l0 = !bh2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(e3gVar.k0);
                    TextView textView = e3gVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(e3gVar.k0);
                        e3gVar.T.setVisibility(0);
                    }
                    e3gVar.M0();
                    bfVar.dismiss();
                    e3gVar.z0();
                    break;
                } else {
                    int i3 = -e3gVar.s0;
                    e3gVar.s0 = i3;
                    pm.F3(i3, h42Var, null);
                    break;
                }
        }
    }

    @Override // ni7
    public final void s(boolean z) {
        iqb iqbVar = (iqb) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        pei.l(iqbVar, null, true, null, eVar.getParentActivity(), eVar, (l5) this.d);
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        long j;
        int i3;
        jqb jqbVar;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                wu1 wu1Var = (wu1) obj;
                PhotoViewer photoViewer = ((mg8) obj3).b;
                if (arrayList.size() > 1 || ((vi7) arrayList.get(0)).a == zhf.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((vi7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            hba.B(photoViewer.X).q0(fba.d(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        hba.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    jl3Var.finishFragment();
                    if (wu1Var != null) {
                        wu1Var.o6();
                        UndoView undoView = wu1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((vi7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    vi7 vi7Var = (vi7) arrayList.get(0);
                    long j3 = vi7Var.a;
                    Bundle m = os2.m("scrollToTopOnResume", true);
                    if (nth.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (nth.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    wu1 wu1Var2 = new wu1(m);
                    if (vi7Var.b != 0) {
                        xq4.a(wu1Var2, vi7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(wu1Var2, true, false)) {
                        wu1Var2.tc(arrayList2);
                        break;
                    } else {
                        jl3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                fw8 fw8Var = (fw8) obj3;
                s8d s8dVar = (s8d) obj2;
                jl3 jl3Var2 = (jl3) obj;
                long j4 = ((vi7) arrayList.get(0)).a;
                ProfileActivity profileActivity = fw8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j4));
                if (O0 == null || (!O0.creator && ((jqbVar = O0.admin_rights) == null || !jqbVar.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = rf6.M0(2131754456, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(rf6.a0("AddMembersAlertNamesText", null, 2131754392, iif.r(s8dVar), O0 == null ? "" : O0.title));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder.j(rf6.M0(2131754456, null), new bo1((Object) fw8Var, j4, (org.telegram.ui.ActionBar.e) jl3Var, (Object) s8dVar, (byte) 8));
                    profileActivity.showDialog(bfVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(O0, s8dVar, new wt0((Object) fw8Var, j4, (Object) jl3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                zxa zxaVar = (zxa) obj3;
                nxc nxcVar = (nxc) obj2;
                jl3 jl3Var3 = (jl3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((vi7) arrayList.get(0)).a;
                    Long l = (Long) gf2.e(zxaVar.a).r.get(nxcVar.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        sk.k0(zxaVar.getContext(), zxaVar.K0, zxaVar.a, nxcVar, longValue, new a69((Object) zxaVar, j5, (Object) nxcVar, (Object) jl3Var3, (byte) 4));
                        break;
                    } else {
                        gf2.e(zxaVar.a).q(j5, new gwe(null, nxcVar.slug), null, true);
                        jl3Var3.presentFragment(wu1.ra(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ da8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
