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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fl8 implements NativeLifecycleLock.NativeCallable, ys7, tp3, or9, y72, ve, u9a, nbe, zvb, tz5, ste, rs7, y21, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fl8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // tp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // ys7
    public final void a(String str) {
        an8 an8Var = (an8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        ua3 ua3Var = (ua3) this.d;
        fn8 fn8Var = an8Var.x;
        fn8Var.getStoriesController().q(fn8Var.f1, str, new mn7((Object) an8Var, (Object) storyItem, (Object) ua3Var, (byte) 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // u9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        w9a w9aVar;
        fr6 fr6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        fr6 fr6Var2 = fr6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                w9a w9aVar2 = (w9a) obj4;
                jc0 jc0Var = (jc0) obj3;
                ea4 ea4Var = jc0Var.c;
                String str = jc0Var.a;
                ld0 ld0Var = (ld0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = w9aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * w9aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                kc0 kc0Var = w9aVar2.d;
                if (simpleQueryForLong >= kc0Var.a) {
                    w9aVar2.f(1L, fr6Var2, str);
                    return -1L;
                }
                Long b2 = w9a.b(sQLiteDatabase, ld0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", ld0Var.a);
                    contentValues.put("priority", Integer.valueOf(r39.a(ld0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = ld0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = kc0Var.e;
                byte[] bArr2 = ea4Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(jc0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(jc0Var.e));
                contentValues2.put("payload_encoding", ea4Var.a.a);
                contentValues2.put("code", jc0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", jc0Var.g);
                contentValues2.put("pseudonymous_id", jc0Var.h);
                contentValues2.put("experiment_ids_clear_blob", jc0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", jc0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(jc0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                w9a w9aVar3 = (w9a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ld0 ld0Var2 = (ld0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    ic0 ic0Var = new ic0();
                    ic0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        yaf.i("Null transportName");
                        return null;
                    }
                    ic0Var.a = string;
                    ic0Var.f = Long.valueOf(cursor2.getLong(i5));
                    ic0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        ic0Var.e = new ea4(string2 == null ? w9a.f : new la4(string2), cursor2.getBlob(5));
                        w9aVar = w9aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        la4 la4Var = string3 == null ? w9a.f : new la4(string3);
                        Cursor query = w9aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                w9a w9aVar4 = w9aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    w9aVar3 = w9aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            w9aVar = w9aVar3;
                            query.close();
                            ic0Var.e = new ea4(la4Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        ic0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        ic0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        ic0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        ic0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        ic0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new yc0(j, ld0Var2, ic0Var.b()));
                    w9aVar3 = w9aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                w9a w9aVar5 = (w9a) obj4;
                HashMap hashMap = (HashMap) obj3;
                t5f t5fVar = (t5f) obj2;
                ArrayList arrayList3 = (ArrayList) t5fVar.c;
                Cursor cursor3 = (Cursor) obj;
                w9aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    fr6 fr6Var3 = fr6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            fr6Var3 = fr6.c;
                        } else if (i14 == 2) {
                            fr6Var = fr6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new gr6(j2, fr6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            fr6Var3 = fr6.e;
                        } else if (i14 == i3) {
                            fr6Var3 = fr6.f;
                        } else if (i14 == i2) {
                            fr6Var3 = fr6.h;
                        } else if (i14 == i) {
                            fr6Var3 = fr6.n;
                        } else {
                            l0h.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    fr6Var = fr6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new gr6(j22, fr6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = ir6.c;
                    arrayList3.add(new ir6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long t = w9aVar5.b.t();
                SQLiteDatabase a = w9aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        uvd uvdVar = new uvd(rawQuery.getLong(0), t);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        t5fVar.b = uvdVar;
                        t5fVar.d = new qb5(new mob(w9aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * w9aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), kc0.f.a));
                        t5fVar.e = (String) w9aVar5.e.get();
                        return new qn2((uvd) t5fVar.b, DesugarCollections.unmodifiableList(arrayList3), (qb5) t5fVar.d, (String) t5fVar.e);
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

    @Override // y72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ey9 ey9Var = (ey9) this.b;
        jn0 jn0Var = (jn0) this.c;
        t42 t42Var = (t42) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        iy9 iy9Var = ey9Var.T.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jn0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        iy9 iy9Var2 = ey9Var.T.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        t42Var.V(true);
        ey9Var.T.post(new jx9(ey9Var, jn0Var, (byte) 0));
    }

    @Override // ste
    public final void c(tte tteVar) {
        yqe yqeVar = (yqe) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        ute uteVar = (ute) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            an.r(yqeVar.V0);
            yqeVar.U0 = false;
            if (yqeVar.z0.isTouchExplorationEnabled()) {
                tteVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? qo6.M0(2131754726, null) : qo6.M0(2131754725, null));
            }
            uteVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // or9
    public final void call() {
        b61 b61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    b61Var = null;
                } else {
                    try {
                        b61Var = new b61(obj2);
                    } catch (o61 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(b61Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new b61(new FailureResponse((Exception) obj2)));
                    break;
                } catch (o61 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // nbe
    public final void e(d4c d4cVar) {
        ((gka) this.b).U0((TLRPC.User) this.c, d4cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // zvb
    public final void k(Canvas canvas, RectF rectF, float f) {
        v1b v1bVar = (v1b) this.b;
        vn9 vn9Var = (vn9) this.c;
        int[] iArr = (int[]) this.d;
        v1bVar.d(canvas, rectF, f);
        v1bVar.g(canvas, rectF, f);
        if (v1bVar.h) {
            v1bVar.c(canvas, rectF, f);
        } else {
            v1bVar.f(canvas, rectF, f);
        }
        if (vn9Var != null && vn9Var.e0 && vn9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            vn9Var.draw(canvas);
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                c0a c0aVar = (c0a) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (c0aVar.a) {
                        case 0:
                            rz9 rz9Var = c0aVar.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            rz9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            rz9 rz9Var2 = c0aVar.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            rz9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                ita itaVar = (ita) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                ptc ptcVar = new ptc();
                ptcVar.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) itaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(ptcVar, new pk7(itaVar, tL_authorization, (byte) 25));
                ((sra) obj3).d.dismiss();
                break;
            case 13:
                s1b s1bVar = (s1b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((zob) obj2).F(arrayList);
                x51.b0(s1bVar.k1).Q(R.raw.ic_delete, 36, qo6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                s1bVar.E(false);
                break;
            case 16:
                ((ptb) obj3).C0((ntb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (ord.i0(((g0) obj2).d, (mrd) obj, true)) {
                    ord.s1(false, false);
                    ord.K1(ord.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                f0f f0fVar = (f0f) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                zh8.a(cVar.a, new vb((byte) 7), null, null, null, new kr0(cVar, new xze(f0fVar, (f0fVar.getParentLayout() == null || f0fVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) f0fVar.getParentLayout().getFragmentStack().get(f0fVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new x94((lb5) null, (ud5) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                f31 h = dfVar.h(i, true, true);
                h.d();
                c0f c0fVar = new c0f((f0f) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new o((Object) cVar2, (Object) c0fVar, obj, (byte) 18));
                break;
            default:
                c1f c1fVar = (c1f) obj3;
                k72 k72Var = (k72) obj2;
                al2 al2Var = (al2) obj;
                c1fVar.getClass();
                if (k72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = k72Var.getText().toString().trim();
                    c1fVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    c1fVar.l0 = !al2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(c1fVar.k0);
                    TextView textView = c1fVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(c1fVar.k0);
                        c1fVar.T.setVisibility(0);
                    }
                    c1fVar.M0();
                    dfVar.dismiss();
                    c1fVar.A0();
                    break;
                } else {
                    int i3 = -c1fVar.s0;
                    c1fVar.s0 = i3;
                    an.F3(i3, k72Var, null);
                    break;
                }
        }
    }

    @Override // y21
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((wg2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        jq2 jq2Var = (jq2) this.b;
        z71 z71Var = (z71) this.c;
        int[] iArr = (int[]) this.d;
        mk4.b("wear-auth: /answer delivered to " + ((String) jq2Var.e));
        int i = 0;
        z71Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) jq2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            krd resourceProvider = T != null ? T.getResourceProvider() : null;
            d01 d01Var = s3f.c;
            if (d01Var != null) {
                d01Var.dismiss();
                s3f.c = null;
            }
            d01 h = de9.h(1, resourceProvider, context, false);
            r3f r3fVar = new r3f(context);
            h.Q = r3fVar;
            LinearLayout j = de9.j(context, 1);
            r3fVar.addView(j, tzg.e(-1, -1, e38.D1));
            TextView b = c9h.b(context, 20.0f, ord.d5, true, resourceProvider);
            de9.p(b, 17, null, 2131742293);
            j.addView(b, tzg.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                l24 f = p24.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                e38.i(imageView);
                int M = an.M(80.0f);
                int i3 = ord.xi;
                ShapeDrawable I = ord.I(M, ord.q1(0.15f, ord.u0(i3, resourceProvider)));
                msd K = qsd.K(0.15f, i3);
                imageView.setBackground(I);
                qsd.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, tzg.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, tzg.t(-2, -2, 49, 32, 12, 32, 12));
            z71 g = ayb.g(24, resourceProvider, context, true);
            g.setText(qo6.M0(2131742292, null));
            j.addView(g, tzg.t(-1, 48, 7, 12, 12, 12, 8));
            int i4 = ord.U6;
            h.q0(i4);
            h.G(i4);
            s3f.c = h;
            h.show();
            g.setOnClickListener(new vf((Object) g, i2, (Object) h, (byte) 23));
        }
    }

    @Override // rs7
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        lre.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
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
                rx1 rx1Var = (rx1) obj;
                PhotoViewer photoViewer = ((yr8) obj3).b;
                if (arrayList.size() > 1 || ((zs7) arrayList.get(0)).a == mfe.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((zs7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            wpa.B(photoViewer.X).q0(upa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        wpa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    zp3Var.finishFragment();
                    if (rx1Var != null) {
                        rx1Var.o6();
                        UndoView undoView = rx1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((zs7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    zs7 zs7Var = (zs7) arrayList.get(0);
                    long j3 = zs7Var.a;
                    Bundle m = sw2.m("scrollToTopOnResume", true);
                    if (dm3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (dm3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    rx1 rx1Var2 = new rx1(m);
                    if (zs7Var.b != 0) {
                        jx4.a(rx1Var2, zs7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(rx1Var2, true, false)) {
                        rx1Var2.rc(arrayList2);
                        break;
                    } else {
                        zp3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                i89 i89Var = (i89) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                zp3 zp3Var2 = (zp3) obj;
                long j4 = ((zs7) arrayList.get(0)).a;
                ProfileActivity profileActivity = i89Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j4));
                if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = qo6.M0(2131754456, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(qo6.a0("AddMembersAlertNamesText", null, 2131754392, zfe.r(user), O0 == null ? "" : O0.title));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(qo6.M0(2131754456, null), new pq1((Object) i89Var, j4, (org.telegram.ui.ActionBar.e) zp3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(dfVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(O0, user, new hv0((Object) i89Var, j4, (Object) zp3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                geb gebVar = (geb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                zp3 zp3Var3 = (zp3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((zs7) arrayList.get(0)).a;
                    Long l = (Long) fj2.e(gebVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        dl.k0(gebVar.getContext(), gebVar.K0, gebVar.a, tL_starGiftUnique, longValue, new ni9((Object) gebVar, j5, (Object) tL_starGiftUnique, (Object) zp3Var3, (byte) 4));
                        break;
                    } else {
                        fj2.e(gebVar.a).q(j5, new vsd(null, tL_starGiftUnique.slug), null, true);
                        zp3Var3.presentFragment(rx1.ra(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        byte b = this.a;
        return false;
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        wud wudVar = (wud) this.b;
        si2 si2Var = (si2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        qz5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = si2Var.b;
        if (drawable instanceof zu7) {
            zu7 zu7Var = (zu7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            zu7Var.v((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, wud.f(bitmap));
            zu7Var.w(wudVar.P);
            wudVar.invalidate();
        }
    }

    public /* synthetic */ fl8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
