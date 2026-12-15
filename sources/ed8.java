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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed8 implements NativeLifecycleLock.NativeCallable, xl7, im3, dj9, g62, vd, y0a, jhc, imb, xt5, mxc, ql7, o11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ed8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // im3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // xl7
    public final void a(String str) {
        ze8 ze8Var = (ze8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        s83 s83Var = (s83) this.d;
        ef8 ef8Var = ze8Var.x;
        ef8Var.getStoriesController().q(ef8Var.c1, str, new xt7((Object) ze8Var, (Object) storyItem, (Object) s83Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // y0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        a1a a1aVar;
        vk6 vk6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        vk6 vk6Var2 = vk6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                a1a a1aVar2 = (a1a) obj4;
                ab0 ab0Var = (ab0) obj3;
                j64 j64Var = ab0Var.c;
                String str = ab0Var.a;
                cc0 cc0Var = (cc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = a1aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * a1aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                bb0 bb0Var = a1aVar2.d;
                if (simpleQueryForLong >= bb0Var.a) {
                    a1aVar2.e(1L, vk6Var2, str);
                    return -1L;
                }
                Long b2 = a1a.b(sQLiteDatabase, cc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", cc0Var.a);
                    contentValues.put("priority", Integer.valueOf(nv8.a(cc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = cc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = bb0Var.e;
                byte[] bArr2 = j64Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ab0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ab0Var.e));
                contentValues2.put("payload_encoding", j64Var.a.a);
                contentValues2.put("code", ab0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", ab0Var.g);
                contentValues2.put("pseudonymous_id", ab0Var.h);
                contentValues2.put("experiment_ids_clear_blob", ab0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", ab0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(ab0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                a1a a1aVar3 = (a1a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                cc0 cc0Var2 = (cc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    za0 za0Var = new za0();
                    za0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        xad.f("Null transportName");
                        return null;
                    }
                    za0Var.a = string;
                    za0Var.f = Long.valueOf(cursor2.getLong(i5));
                    za0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        za0Var.e = new j64(string2 == null ? a1a.f : new n64(string2), cursor2.getBlob(5));
                        a1aVar = a1aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        n64 n64Var = string3 == null ? a1a.f : new n64(string3);
                        Cursor query = a1aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                a1a a1aVar4 = a1aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    a1aVar3 = a1aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            a1aVar = a1aVar3;
                            query.close();
                            za0Var.e = new j64(n64Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        za0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        za0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        za0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        za0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        za0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new pb0(j, cc0Var2, za0Var.b()));
                    a1aVar3 = a1aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                a1a a1aVar5 = (a1a) obj4;
                HashMap hashMap = (HashMap) obj3;
                o9d o9dVar = (o9d) obj2;
                ArrayList arrayList3 = (ArrayList) o9dVar.b;
                Cursor cursor3 = (Cursor) obj;
                a1aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    vk6 vk6Var3 = vk6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            vk6Var3 = vk6.c;
                        } else if (i14 == 2) {
                            vk6Var = vk6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new wk6(j2, vk6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            vk6Var3 = vk6.e;
                        } else if (i14 == i3) {
                            vk6Var3 = vk6.f;
                        } else if (i14 == i2) {
                            vk6Var3 = vk6.h;
                        } else if (i14 == i) {
                            vk6Var3 = vk6.n;
                        } else {
                            z3f.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    vk6Var = vk6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new wk6(j22, vk6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = yk6.c;
                    arrayList3.add(new yk6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long c = a1aVar5.b.c();
                SQLiteDatabase a = a1aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        c2c c2cVar = new c2c(rawQuery.getLong(0), c);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        o9dVar.a = c2cVar;
                        o9dVar.c = new w55(new bfb(a1aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * a1aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), bb0.f.a));
                        o9dVar.d = (String) a1aVar5.e.get();
                        return new sl2((c2c) o9dVar.a, DesugarCollections.unmodifiableList(arrayList3), (w55) o9dVar.c, (String) o9dVar.d);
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

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tp9 tp9Var = (tp9) this.b;
        wl0 wl0Var = (wl0) this.c;
        b32 b32Var = (b32) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        xp9 xp9Var = tp9Var.Q.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) wl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        xp9 xp9Var2 = tp9Var.Q.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        b32Var.W(true);
        tp9Var.Q.post(new zo9(tp9Var, wl0Var, (byte) 0));
    }

    @Override // mxc
    public final void c(nxc nxcVar) {
        wuc wucVar = (wuc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        oxc oxcVar = (oxc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bm.r(wucVar.S0);
            wucVar.R0 = false;
            if (wucVar.w0.isTouchExplorationEnabled()) {
                nxcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? hi6.M0(2131754726, null) : hi6.M0(2131754725, null));
            }
            oxcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // dj9
    public final void call() {
        q41 q41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    q41Var = null;
                } else {
                    try {
                        q41Var = new q41(obj2);
                    } catch (d51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(q41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new q41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (d51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // jhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((aba) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // imb
    public final void m(Canvas canvas, RectF rectF, float f) {
        tsa tsaVar = (tsa) this.b;
        kf9 kf9Var = (kf9) this.c;
        int[] iArr = (int[]) this.d;
        tsaVar.c(canvas, rectF, f);
        tsaVar.f(canvas, rectF, f);
        if (tsaVar.h) {
            tsaVar.b(canvas, rectF, f);
        } else {
            tsaVar.e(canvas, rectF, f);
        }
        if (kf9Var != null && kf9Var.b0 && kf9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            kf9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // ql7
    public final void n(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        hvc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                rr9 rr9Var = (rr9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (rr9Var.a) {
                        case 0:
                            gr9 gr9Var = rr9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            gr9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            gr9 gr9Var2 = rr9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            gr9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                aka akaVar = (aka) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) akaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new cs7(akaVar, tL_authorization, (byte) 22));
                ((jia) obj3).d.dismiss();
                break;
            case 13:
                qsa qsaVar = (qsa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((ofb) obj2).F(arrayList);
                m41.b0(qsaVar.y1).Q(R.raw.ic_delete, 36, hi6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                qsaVar.F(false);
                break;
            case 16:
                ((yjb) obj3).B0((wjb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (cyb.h0(((g0) obj2).d, (ayb) obj, true)) {
                    cyb.r1(false, false);
                    cyb.J1(cyb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                x3d x3dVar = (x3d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                y98.a(cVar.a, new vb((byte) 7), null, null, null, new zp0(cVar, new to9(x3dVar, (x3dVar.getParentLayout() == null || x3dVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) x3dVar.getParentLayout().getFragmentStack().get(x3dVar.getParentLayout().getFragmentStack().size() - 2), (byte) 26), (byte) 4), false, true, new c64((kl4) null, (b85) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                u11 h = deVar.h(i, true, true);
                h.d();
                u3d u3dVar = new u3d((x3d) obj3, h, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) u3dVar, obj, (byte) 18));
                break;
            default:
                t4d t4dVar = (t4d) obj3;
                s52 s52Var = (s52) obj2;
                dj2 dj2Var = (dj2) obj;
                t4dVar.getClass();
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = s52Var.getText().toString().trim();
                    t4dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    t4dVar.i0 = !dj2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(t4dVar.h0);
                    TextView textView = t4dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(t4dVar.h0);
                        t4dVar.Q.setVisibility(0);
                    }
                    t4dVar.F0();
                    deVar.dismiss();
                    t4dVar.t0();
                    break;
                } else {
                    int i3 = -t4dVar.p0;
                    t4dVar.p0 = i3;
                    bm.D3(i3, s52Var, null);
                    break;
                }
        }
    }

    @Override // o11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ze2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        mo2 mo2Var = (mo2) this.b;
        o61 o61Var = (o61) this.c;
        int[] iArr = (int[]) this.d;
        bg4.b("wear-auth: /answer delivered to " + ((String) mo2Var.e));
        int i = 0;
        o61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) mo2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            yxb resourceProvider = S != null ? S.getResourceProvider() : null;
            vy0 vy0Var = m7d.c;
            if (vy0Var != null) {
                vy0Var.dismiss();
                m7d.c = null;
            }
            vy0 g = ps9.g(1, resourceProvider, context, false);
            l7d l7dVar = new l7d(context);
            g.N = l7dVar;
            LinearLayout i3 = ps9.i(context, 1);
            l7dVar.addView(i3, h3f.e(-1, -1, rv7.D1));
            TextView b = kbf.b(context, 20.0f, cyb.d5, true, resourceProvider);
            ps9.p(b, 17, null, 2131742404);
            i3.addView(b, h3f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                my3 f = qy3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                rv7.i(imageView);
                int M = bm.M(80.0f);
                int i4 = cyb.xi;
                ShapeDrawable H = cyb.H(M, cyb.p1(0.15f, cyb.u0(i4, resourceProvider)));
                azb K = ezb.K(0.15f, i4);
                imageView.setBackground(H);
                ezb.j(imageView, H, K, null, resourceProvider);
                linearLayout.addView(imageView, h3f.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            i3.addView(linearLayout, h3f.t(-2, -2, 49, 32, 12, 32, 12));
            o61 i5 = j4c.i(24, resourceProvider, context, true);
            i5.setText(hi6.M0(2131742403, null));
            i3.addView(i5, h3f.t(-1, 48, 7, 12, 12, 12, 8));
            int i6 = cyb.U6;
            g.p0(i6);
            g.I(i6);
            m7d.c = g;
            g.show();
            i5.setOnClickListener(new ue((Object) i5, i2, (Object) g, (byte) 23));
        }
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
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
                gw1 gw1Var = (gw1) obj;
                PhotoViewer photoViewer = ((wj8) obj3).b;
                if (arrayList.size() > 1 || ((yl7) arrayList.get(0)).a == dlc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((yl7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            qga.B(photoViewer.U).q0(oga.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        qga.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                    if (gw1Var != null) {
                        gw1Var.h6();
                        UndoView undoView = gw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((yl7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    yl7 yl7Var = (yl7) arrayList.get(0);
                    long j3 = yl7Var.a;
                    Bundle j4 = zu2.j("scrollToTopOnResume", true);
                    if (si3.B(j3)) {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (si3.D(j3)) {
                        j4.putLong("user_id", j3);
                    } else {
                        j4.putLong("chat_id", -j3);
                    }
                    gw1 gw1Var2 = new gw1(j4);
                    if (yl7Var.b != 0) {
                        os4.a(gw1Var2, yl7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(gw1Var2, true, false)) {
                        gw1Var2.bc(arrayList2);
                        break;
                    } else {
                        om3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                f09 f09Var = (f09) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                om3 om3Var2 = (om3) obj;
                long j5 = ((yl7) arrayList.get(0)).a;
                ProfileActivity profileActivity = f09Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(-j5));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = hi6.M0(2131754456, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(hi6.a0("AddMembersAlertNamesText", null, 2131754392, rlc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(hi6.M0(2131754456, null), new fp1((Object) f09Var, j5, (org.telegram.ui.ActionBar.e) om3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(deVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new yt0((Object) f09Var, j5, (Object) om3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                s4b s4bVar = (s4b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                om3 om3Var3 = (om3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j6 = ((yl7) arrayList.get(0)).a;
                    Long l = (Long) hh2.e(s4bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j6) {
                        dk.k0(s4bVar.getContext(), s4bVar.H0, s4bVar.a, tL_starGiftUnique, longValue, new ba9((Object) s4bVar, j6, (TLObject) tL_starGiftUnique, (Object) om3Var3, (byte) 4));
                        break;
                    } else {
                        hh2.e(s4bVar.a).q(j6, new jzb(null, tL_starGiftUnique.slug), null, true);
                        om3Var3.presentFragment(gw1.da(j6), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        h1c h1cVar = (h1c) this.b;
        ug2 ug2Var = (ug2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        vt5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = ug2Var.b;
        if (drawable instanceof xn7) {
            xn7 xn7Var = (xn7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            xn7Var.v((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, h1c.f(bitmap));
            xn7Var.w(h1cVar.M);
            h1cVar.invalidate();
        }
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ ed8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
