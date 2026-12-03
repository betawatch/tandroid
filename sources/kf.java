// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements nd, lv2, oic, vm7, mic, fw6, omb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override // vm7
    public final void a(Canvas canvas) {
        qq9 qq9Var = (qq9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = qq9Var.E;
        StaticLayout staticLayout = qq9Var.b;
        ArrayList arrayList = qq9Var.x;
        fva.h(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        pva.a(canvas, qq9Var.b);
        pm.drawAnimatedEmojis(canvas, qq9Var.b, qq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // lv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        tfa tfaVar;
        w17 w17Var = (w17) this.c;
        u07 u07Var = (u07) this.d;
        try {
            tfaVar = (tfa) ((wb6) obj).get();
            v2f.l(tfaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            amd.g("MediaSessionStub", "Session operation failed", e);
            tfaVar = new tfa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            amd.g("MediaSessionStub", "Session operation cancelled", e2);
            tfaVar = new tfa(1);
        } catch (ExecutionException e3) {
            e = e3;
            amd.g("MediaSessionStub", "Session operation failed", e);
            tfaVar = new tfa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        q37.W(w17Var, u07Var, this.b, tfaVar);
    }

    @Override // fw6
    public final void b(String str, ArrayList arrayList) {
        tab tabVar = (tab) this.c;
        HashMap hashMap = (HashMap) this.d;
        uab uabVar = tabVar.a;
        int i = uabVar.Q;
        HashMap hashMap2 = uabVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((ew6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    tabVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        uabVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                uabVar.f();
            }
        }
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((xq7) this.c).M0(this.b, (uq7) this.d, (cec) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // mic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = u87.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        qd qdVar = new qd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = iw6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = iw6.c0(document, str);
        ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_stickers_addStickerToSet, new dv0((Object) qdVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            qdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // omb
    public final Object m() {
        za0 za0Var = (za0) this.c;
        ((oo3) za0Var.d).F((rb0) this.d, this.b + 1, false);
        return null;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qj qjVar = (qj) obj2;
                nj7 nj7Var = (nj7) obj;
                String trim = qjVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    nj7Var.a(trim);
                    qdVar.dismiss();
                    break;
                } else {
                    pl.B3(qjVar);
                    break;
                }
                break;
            case 1:
                j51 j51Var = (j51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = j51Var.getText().toString();
                if (obj3.length() <= 32) {
                    q51 d = q51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    qdVar.dismiss();
                    break;
                } else {
                    pl.B3(j51Var);
                    break;
                }
            case 2:
                cw1 cw1Var = (cw1) obj2;
                cw1Var.getMessagesController().M3(cw1Var.e, cw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                u31 B = c41.B(cw1Var, true, null, null, cw1Var.Da);
                B.j();
                y21 y21Var = B.e;
                y21Var.postDelayed(new i21(y21Var, (byte) 2), 550L);
                break;
            case 3:
                ((cw1) obj2).C9(i2, (u87) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).k0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                fd5 fd5Var = ((bc5) obj2).n1.b;
                fd5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                pl.v1(editTextBoldCursor);
                fd5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && pl.J1((e) a10.g(1, arrayList))) {
                    wg6 wg6Var = new wg6(0);
                    wg6Var.M0 = new eh((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(wg6Var);
                    break;
                }
                break;
            case 8:
                ((wg6) obj2).I0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                ywc.O0(i2, (stb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).r0((fv7) obj, i2);
                break;
            case 15:
                u1a u1aVar = (u1a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = u1aVar.getText().toString();
                if (obj4.length() <= 12) {
                    ah7.s1(i2).x4(ga9.d(reaction), obj4);
                    qdVar.dismiss();
                    break;
                } else {
                    pl.B3(u1aVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).k0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ kf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ kf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
