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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek8 implements NativeLifecycleLock.NativeCallable, ks7, sp3, pq9, x72, ve, v8a, bae, bvb, rz5, dse, ds7, x21, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ek8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // sp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // ks7
    public final void a(String str) {
        am8 am8Var = (am8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        ta3 ta3Var = (ta3) this.d;
        fm8 fm8Var = am8Var.x;
        fm8Var.getStoriesController().q(fm8Var.f1, str, new xm7((Object) am8Var, (Object) storyItem, (Object) ta3Var, (byte) 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // v8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        x8a x8aVar;
        dr6 dr6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        dr6 dr6Var2 = dr6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                x8a x8aVar2 = (x8a) obj4;
                jc0 jc0Var = (jc0) obj3;
                da4 da4Var = jc0Var.c;
                String str = jc0Var.a;
                ld0 ld0Var = (ld0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = x8aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * x8aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                kc0 kc0Var = x8aVar2.d;
                if (simpleQueryForLong >= kc0Var.a) {
                    x8aVar2.f(1L, dr6Var2, str);
                    return -1L;
                }
                Long b2 = x8a.b(sQLiteDatabase, ld0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", ld0Var.a);
                    contentValues.put("priority", Integer.valueOf(r29.a(ld0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = ld0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = kc0Var.e;
                byte[] bArr2 = da4Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(jc0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(jc0Var.e));
                contentValues2.put("payload_encoding", da4Var.a.a);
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
                x8a x8aVar3 = (x8a) obj4;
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
                        j9f.i("Null transportName");
                        return null;
                    }
                    ic0Var.a = string;
                    ic0Var.f = Long.valueOf(cursor2.getLong(i5));
                    ic0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        ic0Var.e = new da4(string2 == null ? x8a.f : new ka4(string2), cursor2.getBlob(5));
                        x8aVar = x8aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        ka4 ka4Var = string3 == null ? x8a.f : new ka4(string3);
                        Cursor query = x8aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                x8a x8aVar4 = x8aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    x8aVar3 = x8aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            x8aVar = x8aVar3;
                            query.close();
                            ic0Var.e = new da4(ka4Var, bArr3);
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
                    x8aVar3 = x8aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                x8a x8aVar5 = (x8a) obj4;
                HashMap hashMap = (HashMap) obj3;
                e4f e4fVar = (e4f) obj2;
                ArrayList arrayList3 = (ArrayList) e4fVar.c;
                Cursor cursor3 = (Cursor) obj;
                x8aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    dr6 dr6Var3 = dr6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            dr6Var3 = dr6.c;
                        } else if (i14 == 2) {
                            dr6Var = dr6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new er6(j2, dr6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            dr6Var3 = dr6.e;
                        } else if (i14 == i3) {
                            dr6Var3 = dr6.f;
                        } else if (i14 == i2) {
                            dr6Var3 = dr6.h;
                        } else if (i14 == i) {
                            dr6Var3 = dr6.n;
                        } else {
                            xyg.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    dr6Var = dr6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new er6(j22, dr6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = gr6.c;
                    arrayList3.add(new gr6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long t = x8aVar5.b.t();
                SQLiteDatabase a = x8aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        hud hudVar = new hud(rawQuery.getLong(0), t);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        e4fVar.b = hudVar;
                        e4fVar.d = new pb5(new nnb(x8aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * x8aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), kc0.f.a));
                        e4fVar.e = (String) x8aVar5.e.get();
                        return new pn2((hud) e4fVar.b, DesugarCollections.unmodifiableList(arrayList3), (pb5) e4fVar.d, (String) e4fVar.e);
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

    @Override // x72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        fx9 fx9Var = (fx9) this.b;
        jn0 jn0Var = (jn0) this.c;
        s42 s42Var = (s42) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        jx9 jx9Var = fx9Var.T.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jn0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        jx9 jx9Var2 = fx9Var.T.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        s42Var.V(true);
        fx9Var.T.post(new kw9(fx9Var, jn0Var, (byte) 0));
    }

    @Override // dse
    public final void c(ese eseVar) {
        jpe jpeVar = (jpe) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        fse fseVar = (fse) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            an.r(jpeVar.V0);
            jpeVar.U0 = false;
            if (jpeVar.z0.isTouchExplorationEnabled()) {
                eseVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? oo6.M0(2131754726, null) : oo6.M0(2131754725, null));
            }
            fseVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // pq9
    public final void call() {
        a61 a61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    a61Var = null;
                } else {
                    try {
                        a61Var = new a61(obj2);
                    } catch (n61 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(a61Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new a61(new FailureResponse((Exception) obj2)));
                    break;
                } catch (n61 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // bae
    public final void e(w2c w2cVar) {
        ((fja) this.b).U0((TLRPC.User) this.c, w2cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // bvb
    public final void k(Canvas canvas, RectF rectF, float f) {
        w0b w0bVar = (w0b) this.b;
        wm9 wm9Var = (wm9) this.c;
        int[] iArr = (int[]) this.d;
        w0bVar.d(canvas, rectF, f);
        w0bVar.g(canvas, rectF, f);
        if (w0bVar.h) {
            w0bVar.c(canvas, rectF, f);
        } else {
            w0bVar.f(canvas, rectF, f);
        }
        if (wm9Var != null && wm9Var.e0 && wm9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            wm9Var.draw(canvas);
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
                cz9 cz9Var = (cz9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (cz9Var.a) {
                        case 0:
                            ry9 ry9Var = cz9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            ry9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            ry9 ry9Var2 = cz9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            ry9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                jsa jsaVar = (jsa) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                hsc hscVar = new hsc();
                hscVar.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) jsaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(hscVar, new tn7(jsaVar, tL_authorization, (byte) 24));
                ((tqa) obj3).d.dismiss();
                break;
            case 13:
                t0b t0bVar = (t0b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((aob) obj2).F(arrayList);
                w51.b0(t0bVar.k1).Q(R.raw.ic_delete, 36, oo6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                t0bVar.E(false);
                break;
            case 16:
                ((qsb) obj3).C0((osb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (fqd.i0(((g0) obj2).d, (dqd) obj, true)) {
                    fqd.s1(false, false);
                    fqd.K1(fqd.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                rye ryeVar = (rye) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                zg8.a(cVar.a, new vb((byte) 7), null, null, null, new kr0(cVar, new jye(ryeVar, (ryeVar.getParentLayout() == null || ryeVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) ryeVar.getParentLayout().getFragmentStack().get(ryeVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new w94((kb5) null, (td5) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                e31 h = dfVar.h(i, true, true);
                h.d();
                oye oyeVar = new oye((rye) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new o((Object) cVar2, (Object) oyeVar, obj, (byte) 18));
                break;
            default:
                nze nzeVar = (nze) obj3;
                j72 j72Var = (j72) obj2;
                zk2 zk2Var = (zk2) obj;
                nzeVar.getClass();
                if (j72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = j72Var.getText().toString().trim();
                    nzeVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    nzeVar.l0 = !zk2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(nzeVar.k0);
                    TextView textView = nzeVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(nzeVar.k0);
                        nzeVar.T.setVisibility(0);
                    }
                    nzeVar.M0();
                    dfVar.dismiss();
                    nzeVar.A0();
                    break;
                } else {
                    int i3 = -nzeVar.s0;
                    nzeVar.s0 = i3;
                    an.F3(i3, j72Var, null);
                    break;
                }
        }
    }

    @Override // x21
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((vg2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        iq2 iq2Var = (iq2) this.b;
        y71 y71Var = (y71) this.c;
        int[] iArr = (int[]) this.d;
        lk4.b("wear-auth: /answer delivered to " + ((String) iq2Var.e));
        int i = 0;
        y71Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) iq2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            bqd resourceProvider = T != null ? T.getResourceProvider() : null;
            d01 d01Var = d2f.c;
            if (d01Var != null) {
                d01Var.dismiss();
                d2f.c = null;
            }
            d01 h = dd9.h(1, resourceProvider, context, false);
            c2f c2fVar = new c2f(context);
            h.Q = c2fVar;
            LinearLayout j = dd9.j(context, 1);
            c2fVar.addView(j, hyg.e(-1, -1, q28.D1));
            TextView b = q7h.b(context, 20.0f, fqd.d5, true, resourceProvider);
            dd9.p(b, 17, null, 2131742293);
            j.addView(b, hyg.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                k24 f = o24.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                q28.i(imageView);
                int M = an.M(80.0f);
                int i3 = fqd.xi;
                ShapeDrawable I = fqd.I(M, fqd.q1(0.15f, fqd.u0(i3, resourceProvider)));
                drd K = hrd.K(0.15f, i3);
                imageView.setBackground(I);
                hrd.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, hyg.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, hyg.t(-2, -2, 49, 32, 12, 32, 12));
            y71 g = uwb.g(24, resourceProvider, context, true);
            g.setText(oo6.M0(2131742292, null));
            j.addView(g, hyg.t(-1, 48, 7, 12, 12, 12, 8));
            int i4 = fqd.U6;
            h.q0(i4);
            h.G(i4);
            d2f.c = h;
            h.show();
            g.setOnClickListener(new vf((Object) g, i2, (Object) h, (byte) 23));
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        wpe.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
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
                qx1 qx1Var = (qx1) obj;
                PhotoViewer photoViewer = ((yq8) obj3).b;
                if (arrayList.size() > 1 || ((ls7) arrayList.get(0)).a == aee.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ls7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            xoa.B(photoViewer.X).q0(voa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        xoa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    yp3Var.finishFragment();
                    if (qx1Var != null) {
                        qx1Var.o6();
                        UndoView undoView = qx1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ls7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    ls7 ls7Var = (ls7) arrayList.get(0);
                    long j3 = ls7Var.a;
                    Bundle m = rw2.m("scrollToTopOnResume", true);
                    if (cm3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (cm3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    qx1 qx1Var2 = new qx1(m);
                    if (ls7Var.b != 0) {
                        ix4.a(qx1Var2, ls7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(qx1Var2, true, false)) {
                        qx1Var2.rc(arrayList2);
                        break;
                    } else {
                        yp3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                j79 j79Var = (j79) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                yp3 yp3Var2 = (yp3) obj;
                long j4 = ((ls7) arrayList.get(0)).a;
                ProfileActivity profileActivity = j79Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat O0 = wp7.w1(i3).O0(Long.valueOf(-j4));
                if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = oo6.M0(2131754456, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(oo6.a0("AddMembersAlertNamesText", null, 2131754392, nee.r(user), O0 == null ? "" : O0.title));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(oo6.M0(2131754456, null), new oq1((Object) j79Var, j4, (org.telegram.ui.ActionBar.e) yp3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(dfVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(O0, user, new hv0((Object) j79Var, j4, (Object) yp3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                hdb hdbVar = (hdb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                yp3 yp3Var3 = (yp3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((ls7) arrayList.get(0)).a;
                    Long l = (Long) ej2.e(hdbVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        dl.k0(hdbVar.getContext(), hdbVar.K0, hdbVar.a, tL_starGiftUnique, longValue, new oh9((Object) hdbVar, j5, (Object) tL_starGiftUnique, (Object) yp3Var3, (byte) 4));
                        break;
                    } else {
                        ej2.e(hdbVar.a).q(j5, new mrd(null, tL_starGiftUnique.slug), null, true);
                        yp3Var3.presentFragment(qx1.ra(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        byte b = this.a;
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        mtd mtdVar = (mtd) this.b;
        ri2 ri2Var = (ri2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        oz5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = ri2Var.b;
        if (drawable instanceof lu7) {
            lu7 lu7Var = (lu7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            lu7Var.v((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, mtd.f(bitmap));
            lu7Var.w(mtdVar.P);
            mtdVar.invalidate();
        }
    }

    public /* synthetic */ ek8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
