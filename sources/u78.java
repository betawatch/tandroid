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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u78 implements NativeLifecycleLock.NativeCallable, sh7, ak3, td9, w42, fd, sv9, zac, egb, rp5, frc, mh7, g01, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u78(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // mh7
    public final void A(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        e eVar = (e) this.c;
        yoc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // ak3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // sh7
    public final void a(String str) {
        o98 o98Var = (o98) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        j63 j63Var = (j63) this.d;
        t98 t98Var = o98Var.x;
        t98Var.getStoriesController().q(t98Var.r1, str, new jp7((Object) o98Var, (Object) storyItem, (Object) j63Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // sv9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        uv9 uv9Var;
        lg6 lg6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        lg6 lg6Var2 = lg6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                uv9 uv9Var2 = (uv9) obj4;
                r90 r90Var = (r90) obj3;
                v34 v34Var = r90Var.c;
                String str = r90Var.a;
                ta0 ta0Var = (ta0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = uv9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * uv9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                s90 s90Var = uv9Var2.d;
                if (simpleQueryForLong >= s90Var.a) {
                    uv9Var2.e(1L, lg6Var2, str);
                    return -1L;
                }
                Long b2 = uv9.b(sQLiteDatabase, ta0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", ta0Var.a);
                    contentValues.put("priority", Integer.valueOf(dq8.a(ta0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = ta0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = s90Var.e;
                byte[] bArr2 = v34Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(r90Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(r90Var.e));
                contentValues2.put("payload_encoding", v34Var.a.a);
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
                uv9 uv9Var3 = (uv9) obj4;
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
                        p4d.j("Null transportName");
                        return null;
                    }
                    q90Var.a = string;
                    q90Var.f = Long.valueOf(cursor2.getLong(i5));
                    q90Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        q90Var.e = new v34(string2 == null ? uv9.f : new z34(string2), cursor2.getBlob(5));
                        uv9Var = uv9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        z34 z34Var = string3 == null ? uv9.f : new z34(string3);
                        Cursor query = uv9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                uv9 uv9Var4 = uv9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    uv9Var3 = uv9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            uv9Var = uv9Var3;
                            query.close();
                            q90Var.e = new v34(z34Var, bArr3);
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
                    uv9Var3 = uv9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                uv9 uv9Var5 = (uv9) obj4;
                HashMap hashMap = (HashMap) obj3;
                a3d a3dVar = (a3d) obj2;
                ArrayList arrayList3 = (ArrayList) a3dVar.c;
                Cursor cursor3 = (Cursor) obj;
                uv9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    lg6 lg6Var3 = lg6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            lg6Var3 = lg6.c;
                        } else if (i14 == 2) {
                            lg6Var = lg6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new mg6(j2, lg6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            lg6Var3 = lg6.e;
                        } else if (i14 == i3) {
                            lg6Var3 = lg6.f;
                        } else if (i14 == i2) {
                            lg6Var3 = lg6.h;
                        } else if (i14 == i) {
                            lg6Var3 = lg6.n;
                        } else {
                            jxe.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    lg6Var = lg6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new mg6(j22, lg6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = og6.c;
                    arrayList3.add(new og6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long e = uv9Var5.b.e();
                SQLiteDatabase a = uv9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        svb svbVar = new svb(rawQuery.getLong(0), e);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        a3dVar.b = svbVar;
                        a3dVar.d = new t15(new z8b(uv9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * uv9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), s90.f.a));
                        a3dVar.e = (String) uv9Var5.e.get();
                        return new rj2((svb) a3dVar.b, DesugarCollections.unmodifiableList(arrayList3), (t15) a3dVar.d, (String) a3dVar.e);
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
        nk9 nk9Var = (nk9) this.b;
        mk0 mk0Var = (mk0) this.c;
        s12 s12Var = (s12) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        rk9 rk9Var = nk9Var.Q.R3;
        if (rk9Var != null) {
            rk9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mk0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        rk9 rk9Var2 = nk9Var.Q.R3;
        if (rk9Var2 != null) {
            rk9Var2.h();
        }
        s12Var.a(true);
        nk9Var.Q.post(new uj9(nk9Var, mk0Var, (byte) 0));
    }

    @Override // frc
    public final void c(grc grcVar) {
        noc nocVar = (noc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        hrc hrcVar = (hrc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            hl.r(nocVar.S0);
            nocVar.R0 = false;
            if (nocVar.w0.isTouchExplorationEnabled()) {
                grcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? xd6.M0(2131754726, null) : xd6.M0(2131754725, null));
            }
            hrcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // td9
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

    @Override // zac
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((u5a) this.b).Z0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // egb
    public final void n(Canvas canvas, RectF rectF, float f) {
        cna cnaVar = (cna) this.b;
        y99 y99Var = (y99) this.c;
        int[] iArr = (int[]) this.d;
        cnaVar.c(canvas, rectF, f);
        cnaVar.f(canvas, rectF, f);
        if (cnaVar.h) {
            cnaVar.b(canvas, rectF, f);
        } else {
            cnaVar.e(canvas, rectF, f);
        }
        if (y99Var != null && y99Var.b0 && y99Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            y99Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // g01
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ed2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        km2 km2Var = (km2) this.b;
        d51 d51Var = (d51) this.c;
        int[] iArr = (int[]) this.d;
        ed4.b("wear-auth: /answer delivered to " + ((String) km2Var.e));
        int i = 0;
        d51Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) km2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            e S = LaunchActivity.S();
            trb resourceProvider = S != null ? S.getResourceProvider() : null;
            nx0 nx0Var = y0d.c;
            if (nx0Var != null) {
                nx0Var.dismiss();
                y0d.c = null;
            }
            nx0 h = jl9.h(1, resourceProvider, context, false);
            x0d x0dVar = new x0d(context);
            h.O = x0dVar;
            LinearLayout i3 = jl9.i(context, 1);
            x0dVar.addView(i3, rwe.e(-1, -1, lq7.D1));
            TextView b = r4f.b(context, 20.0f, xrb.j5, true, resourceProvider);
            jl9.p(b, 17, null, 2131742497);
            i3.addView(b, rwe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                xv3 f = bw3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                lq7.i(imageView);
                int M = hl.M(80.0f);
                int i4 = xrb.Fi;
                ShapeDrawable K = xrb.K(M, xrb.p1(0.15f, xrb.v0(i4, resourceProvider)));
                rsb K2 = vsb.K(0.15f, i4);
                imageView.setBackground(K);
                vsb.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, rwe.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            i3.addView(linearLayout, rwe.t(-2, -2, 49, 32, 12, 32, 12));
            d51 i5 = irb.i(24, resourceProvider, context, true);
            i5.setText(xd6.M0(2131742496, null));
            i3.addView(i5, rwe.t(-1, 48, 7, 12, 12, 12, 8));
            int i6 = xrb.a7;
            h.u0(i6);
            h.L(i6);
            y0d.c = h;
            h.show();
            i5.setOnClickListener(new ae((Object) i5, i2, (Object) h, (byte) 22));
        }
    }

    @Override // ak3
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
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
                PhotoViewer photoViewer = ((ne8) obj3).b;
                if (arrayList.size() > 1 || ((th7) arrayList.get(0)).a == wec.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((th7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            kba.B(photoViewer.U).q0(iba.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        kba.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    gk3Var.finishFragment();
                    if (cv1Var != null) {
                        cv1Var.h6();
                        UndoView undoView = cv1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((th7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    th7 th7Var = (th7) arrayList.get(0);
                    long j3 = th7Var.a;
                    Bundle l = ls2.l("scrollToTopOnResume", true);
                    if (ig3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (ig3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    cv1 cv1Var2 = new cv1(l);
                    if (th7Var.b != 0) {
                        up4.a(cv1Var2, th7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(cv1Var2, true, false)) {
                        cv1Var2.bc(arrayList2);
                        break;
                    } else {
                        gk3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                ru8 ru8Var = (ru8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                gk3 gk3Var2 = (gk3) obj;
                long j4 = ((th7) arrayList.get(0)).a;
                ProfileActivity profileActivity = ru8Var.b;
                i3 = ((e) profileActivity).currentAccount;
                TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = xd6.M0(2131754456, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M02;
                    idVar.U = hl.T2(xd6.a0("AddMembersAlertNamesText", null, 2131754392, jfc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder.j(xd6.M0(2131754456, null), new ln1((Object) ru8Var, j4, (e) gk3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(idVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new ps0((Object) ru8Var, j4, (Object) gk3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                sya syaVar = (sya) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                gk3 gk3Var3 = (gk3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((th7) arrayList.get(0)).a;
                    Long l2 = (Long) kf2.e(syaVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        jj.k0(syaVar.getContext(), syaVar.J0, syaVar.a, tL_starGiftUnique, longValue, new n49((Object) syaVar, j5, (TLObject) tL_starGiftUnique, (Object) gk3Var3, (byte) 4));
                        break;
                    } else {
                        kf2.e(syaVar.a).q(j5, new atb(null, tL_starGiftUnique.slug), null, true);
                        gk3Var3.presentFragment(cv1.fa(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd
    public final void u(id idVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 23;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                mm9 mm9Var = (mm9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (mm9Var.a) {
                        case 0:
                            bm9 bm9Var = mm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            bm9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            bm9 bm9Var2 = mm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            bm9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                nea neaVar = (nea) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((e) neaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new bo7(neaVar, tL_authorization, b2));
                ((xca) obj3).d.dismiss();
                break;
            case 13:
                yma ymaVar = (yma) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((m9b) obj2).F(arrayList);
                e31.b0(ymaVar.y1).Q(R.raw.ic_delete, 36, xd6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                ymaVar.E(false);
                break;
            case 16:
                ((udb) obj3).H0((sdb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (xrb.j0(((g0) obj2).d, (vrb) obj, true)) {
                    xrb.r1(false, false);
                    xrb.I1(xrb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                nxc nxcVar = (nxc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                n48.a(cVar.a, new sb((byte) 7), null, null, null, new qo0(cVar, new wu9(nxcVar, (nxcVar.getParentLayout() == null || nxcVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (e) nxcVar.getParentLayout().getFragmentStack().get(nxcVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new o34((qm4) null, (y35) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                m01 g = idVar.g(i, true, true);
                g.d();
                kxc kxcVar = new kxc((nxc) obj3, g, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) kxcVar, obj, (byte) 18));
                break;
            default:
                kyc kycVar = (kyc) obj3;
                k42 k42Var = (k42) obj2;
                ch2 ch2Var = (ch2) obj;
                kycVar.getClass();
                if (k42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = k42Var.getText().toString().trim();
                    kycVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    kycVar.i0 = !ch2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(kycVar.h0);
                    TextView textView = kycVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(kycVar.h0);
                        kycVar.Q.setVisibility(0);
                    }
                    kycVar.D0();
                    idVar.dismiss();
                    kycVar.r0();
                    break;
                } else {
                    int i3 = -kycVar.p0;
                    kycVar.p0 = i3;
                    hl.B3(i3, k42Var, null);
                    break;
                }
        }
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        xub xubVar = (xub) this.b;
        xe2 xe2Var = (xe2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        pp5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = xe2Var.b;
        if (drawable instanceof sj7) {
            sj7 sj7Var = (sj7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            sj7Var.r((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, xub.f(bitmap));
            sj7Var.s(xubVar.M);
            xubVar.invalidate();
        }
    }

    public /* synthetic */ u78(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
