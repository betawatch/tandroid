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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements nd, kv2, dkc, gn7, bkc, pw6, bob, NativeInstance.PayloadCallback {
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

    @Override // gn7
    public final void a(Canvas canvas) {
        ur9 ur9Var = (ur9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = ur9Var.E;
        StaticLayout staticLayout = ur9Var.b;
        ArrayList arrayList = ur9Var.x;
        swa.h(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        cxa.a(canvas, ur9Var.b);
        pm.drawAnimatedEmojis(canvas, ur9Var.b, ur9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // kv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        aha ahaVar;
        g27 g27Var = (g27) this.c;
        f17 f17Var = (f17) this.d;
        try {
            ahaVar = (aha) ((gc6) obj).get();
            q4f.l(ahaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            qnd.g("MediaSessionStub", "Session operation failed", e);
            ahaVar = new aha(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            qnd.g("MediaSessionStub", "Session operation cancelled", e2);
            ahaVar = new aha(1);
        } catch (ExecutionException e3) {
            e = e3;
            qnd.g("MediaSessionStub", "Session operation failed", e);
            ahaVar = new aha(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        a47.W(g27Var, f17Var, this.b, ahaVar);
    }

    @Override // pw6
    public final void e(String str, ArrayList arrayList) {
        fcb fcbVar = (fcb) this.c;
        HashMap hashMap = (HashMap) this.d;
        gcb gcbVar = fcbVar.a;
        int i = gcbVar.Q;
        HashMap hashMap2 = gcbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((ow6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    fcbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        gcbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                gcbVar.f();
            }
        }
    }

    @Override // bkc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = e97.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        qd qdVar = new qd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = sw6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = sw6.c0(document, str);
        ConnectionsManager.getInstance(nic.t0).sendRequest(tL_stickers_addStickerToSet, new dv0((Object) qdVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            qdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // bob
    public final Object i() {
        za0 za0Var = (za0) this.c;
        ((oo3) za0Var.d).E((rb0) this.d, this.b + 1, false);
        return null;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((lr7) this.c).a1(this.b, (hr7) this.d, (rfc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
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
                yj7 yj7Var = (yj7) obj;
                String trim = qjVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    yj7Var.a(trim);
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
                bw1 bw1Var = (bw1) obj2;
                bw1Var.getMessagesController().M3(bw1Var.e, bw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                u31 B = c41.B(bw1Var, true, null, null, bw1Var.Da);
                B.j();
                y21 y21Var = B.e;
                y21Var.postDelayed(new i21(y21Var, (byte) 2), 550L);
                break;
            case 3:
                ((bw1) obj2).C9(i2, (e97) obj);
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
                nd5 nd5Var = ((jc5) obj2).n1.b;
                nd5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                pl.v1(editTextBoldCursor);
                nd5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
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
                    gh6 gh6Var = new gh6(0);
                    gh6Var.M0 = new eh((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(gh6Var);
                    break;
                }
                break;
            case 8:
                ((gh6) obj2).I0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                pyc.O0(i2, (hvb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).r0((pw7) obj, i2);
                break;
            case 15:
                a3a a3aVar = (a3a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = a3aVar.getText().toString();
                if (obj4.length() <= 12) {
                    kh7.s1(i2).x4(nb9.d(reaction), obj4);
                    qdVar.dismiss();
                    break;
                } else {
                    pl.B3(a3aVar);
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
