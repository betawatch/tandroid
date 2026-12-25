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
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk8 implements NativeLifecycleLock.NativeCallable, os7, yp3, uq9, d82, we, b9a, arc, ivb, xz5, a9d, hs7, c31, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jk8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // yp3
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override // os7
    public final void a(String str) {
        em8 em8Var = (em8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        ab3 ab3Var = (ab3) this.d;
        jm8 jm8Var = em8Var.x;
        jm8Var.getStoriesController().q(jm8Var.f1, str, new z08((Object) em8Var, (Object) storyItem, (Object) ab3Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // b9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        d9a d9aVar;
        jr6 jr6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        jr6 jr6Var2 = jr6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                d9a d9aVar2 = (d9a) obj4;
                lc0 lc0Var = (lc0) obj3;
                ia4 ia4Var = lc0Var.c;
                String str = lc0Var.a;
                nd0 nd0Var = (nd0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = d9aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * d9aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                mc0 mc0Var = d9aVar2.d;
                if (simpleQueryForLong >= mc0Var.a) {
                    d9aVar2.f(1L, jr6Var2, str);
                    return -1L;
                }
                Long b2 = d9a.b(sQLiteDatabase, nd0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", nd0Var.a);
                    contentValues.put("priority", Integer.valueOf(w29.a(nd0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = nd0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = mc0Var.e;
                byte[] bArr2 = ia4Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(lc0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(lc0Var.e));
                contentValues2.put("payload_encoding", ia4Var.a.a);
                contentValues2.put("code", lc0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", lc0Var.g);
                contentValues2.put("pseudonymous_id", lc0Var.h);
                contentValues2.put("experiment_ids_clear_blob", lc0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", lc0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(lc0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                d9a d9aVar3 = (d9a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                nd0 nd0Var2 = (nd0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    kc0 kc0Var = new kc0();
                    kc0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        pod.j("Null transportName");
                        return null;
                    }
                    kc0Var.a = string;
                    kc0Var.f = Long.valueOf(cursor2.getLong(i5));
                    kc0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        kc0Var.e = new ia4(string2 == null ? d9a.f : new pa4(string2), cursor2.getBlob(5));
                        d9aVar = d9aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        pa4 pa4Var = string3 == null ? d9a.f : new pa4(string3);
                        Cursor query = d9aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                d9a d9aVar4 = d9aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    d9aVar3 = d9aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            d9aVar = d9aVar3;
                            query.close();
                            kc0Var.e = new ia4(pa4Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        kc0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        kc0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        kc0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        kc0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        kc0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new ad0(j, nd0Var2, kc0Var.b()));
                    d9aVar3 = d9aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                d9a d9aVar5 = (d9a) obj4;
                HashMap hashMap = (HashMap) obj3;
                fld fldVar = (fld) obj2;
                ArrayList arrayList3 = (ArrayList) fldVar.c;
                Cursor cursor3 = (Cursor) obj;
                d9aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    jr6 jr6Var3 = jr6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            jr6Var3 = jr6.c;
                        } else if (i14 == 2) {
                            jr6Var = jr6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new kr6(j2, jr6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            jr6Var3 = jr6.e;
                        } else if (i14 == i3) {
                            jr6Var3 = jr6.f;
                        } else if (i14 == i2) {
                            jr6Var3 = jr6.h;
                        } else if (i14 == i) {
                            jr6Var3 = jr6.n;
                        } else {
                            wff.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    jr6Var = jr6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new kr6(j22, jr6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = mr6.c;
                    arrayList3.add(new mr6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long u = d9aVar5.b.u();
                SQLiteDatabase a = d9aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        fbc fbcVar = new fbc(rawQuery.getLong(0), u);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        fldVar.b = fbcVar;
                        fldVar.d = new tb5(new unb(d9aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * d9aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), mc0.f.a));
                        fldVar.e = (String) d9aVar5.e.get();
                        return new wn2((fbc) fldVar.b, DesugarCollections.unmodifiableList(arrayList3), (tb5) fldVar.d, (String) fldVar.e);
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

    @Override // d82
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        kx9 kx9Var = (kx9) this.b;
        mn0 mn0Var = (mn0) this.c;
        y42 y42Var = (y42) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        ox9 ox9Var = kx9Var.T.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mn0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        ox9 ox9Var2 = kx9Var.T.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        y42Var.V(true);
        kx9Var.T.post(new qw9(kx9Var, mn0Var, (byte) 0));
    }

    @Override // a9d
    public final void c(b9d b9dVar) {
        h6d h6dVar = (h6d) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        c9d c9dVar = (c9d) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            cn.r(h6dVar.V0);
            h6dVar.U0 = false;
            if (h6dVar.z0.isTouchExplorationEnabled()) {
                b9dVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? uo6.M0(2131754726, null) : uo6.M0(2131754725, null));
            }
            c9dVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // uq9
    public final void call() {
        f61 f61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    f61Var = null;
                } else {
                    try {
                        f61Var = new f61(obj2);
                    } catch (s61 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(f61Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new f61(new FailureResponse((Exception) obj2)));
                    break;
                } catch (s61 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // arc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((mja) this.b).U0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // ivb
    public final void k(Canvas canvas, RectF rectF, float f) {
        d1b d1bVar = (d1b) this.b;
        bn9 bn9Var = (bn9) this.c;
        int[] iArr = (int[]) this.d;
        d1bVar.d(canvas, rectF, f);
        d1bVar.g(canvas, rectF, f);
        if (d1bVar.h) {
            d1bVar.c(canvas, rectF, f);
        } else {
            d1bVar.f(canvas, rectF, f);
        }
        if (bn9Var != null && bn9Var.e0 && bn9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            bn9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // c31
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((dh2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        pq2 pq2Var = (pq2) this.b;
        d81 d81Var = (d81) this.c;
        int[] iArr = (int[]) this.d;
        rk4.b("wear-auth: /answer delivered to " + ((String) pq2Var.e));
        int i = 0;
        d81Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) pq2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            z6c resourceProvider = T != null ? T.getResourceProvider() : null;
            h01 h01Var = cjd.c;
            if (h01Var != null) {
                h01Var.dismiss();
                cjd.c = null;
            }
            h01 h = hd9.h(1, resourceProvider, context, false);
            bjd bjdVar = new bjd(context);
            h.Q = bjdVar;
            LinearLayout j = hd9.j(context, 1);
            bjdVar.addView(j, eff.e(-1, -1, v28.D1));
            TextView b = eof.b(context, 20.0f, d7c.d5, true, resourceProvider);
            hd9.p(b, 17, null, 2131742293);
            j.addView(b, eff.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                o24 f = s24.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                v28.i(imageView);
                int M = cn.M(80.0f);
                int i3 = d7c.xi;
                ShapeDrawable I = d7c.I(M, d7c.q1(0.15f, d7c.u0(i3, resourceProvider)));
                b8c K = f8c.K(0.15f, i3);
                imageView.setBackground(I);
                f8c.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, eff.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, eff.t(-2, -2, 49, 32, 12, 32, 12));
            d81 g = bxb.g(24, resourceProvider, context, true);
            g.setText(uo6.M0(2131742292, null));
            j.addView(g, eff.t(-1, 48, 7, 12, 12, 12, 8));
            int i4 = d7c.U6;
            h.p0(i4);
            h.H(i4);
            cjd.c = h;
            h.show();
            g.setOnClickListener(new wf((Object) g, i2, (Object) h, (byte) 23));
        }
    }

    @Override // hs7
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        t6d.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        jac jacVar = (jac) this.b;
        zi2 zi2Var = (zi2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        vz5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = zi2Var.b;
        if (drawable instanceof pu7) {
            pu7 pu7Var = (pu7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            pu7Var.v((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, jac.f(bitmap));
            pu7Var.w(jacVar.P);
            jacVar.invalidate();
        }
    }

    @Override // yp3
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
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
                wx1 wx1Var = (wx1) obj;
                PhotoViewer photoViewer = ((dr8) obj3).b;
                if (arrayList.size() > 1 || ((ps7) arrayList.get(0)).a == yuc.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ps7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            epa.B(photoViewer.X).q0(cpa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        epa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    eq3Var.finishFragment();
                    if (wx1Var != null) {
                        wx1Var.o6();
                        UndoView undoView = wx1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ps7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    ps7 ps7Var = (ps7) arrayList.get(0);
                    long j3 = ps7Var.a;
                    Bundle m = yw2.m("scrollToTopOnResume", true);
                    if (im3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (im3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    wx1 wx1Var2 = new wx1(m);
                    if (ps7Var.b != 0) {
                        nx4.a(wx1Var2, ps7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(wx1Var2, true, false)) {
                        wx1Var2.oc(arrayList2);
                        break;
                    } else {
                        eq3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                n79 n79Var = (n79) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                eq3 eq3Var2 = (eq3) obj;
                long j4 = ((ps7) arrayList.get(0)).a;
                ProfileActivity profileActivity = n79Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j4));
                if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = uo6.M0(2131754456, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(uo6.a0("AddMembersAlertNamesText", null, 2131754392, lvc.r(user), O0 == null ? "" : O0.title));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(uo6.M0(2131754456, null), new tq1((Object) n79Var, j4, (org.telegram.ui.ActionBar.e) eq3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(efVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(O0, user, new lv0((Object) n79Var, j4, (Object) eq3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                ndb ndbVar = (ndb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                eq3 eq3Var3 = (eq3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((ps7) arrayList.get(0)).a;
                    Long l = (Long) mj2.e(ndbVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        el.k0(ndbVar.getContext(), ndbVar.K0, ndbVar.a, tL_starGiftUnique, longValue, new th9((Object) ndbVar, j5, (Object) tL_starGiftUnique, (Object) eq3Var3, (byte) 4));
                        break;
                    } else {
                        mj2.e(ndbVar.a).q(j5, new k8c(null, tL_starGiftUnique.slug), null, true);
                        eq3Var3.presentFragment(wx1.oa(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // yp3
    public final boolean v(eq3 eq3Var) {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                iz9 iz9Var = (iz9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (iz9Var.a) {
                        case 0:
                            xy9 xy9Var = iz9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            xy9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            xy9 xy9Var2 = iz9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            xy9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                qsa qsaVar = (qsa) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) qsaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_resetAuthorization, new ao7(qsaVar, tL_authorization, (byte) 24));
                ((ara) obj3).d.dismiss();
                break;
            case 13:
                a1b a1bVar = (a1b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((hob) obj2).F(arrayList);
                b61.b0(a1bVar.k1).Q(R.raw.ic_delete, 36, uo6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                a1bVar.E(false);
                break;
            case 16:
                ((ysb) obj3).C0((wsb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (d7c.i0(((g0) obj2).d, (b7c) obj, true)) {
                    d7c.s1(false, false);
                    d7c.K1(d7c.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                pfd pfdVar = (pfd) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                eh8.a(cVar.a, new vb((byte) 7), null, null, null, new or0(cVar, new gfd(pfdVar, (pfdVar.getParentLayout() == null || pfdVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) pfdVar.getParentLayout().getFragmentStack().get(pfdVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new ba4((w85) null, (xd5) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                j31 h = efVar.h(i, true, true);
                h.d();
                mfd mfdVar = new mfd((pfd) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new o((Object) cVar2, (Object) mfdVar, obj, (byte) 18));
                break;
            default:
                kgd kgdVar = (kgd) obj3;
                p72 p72Var = (p72) obj2;
                hl2 hl2Var = (hl2) obj;
                kgdVar.getClass();
                if (p72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = p72Var.getText().toString().trim();
                    kgdVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    kgdVar.l0 = !hl2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(kgdVar.k0);
                    TextView textView = kgdVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(kgdVar.k0);
                        kgdVar.T.setVisibility(0);
                    }
                    kgdVar.M0();
                    efVar.dismiss();
                    kgdVar.A0();
                    break;
                } else {
                    int i3 = -kgdVar.s0;
                    kgdVar.s0 = i3;
                    cn.E3(i3, p72Var, null);
                    break;
                }
        }
    }

    public /* synthetic */ jk8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
