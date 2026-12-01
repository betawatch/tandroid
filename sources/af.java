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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af implements ed, ru2, thc, fm7, rhc, kv6, vlb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ af(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override // fm7
    public final void a(Canvas canvas) {
        aq9 aq9Var = (aq9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = aq9Var.E;
        StaticLayout staticLayout = aq9Var.b;
        ArrayList arrayList = aq9Var.x;
        mua.h(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        wua.a(canvas, aq9Var.b);
        gm.drawAnimatedEmojis(canvas, aq9Var.b, aq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // ru2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        efa efaVar;
        b17 b17Var = (b17) this.c;
        a07 a07Var = (a07) this.d;
        try {
            efaVar = (efa) ((bb6) obj).get();
            y1f.l(efaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            bld.g("MediaSessionStub", "Session operation failed", e);
            efaVar = new efa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            bld.g("MediaSessionStub", "Session operation cancelled", e2);
            efaVar = new efa(1);
        } catch (ExecutionException e3) {
            e = e3;
            bld.g("MediaSessionStub", "Session operation failed", e);
            efaVar = new efa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        v27.W(b17Var, a07Var, this.b, efaVar);
    }

    @Override // kv6
    public final void b(String str, ArrayList arrayList) {
        aab aabVar = (aab) this.c;
        HashMap hashMap = (HashMap) this.d;
        bab babVar = aabVar.a;
        int i = babVar.Q;
        HashMap hashMap2 = babVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((jv6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    aabVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        babVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                babVar.f();
            }
        }
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((hq7) this.c).K0(this.b, (eq7) this.d, (hdc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // rhc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = z77.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        hd hdVar = new hd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = nv6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = nv6.c0(document, str);
        ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_stickers_addStickerToSet, new qu0((Object) hdVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            hdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // vlb
    public final Object j() {
        la0 la0Var = (la0) this.c;
        ((un3) la0Var.d).F((db0) this.d, this.b + 1, false);
        return null;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hj hjVar = (hj) obj2;
                ti7 ti7Var = (ti7) obj;
                String trim = hjVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    ti7Var.a(trim);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(hjVar);
                    break;
                }
                break;
            case 1:
                w41 w41Var = (w41) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = w41Var.getText().toString();
                if (obj3.length() <= 32) {
                    d51 d = d51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(w41Var);
                    break;
                }
            case 2:
                ov1 ov1Var = (ov1) obj2;
                ov1Var.getMessagesController().L3(ov1Var.e, ov1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                h31 B = p31.B(ov1Var, true, null, null, ov1Var.Da);
                B.j();
                l21 l21Var = B.e;
                l21Var.postDelayed(new v11(l21Var, (byte) 2), 550L);
                break;
            case 3:
                ((ov1) obj2).C9(i2, (z77) obj);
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
                jc5 jc5Var = ((fb5) obj2).n1.b;
                jc5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                gl.u1(editTextBoldCursor);
                jc5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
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
                if (!arrayList.isEmpty() && gl.I1((e) m00.g(1, arrayList))) {
                    ag6 ag6Var = new ag6(0);
                    ag6Var.M0 = new vg((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(ag6Var);
                    break;
                }
                break;
            case 8:
                ((ag6) obj2).I0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                dwc.O0(i2, (atb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).r0((pu7) obj, i2);
                break;
            case 15:
                e1a e1aVar = (e1a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = e1aVar.getText().toString();
                if (obj4.length() <= 12) {
                    fg7.s1(i2).w4(o99.d(reaction), obj4);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(e1aVar);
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

    public /* synthetic */ af(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ af(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
