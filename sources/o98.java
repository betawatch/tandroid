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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o98 implements NativeLifecycleLock.NativeCallable, nj7, ll3, of9, a62, md, lx9, bdc, cib, ir5, ftc, gj7, d11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o98(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        xwb xwbVar = (xwb) this.b;
        dg2 dg2Var = (dg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        gr5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = dg2Var.b;
        if (drawable instanceof nl7) {
            nl7 nl7Var = (nl7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            nl7Var.u((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, xwb.f(bitmap));
            nl7Var.v(xwbVar.M);
            xwbVar.invalidate();
        }
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // nj7
    public final void a(String str) {
        ib8 ib8Var = (ib8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        w73 w73Var = (w73) this.d;
        ob8 ob8Var = ib8Var.x;
        ob8Var.getStoriesController().q(ob8Var.v1, str, new cr7((Object) ib8Var, (Object) storyItem, (Object) w73Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // lx9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        nx9 nx9Var;
        di6 di6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        di6 di6Var2 = di6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                nx9 nx9Var2 = (nx9) obj4;
                oa0 oa0Var = (oa0) obj3;
                m54 m54Var = oa0Var.c;
                String str = oa0Var.a;
                qb0 qb0Var = (qb0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = nx9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * nx9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                pa0 pa0Var = nx9Var2.d;
                if (simpleQueryForLong >= pa0Var.a) {
                    nx9Var2.e(1L, di6Var2, str);
                    return -1L;
                }
                Long b2 = nx9.b(sQLiteDatabase, qb0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", qb0Var.a);
                    contentValues.put("priority", Integer.valueOf(xr8.a(qb0Var.c)));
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
                nx9 nx9Var3 = (nx9) obj4;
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
                        h7d.j("Null transportName");
                        return null;
                    }
                    na0Var.a = string;
                    na0Var.f = Long.valueOf(cursor2.getLong(i5));
                    na0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        na0Var.e = new m54(string2 == null ? nx9.f : new q54(string2), cursor2.getBlob(5));
                        nx9Var = nx9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        q54 q54Var = string3 == null ? nx9.f : new q54(string3);
                        Cursor query = nx9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                nx9 nx9Var4 = nx9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    nx9Var3 = nx9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            nx9Var = nx9Var3;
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
                    nx9Var3 = nx9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                nx9 nx9Var5 = (nx9) obj4;
                HashMap hashMap = (HashMap) obj3;
                d5d d5dVar = (d5d) obj2;
                ArrayList arrayList3 = (ArrayList) d5dVar.c;
                Cursor cursor3 = (Cursor) obj;
                nx9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    di6 di6Var3 = di6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            di6Var3 = di6.c;
                        } else if (i14 == 2) {
                            di6Var = di6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new ei6(j2, di6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            di6Var3 = di6.e;
                        } else if (i14 == i3) {
                            di6Var3 = di6.f;
                        } else if (i14 == i2) {
                            di6Var3 = di6.h;
                        } else if (i14 == i) {
                            di6Var3 = di6.n;
                        } else {
                            lze.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    di6Var = di6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new ei6(j22, di6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = gi6.c;
                    arrayList3.add(new gi6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long e = nx9Var5.b.e();
                SQLiteDatabase a = nx9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        sxb sxbVar = new sxb(rawQuery.getLong(0), e);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        d5dVar.b = sxbVar;
                        d5dVar.d = new l35(new xab(nx9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * nx9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), pa0.f.a));
                        d5dVar.e = (String) nx9Var5.e.get();
                        return new xk2((sxb) d5dVar.b, DesugarCollections.unmodifiableList(arrayList3), (l35) d5dVar.d, (String) d5dVar.e);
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
        hm9 hm9Var = (hm9) this.b;
        jl0 jl0Var = (jl0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        lm9 lm9Var = hm9Var.Q.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        lm9 lm9Var2 = hm9Var.Q.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        w22Var.W(true);
        hm9Var.Q.post(new ol9(hm9Var, jl0Var, (byte) 0));
    }

    @Override // ftc
    public final void c(gtc gtcVar) {
        qqc qqcVar = (qqc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        htc htcVar = (htc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ol.r(qqcVar.S0);
            qqcVar.R0 = false;
            if (qqcVar.w0.isTouchExplorationEnabled()) {
                gtcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? pf6.M0(2131754726, null) : pf6.M0(2131754725, null));
            }
            htcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // of9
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

    @Override // bdc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((n7a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // gj7
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        brc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // cib
    public final void l(Canvas canvas, RectF rectF, float f) {
        yoa yoaVar = (yoa) this.b;
        tb9 tb9Var = (tb9) this.c;
        int[] iArr = (int[]) this.d;
        yoaVar.c(canvas, rectF, f);
        yoaVar.f(canvas, rectF, f);
        if (yoaVar.h) {
            yoaVar.b(canvas, rectF, f);
        } else {
            yoaVar.e(canvas, rectF, f);
        }
        if (tb9Var != null && tb9Var.b0 && tb9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            tb9Var.draw(canvas);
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
                go9 go9Var = (go9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (go9Var.a) {
                        case 0:
                            vn9 vn9Var = go9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            vn9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            vn9 vn9Var2 = go9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            vn9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                hga hgaVar = (hga) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) hgaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new rp7(hgaVar, tL_authorization, b2));
                ((rea) obj3).d.dismiss();
                break;
            case 13:
                uoa uoaVar = (uoa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((kbb) obj2).F(arrayList);
                b41.b0(uoaVar.y1).Q(R.raw.ic_delete, 36, pf6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                uoaVar.E(false);
                break;
            case 16:
                ((sfb) obj3).B0((qfb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (xtb.j0(((g0) obj2).d, (vtb) obj, true)) {
                    xtb.r1(false, false);
                    xtb.I1(xtb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                nzc nzcVar = (nzc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                i68.a(cVar.a, new sb((byte) 7), null, null, null, new np0(cVar, new pw9(nzcVar, (nzcVar.getParentLayout() == null || nzcVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) nzcVar.getParentLayout().getFragmentStack().get(nzcVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new f54((vl4) null, (q55) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                j11 g = pdVar.g(i, true, true);
                g.d();
                kzc kzcVar = new kzc((nzc) obj3, g, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) kzcVar, obj, (byte) 18));
                break;
            default:
                k0d k0dVar = (k0d) obj3;
                n52 n52Var = (n52) obj2;
                ii2 ii2Var = (ii2) obj;
                k0dVar.getClass();
                if (n52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = n52Var.getText().toString().trim();
                    k0dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    k0dVar.i0 = !ii2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(k0dVar.h0);
                    TextView textView = k0dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(k0dVar.h0);
                        k0dVar.Q.setVisibility(0);
                    }
                    k0dVar.E0();
                    pdVar.dismiss();
                    k0dVar.s0();
                    break;
                } else {
                    int i3 = -k0dVar.p0;
                    k0dVar.p0 = i3;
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
        ve4.b("wear-auth: /answer delivered to " + ((String) rn2Var.e));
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
            stb resourceProvider = S != null ? S.getResourceProvider() : null;
            ky0 ky0Var = b3d.c;
            if (ky0Var != null) {
                ky0Var.dismiss();
                b3d.c = null;
            }
            ky0 h = dn9.h(1, resourceProvider, context, false);
            a3d a3dVar = new a3d(context);
            h.N = a3dVar;
            LinearLayout j = dn9.j(context, 1);
            a3dVar.addView(j, tye.e(-1, -1, es7.D1));
            TextView b = u6f.b(context, 20.0f, xtb.j5, true, resourceProvider);
            dn9.q(b, 17, null, 2131742491);
            j.addView(b, tye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                ox3 f = sx3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                es7.i(imageView);
                int M = ol.M(80.0f);
                int i3 = xtb.Fi;
                ShapeDrawable K = xtb.K(M, xtb.p1(0.15f, xtb.v0(i3, resourceProvider)));
                rub K2 = vub.K(0.15f, i3);
                imageView.setBackground(K);
                vub.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, tye.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, tye.t(-2, -2, 49, 32, 12, 32, 12));
            a61 i4 = utb.i(24, resourceProvider, context, true);
            i4.setText(pf6.M0(2131742490, null));
            j.addView(i4, tye.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = xtb.a7;
            h.p0(i5);
            h.I(i5);
            b3d.c = h;
            h.show();
            i4.setOnClickListener(new he((Object) i4, i2, (Object) h, (byte) 23));
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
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
                PhotoViewer photoViewer = ((ig8) obj3).b;
                if (arrayList.size() > 1 || ((oj7) arrayList.get(0)).a == ygc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((oj7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            dda.B(photoViewer.U).q0(bda.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        dda.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                    if (bw1Var != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((oj7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    oj7 oj7Var = (oj7) arrayList.get(0);
                    long j3 = oj7Var.a;
                    Bundle l = wt2.l("scrollToTopOnResume", true);
                    if (uh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (uh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    bw1 bw1Var2 = new bw1(l);
                    if (oj7Var.b != 0) {
                        kr4.a(bw1Var2, oj7Var);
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
                mw8 mw8Var = (mw8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                rl3 rl3Var2 = (rl3) obj;
                long j4 = ((oj7) arrayList.get(0)).a;
                ProfileActivity profileActivity = mw8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = zg7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = pf6.M0(2131754456, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    pdVar.U = ol.T2(pf6.a0("AddMembersAlertNamesText", null, 2131754392, mhc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    alertDialog$Builder.j(pf6.M0(2131754456, null), new ko1((Object) mw8Var, j4, (org.telegram.ui.ActionBar.e) rl3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(pdVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new nt0((Object) mw8Var, j4, (Object) rl3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                q0b q0bVar = (q0b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                rl3 rl3Var3 = (rl3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((oj7) arrayList.get(0)).a;
                    Long l2 = (Long) qg2.e(q0bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        qj.k0(q0bVar.getContext(), q0bVar.H0, q0bVar.a, tL_starGiftUnique, longValue, new j69((Object) q0bVar, j5, (TLObject) tL_starGiftUnique, (Object) rl3Var3, (byte) 4));
                        break;
                    } else {
                        qg2.e(q0bVar.a).q(j5, new avb(null, tL_starGiftUnique.slug), null, true);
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

    public /* synthetic */ o98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
