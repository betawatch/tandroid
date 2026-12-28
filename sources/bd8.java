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
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd8 implements NativeLifecycleLock.NativeCallable, vl7, tm3, ji9, y52, re, f0a, g2f, lkb, du5, ekf, ol7, w11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bd8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        bme bmeVar = (bme) this.b;
        gg2 gg2Var = (gg2) this.c;
        s1d s1dVar = (s1d) this.d;
        au5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = gg2Var.b;
        if (drawable instanceof wn7) {
            wn7 wn7Var = (wn7) drawable;
            t1d t1dVar = s1dVar.settings;
            wn7Var.v((t1dVar == null || t1dVar.intensity >= 0) ? 100 : -100, bme.f(bitmap));
            wn7Var.w(bmeVar.P);
            bmeVar.invalidate();
        }
    }

    @Override // tm3
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    @Override // vl7
    public final void a(String str) {
        we8 we8Var = (we8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        x73 x73Var = (x73) this.d;
        bf8 bf8Var = we8Var.x;
        bf8Var.getStoriesController().q(bf8Var.f1, str, new bg7((Object) we8Var, (Object) storyItem, (Object) x73Var, (byte) 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // f0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        h0a h0aVar;
        yk6 yk6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        yk6 yk6Var2 = yk6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                h0a h0aVar2 = (h0a) obj4;
                tb0 tb0Var = (tb0) obj3;
                o64 o64Var = tb0Var.c;
                String str = tb0Var.a;
                vc0 vc0Var = (vc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = h0aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * h0aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                ub0 ub0Var = h0aVar2.d;
                if (simpleQueryForLong >= ub0Var.a) {
                    h0aVar2.f(1L, yk6Var2, str);
                    return -1L;
                }
                Long b2 = h0a.b(sQLiteDatabase, vc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", vc0Var.a);
                    contentValues.put("priority", Integer.valueOf(ev8.a(vc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = vc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = ub0Var.e;
                byte[] bArr2 = o64Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(tb0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(tb0Var.e));
                contentValues2.put("payload_encoding", o64Var.a.a);
                contentValues2.put("code", tb0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", tb0Var.g);
                contentValues2.put("pseudonymous_id", tb0Var.h);
                contentValues2.put("experiment_ids_clear_blob", tb0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", tb0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(tb0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                h0a h0aVar3 = (h0a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                vc0 vc0Var2 = (vc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    sb0 sb0Var = new sb0();
                    sb0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        i1g.h("Null transportName");
                        return null;
                    }
                    sb0Var.a = string;
                    sb0Var.f = Long.valueOf(cursor2.getLong(i5));
                    sb0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        sb0Var.e = new o64(string2 == null ? h0a.f : new v64(string2), cursor2.getBlob(5));
                        h0aVar = h0aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        v64 v64Var = string3 == null ? h0a.f : new v64(string3);
                        Cursor query = h0aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                h0a h0aVar4 = h0aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    h0aVar3 = h0aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            h0aVar = h0aVar3;
                            query.close();
                            sb0Var.e = new o64(v64Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        sb0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        sb0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        sb0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        sb0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        sb0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new ic0(j, vc0Var2, sb0Var.b()));
                    h0aVar3 = h0aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                h0a h0aVar5 = (h0a) obj4;
                HashMap hashMap = (HashMap) obj3;
                fha fhaVar = (fha) obj2;
                ArrayList arrayList3 = (ArrayList) fhaVar.d;
                Cursor cursor3 = (Cursor) obj;
                h0aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    yk6 yk6Var3 = yk6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            yk6Var3 = yk6.c;
                        } else if (i14 == 2) {
                            yk6Var = yk6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new zk6(j2, yk6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            yk6Var3 = yk6.e;
                        } else if (i14 == i3) {
                            yk6Var3 = yk6.f;
                        } else if (i14 == i2) {
                            yk6Var3 = yk6.h;
                        } else if (i14 == i) {
                            yk6Var3 = yk6.n;
                        } else {
                            drh.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    yk6Var = yk6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new zk6(j22, yk6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = bl6.c;
                    arrayList3.add(new bl6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long f = h0aVar5.b.f();
                SQLiteDatabase a = h0aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        wme wmeVar = new wme(rawQuery.getLong(0), f);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        fhaVar.c = wmeVar;
                        fhaVar.e = new n75(new ddb(h0aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * h0aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), ub0.f.a));
                        fhaVar.b = (String) h0aVar5.e.get();
                        return new al2((wme) fhaVar.c, DesugarCollections.unmodifiableList(arrayList3), (n75) fhaVar.e, (String) fhaVar.b);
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

    @Override // ekf
    public final void b(fkf fkfVar) {
        lhf lhfVar = (lhf) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        gkf gkfVar = (gkf) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            nm.r(lhfVar.V0);
            lhfVar.U0 = false;
            if (lhfVar.z0.isTouchExplorationEnabled()) {
                fkfVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? ki6.M0(2131754726, null) : ki6.M0(2131754725, null));
            }
            gkfVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // y52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        xo9 xo9Var = (xo9) this.b;
        nm0 nm0Var = (nm0) this.c;
        v22 v22Var = (v22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        bp9 bp9Var = xo9Var.T.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nm0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        bp9 bp9Var2 = xo9Var.T.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        v22Var.V(true);
        xo9Var.T.post(new eo9(xo9Var, nm0Var, (byte) 0));
    }

    @Override // ji9
    public final void call() {
        y41 y41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    y41Var = null;
                } else {
                    try {
                        y41Var = new y41(obj2);
                    } catch (l51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(y41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new y41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (l51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // g2f
    public final void f(y2c y2cVar) {
        ((daa) this.b).U0((qzc) this.c, y2cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // lkb
    public final void k(Canvas canvas, RectF rectF, float f) {
        xqa xqaVar = (xqa) this.b;
        re9 re9Var = (re9) this.c;
        int[] iArr = (int[]) this.d;
        xqaVar.d(canvas, rectF, f);
        xqaVar.g(canvas, rectF, f);
        if (xqaVar.h) {
            xqaVar.c(canvas, rectF, f);
        } else {
            xqaVar.f(canvas, rectF, f);
        }
        if (re9Var != null && re9Var.e0 && re9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            re9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // ol7
    public final void n(boolean z) {
        tub tubVar = (tub) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        yhf.l(tubVar, null, true, null, eVar.getParentActivity(), eVar, (j5) this.d);
    }

    @Override // w11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ne2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        un2 un2Var = (un2) this.b;
        v61 v61Var = (v61) this.c;
        int[] iArr = (int[]) this.d;
        tg4.b("wear-auth: /answer delivered to " + ((String) un2Var.e));
        int i = 0;
        v61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) un2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            wie resourceProvider = T != null ? T.getResourceProvider() : null;
            dz0 dz0Var = cuf.c;
            if (dz0Var != null) {
                dz0Var.dismiss();
                cuf.c = null;
            }
            dz0 h = g59.h(1, resourceProvider, context, false);
            buf bufVar = new buf(context);
            h.Q = bufVar;
            LinearLayout j = g59.j(context, 1);
            bufVar.addView(j, nqh.e(-1, -1, yv7.D1));
            TextView b = c0i.b(context, 20.0f, aje.d5, true, resourceProvider);
            g59.p(b, 17, null, 2131742293);
            j.addView(b, nqh.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                jz3 f = nz3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                yv7.i(imageView);
                int M = nm.M(80.0f);
                int i3 = aje.xi;
                ShapeDrawable I = aje.I(M, aje.q1(0.15f, aje.u0(i3, resourceProvider)));
                yje K = cke.K(0.15f, i3);
                imageView.setBackground(I);
                cke.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, nqh.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, nqh.t(-2, -2, 49, 32, 12, 32, 12));
            v61 h2 = emb.h(24, resourceProvider, context, true);
            h2.setText(ki6.M0(2131742292, null));
            j.addView(h2, nqh.t(-1, 48, 7, 12, 12, 12, 8));
            int i4 = aje.U6;
            h.q0(i4);
            h.F(i4);
            cuf.c = h;
            h.show();
            h2.setOnClickListener(new yf((Object) h2, i2, (Object) h, (byte) 23));
        }
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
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
                yv1 yv1Var = (yv1) obj;
                PhotoViewer photoViewer = ((pj8) obj3).b;
                if (arrayList.size() > 1 || ((wl7) arrayList.get(0)).a == b6f.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((wl7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            vfa.B(photoViewer.X).q0(tfa.c(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        vfa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    zm3Var.finishFragment();
                    if (yv1Var != null) {
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((wl7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    wl7 wl7Var = (wl7) arrayList.get(0);
                    long j3 = wl7Var.a;
                    Bundle m = du2.m("scrollToTopOnResume", true);
                    if (fj3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fj3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    yv1 yv1Var2 = new yv1(m);
                    if (wl7Var.b != 0) {
                        kt4.a(yv1Var2, wl7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(yv1Var2, true, false)) {
                        yv1Var2.rc(arrayList2);
                        break;
                    } else {
                        zm3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                qz8 qz8Var = (qz8) obj3;
                qzc qzcVar = (qzc) obj2;
                zm3 zm3Var2 = (zm3) obj;
                long j4 = ((wl7) arrayList.get(0)).a;
                ProfileActivity profileActivity = qz8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                tub O0 = gj7.w1(i3).O0(Long.valueOf(-j4));
                if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = ki6.M0(2131754456, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(ki6.a0("AddMembersAlertNamesText", null, 2131754392, n6f.r(qzcVar), O0 == null ? "" : O0.title));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.j(ki6.M0(2131754456, null), new ip1((Object) qz8Var, j4, (org.telegram.ui.ActionBar.e) zm3Var, (Object) qzcVar, (byte) 8));
                    profileActivity.showDialog(zeVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(O0, qzcVar, new hu0((Object) qz8Var, j4, (Object) zm3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                c3b c3bVar = (c3b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                zm3 zm3Var3 = (zm3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((wl7) arrayList.get(0)).a;
                    Long l = (Long) sg2.e(c3bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        qk.k0(c3bVar.getContext(), c3bVar.K0, c3bVar.a, tL_starGiftUnique, longValue, new o99((Object) c3bVar, j5, (Object) tL_starGiftUnique, (Object) zm3Var3, (byte) 4));
                        break;
                    } else {
                        sg2.e(c3bVar.a).q(j5, new hke(null, tL_starGiftUnique.slug), null, true);
                        zm3Var3.presentFragment(yv1.ra(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                uq9 uq9Var = (uq9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (uq9Var.a) {
                        case 0:
                            jq9 jq9Var = uq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            jq9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            jq9 jq9Var2 = uq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            jq9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                aja ajaVar = (aja) obj2;
                aqb aqbVar = (aqb) obj;
                uld uldVar = new uld();
                uldVar.hash = aqbVar.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ajaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(uldVar, new eh7(ajaVar, aqbVar, (byte) 24));
                ((lha) ((ns) obj3).e).dismiss();
                break;
            case 13:
                uqa uqaVar = (uqa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((qdb) obj2).F(arrayList);
                u41.b0(uqaVar.k1).Q(R.raw.ic_delete, 36, ki6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                uqaVar.E(false);
                break;
            case 16:
                ((cib) obj3).C0((aib) obj2, (Runnable) obj, true);
                break;
            case 17:
                c0 c0Var = (c0) obj3;
                if (aje.i0(((d0) obj2).d, (yie) obj, true)) {
                    aje.s1(false, false);
                    aje.K1(aje.I, c0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                sqf sqfVar = (sqf) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                ba8.a(cVar.a, new tb((byte) 7), null, null, null, new mq0(cVar, new kqf(sqfVar, (sqfVar.getParentLayout() == null || sqfVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) sqfVar.getParentLayout().getFragmentStack().get(sqfVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new h64((r45) null, (q95) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                d21 h = zeVar.h(i, true, true);
                h.d();
                pqf pqfVar = new pqf((sqf) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p((Object) cVar2, (Object) pqfVar, obj, (byte) 18));
                break;
            default:
                nrf nrfVar = (nrf) obj3;
                k52 k52Var = (k52) obj2;
                ni2 ni2Var = (ni2) obj;
                nrfVar.getClass();
                if (k52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = k52Var.getText().toString().trim();
                    nrfVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    nrfVar.l0 = !ni2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(nrfVar.k0);
                    TextView textView = nrfVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(nrfVar.k0);
                        nrfVar.T.setVisibility(0);
                    }
                    nrfVar.M0();
                    zeVar.dismiss();
                    nrfVar.A0();
                    break;
                } else {
                    int i3 = -nrfVar.s0;
                    nrfVar.s0 = i3;
                    nm.F3(i3, k52Var, null);
                    break;
                }
        }
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ bd8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
