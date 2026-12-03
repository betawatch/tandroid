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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf implements md, kv2, nic, um7, lic, dw6, nmb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override // um7
    public final void a(Canvas canvas) {
        pq9 pq9Var = (pq9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = pq9Var.E;
        StaticLayout staticLayout = pq9Var.b;
        ArrayList arrayList = pq9Var.x;
        eva.h(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        ova.a(canvas, pq9Var.b);
        om.drawAnimatedEmojis(canvas, pq9Var.b, pq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // kv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        sfa sfaVar;
        u17 u17Var = (u17) this.c;
        t07 t07Var = (t07) this.d;
        try {
            sfaVar = (sfa) ((ub6) obj).get();
            v2f.l(sfaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            amd.g("MediaSessionStub", "Session operation failed", e);
            sfaVar = new sfa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            amd.g("MediaSessionStub", "Session operation cancelled", e2);
            sfaVar = new sfa(1);
        } catch (ExecutionException e3) {
            e = e3;
            amd.g("MediaSessionStub", "Session operation failed", e);
            sfaVar = new sfa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        o37.W(u17Var, t07Var, this.b, sfaVar);
    }

    @Override // dw6
    public final void b(String str, ArrayList arrayList) {
        sab sabVar = (sab) this.c;
        HashMap hashMap = (HashMap) this.d;
        tab tabVar = sabVar.a;
        int i = tabVar.Q;
        HashMap hashMap2 = tabVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((cw6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    sabVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        tabVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                tabVar.f();
            }
        }
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((wq7) this.c).M0(this.b, (tq7) this.d, (bec) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // lic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = s87.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        pd pdVar = new pd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = gw6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = gw6.c0(document, str);
        ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_stickers_addStickerToSet, new cv0((Object) pdVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            pdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // nmb
    public final Object m() {
        ya0 ya0Var = (ya0) this.c;
        ((no3) ya0Var.d).F((qb0) this.d, this.b + 1, false);
        return null;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pj pjVar = (pj) obj2;
                mj7 mj7Var = (mj7) obj;
                String trim = pjVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    mj7Var.a(trim);
                    pdVar.dismiss();
                    break;
                } else {
                    ol.A3(pjVar);
                    break;
                }
                break;
            case 1:
                i51 i51Var = (i51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = i51Var.getText().toString();
                if (obj3.length() <= 32) {
                    p51 d = p51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    pdVar.dismiss();
                    break;
                } else {
                    ol.A3(i51Var);
                    break;
                }
            case 2:
                bw1 bw1Var = (bw1) obj2;
                bw1Var.getMessagesController().K3(bw1Var.e, bw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                t31 B = b41.B(bw1Var, true, null, null, bw1Var.Da);
                B.j();
                x21 x21Var = B.e;
                x21Var.postDelayed(new h21(x21Var, (byte) 2), 550L);
                break;
            case 3:
                ((bw1) obj2).C9(i2, (s87) obj);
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
                dd5 dd5Var = ((zb5) obj2).n1.b;
                dd5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                ol.u1(editTextBoldCursor);
                dd5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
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
                if (!arrayList.isEmpty() && ol.I1((e) z00.g(1, arrayList))) {
                    ug6 ug6Var = new ug6(0);
                    ug6Var.M0 = new dh((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(ug6Var);
                    break;
                }
                break;
            case 8:
                ((ug6) obj2).I0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                xwc.O0(i2, (rtb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).r0((ev7) obj, i2);
                break;
            case 15:
                t1a t1aVar = (t1a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = t1aVar.getText().toString();
                if (obj4.length() <= 12) {
                    yg7.s1(i2).v4(ea9.d(reaction), obj4);
                    pdVar.dismiss();
                    break;
                } else {
                    ol.A3(t1aVar);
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

    public /* synthetic */ jf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ jf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
