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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic8 implements NativeLifecycleLock.NativeCallable, kl7, vl3, hi9, j62, vd, yz9, rfc, ukb, bt5, uvc, dl7, o11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ic8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // vl3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // kl7
    public final void a(String str) {
        de8 de8Var = (de8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        g83 g83Var = (g83) this.d;
        ie8 ie8Var = de8Var.x;
        ie8Var.getStoriesController().q(ie8Var.b1, str, new cg7((Object) de8Var, (Object) storyItem, (Object) g83Var, (byte) 5));
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        ozb ozbVar = (ozb) this.b;
        mg2 mg2Var = (mg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        zs5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = mg2Var.b;
        if (drawable instanceof kn7) {
            kn7 kn7Var = (kn7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            kn7Var.u((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, ozb.f(bitmap));
            kn7Var.v(ozbVar.M);
            ozbVar.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // yz9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        a0a a0aVar;
        yj6 yj6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        yj6 yj6Var2 = yj6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                a0a a0aVar2 = (a0a) obj4;
                za0 za0Var = (za0) obj3;
                v54 v54Var = za0Var.c;
                String str = za0Var.a;
                bc0 bc0Var = (bc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = a0aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * a0aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                ab0 ab0Var = a0aVar2.d;
                if (simpleQueryForLong >= ab0Var.a) {
                    a0aVar2.e(1L, yj6Var2, str);
                    return -1L;
                }
                Long b2 = a0a.b(sQLiteDatabase, bc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", bc0Var.a);
                    contentValues.put("priority", Integer.valueOf(tu8.a(bc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = bc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = ab0Var.e;
                byte[] bArr2 = v54Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(za0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(za0Var.e));
                contentValues2.put("payload_encoding", v54Var.a.a);
                contentValues2.put("code", za0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", za0Var.g);
                contentValues2.put("pseudonymous_id", za0Var.h);
                contentValues2.put("experiment_ids_clear_blob", za0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", za0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(za0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                a0a a0aVar3 = (a0a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                bc0 bc0Var2 = (bc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    ya0 ya0Var = new ya0();
                    ya0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        c9d.i("Null transportName");
                        return null;
                    }
                    ya0Var.a = string;
                    ya0Var.f = Long.valueOf(cursor2.getLong(i5));
                    ya0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        ya0Var.e = new v54(string2 == null ? a0a.f : new z54(string2), cursor2.getBlob(5));
                        a0aVar = a0aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        z54 z54Var = string3 == null ? a0a.f : new z54(string3);
                        Cursor query = a0aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                a0a a0aVar4 = a0aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    a0aVar3 = a0aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            a0aVar = a0aVar3;
                            query.close();
                            ya0Var.e = new v54(z54Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        ya0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        ya0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        ya0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        ya0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        ya0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new ob0(j, bc0Var2, ya0Var.b()));
                    a0aVar3 = a0aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                a0a a0aVar5 = (a0a) obj4;
                HashMap hashMap = (HashMap) obj3;
                t7d t7dVar = (t7d) obj2;
                ArrayList arrayList3 = (ArrayList) t7dVar.b;
                Cursor cursor3 = (Cursor) obj;
                a0aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    yj6 yj6Var3 = yj6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            yj6Var3 = yj6.c;
                        } else if (i14 == 2) {
                            yj6Var = yj6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new zj6(j2, yj6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            yj6Var3 = yj6.e;
                        } else if (i14 == i3) {
                            yj6Var3 = yj6.f;
                        } else if (i14 == i2) {
                            yj6Var3 = yj6.h;
                        } else if (i14 == i) {
                            yj6Var3 = yj6.n;
                        } else {
                            e2f.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    yj6Var = yj6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new zj6(j22, yj6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = bk6.c;
                    arrayList3.add(new bk6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long d = a0aVar5.b.d();
                SQLiteDatabase a = a0aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        j0c j0cVar = new j0c(rawQuery.getLong(0), d);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        t7dVar.a = j0cVar;
                        t7dVar.c = new f55(new qdb(a0aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * a0aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), ab0.f.a));
                        t7dVar.d = (String) a0aVar5.e.get();
                        return new gl2((j0c) t7dVar.a, DesugarCollections.unmodifiableList(arrayList3), (f55) t7dVar.c, (String) t7dVar.d);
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

    @Override // j62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        so9 so9Var = (so9) this.b;
        vl0 vl0Var = (vl0) this.c;
        f32 f32Var = (f32) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        wo9 wo9Var = so9Var.Q.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) vl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        wo9 wo9Var2 = so9Var.Q.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        f32Var.W(true);
        so9Var.Q.post(new zn9(so9Var, vl0Var, (byte) 0));
    }

    @Override // uvc
    public final void c(vvc vvcVar) {
        etc etcVar = (etc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        wvc wvcVar = (wvc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bm.r(etcVar.S0);
            etcVar.R0 = false;
            if (etcVar.w0.isTouchExplorationEnabled()) {
                vvcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? kh6.M0(2131754726, null) : kh6.M0(2131754725, null));
            }
            wvcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // hi9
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

    @Override // dl7
    public final void g(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        ptc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // rfc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((aaa) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // ukb
    public final void l(Canvas canvas, RectF rectF, float f) {
        ora oraVar = (ora) this.b;
        oe9 oe9Var = (oe9) this.c;
        int[] iArr = (int[]) this.d;
        oraVar.c(canvas, rectF, f);
        oraVar.f(canvas, rectF, f);
        if (oraVar.h) {
            oraVar.b(canvas, rectF, f);
        } else {
            oraVar.e(canvas, rectF, f);
        }
        if (oe9Var != null && oe9Var.b0 && oe9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            oe9Var.draw(canvas);
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void m(de deVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                rq9 rq9Var = (rq9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (rq9Var.a) {
                        case 0:
                            gq9 gq9Var = rq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            gq9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            gq9 gq9Var2 = rq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            gq9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                uia uiaVar = (uia) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) uiaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new qr7(uiaVar, tL_authorization, (byte) 23));
                ((eha) obj3).d.dismiss();
                break;
            case 13:
                kra kraVar = (kra) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((eeb) obj2).F(arrayList);
                m41.b0(kraVar.y1).Q(R.raw.ic_delete, 36, kh6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                kraVar.F(false);
                break;
            case 16:
                ((kib) obj3).B0((iib) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (nwb.j0(((g0) obj2).d, (lwb) obj, true)) {
                    nwb.t1(false, false);
                    nwb.K1(nwb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                c2d c2dVar = (c2d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                d98.a(cVar.a, new vb((byte) 7), null, null, null, new yp0(cVar, new jp9(c2dVar, (c2dVar.getParentLayout() == null || c2dVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) c2dVar.getParentLayout().getFragmentStack().get(c2dVar.getParentLayout().getFragmentStack().size() - 2), (byte) 24), (byte) 4), false, true, new o54((ok4) null, (j75) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                u11 h = deVar.h(i, true, true);
                h.d();
                z1d z1dVar = new z1d((c2d) obj3, h, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) z1dVar, obj, (byte) 18));
                break;
            default:
                a3d a3dVar = (a3d) obj3;
                w52 w52Var = (w52) obj2;
                ri2 ri2Var = (ri2) obj;
                a3dVar.getClass();
                if (w52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = w52Var.getText().toString().trim();
                    a3dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    a3dVar.i0 = !ri2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(a3dVar.h0);
                    TextView textView = a3dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(a3dVar.h0);
                        a3dVar.Q.setVisibility(0);
                    }
                    a3dVar.E0();
                    deVar.dismiss();
                    a3dVar.s0();
                    break;
                } else {
                    int i3 = -a3dVar.p0;
                    a3dVar.p0 = i3;
                    bm.D3(i3, w52Var, null);
                    break;
                }
        }
    }

    @Override // o11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ue2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ao2 ao2Var = (ao2) this.b;
        l61 l61Var = (l61) this.c;
        int[] iArr = (int[]) this.d;
        mf4.b("wear-auth: /answer delivered to " + ((String) ao2Var.e));
        int i = 0;
        l61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) ao2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            iwb resourceProvider = S != null ? S.getResourceProvider() : null;
            vy0 vy0Var = s5d.c;
            if (vy0Var != null) {
                vy0Var.dismiss();
                s5d.c = null;
            }
            vy0 h = op9.h(1, resourceProvider, context, false);
            r5d r5dVar = new r5d(context);
            h.N = r5dVar;
            LinearLayout j = op9.j(context, 1);
            r5dVar.addView(j, k1f.e(-1, -1, dv7.D1));
            TextView b = n9f.b(context, 20.0f, nwb.j5, true, resourceProvider);
            op9.q(b, 17, null, 2131742438);
            j.addView(b, k1f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                zx3 f = dy3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                dv7.i(imageView);
                int M = bm.M(80.0f);
                int i3 = nwb.Di;
                ShapeDrawable K = nwb.K(M, nwb.r1(0.15f, nwb.w0(i3, resourceProvider)));
                hxb K2 = lxb.K(0.15f, i3);
                imageView.setBackground(K);
                lxb.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, k1f.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, k1f.t(-2, -2, 49, 32, 12, 32, 12));
            l61 i4 = kwb.i(24, resourceProvider, context, true);
            i4.setText(kh6.M0(2131742437, null));
            j.addView(i4, k1f.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = nwb.a7;
            h.p0(i5);
            h.I(i5);
            s5d.c = h;
            h.show();
            i4.setOnClickListener(new ue((Object) i4, i2, (Object) h, (byte) 23));
        }
    }

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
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
                kw1 kw1Var = (kw1) obj;
                PhotoViewer photoViewer = ((bj8) obj3).b;
                if (arrayList.size() > 1 || ((ll7) arrayList.get(0)).a == njc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ll7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            qfa.B(photoViewer.U).q0(ofa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        qfa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bm3Var.finishFragment();
                    if (kw1Var != null) {
                        kw1Var.i6();
                        UndoView undoView = kw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ll7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    ll7 ll7Var = (ll7) arrayList.get(0);
                    long j3 = ll7Var.a;
                    Bundle k = lu2.k("scrollToTopOnResume", true);
                    if (gi3.B(j3)) {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (gi3.D(j3)) {
                        k.putLong("user_id", j3);
                    } else {
                        k.putLong("chat_id", -j3);
                    }
                    kw1 kw1Var2 = new kw1(k);
                    if (ll7Var.b != 0) {
                        bs4.a(kw1Var2, ll7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(kw1Var2, true, false)) {
                        kw1Var2.dc(arrayList2);
                        break;
                    } else {
                        bm3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                iz8 iz8Var = (iz8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                bm3 bm3Var2 = (bm3) obj;
                long j4 = ((ll7) arrayList.get(0)).a;
                ProfileActivity profileActivity = iz8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = kh6.M0(2131754456, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(kh6.a0("AddMembersAlertNamesText", null, 2131754392, bkc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder.j(kh6.M0(2131754456, null), new kp1((Object) iz8Var, j4, (org.telegram.ui.ActionBar.e) bm3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(deVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new yt0((Object) iz8Var, j4, (Object) bm3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                h3b h3bVar = (h3b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                bm3 bm3Var3 = (bm3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((ll7) arrayList.get(0)).a;
                    Long l = (Long) zg2.e(h3bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        dk.k0(h3bVar.getContext(), h3bVar.H0, h3bVar.a, tL_starGiftUnique, longValue, new g99((Object) h3bVar, j5, (TLObject) tL_starGiftUnique, (Object) bm3Var3, (byte) 5));
                        break;
                    } else {
                        zg2.e(h3bVar.a).q(j5, new qxb(null, tL_starGiftUnique.slug), null, true);
                        bm3Var3.presentFragment(kw1.ga(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ ic8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
