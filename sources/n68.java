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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n68 implements NativeLifecycleLock.NativeCallable, pg7, xj3, mc9, w42, ed, ku9, s9c, xeb, no5, vpc, jg7, g01, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n68(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // jg7
    public final void A(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        e eVar = (e) this.c;
        pnc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // xj3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // pg7
    public final void a(String str) {
        h88 h88Var = (h88) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        g63 g63Var = (g63) this.d;
        m88 m88Var = h88Var.x;
        m88Var.getStoriesController().q(m88Var.l1, str, new uu7((Object) h88Var, (Object) storyItem, (Object) g63Var, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // ku9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        mu9 mu9Var;
        gf6 gf6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        gf6 gf6Var2 = gf6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                mu9 mu9Var2 = (mu9) obj4;
                r90 r90Var = (r90) obj3;
                s34 s34Var = r90Var.c;
                String str = r90Var.a;
                ta0 ta0Var = (ta0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = mu9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * mu9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                s90 s90Var = mu9Var2.d;
                if (simpleQueryForLong >= s90Var.a) {
                    mu9Var2.e(1L, gf6Var2, str);
                    return -1L;
                }
                Long b2 = mu9.b(sQLiteDatabase, ta0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", ta0Var.a);
                    contentValues.put("priority", Integer.valueOf(vo8.a(ta0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = ta0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = s90Var.e;
                byte[] bArr2 = s34Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(r90Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(r90Var.e));
                contentValues2.put("payload_encoding", s34Var.a.a);
                contentValues2.put("code", r90Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", r90Var.g);
                contentValues2.put("pseudonymous_id", r90Var.h);
                contentValues2.put("experiment_ids_clear_blob", r90Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", r90Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(r90Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                mu9 mu9Var3 = (mu9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ta0 ta0Var2 = (ta0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    q90 q90Var = new q90();
                    q90Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        m6d.h("Null transportName");
                        return null;
                    }
                    q90Var.a = string;
                    q90Var.f = Long.valueOf(cursor2.getLong(i5));
                    q90Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        q90Var.e = new s34(string2 == null ? mu9.f : new w34(string2), cursor2.getBlob(5));
                        mu9Var = mu9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        w34 w34Var = string3 == null ? mu9.f : new w34(string3);
                        Cursor query = mu9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                mu9 mu9Var4 = mu9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    mu9Var3 = mu9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            mu9Var = mu9Var3;
                            query.close();
                            q90Var.e = new s34(w34Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        q90Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        q90Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        q90Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        q90Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        q90Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new ga0(j, ta0Var2, q90Var.b()));
                    mu9Var3 = mu9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                mu9 mu9Var5 = (mu9) obj4;
                HashMap hashMap = (HashMap) obj3;
                i1d i1dVar = (i1d) obj2;
                ArrayList arrayList3 = (ArrayList) i1dVar.c;
                Cursor cursor3 = (Cursor) obj;
                mu9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    gf6 gf6Var3 = gf6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            gf6Var3 = gf6.c;
                        } else if (i14 == 2) {
                            gf6Var = gf6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new hf6(j2, gf6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            gf6Var3 = gf6.e;
                        } else if (i14 == i3) {
                            gf6Var3 = gf6.f;
                        } else if (i14 == i2) {
                            gf6Var3 = gf6.h;
                        } else if (i14 == i) {
                            gf6Var3 = gf6.n;
                        } else {
                            mve.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    gf6Var = gf6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new hf6(j22, gf6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = jf6.c;
                    arrayList3.add(new jf6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long e = mu9Var5.b.e();
                SQLiteDatabase a = mu9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        lub lubVar = new lub(rawQuery.getLong(0), e);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        i1dVar.b = lubVar;
                        i1dVar.d = new y05(new s7b(mu9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * mu9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), s90.f.a));
                        i1dVar.e = (String) mu9Var5.e.get();
                        return new qj2((lub) i1dVar.b, DesugarCollections.unmodifiableList(arrayList3), (y05) i1dVar.d, (String) i1dVar.e);
                    } catch (Throwable th3) {
                        rawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    a.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // w42
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        gj9 gj9Var = (gj9) this.b;
        mk0 mk0Var = (mk0) this.c;
        s12 s12Var = (s12) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        kj9 kj9Var = gj9Var.Q.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mk0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        kj9 kj9Var2 = gj9Var.Q.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        s12Var.a(true);
        gj9Var.Q.post(new ni9(gj9Var, mk0Var, (byte) 0));
    }

    @Override // vpc
    public final void c(wpc wpcVar) {
        enc encVar = (enc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        xpc xpcVar = (xpc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            gl.r(encVar.S0);
            encVar.R0 = false;
            if (encVar.w0.isTouchExplorationEnabled()) {
                wpcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? sc6.M0(2131754726, null) : sc6.M0(2131754725, null));
            }
            xpcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // mc9
    public final void call() {
        i31 i31Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    i31Var = null;
                } else {
                    try {
                        i31Var = new i31(obj2);
                    } catch (v31 e) {
                        androidx.car.app.utils.e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(i31Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new i31(new FailureResponse((Exception) obj2)));
                    break;
                } catch (v31 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // s9c
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((m4a) this.b).Z0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // xeb
    public final void m(Canvas canvas, RectF rectF, float f) {
        vla vlaVar = (vla) this.b;
        s89 s89Var = (s89) this.c;
        int[] iArr = (int[]) this.d;
        vlaVar.c(canvas, rectF, f);
        vlaVar.f(canvas, rectF, f);
        if (vlaVar.h) {
            vlaVar.b(canvas, rectF, f);
        } else {
            vlaVar.e(canvas, rectF, f);
        }
        if (s89Var != null && s89Var.b0 && s89Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            s89Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // g01
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((dd2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        jm2 jm2Var = (jm2) this.b;
        d51 d51Var = (d51) this.c;
        int[] iArr = (int[]) this.d;
        yc4.b("wear-auth: /answer delivered to " + ((String) jm2Var.e));
        int i = 0;
        d51Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) jm2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            e S = LaunchActivity.S();
            kqb resourceProvider = S != null ? S.getResourceProvider() : null;
            nx0 nx0Var = izc.c;
            if (nx0Var != null) {
                nx0Var.dismiss();
                izc.c = null;
            }
            nx0 h = ck9.h(1, resourceProvider, context, false);
            hzc hzcVar = new hzc(context);
            h.O = hzcVar;
            LinearLayout j = ck9.j(context, 1);
            hzcVar.addView(j, que.e(-1, -1, ep7.D1));
            TextView b = y2f.b(context, 20.0f, pqb.j5, true, resourceProvider);
            ck9.q(b, 17, null, 2131742570);
            j.addView(b, que.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                uv3 f = yv3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                ep7.i(imageView);
                int M = gl.M(80.0f);
                int i3 = pqb.Fi;
                ShapeDrawable K = pqb.K(M, pqb.p1(0.15f, pqb.v0(i3, resourceProvider)));
                jrb K2 = nrb.K(0.15f, i3);
                imageView.setBackground(K);
                nrb.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, que.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, que.t(-2, -2, 49, 32, 12, 32, 12));
            d51 i4 = mqb.i(24, resourceProvider, context, true);
            i4.setText(sc6.M0(2131742569, null));
            j.addView(i4, que.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = pqb.a7;
            h.t0(i5);
            h.L(i5);
            izc.c = h;
            h.show();
            i4.setOnClickListener(new zd((Object) i4, i2, (Object) h, (byte) 22));
        }
    }

    @Override // xj3
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        long j;
        int i3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                cv1 cv1Var = (cv1) obj;
                PhotoViewer photoViewer = ((fd8) obj3).b;
                if (arrayList.size() > 1 || ((qg7) arrayList.get(0)).a == pdc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((qg7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            eaa.B(photoViewer.U).q0(caa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        eaa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    dk3Var.finishFragment();
                    if (cv1Var != null) {
                        cv1Var.h6();
                        UndoView undoView = cv1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((qg7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    qg7 qg7Var = (qg7) arrayList.get(0);
                    long j3 = qg7Var.a;
                    Bundle l = ks2.l("scrollToTopOnResume", true);
                    if (fg3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fg3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    cv1 cv1Var2 = new cv1(l);
                    if (qg7Var.b != 0) {
                        pp4.a(cv1Var2, qg7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(cv1Var2, true, false)) {
                        cv1Var2.bc(arrayList2);
                        break;
                    } else {
                        dk3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                it8 it8Var = (it8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                dk3 dk3Var2 = (dk3) obj;
                long j4 = ((qg7) arrayList.get(0)).a;
                ProfileActivity profileActivity = it8Var.b;
                i3 = ((e) profileActivity).currentAccount;
                TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = sc6.M0(2131754456, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    hdVar.U = gl.T2(sc6.a0("AddMembersAlertNamesText", null, 2131754392, cec.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    alertDialog$Builder.j(sc6.M0(2131754456, null), new ln1((Object) it8Var, j4, (e) dk3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(hdVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new ps0((Object) it8Var, j4, (Object) dk3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                kxa kxaVar = (kxa) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                dk3 dk3Var3 = (dk3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((qg7) arrayList.get(0)).a;
                    Long l2 = (Long) jf2.e(kxaVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        ij.k0(kxaVar.getContext(), kxaVar.J0, kxaVar.a, tL_starGiftUnique, longValue, new h39((Object) kxaVar, j5, (TLObject) tL_starGiftUnique, (Object) dk3Var3, (byte) 4));
                        break;
                    } else {
                        jf2.e(kxaVar.a).q(j5, new srb(null, tL_starGiftUnique.slug), null, true);
                        dk3Var3.presentFragment(cv1.ga(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        ptb ptbVar = (ptb) this.b;
        we2 we2Var = (we2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        lo5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = we2Var.b;
        if (drawable instanceof pi7) {
            pi7 pi7Var = (pi7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            pi7Var.r((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, ptb.f(bitmap));
            pi7Var.s(ptbVar.M);
            ptbVar.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void w(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                fl9 fl9Var = (fl9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (fl9Var.a) {
                        case 0:
                            uk9 uk9Var = fl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            uk9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            uk9 uk9Var2 = fl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            uk9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                hda hdaVar = (hda) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((e) hdaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new zm7(hdaVar, tL_authorization, (byte) 23));
                ((rba) obj3).d.dismiss();
                break;
            case 13:
                sla slaVar = (sla) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((f8b) obj2).F(arrayList);
                e31.b0(slaVar.y1).Q(R.raw.ic_delete, 36, sc6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                slaVar.E(false);
                break;
            case 16:
                ((ocb) obj3).H0((mcb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (pqb.j0(((g0) obj2).d, (nqb) obj, true)) {
                    pqb.r1(false, false);
                    pqb.I1(pqb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                cwc cwcVar = (cwc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                g38.a(cVar.a, new rb((byte) 7), null, null, null, new qo0(cVar, new tw9(cwcVar, (cwcVar.getParentLayout() == null || cwcVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (e) cwcVar.getParentLayout().getFragmentStack().get(cwcVar.getParentLayout().getFragmentStack().size() - 2), (byte) 22), (byte) 4), false, true, new l34((lm4) null, (d35) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                m01 g = hdVar.g(i, true, true);
                g.d();
                zvc zvcVar = new zvc((cwc) obj3, g, objArr == true ? 1 : 0);
                c.P("disable backup: getting phrase...");
                cVar2.E(false, true, false, new p((Object) cVar2, (Object) zvcVar, obj, (byte) 18));
                break;
            default:
                zwc zwcVar = (zwc) obj3;
                k42 k42Var = (k42) obj2;
                bh2 bh2Var = (bh2) obj;
                zwcVar.getClass();
                if (k42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = k42Var.getText().toString().trim();
                    zwcVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    zwcVar.i0 = !bh2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(zwcVar.h0);
                    TextView textView = zwcVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(zwcVar.h0);
                        zwcVar.Q.setVisibility(0);
                    }
                    zwcVar.D0();
                    hdVar.dismiss();
                    zwcVar.q0();
                    break;
                } else {
                    int i3 = -zwcVar.p0;
                    zwcVar.p0 = i3;
                    gl.B3(i3, k42Var, null);
                    break;
                }
        }
    }

    public /* synthetic */ n68(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
