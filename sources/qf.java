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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements td, ov2, kkc, mn7, ikc, vw6, job, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override // mn7
    public final void a(Canvas canvas) {
        fs9 fs9Var = (fs9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = fs9Var.E;
        StaticLayout staticLayout = fs9Var.b;
        ArrayList arrayList = fs9Var.x;
        axa.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        lxa.a(canvas, fs9Var.b);
        um.drawAnimatedEmojis(canvas, fs9Var.b, fs9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // ov2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        lha lhaVar;
        m27 m27Var = (m27) this.c;
        l17 l17Var = (l17) this.d;
        try {
            lhaVar = (lha) ((lc6) obj).get();
            u4f.l(lhaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            vnd.g("MediaSessionStub", "Session operation failed", e);
            lhaVar = new lha(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            vnd.g("MediaSessionStub", "Session operation cancelled", e2);
            lhaVar = new lha(1);
        } catch (ExecutionException e3) {
            e = e3;
            vnd.g("MediaSessionStub", "Session operation failed", e);
            lhaVar = new lha(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        g47.W(m27Var, l17Var, this.b, lhaVar);
    }

    @Override // vw6
    public final void b(String str, ArrayList arrayList) {
        ocb ocbVar = (ocb) this.c;
        HashMap hashMap = (HashMap) this.d;
        pcb pcbVar = ocbVar.a;
        int i = pcbVar.Q;
        HashMap hashMap2 = pcbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((uw6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ocbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        pcbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                pcbVar.f();
            }
        }
    }

    @Override // job
    public final Object f() {
        eb0 eb0Var = (eb0) this.c;
        ((uo3) eb0Var.d).E((wb0) this.d, this.b + 1, false);
        return null;
    }

    @Override // ikc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = k97.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        wd wdVar = new wd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = yw6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = yw6.c0(document, str);
        ConnectionsManager.getInstance(uic.t0).sendRequest(tL_stickers_addStickerToSet, new iv0((Object) wdVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            wdVar.t(350L);
        } catch (Exception unused) {
        }
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((rr7) this.c).b1(this.b, (nr7) this.d, (yfc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                wj wjVar = (wj) obj2;
                ek7 ek7Var = (ek7) obj;
                String trim = wjVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    ek7Var.a(trim);
                    wdVar.dismiss();
                    break;
                } else {
                    ul.B3(wjVar);
                    break;
                }
                break;
            case 1:
                o51 o51Var = (o51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = o51Var.getText().toString();
                if (obj3.length() <= 32) {
                    v51 d = v51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    wdVar.dismiss();
                    break;
                } else {
                    ul.B3(o51Var);
                    break;
                }
            case 2:
                gw1 gw1Var = (gw1) obj2;
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                z31 B = h41.B(gw1Var, true, null, null, gw1Var.Da);
                B.j();
                d31 d31Var = B.e;
                d31Var.postDelayed(new n21(d31Var, (byte) 2), 550L);
                break;
            case 3:
                ((gw1) obj2).C9(i2, (k97) obj);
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
                td5 td5Var = ((pc5) obj2).n1.b;
                td5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                ul.v1(editTextBoldCursor);
                td5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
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
                if (!arrayList.isEmpty() && ul.J1((e) f10.g(1, arrayList))) {
                    lh6 lh6Var = new lh6(0);
                    lh6Var.M0 = new kh((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(lh6Var);
                    break;
                }
                break;
            case 8:
                ((lh6) obj2).I0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                wyc.O0(i2, (nvb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).r0((ww7) obj, i2);
                break;
            case 15:
                l3a l3aVar = (l3a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = l3aVar.getText().toString();
                if (obj4.length() <= 12) {
                    qh7.s1(i2).x4(wb9.d(reaction), obj4);
                    wdVar.dismiss();
                    break;
                } else {
                    ul.B3(l3aVar);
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

    public /* synthetic */ qf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ qf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
