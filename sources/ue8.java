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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue8 implements NativeLifecycleLock.NativeCallable, an7, um3, bk9, z52, re, y1a, y5f, gmb, fu5, znf, tm7, x11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ue8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        zoe zoeVar = (zoe) this.b;
        hg2 hg2Var = (hg2) this.c;
        m4d m4dVar = (m4d) this.d;
        cu5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = hg2Var.b;
        if (drawable instanceof bp7) {
            bp7 bp7Var = (bp7) drawable;
            n4d n4dVar = m4dVar.settings;
            bp7Var.v((n4dVar == null || n4dVar.intensity >= 0) ? 100 : -100, zoe.f(bitmap));
            bp7Var.w(zoeVar.P);
            zoeVar.invalidate();
        }
    }

    @Override // um3
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    @Override // an7
    public final void a(String str) {
        og8 og8Var = (og8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        y73 y73Var = (y73) this.d;
        tg8 tg8Var = og8Var.x;
        tg8Var.getStoriesController().q(tg8Var.f1, str, new wy6((Object) og8Var, (Object) storyItem, (Object) y73Var, (byte) 7));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // y1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        a2a a2aVar;
        tl6 tl6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        tl6 tl6Var2 = tl6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                a2a a2aVar2 = (a2a) obj4;
                tb0 tb0Var = (tb0) obj3;
                p64 p64Var = tb0Var.c;
                String str = tb0Var.a;
                vc0 vc0Var = (vc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = a2aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * a2aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                ub0 ub0Var = a2aVar2.d;
                if (simpleQueryForLong >= ub0Var.a) {
                    a2aVar2.f(1L, tl6Var2, str);
                    return -1L;
                }
                Long b2 = a2a.b(sQLiteDatabase, vc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", vc0Var.a);
                    contentValues.put("priority", Integer.valueOf(xw8.a(vc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = vc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = ub0Var.e;
                byte[] bArr2 = p64Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(tb0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(tb0Var.e));
                contentValues2.put("payload_encoding", p64Var.a.a);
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
                a2a a2aVar3 = (a2a) obj4;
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
                        i3g.j("Null transportName");
                        return null;
                    }
                    sb0Var.a = string;
                    sb0Var.f = Long.valueOf(cursor2.getLong(i5));
                    sb0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        sb0Var.e = new p64(string2 == null ? a2a.f : new w64(string2), cursor2.getBlob(5));
                        a2aVar = a2aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        w64 w64Var = string3 == null ? a2a.f : new w64(string3);
                        Cursor query = a2aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                a2a a2aVar4 = a2aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    a2aVar3 = a2aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            a2aVar = a2aVar3;
                            query.close();
                            sb0Var.e = new p64(w64Var, bArr3);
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
                    a2aVar3 = a2aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                a2a a2aVar5 = (a2a) obj4;
                HashMap hashMap = (HashMap) obj3;
                zia ziaVar = (zia) obj2;
                ArrayList arrayList3 = (ArrayList) ziaVar.d;
                Cursor cursor3 = (Cursor) obj;
                a2aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    tl6 tl6Var3 = tl6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            tl6Var3 = tl6.c;
                        } else if (i14 == 2) {
                            tl6Var = tl6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new ul6(j2, tl6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            tl6Var3 = tl6.e;
                        } else if (i14 == i3) {
                            tl6Var3 = tl6.f;
                        } else if (i14 == i2) {
                            tl6Var3 = tl6.h;
                        } else if (i14 == i) {
                            tl6Var3 = tl6.n;
                        } else {
                            wuh.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    tl6Var = tl6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new ul6(j22, tl6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = wl6.c;
                    arrayList3.add(new wl6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long f = a2aVar5.b.f();
                SQLiteDatabase a = a2aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        xpe xpeVar = new xpe(rawQuery.getLong(0), f);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        ziaVar.c = xpeVar;
                        ziaVar.e = new o75(new web(a2aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * a2aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), ub0.f.a));
                        ziaVar.b = (String) a2aVar5.e.get();
                        return new bl2((xpe) ziaVar.c, DesugarCollections.unmodifiableList(arrayList3), (o75) ziaVar.e, (String) ziaVar.b);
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

    @Override // znf
    public final void b(aof aofVar) {
        jlf jlfVar = (jlf) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        bof bofVar = (bof) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            nm.r(jlfVar.V0);
            jlfVar.U0 = false;
            if (jlfVar.z0.isTouchExplorationEnabled()) {
                aofVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? fj6.M0(2131754726, null) : fj6.M0(2131754725, null));
            }
            bofVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // z52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        qq9 qq9Var = (qq9) this.b;
        nm0 nm0Var = (nm0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        uq9 uq9Var = qq9Var.T.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nm0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        uq9 uq9Var2 = qq9Var.T.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        w22Var.W(true);
        qq9Var.T.post(new xp9(qq9Var, nm0Var, (byte) 0));
    }

    @Override // bk9
    public final void call() {
        z41 z41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    z41Var = null;
                } else {
                    try {
                        z41Var = new z41(obj2);
                    } catch (m51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(z41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new z41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (m51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // y5f
    public final void f(p5c p5cVar) {
        ((yba) this.b).U0((k2d) this.c, p5cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // gmb
    public final void k(Canvas canvas, RectF rectF, float f) {
        qsa qsaVar = (qsa) this.b;
        jg9 jg9Var = (jg9) this.c;
        int[] iArr = (int[]) this.d;
        qsaVar.d(canvas, rectF, f);
        qsaVar.g(canvas, rectF, f);
        if (qsaVar.h) {
            qsaVar.c(canvas, rectF, f);
        } else {
            qsaVar.f(canvas, rectF, f);
        }
        if (jg9Var != null && jg9Var.e0 && jg9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            jg9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // tm7
    public final void n(boolean z) {
        bxb bxbVar = (bxb) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        ulf.l(bxbVar, null, true, null, eVar.getParentActivity(), eVar, (j5) this.d);
    }

    @Override // x11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((oe2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        vn2 vn2Var = (vn2) this.b;
        w61 w61Var = (w61) this.c;
        int[] iArr = (int[]) this.d;
        ug4.b("wear-auth: /answer delivered to " + ((String) vn2Var.e));
        int i = 0;
        w61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) vn2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            ule resourceProvider = T != null ? T.getResourceProvider() : null;
            dz0 dz0Var = zxf.c;
            if (dz0Var != null) {
                dz0Var.dismiss();
                zxf.c = null;
            }
            dz0 h = y69.h(1, resourceProvider, context, false);
            yxf yxfVar = new yxf(context);
            h.Q = yxfVar;
            LinearLayout j = y69.j(context, 1);
            yxfVar.addView(j, euh.e(-1, -1, ex7.D1));
            TextView b = s3i.b(context, 20.0f, yle.d5, true, resourceProvider);
            y69.p(b, 17, null, 2131742258);
            j.addView(b, euh.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                kz3 f = oz3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                ex7.i(imageView);
                int M = nm.M(80.0f);
                int i3 = yle.xi;
                ShapeDrawable I = yle.I(M, yle.q1(0.15f, yle.u0(i3, resourceProvider)));
                wme K = ane.K(0.15f, i3);
                imageView.setBackground(I);
                ane.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, euh.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, euh.t(-2, -2, 49, 32, 12, 32, 12));
            w61 h2 = mob.h(24, resourceProvider, context, true);
            h2.setText(fj6.M0(2131742257, null));
            j.addView(h2, euh.t(-1, 48, 7, 12, 12, 12, 8));
            int i4 = yle.U6;
            h.q0(i4);
            h.F(i4);
            zxf.c = h;
            h.show();
            h2.setOnClickListener(new yf((Object) h2, i2, (Object) h, (byte) 23));
        }
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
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
                PhotoViewer photoViewer = ((hl8) obj3).b;
                if (arrayList.size() > 1 || ((bn7) arrayList.get(0)).a == t9f.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((bn7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            oha.B(photoViewer.X).q0(mha.c(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        oha.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    an3Var.finishFragment();
                    if (yv1Var != null) {
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((bn7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    bn7 bn7Var = (bn7) arrayList.get(0);
                    long j3 = bn7Var.a;
                    Bundle m = eu2.m("scrollToTopOnResume", true);
                    if (gj3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (gj3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    yv1 yv1Var2 = new yv1(m);
                    if (bn7Var.b != 0) {
                        lt4.a(yv1Var2, bn7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(yv1Var2, true, false)) {
                        yv1Var2.tc(arrayList2);
                        break;
                    } else {
                        an3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                h19 h19Var = (h19) obj3;
                k2d k2dVar = (k2d) obj2;
                an3 an3Var2 = (an3) obj;
                long j4 = ((bn7) arrayList.get(0)).a;
                ProfileActivity profileActivity = h19Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j4));
                if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = fj6.M0(2131754456, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(fj6.a0("AddMembersAlertNamesText", null, 2131754392, faf.r(k2dVar), O0 == null ? "" : O0.title));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder.j(fj6.M0(2131754456, null), new fp1((Object) h19Var, j4, (org.telegram.ui.ActionBar.e) an3Var, (Object) k2dVar, (byte) 8));
                    profileActivity.showDialog(zeVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(O0, k2dVar, new hu0((Object) h19Var, j4, (Object) an3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                v4b v4bVar = (v4b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                an3 an3Var3 = (an3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((bn7) arrayList.get(0)).a;
                    Long l = (Long) tg2.e(v4bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        qk.k0(v4bVar.getContext(), v4bVar.K0, v4bVar.a, tL_starGiftUnique, longValue, new hb9((Object) v4bVar, j5, (Object) tL_starGiftUnique, (Object) an3Var3, (byte) 4));
                        break;
                    } else {
                        tg2.e(v4bVar.a).q(j5, new fne(null, tL_starGiftUnique.slug), null, true);
                        an3Var3.presentFragment(yv1.ra(j5), true);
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
                ns9 ns9Var = (ns9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (ns9Var.a) {
                        case 0:
                            cs9 cs9Var = ns9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            cs9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            cs9 cs9Var2 = ns9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            cs9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                vka vkaVar = (vka) obj2;
                isb isbVar = (isb) obj;
                pod podVar = new pod();
                podVar.hash = isbVar.hash;
                i2 = ((org.telegram.ui.ActionBar.e) vkaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(podVar, new se7(vkaVar, isbVar, (byte) 25));
                ((fja) ((ns) obj3).e).dismiss();
                break;
            case 13:
                nsa nsaVar = (nsa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((jfb) obj2).F(arrayList);
                v41.b0(nsaVar.k1).Q(R.raw.ic_delete, 36, fj6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                nsaVar.E(false);
                break;
            case 16:
                ((xjb) obj3).C0((vjb) obj2, (Runnable) obj, true);
                break;
            case 17:
                c0 c0Var = (c0) obj3;
                if (yle.i0(((d0) obj2).d, (wle) obj, true)) {
                    yle.s1(false, false);
                    yle.K1(yle.I, c0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                luf lufVar = (luf) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                tb8.a(cVar.a, new tb((byte) 7), null, null, null, new mq0(cVar, new duf(lufVar, (lufVar.getParentLayout() == null || lufVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) lufVar.getParentLayout().getFragmentStack().get(lufVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new i64((s45) null, (r95) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                e21 h = zeVar.h(i, true, true);
                h.d();
                iuf iufVar = new iuf((luf) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p((Object) cVar2, (Object) iufVar, obj, (byte) 18));
                break;
            default:
                gvf gvfVar = (gvf) obj3;
                l52 l52Var = (l52) obj2;
                oi2 oi2Var = (oi2) obj;
                gvfVar.getClass();
                if (l52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = l52Var.getText().toString().trim();
                    gvfVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    gvfVar.l0 = !oi2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(gvfVar.k0);
                    TextView textView = gvfVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(gvfVar.k0);
                        gvfVar.T.setVisibility(0);
                    }
                    gvfVar.M0();
                    zeVar.dismiss();
                    gvfVar.A0();
                    break;
                } else {
                    int i3 = -gvfVar.s0;
                    gvfVar.s0 = i3;
                    nm.F3(i3, l52Var, null);
                    break;
                }
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ ue8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
