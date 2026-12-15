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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd8 implements NativeLifecycleLock.NativeCallable, yl7, im3, ej9, g62, vd, z0a, lhc, lmb, yt5, pxc, rl7, o11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fd8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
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

    @Override // yl7
    public final void a(String str) {
        af8 af8Var = (af8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        s83 s83Var = (s83) this.d;
        ff8 ff8Var = af8Var.x;
        ff8Var.getStoriesController().q(ff8Var.c1, str, new yt7((Object) af8Var, (Object) storyItem, (Object) s83Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // z0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        b1a b1aVar;
        wk6 wk6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        wk6 wk6Var2 = wk6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                b1a b1aVar2 = (b1a) obj4;
                ab0 ab0Var = (ab0) obj3;
                k64 k64Var = ab0Var.c;
                String str = ab0Var.a;
                cc0 cc0Var = (cc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = b1aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * b1aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                bb0 bb0Var = b1aVar2.d;
                if (simpleQueryForLong >= bb0Var.a) {
                    b1aVar2.e(1L, wk6Var2, str);
                    return -1L;
                }
                Long b2 = b1a.b(sQLiteDatabase, cc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", cc0Var.a);
                    contentValues.put("priority", Integer.valueOf(ov8.a(cc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = cc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = bb0Var.e;
                byte[] bArr2 = k64Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ab0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ab0Var.e));
                contentValues2.put("payload_encoding", k64Var.a.a);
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
                b1a b1aVar3 = (b1a) obj4;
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
                        zad.f("Null transportName");
                        return null;
                    }
                    za0Var.a = string;
                    za0Var.f = Long.valueOf(cursor2.getLong(i5));
                    za0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        za0Var.e = new k64(string2 == null ? b1a.f : new o64(string2), cursor2.getBlob(5));
                        b1aVar = b1aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        o64 o64Var = string3 == null ? b1a.f : new o64(string3);
                        Cursor query = b1aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                b1a b1aVar4 = b1aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    b1aVar3 = b1aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            b1aVar = b1aVar3;
                            query.close();
                            za0Var.e = new k64(o64Var, bArr3);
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
                    b1aVar3 = b1aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                b1a b1aVar5 = (b1a) obj4;
                HashMap hashMap = (HashMap) obj3;
                q9d q9dVar = (q9d) obj2;
                ArrayList arrayList3 = (ArrayList) q9dVar.b;
                Cursor cursor3 = (Cursor) obj;
                b1aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    wk6 wk6Var3 = wk6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            wk6Var3 = wk6.c;
                        } else if (i14 == 2) {
                            wk6Var = wk6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new xk6(j2, wk6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            wk6Var3 = wk6.e;
                        } else if (i14 == i3) {
                            wk6Var3 = wk6.f;
                        } else if (i14 == i2) {
                            wk6Var3 = wk6.h;
                        } else if (i14 == i) {
                            wk6Var3 = wk6.n;
                        } else {
                            b4f.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    wk6Var = wk6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new xk6(j22, wk6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = zk6.c;
                    arrayList3.add(new zk6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long c = b1aVar5.b.c();
                SQLiteDatabase a = b1aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        e2c e2cVar = new e2c(rawQuery.getLong(0), c);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        q9dVar.a = e2cVar;
                        q9dVar.c = new x55(new cfb(b1aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * b1aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), bb0.f.a));
                        q9dVar.d = (String) b1aVar5.e.get();
                        return new sl2((e2c) q9dVar.a, DesugarCollections.unmodifiableList(arrayList3), (x55) q9dVar.c, (String) q9dVar.d);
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
        up9 up9Var = (up9) this.b;
        wl0 wl0Var = (wl0) this.c;
        b32 b32Var = (b32) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        yp9 yp9Var = up9Var.Q.S3;
        if (yp9Var != null) {
            yp9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) wl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        yp9 yp9Var2 = up9Var.Q.S3;
        if (yp9Var2 != null) {
            yp9Var2.h();
        }
        b32Var.W(true);
        up9Var.Q.post(new ap9(up9Var, wl0Var, (byte) 0));
    }

    @Override // pxc
    public final void c(qxc qxcVar) {
        yuc yucVar = (yuc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        rxc rxcVar = (rxc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bm.r(yucVar.S0);
            yucVar.R0 = false;
            if (yucVar.w0.isTouchExplorationEnabled()) {
                qxcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? ii6.M0(2131754726, null) : ii6.M0(2131754725, null));
            }
            rxcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // ej9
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

    @Override // lhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((bba) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // lmb
    public final void m(Canvas canvas, RectF rectF, float f) {
        usa usaVar = (usa) this.b;
        lf9 lf9Var = (lf9) this.c;
        int[] iArr = (int[]) this.d;
        usaVar.c(canvas, rectF, f);
        usaVar.f(canvas, rectF, f);
        if (usaVar.h) {
            usaVar.b(canvas, rectF, f);
        } else {
            usaVar.e(canvas, rectF, f);
        }
        if (lf9Var != null && lf9Var.b0 && lf9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            lf9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // rl7
    public final void n(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        jvc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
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
                sr9 sr9Var = (sr9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (sr9Var.a) {
                        case 0:
                            hr9 hr9Var = sr9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            hr9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            hr9 hr9Var2 = sr9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            hr9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                bka bkaVar = (bka) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) bkaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new ds7(bkaVar, tL_authorization, (byte) 22));
                ((kia) obj3).d.dismiss();
                break;
            case 13:
                rsa rsaVar = (rsa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((pfb) obj2).F(arrayList);
                m41.b0(rsaVar.y1).Q(R.raw.ic_delete, 36, ii6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                rsaVar.F(false);
                break;
            case 16:
                ((bkb) obj3).B0((zjb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (eyb.h0(((g0) obj2).d, (cyb) obj, true)) {
                    eyb.r1(false, false);
                    eyb.J1(eyb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                z3d z3dVar = (z3d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                z98.a(cVar.a, new vb((byte) 7), null, null, null, new zp0(cVar, new uo9(z3dVar, (z3dVar.getParentLayout() == null || z3dVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) z3dVar.getParentLayout().getFragmentStack().get(z3dVar.getParentLayout().getFragmentStack().size() - 2), (byte) 26), (byte) 4), false, true, new d64((ll4) null, (c85) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                u11 h = deVar.h(i, true, true);
                h.d();
                w3d w3dVar = new w3d((z3d) obj3, h, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) w3dVar, obj, (byte) 18));
                break;
            default:
                v4d v4dVar = (v4d) obj3;
                s52 s52Var = (s52) obj2;
                dj2 dj2Var = (dj2) obj;
                v4dVar.getClass();
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = s52Var.getText().toString().trim();
                    v4dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    v4dVar.i0 = !dj2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(v4dVar.h0);
                    TextView textView = v4dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(v4dVar.h0);
                        v4dVar.Q.setVisibility(0);
                    }
                    v4dVar.F0();
                    deVar.dismiss();
                    v4dVar.t0();
                    break;
                } else {
                    int i3 = -v4dVar.p0;
                    v4dVar.p0 = i3;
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
        cg4.b("wear-auth: /answer delivered to " + ((String) mo2Var.e));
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
            ayb resourceProvider = S != null ? S.getResourceProvider() : null;
            vy0 vy0Var = o7d.c;
            if (vy0Var != null) {
                vy0Var.dismiss();
                o7d.c = null;
            }
            vy0 g = qs9.g(1, resourceProvider, context, false);
            n7d n7dVar = new n7d(context);
            g.N = n7dVar;
            LinearLayout i3 = qs9.i(context, 1);
            n7dVar.addView(i3, j3f.e(-1, -1, sv7.D1));
            TextView b = mbf.b(context, 20.0f, eyb.d5, true, resourceProvider);
            qs9.p(b, 17, null, 2131742404);
            i3.addView(b, j3f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                ny3 f = ry3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                sv7.i(imageView);
                int M = bm.M(80.0f);
                int i4 = eyb.xi;
                ShapeDrawable H = eyb.H(M, eyb.p1(0.15f, eyb.u0(i4, resourceProvider)));
                czb K = gzb.K(0.15f, i4);
                imageView.setBackground(H);
                gzb.j(imageView, H, K, null, resourceProvider);
                linearLayout.addView(imageView, j3f.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            i3.addView(linearLayout, j3f.t(-2, -2, 49, 32, 12, 32, 12));
            o61 i5 = l4c.i(24, resourceProvider, context, true);
            i5.setText(ii6.M0(2131742403, null));
            i3.addView(i5, j3f.t(-1, 48, 7, 12, 12, 12, 8));
            int i6 = eyb.U6;
            g.p0(i6);
            g.I(i6);
            o7d.c = g;
            g.show();
            i5.setOnClickListener(new ue((Object) i5, i2, (Object) g, (byte) 23));
        }
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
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
                PhotoViewer photoViewer = ((xj8) obj3).b;
                if (arrayList.size() > 1 || ((zl7) arrayList.get(0)).a == glc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((zl7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            rga.B(photoViewer.U).q0(pga.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        rga.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                    if (gw1Var != null) {
                        gw1Var.h6();
                        UndoView undoView = gw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((zl7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    zl7 zl7Var = (zl7) arrayList.get(0);
                    long j3 = zl7Var.a;
                    Bundle j4 = zu2.j("scrollToTopOnResume", true);
                    if (si3.B(j3)) {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (si3.D(j3)) {
                        j4.putLong("user_id", j3);
                    } else {
                        j4.putLong("chat_id", -j3);
                    }
                    gw1 gw1Var2 = new gw1(j4);
                    if (zl7Var.b != 0) {
                        ps4.a(gw1Var2, zl7Var);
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
                g09 g09Var = (g09) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                om3 om3Var2 = (om3) obj;
                long j5 = ((zl7) arrayList.get(0)).a;
                ProfileActivity profileActivity = g09Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = mj7.s1(i3).M0(Long.valueOf(-j5));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = ii6.M0(2131754456, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(ii6.a0("AddMembersAlertNamesText", null, 2131754392, tlc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                    alertDialog$Builder.j(ii6.M0(2131754456, null), new fp1((Object) g09Var, j5, (org.telegram.ui.ActionBar.e) om3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(deVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new yt0((Object) g09Var, j5, (Object) om3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                t4b t4bVar = (t4b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                om3 om3Var3 = (om3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j6 = ((zl7) arrayList.get(0)).a;
                    Long l = (Long) hh2.e(t4bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j6) {
                        dk.k0(t4bVar.getContext(), t4bVar.H0, t4bVar.a, tL_starGiftUnique, longValue, new ca9((Object) t4bVar, j6, (Object) tL_starGiftUnique, (Object) om3Var3, (byte) 4));
                        break;
                    } else {
                        hh2.e(t4bVar.a).q(j6, new lzb(null, tL_starGiftUnique.slug), null, true);
                        om3Var3.presentFragment(gw1.da(j6), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        j1c j1cVar = (j1c) this.b;
        ug2 ug2Var = (ug2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        wt5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = ug2Var.b;
        if (drawable instanceof yn7) {
            yn7 yn7Var = (yn7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            yn7Var.v((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, j1c.f(bitmap));
            yn7Var.w(j1cVar.M);
            j1cVar.invalidate();
        }
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ fd8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
