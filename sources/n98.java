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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n98 implements NativeLifecycleLock.NativeCallable, mj7, ll3, nf9, a62, md, kx9, adc, bib, hr5, etc, fj7, d11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n98(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        wwb wwbVar = (wwb) this.b;
        dg2 dg2Var = (dg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        fr5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = dg2Var.b;
        if (drawable instanceof ml7) {
            ml7 ml7Var = (ml7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            ml7Var.u((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, wwb.f(bitmap));
            ml7Var.v(wwbVar.M);
            wwbVar.invalidate();
        }
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // mj7
    public final void a(String str) {
        hb8 hb8Var = (hb8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        w73 w73Var = (w73) this.d;
        nb8 nb8Var = hb8Var.x;
        nb8Var.getStoriesController().q(nb8Var.v1, str, new br7((Object) hb8Var, (Object) storyItem, (Object) w73Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // kx9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        mx9 mx9Var;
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
                mx9 mx9Var2 = (mx9) obj4;
                oa0 oa0Var = (oa0) obj3;
                m54 m54Var = oa0Var.c;
                String str = oa0Var.a;
                qb0 qb0Var = (qb0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = mx9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * mx9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                pa0 pa0Var = mx9Var2.d;
                if (simpleQueryForLong >= pa0Var.a) {
                    mx9Var2.e(1L, ci6Var2, str);
                    return -1L;
                }
                Long b2 = mx9.b(sQLiteDatabase, qb0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", qb0Var.a);
                    contentValues.put("priority", Integer.valueOf(wr8.a(qb0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = qb0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = pa0Var.e;
                byte[] bArr2 = m54Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(oa0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(oa0Var.e));
                contentValues2.put("payload_encoding", m54Var.a.a);
                contentValues2.put("code", oa0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", oa0Var.g);
                contentValues2.put("pseudonymous_id", oa0Var.h);
                contentValues2.put("experiment_ids_clear_blob", oa0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", oa0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(oa0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                mx9 mx9Var3 = (mx9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                qb0 qb0Var2 = (qb0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    na0 na0Var = new na0();
                    na0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        g7d.j("Null transportName");
                        return null;
                    }
                    na0Var.a = string;
                    na0Var.f = Long.valueOf(cursor2.getLong(i5));
                    na0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        na0Var.e = new m54(string2 == null ? mx9.f : new q54(string2), cursor2.getBlob(5));
                        mx9Var = mx9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        q54 q54Var = string3 == null ? mx9.f : new q54(string3);
                        Cursor query = mx9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                mx9 mx9Var4 = mx9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    mx9Var3 = mx9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            mx9Var = mx9Var3;
                            query.close();
                            na0Var.e = new m54(q54Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        na0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        na0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        na0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        na0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        na0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new db0(j, qb0Var2, na0Var.b()));
                    mx9Var3 = mx9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                mx9 mx9Var5 = (mx9) obj4;
                HashMap hashMap = (HashMap) obj3;
                c5d c5dVar = (c5d) obj2;
                ArrayList arrayList3 = (ArrayList) c5dVar.c;
                Cursor cursor3 = (Cursor) obj;
                mx9Var5.getClass();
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
                            kze.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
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
                long e = mx9Var5.b.e();
                SQLiteDatabase a = mx9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        rxb rxbVar = new rxb(rawQuery.getLong(0), e);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        c5dVar.b = rxbVar;
                        c5dVar.d = new k35(new wab(mx9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * mx9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), pa0.f.a));
                        c5dVar.e = (String) mx9Var5.e.get();
                        return new xk2((rxb) c5dVar.b, DesugarCollections.unmodifiableList(arrayList3), (k35) c5dVar.d, (String) c5dVar.e);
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

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        gm9 gm9Var = (gm9) this.b;
        jl0 jl0Var = (jl0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        km9 km9Var = gm9Var.Q.R3;
        if (km9Var != null) {
            km9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        km9 km9Var2 = gm9Var.Q.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        w22Var.W(true);
        gm9Var.Q.post(new nl9(gm9Var, jl0Var, (byte) 0));
    }

    @Override // etc
    public final void c(ftc ftcVar) {
        pqc pqcVar = (pqc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        gtc gtcVar = (gtc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ol.r(pqcVar.S0);
            pqcVar.R0 = false;
            if (pqcVar.w0.isTouchExplorationEnabled()) {
                ftcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? of6.M0(2131754726, null) : of6.M0(2131754725, null));
            }
            gtcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // nf9
    public final void call() {
        f41 f41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    f41Var = null;
                } else {
                    try {
                        f41Var = new f41(obj2);
                    } catch (s41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(f41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new f41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (s41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // adc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((m7a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // fj7
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        arc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // bib
    public final void l(Canvas canvas, RectF rectF, float f) {
        xoa xoaVar = (xoa) this.b;
        sb9 sb9Var = (sb9) this.c;
        int[] iArr = (int[]) this.d;
        xoaVar.c(canvas, rectF, f);
        xoaVar.f(canvas, rectF, f);
        if (xoaVar.h) {
            xoaVar.b(canvas, rectF, f);
        } else {
            xoaVar.e(canvas, rectF, f);
        }
        if (sb9Var != null && sb9Var.b0 && sb9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            sb9Var.draw(canvas);
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // md
    public final void n(pd pdVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 23;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                fo9 fo9Var = (fo9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (fo9Var.a) {
                        case 0:
                            un9 un9Var = fo9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            un9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            un9 un9Var2 = fo9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            un9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                gga ggaVar = (gga) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ggaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new qp7(ggaVar, tL_authorization, b2));
                ((qea) obj3).d.dismiss();
                break;
            case 13:
                toa toaVar = (toa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((jbb) obj2).F(arrayList);
                b41.b0(toaVar.y1).Q(R.raw.ic_delete, 36, of6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                toaVar.E(false);
                break;
            case 16:
                ((rfb) obj3).B0((pfb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (wtb.j0(((g0) obj2).d, (utb) obj, true)) {
                    wtb.r1(false, false);
                    wtb.I1(wtb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                mzc mzcVar = (mzc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                h68.a(cVar.a, new sb((byte) 7), null, null, null, new np0(cVar, new ow9(mzcVar, (mzcVar.getParentLayout() == null || mzcVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) mzcVar.getParentLayout().getFragmentStack().get(mzcVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new f54((ul4) null, (p55) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                j11 g = pdVar.g(i, true, true);
                g.d();
                jzc jzcVar = new jzc((mzc) obj3, g, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) jzcVar, obj, (byte) 18));
                break;
            default:
                j0d j0dVar = (j0d) obj3;
                n52 n52Var = (n52) obj2;
                ii2 ii2Var = (ii2) obj;
                j0dVar.getClass();
                if (n52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = n52Var.getText().toString().trim();
                    j0dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    j0dVar.i0 = !ii2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(j0dVar.h0);
                    TextView textView = j0dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(j0dVar.h0);
                        j0dVar.Q.setVisibility(0);
                    }
                    j0dVar.E0();
                    pdVar.dismiss();
                    j0dVar.s0();
                    break;
                } else {
                    int i3 = -j0dVar.p0;
                    j0dVar.p0 = i3;
                    ol.B3(i3, n52Var, null);
                    break;
                }
        }
    }

    @Override // d11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((le2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        rn2 rn2Var = (rn2) this.b;
        a61 a61Var = (a61) this.c;
        int[] iArr = (int[]) this.d;
        ue4.b("wear-auth: /answer delivered to " + ((String) rn2Var.e));
        int i = 0;
        a61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) rn2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            rtb resourceProvider = S != null ? S.getResourceProvider() : null;
            ky0 ky0Var = a3d.c;
            if (ky0Var != null) {
                ky0Var.dismiss();
                a3d.c = null;
            }
            ky0 h = cn9.h(1, resourceProvider, context, false);
            z2d z2dVar = new z2d(context);
            h.N = z2dVar;
            LinearLayout j = cn9.j(context, 1);
            z2dVar.addView(j, sye.e(-1, -1, ds7.D1));
            TextView b = t6f.b(context, 20.0f, wtb.j5, true, resourceProvider);
            cn9.q(b, 17, null, 2131742491);
            j.addView(b, sye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                ox3 f = sx3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                ds7.i(imageView);
                int M = ol.M(80.0f);
                int i3 = wtb.Fi;
                ShapeDrawable K = wtb.K(M, wtb.p1(0.15f, wtb.v0(i3, resourceProvider)));
                qub K2 = uub.K(0.15f, i3);
                imageView.setBackground(K);
                uub.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, sye.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, sye.t(-2, -2, 49, 32, 12, 32, 12));
            a61 i4 = ttb.i(24, resourceProvider, context, true);
            i4.setText(of6.M0(2131742490, null));
            j.addView(i4, sye.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = wtb.a7;
            h.p0(i5);
            h.I(i5);
            a3d.c = h;
            h.show();
            i4.setOnClickListener(new he((Object) i4, i2, (Object) h, (byte) 23));
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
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
                bw1 bw1Var = (bw1) obj;
                PhotoViewer photoViewer = ((hg8) obj3).b;
                if (arrayList.size() > 1 || ((nj7) arrayList.get(0)).a == xgc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((nj7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            cda.B(photoViewer.U).q0(ada.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        cda.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                    if (bw1Var != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((nj7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    nj7 nj7Var = (nj7) arrayList.get(0);
                    long j3 = nj7Var.a;
                    Bundle l = wt2.l("scrollToTopOnResume", true);
                    if (uh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (uh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    bw1 bw1Var2 = new bw1(l);
                    if (nj7Var.b != 0) {
                        jr4.a(bw1Var2, nj7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(bw1Var2, true, false)) {
                        bw1Var2.cc(arrayList2);
                        break;
                    } else {
                        rl3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                lw8 lw8Var = (lw8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                rl3 rl3Var2 = (rl3) obj;
                long j4 = ((nj7) arrayList.get(0)).a;
                ProfileActivity profileActivity = lw8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = of6.M0(2131754456, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    pdVar.U = ol.T2(of6.a0("AddMembersAlertNamesText", null, 2131754392, lhc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder.j(of6.M0(2131754456, null), new ko1((Object) lw8Var, j4, (org.telegram.ui.ActionBar.e) rl3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(pdVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new nt0((Object) lw8Var, j4, (Object) rl3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                p0b p0bVar = (p0b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                rl3 rl3Var3 = (rl3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((nj7) arrayList.get(0)).a;
                    Long l2 = (Long) qg2.e(p0bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        qj.k0(p0bVar.getContext(), p0bVar.H0, p0bVar.a, tL_starGiftUnique, longValue, new i69((Object) p0bVar, j5, (TLObject) tL_starGiftUnique, (Object) rl3Var3, (byte) 4));
                        break;
                    } else {
                        qg2.e(p0bVar.a).q(j5, new zub(null, tL_starGiftUnique.slug), null, true);
                        rl3Var3.presentFragment(bw1.ga(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ n98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
